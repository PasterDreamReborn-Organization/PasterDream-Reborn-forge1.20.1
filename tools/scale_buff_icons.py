#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""buff 图标无损整数倍放大（最近邻 / nearest-neighbor）。

整数倍 + 最近邻 = 像素级无损：每个原像素原样保留、只是被复制放大，
不插值、不模糊、不产生任何新颜色。这是像素画唯一正确的放大方式。

缩放映射（按源图边长 × 倍数，通用，无需硬编码 16/18）：
  16×16  --×2/×8-->  32×32 / 128×128
  18×18  --×2/×8-->  36×36 / 144×144

输出目录结构：<out>/<W>x<H>/<原名>.png

仅支持 8-bit RGBA（本项目的图标都是这种格式），其它格式会告警并跳过。
只依赖标准库（struct/zlib），无需安装 Pillow。

用法：
    python tools/scale_buff_icons.py                 # 默认 2x、8x
    python tools/scale_buff_icons.py --scales 2      # 只要 2 倍
    python tools/scale_buff_icons.py --scales 2,4,8  # 多个倍数
    python tools/scale_buff_icons.py --src <dir> --out <dir>
    python tools/scale_buff_icons.py --dry-run       # 只看会做什么，不写文件

退出码：0 成功；1 出错（源目录不存在 / 没有可处理文件 / 遇到不支持格式）。
"""

from __future__ import annotations

import argparse
import sys
import zlib
import struct
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
DEFAULT_SRC = ROOT / "src" / "main" / "resources" / "assets" / "pasterdream" / "textures" / "mob_effect"
DEFAULT_OUT = ROOT / "buff_icons_scaled"
DEFAULT_SCALES = (2, 8)

PNG_SIG = b"\x89PNG\r\n\x1a\n"
BPP = 4  # RGBA


def read_png(path: Path) -> tuple[int, int, int, int, bytes]:
    """读取 PNG，返回 (宽, 高, 位深, 颜色类型, 解压后的原始扫描线数据)。"""
    data = path.read_bytes()
    if data[:8] != PNG_SIG:
        raise ValueError(f"{path.name}: 不是合法 PNG（签名错误）")

    pos = 8
    idat = b""
    width = height = bitdepth = colortype = interlace = None
    while pos < len(data):
        length, typ = struct.unpack(">I4s", data[pos:pos + 8])
        chunk = data[pos + 8:pos + 8 + length]
        if typ == b"IHDR":
            width, height = struct.unpack(">II", chunk[:8])
            bitdepth, colortype, _, _, interlace = (
                chunk[8], chunk[9], chunk[10], chunk[11], chunk[12],
            )
        elif typ == b"IDAT":
            idat += chunk
        elif typ == b"IEND":
            break
        pos += 12 + length

    if None in (width, height, bitdepth, colortype, interlace):
        raise ValueError(f"{path.name}: 缺少 IHDR")
    if bitdepth != 8 or colortype != 6 or interlace != 0:
        raise ValueError(
            f"{path.name}: 仅支持 8-bit RGBA 非交错，实际位深={bitdepth} "
            f"颜色类型={colortype} 交错={interlace}"
        )
    return width, height, bitdepth, colortype, zlib.decompress(idat)


def unfilter(raw: bytes, width: int, height: int, bpp: int = BPP) -> bytes:
    """对 PNG 扫描线数据做去滤波，还原成原始像素字节。"""
    stride = width * bpp
    out = bytearray()
    prev = bytearray(stride)
    pos = 0
    for _ in range(height):
        ft = raw[pos]
        pos += 1
        line = bytearray(raw[pos:pos + stride])
        pos += stride
        if ft == 1:  # Sub
            for i in range(bpp, stride):
                line[i] = (line[i] + line[i - bpp]) & 0xFF
        elif ft == 2:  # Up
            for i in range(stride):
                line[i] = (line[i] + prev[i]) & 0xFF
        elif ft == 3:  # Average
            for i in range(stride):
                a = line[i - bpp] if i >= bpp else 0
                b = prev[i]
                line[i] = (line[i] + ((a + b) >> 1)) & 0xFF
        elif ft == 4:  # Paeth
            for i in range(stride):
                a = line[i - bpp] if i >= bpp else 0
                b = prev[i]
                c = prev[i - bpp] if i >= bpp else 0
                p = a + b - c
                pa, pb, pc = abs(p - a), abs(p - b), abs(p - c)
                pr = a if (pa <= pb and pa <= pc) else (b if pb <= pc else c)
                line[i] = (line[i] + pr) & 0xFF
        out += line
        prev = line
    return bytes(out)


def nearest(pixels: bytes, width: int, height: int, scale: int, bpp: int = BPP) -> tuple[bytes, int, int]:
    """最近邻放大。每个目标像素直接取 (x//scale, y//scale) 处的源像素。"""
    new_w, new_h = width * scale, height * scale
    out = bytearray(new_h * new_w * bpp)
    for y in range(new_h):
        src_row = (y // scale) * width * bpp
        dst_row = y * new_w * bpp
        for x in range(new_w):
            src = src_row + (x // scale) * bpp
            dst = dst_row + x * bpp
            out[dst:dst + bpp] = pixels[src:src + bpp]
    return bytes(out), new_w, new_h


def write_png(path: Path, pixels: bytes, width: int, height: int, bpp: int = BPP, colortype: int = 6) -> None:
    """写 PNG（每条扫描线用滤波类型 0，即不滤波，压缩级别 9）。"""
    def chunk(typ: bytes, data: bytes) -> bytes:
        return (
            struct.pack(">I", len(data)) + typ + data
            + struct.pack(">I", zlib.crc32(typ + data) & 0xFFFFFFFF)
        )

    ihdr = struct.pack(">IIBBBBB", width, height, 8, colortype, 0, 0, 0)
    stride = width * bpp
    raw = bytearray()
    for y in range(height):
        raw.append(0)  # filter type: None
        raw += pixels[y * stride:(y + 1) * stride]

    png = (
        PNG_SIG
        + chunk(b"IHDR", ihdr)
        + chunk(b"IDAT", zlib.compress(bytes(raw), 9))
        + chunk(b"IEND", b"")
    )
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_bytes(png)


def main(argv: list[str]) -> int:
    for stream in (sys.stdout, sys.stderr):
        try:
            stream.reconfigure(encoding="utf-8", errors="replace")
        except (AttributeError, ValueError):
            pass

    parser = argparse.ArgumentParser(description="buff 图标无损整数倍放大（最近邻）")
    parser.add_argument("--src", default=str(DEFAULT_SRC), help="源图标目录")
    parser.add_argument("--out", default=str(DEFAULT_OUT), help="输出根目录")
    parser.add_argument(
        "--scales",
        default=",".join(str(s) for s in DEFAULT_SCALES),
        help="放大倍数，逗号分隔（默认 2,8）",
    )
    parser.add_argument("--dry-run", action="store_true", help="只打印计划，不写文件")
    args = parser.parse_args(argv)

    src = Path(args.src)
    out = Path(args.out)
    try:
        scales = tuple(int(s) for s in args.scales.split(",") if s.strip())
    except ValueError:
        print(f"--scales 格式错误：{args.scales!r}（应为 2,8 这类整数）", file=sys.stderr)
        return 1
    if not scales:
        print("--scales 不能为空", file=sys.stderr)
        return 1
    if any(s <= 0 for s in scales):
        print(f"倍数必须为正整数：{scales}", file=sys.stderr)
        return 1

    if not src.is_dir():
        print(f"源目录不存在：{src}", file=sys.stderr)
        return 1

    files = sorted(src.glob("*.png"))
    if not files:
        print(f"源目录里没有 PNG：{src}", file=sys.stderr)
        return 1

    errors = 0
    written = 0
    by_size: dict[int, int] = {}
    for path in files:
        try:
            w, h, _, _, raw = read_png(path)
            pixels = unfilter(raw, w, h)
        except ValueError as exc:
            print(f"[跳过] {exc}", file=sys.stderr)
            errors += 1
            continue

        if w != h:
            print(f"[跳过] {path.name}: 非正方形（{w}x{h}），本脚本按边长等比放大", file=sys.stderr)
            errors += 1
            continue

        for scale in scales:
            scaled, nw, nh = nearest(pixels, w, h, scale)
            out_path = out / f"{nw}x{nh}" / path.name
            if args.dry_run:
                print(f"[dry-run] {path.name}: {w}x{h} -> {nw}x{nh} -> {out_path}")
            else:
                write_png(out_path, scaled, nw, nh)
            written += 1
            by_size[nw] = by_size.get(nw, 0) + 1

    print()
    if args.dry_run:
        print(f"dry-run：将处理 {len(files)} 个文件 × {len(scales)} 个倍数 = {written} 个输出")
    else:
        print(f"完成：{len(files)} 个源文件 × {len(scales)} 个倍数 = {written} 个输出，目录 {out}")
        for size in sorted(by_size):
            print(f"  {size}x{size}: {by_size[size]} 个文件")
    if errors:
        print(f"跳过 {errors} 个文件", file=sys.stderr)
        return 1
    return 0


if __name__ == "__main__":
    sys.exit(main(sys.argv[1:]))
