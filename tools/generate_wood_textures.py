#!/usr/bin/env python3
"""从木板和分层模板生成船、运输船、告示牌、悬挂式告示牌的 9 张 PNG。"""

from __future__ import annotations

import argparse
import re
import sys
from collections.abc import Sequence
from pathlib import Path

from scale_buff_icons import nearest, read_png, unfilter, write_png

ROOT = Path(__file__).resolve().parents[1]
TEXTURES = ROOT / "src/main/resources/assets/pasterdream/textures"
TEMPLATES = ROOT / "tools/data/wood_textures"
OUTPUT = ROOT / "build/wood_textures"
ITEMS = ("boat", "chest_boat", "sign", "hanging_sign")
CLEAR = bytes(4)


def pixels(path: Path, size: tuple[int, int] | None = None) -> list[bytes]:
    w, h, _, _, raw = read_png(path)
    if size and (w, h) != size:
        raise ValueError(f"{path} 应为 {size[0]}×{size[1]}，实际为 {w}×{h}")
    data = unfilter(raw, w, h)
    return [data[i:i+4] for i in range(0, len(data), 4)]


def mix(a: bytes, b: bytes, t: float) -> bytes:
    return bytes(round(x + (y-x)*t) for x, y in zip(a, b))


def brightness(p: bytes) -> int:
    return (3*p[0] + 6*p[1] + p[2]) // 10


def palette(planks: list[bytes]) -> list[bytes]:
    # 取真实像素分位点，避免极亮的划痕或一条暗缝控制整套色阶。
    colors = sorted((p[:3] for p in planks if p[3] >= 128),
                    key=lambda p: 3*p[0] + 6*p[1] + p[2])
    if not colors:
        raise ValueError("没有可采样的木板像素")
    low, mid, high = (colors[round((len(colors)-1)*q)] for q in (0.12, 0.55, 0.93))
    # 深木板的最低分位可能接近黑色，给船舱和木桨留出可辨的层次。
    low = mix(low, mid, 0.55)
    low = mix(low, mid, max(0.0, (70 - max(low)) / 70))
    high = mix(high, b"\xff\xff\xff", max(0.0, (125 - max(high)) / 225))
    dark = mix(bytes(3), low, 0.29)
    light = mix(high, b"\xff\xff\xff", 0.39)
    stops = [(0, dark), (157, low), (187, mid), (216, high), (255, light)]
    result = []
    for value in range(256):
        for (start, a), (end, b) in zip(stops, stops[1:]):
            if value <= end:
                result.append(mix(a, b, (value-start)/(end-start)) + b"\xff")
                break
    return result


def boat_model(planks: list[bytes], shades: list[bytes]) -> list[bytes]:
    """按 1.20.1 BoatModel 的长方体展开绘制船底、四块舷板和两支桨。"""
    hull = [CLEAR] * (128*64)
    # 扣掉木板每行的平均亮度，只取横向木纹。船板接缝由各面的行色阶控制。
    grain = []
    for y in range(16):
        row = [brightness(p) for p in planks[16*y:16*y+16]]
        avg = round(sum(row) / 16)
        grain.append([max(-17, min(17, value-avg)) for value in row])

    def face(u: int, v: int, width: int, levels: tuple[int, ...]) -> None:
        for y, level in enumerate(levels):
            for x in range(width):
                # 长板跨过木纹边界后错行取样，避免相同的木节连续出现。
                row = grain[(v+y+5*(x//16)) % 16]
                tone = level + row[(u+x+v) % 16]
                hull[(v+y)*128+u+x] = shades[tone]

    def box(u: int, v: int, width: int, rim: tuple[int, ...],
            front: tuple[int, ...], back: tuple[int, ...]) -> None:
        depth = len(rim)
        face(u+depth, v, width, rim)
        face(u+depth+width, v, width, rim[::-1])
        face(u, v+depth, depth, front)
        face(u+depth, v+depth, width, front)
        face(u+depth+width, v+depth, depth, back)
        face(u+2*depth+width, v+depth, width, back)

    # 船底分三块板，舱内比水下的一面亮，边缘留出与船舷相接的暗线。
    floor = (165, 205, 191, 188, 198, 132, 193, 189, 186, 184, 132, 196, 190, 187, 184, 165)
    box(0, 0, 28, (148, 178, 180), floor, tuple(level-12 for level in floor))
    rail = (210, 191, 183, 151, 195, 174)
    for v, width in ((19, 18), (27, 16), (35, 28), (43, 28)):
        box(0, v, width, (199, 212), rail, rail)

    # 短端板上沿向右延伸两列，保留原版展开图的边缘填色。
    for y in (27, 28):
        hull[y*128+34:y*128+36] = hull[y*128+32:y*128+34]

    # 桨柄与桨叶共用展开起点，各自只填实际使用的六个面。
    blade = (191, 184, 175, 169, 170, 192)
    for v in (0, 20):
        box(62, v, 2, (190,)*18, (209, 162), (196, 158))
        box(62, v, 1, (173,)*7, blade, blade)
    return hull


def fit_chest(cargo: list[bytes], chest: list[bytes]) -> None:
    """把 64×64 单箱的各面适配到运输船的 128×128 展开图。"""
    # 14 格缩至 12 格时只去掉两列内板，保留边框、锁扣和中心线。
    panel = (0, 1, 2, 4, 5, 6, 7, 8, 9, 11, 12, 13)

    def copy_face(u: int, v: int, src_u: int, columns: Sequence[int], rows: Sequence[int]) -> None:
        for y, row in enumerate(rows):
            start = (v+y)*128 + u
            cargo[start:start+len(columns)] = [chest[row*64+src_u+x] for x in columns]

    # 箱盖和箱底的内外面在两个模型中的 UV 顺序相反。
    for v, src_v in ((59, 0), (76, 19)):
        rows = [src_v+y for y in panel]
        copy_face(12, v, 28, panel, rows)
        copy_face(24, v, 14, panel, rows)

    # 普通箱的正面在南侧，运输船锁扣在北侧。上下翻转并跳过箱体的重叠行。
    for u, src_u in ((0, 0), (12, 42), (24, 28), (36, 14)):
        copy_face(u, 71, src_u, panel[::-1], (18, 17, 16, 14))
        copy_face(u, 88, src_u, panel[::-1], (41, 40, 39, 38, 37, 35, 34, 33))

    # 锁扣仍为 2×4×1，直接交换顶底、正反面，保持金属高光朝上。
    copy_face(1, 59, 0, (3, 4, 1, 2), (0,))
    copy_face(0, 60, 0, (0, 5, 4, 3, 2, 1), (4, 3, 2, 1))


def generate(wood: str, base: bool) -> dict[str, tuple[int, int, list[bytes]]]:
    planks = pixels(TEXTURES / "block" / f"{wood}_planks.png", (16, 16))
    shades = palette(planks)
    output = {}

    def layer(name: str, w: int, h: int, under: list[bytes] | None = None,
              *, template: bool = True) -> list[bytes]:
        # 灰度像素是木材明暗，带色像素保留锁链、锁扣等材质的原色。
        canvas = under.copy() if under is not None else [CLEAR] * (w*h)
        paths = [TEMPLATES / f"{name}.png"] if template else []
        detail = TEMPLATES / wood / f"{name}.png"
        if not base and detail.is_file():
            paths.append(detail)
        for path in paths:
            for i, p in enumerate(pixels(path, (w, h))):
                r, g, b, alpha = p
                if alpha:
                    if alpha != 255:
                        raise ValueError(f"{path} 的 ({i%w}, {i//w}) 为半透明，请使用像素画硬边")
                    canvas[i] = shades[r] if r == g == b else p
        return canvas

    icons = {}
    for item in ITEMS:
        under = icons["boat"] if item == "chest_boat" else None
        icons[item] = layer("item_" + item, 16, 16, under)
        output[f"item/{wood}_{item}.png"] = 16, 16, icons[item]

    hull = layer("boat", 128, 64, boat_model(planks, shades), template=False)
    cargo = hull + [CLEAR] * len(hull)
    chest = TEXTURES / "entity/chest" / f"{wood}.png"
    use_template = not chest.is_file()
    if not use_template:
        fit_chest(cargo, pixels(chest, (64, 64)))
    cargo = layer("chest_boat", 128, 128, cargo, template=use_template)
    # 箱盖下沿与箱体之间的一行空隙沿用盖边颜色。
    cargo[75*128:75*128+48] = cargo[74*128:74*128+48]
    output[f"entities/boat/{wood}.png"] = 128, 64, hull
    output[f"entities/chest_boat/{wood}.png"] = 128, 128, cargo
    output[f"entity/signs/{wood}.png"] = 64, 32, layer("sign", 64, 32)
    hanging = layer("hanging_sign", 64, 32)
    output[f"entity/signs/hanging/{wood}.png"] = 64, 32, hanging

    output[f"gui/hanging_signs/{wood}.png"] = 16, 16, hanging_sign_gui(hanging)
    return output


def hanging_sign_gui(hanging: list[bytes]) -> list[bytes]:
    # 双面渲染的零厚度锁链只画一侧，避免共面闪纹。
    for y in range(6, 12):
        if not any(p[3] for p in hanging[64*y+14:64*y+26]):
            raise ValueError(f"斜链在第 {y} 行断开")
        for start, end in ((3, 6), (9, 12), (26, 38)):
            if any(p[3] for p in hanging[64*y+start:64*y+end]):
                raise ValueError(f"悬挂锁链反面 x={start}..{end-1}, y={y} 必须透明")

    # GUI 由横梁、两根竖链和同一块牌面拼成，文字区域与原版 UI 对齐。
    gui = [CLEAR] * 256
    for y in range(2):
        gui[16*y:16*y+16] = hanging[(4+y)*64+4:(4+y)*64+20]
    for y in range(6):
        chain = [p for x in (0, 6) for p in hanging[64*(6+y)+x:64*(6+y)+x+3] if p[3]]
        if not chain:
            raise ValueError(f"悬挂锁链在第 {y+6} 行断开")
        for x in (2, 12):
            gui[16*y+x:16*y+x+2] = chain[0], chain[-1]
    for y in range(10):
        board = hanging[64*(14+y)+2:64*(14+y)+16]
        if not all(p[3] for p in board):
            raise ValueError(f"悬挂告示牌第 {y+14} 行有透明孔洞")
        gui[16*(6+y)+1:16*(6+y)+15] = board
    return gui


def preview(icons: list[list[bytes]], target: Path) -> None:
    # 和游戏物品栏同色的底板，整数倍最近邻预览。
    row = []
    for y in range(16):
        for icon in icons:
            row.extend(p if p[3] else bytes.fromhex("8b8b8bff") for p in icon[y*16:y*16+16])
            row.extend([bytes.fromhex("383838ff"), bytes.fromhex("ffffffff")])
    data, w, h = nearest(b"".join(row), len(icons)*18, 16, 8)
    write_png(target, data, w, h)


def main():
    for stream in (sys.stdout, sys.stderr):
        stream.reconfigure(encoding="utf-8", errors="replace")
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("wood", help="木板文件去掉 _planks.png 后的名称，例如 dyedream")
    parser.add_argument("--base", action="store_true", help="预览不带木种细节层的底图")
    mode = parser.add_mutually_exclusive_group()
    mode.add_argument("--apply", action="store_true", help="写入项目纹理目录，覆盖此木种的九张成品")
    mode.add_argument("--check", action="store_true", help="只比对项目成品像素，不写入文件")
    args = parser.parse_args()
    if not re.fullmatch(r"[a-z0-9_]+", args.wood):
        parser.error("木种名只允许小写字母、数字和下划线")
    if args.base and (args.apply or args.check):
        parser.error("--base 仅用于预览")
    target = TEXTURES if args.apply or args.check else OUTPUT / args.wood / ("base" if args.base else "final")
    try:
        result = generate(args.wood, args.base)
        if args.check:
            for name, (w, h, expected) in result.items():
                if pixels(target / name, (w, h)) != expected:
                    raise ValueError(f"{name} 与程序生成结果不同")
        else:
            for name, (w, h, data) in result.items():
                write_png(target / name, b"".join(data), w, h)
            if not args.apply:
                preview([result[f"item/{args.wood}_{name}.png"][2] for name in ITEMS], target / "preview.png")
    except (ValueError, OSError) as exc:
        parser.error(str(exc))
    print(f"{args.wood} / {len(result)} PNG / {target}")


if __name__ == "__main__":
    main()
