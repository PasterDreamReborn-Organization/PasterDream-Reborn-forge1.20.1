package com.pasterdream.pasterdreammod.client;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderType;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.List;

/** 加载页专用像素字。预先合并同色像素，每个像素只参与一次混合，避免半透明描边重复叠色。 */
final class LoadingTitle {
    private static final int HEIGHT = 12;
    private static final int WHITE = 0xFFFFFF;
    private final List<Run> runs = new ArrayList<>();
    private final int width;

    private record Run(int x, int end, int y, int rgb) {}

    LoadingTitle(String text, int outline, int shadow) {
        int[][] pixels = new int[HEIGHT][text.length() * 11];
        int x = 1;
        for (char letter : text.toCharArray()) {
            if (letter == ' ') {
                x += 5;
                continue;
            }
            String[] rows = glyph(letter).split(" ");
            for (int row = 0; row < rows.length; row++) {
                for (int col = 0; col < rows[row].length(); col++) {
                    if (rows[row].charAt(col) == '#') stamp(pixels, x + col, row + 1, outline, shadow);
                }
            }
            x += rows[0].length() + 2;
        }
        width = x - 1;
        for (int y = 0; y < HEIGHT; y++) {
            for (int start = 0, end; start < width; start = end) {
                int rgb = pixels[y][start];
                end = start + 1;
                while (end < width && pixels[y][end] == rgb) end++;
                if (rgb != 0) runs.add(new Run(start, end, y, rgb));
            }
        }
    }

    private static void stamp(int[][] pixels, int x, int y, int outline, int shadow) {
        for (int i = x - 1; i <= x + 1; i++) {
            if (pixels[y + 2][i] == 0) pixels[y + 2][i] = shadow;
            for (int j = y - 1; j <= y + 1; j++) {
                if (pixels[j][i] != WHITE) pixels[j][i] = outline;
            }
        }
        pixels[y][x] = WHITE;
    }

    void draw(GuiGraphics graphics, int screenWidth, int screenHeight, float opacity) {
        int alpha = Math.round(opacity * 255);
        if (alpha == 0) return;
        float scale = Math.min(screenWidth * 0.82F / width, screenHeight * 0.18F / HEIGHT);
        Matrix4f pose = new Matrix4f(graphics.pose().last().pose())
                .translate(screenWidth * 0.5F, screenHeight * 0.30F, 0)
                .scale(scale, scale, 1).translate(-width * 0.5F, -HEIGHT * 0.5F, 0);
        VertexConsumer buffer = graphics.bufferSource().getBuffer(RenderType.gui());
        for (Run run : runs) {
            int color = (alpha << 24) | run.rgb;
            buffer.vertex(pose, run.x, run.y, 0).color(color).endVertex();
            buffer.vertex(pose, run.x, run.y + 1, 0).color(color).endVertex();
            buffer.vertex(pose, run.end, run.y + 1, 0).color(color).endVertex();
            buffer.vertex(pose, run.end, run.y, 0).color(color).endVertex();
        }
    }

    // 每个字形九行，空格分行。仅包含模组标题、四个英文维度名与 REALITY 所需的字母。
    private static String glyph(char letter) {
        return switch (letter) {
            case 'A' -> "..###.. .#####. ##...## ##...## ##...## ####### ####### ##...## ##...##";
            case 'C' -> ".#####. ####### ##...## ##..... ##..... ##..... ##...## ####### .#####.";
            case 'D' -> "#####.. ######. ##..### ##...## ##...## ##...## ##..### ######. #####..";
            case 'E' -> "###### ###### ##.... #####. #####. ##.... ##.... ###### ######";
            case 'H' -> "##...## ##...## ##...## ####### ####### ##...## ##...## ##...## ##...##";
            case 'I' -> "#### #### .##. .##. .##. .##. .##. #### ####";
            case 'J' -> "..##### ..##### .....## .....## .....## .....## ##...## ####### .#####.";
            case 'L' -> "##.... ##.... ##.... ##.... ##.... ##.... ##.... ###### ######";
            case 'M' -> "##.....## ###...### ####.#### ######### ##.###.## ##..#..## ##.....## ##.....## ##.....##";
            case 'N' -> "##...## ###..## ####.## ####.## ##.#### ##.#### ##..### ##...## ##...##";
            case 'O' -> ".#####. ####### ##...## ##...## ##...## ##...## ##...## ####### .#####.";
            case 'P' -> "######. ####### ##...## ##...## ####### ######. ##..... ##..... ##.....";
            case 'R' -> "######. ####### ##...## ##...## ####### ######. ##.###. ##..### ##...##";
            case 'S' -> ".###### ####### ##..... ######. .#####. .###### .....## ####### ######.";
            case 'T' -> "####### ####### ..###.. ..###.. ..###.. ..###.. ..###.. ..###.. ..###..";
            case 'U' -> "##...## ##...## ##...## ##...## ##...## ##...## ##...## ####### .#####.";
            case 'W' -> "##.....## ##.....## ##.....## ##..#..## ##.###.## ######### ####.#### ###...### ##.....##";
            case 'Y' -> "##...## ##...## ##...## .##.##. .#####. ..###.. ..###.. ..###.. ..###..";
            default -> throw new IllegalArgumentException("Unsupported loading title character: " + letter);
        };
    }
}
