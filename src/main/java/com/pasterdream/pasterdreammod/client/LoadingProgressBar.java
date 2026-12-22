package com.pasterdream.pasterdreammod.client;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FastColor;
import org.joml.Matrix4f;

/** 维度加载页的像素星轨。区块准备时定位到实际进度，其余阶段只显示往返的流星。 */
final class LoadingProgressBar {
    private static final int INK = 0xFF1C142A;
    private static final int WHITE = 0xFFFFFAF5;
    private static final int END_MARGIN = 20;
    private final int accent;
    private final int shade;
    private final int fill;
    private final int light;

    LoadingProgressBar(int outline, int shadow) {
        accent = 0xFF000000 | outline;
        shade = 0xFF000000 | shadow;
        fill = FastColor.ARGB32.lerp(0.20F, accent, WHITE);
        light = FastColor.ARGB32.lerp(0.55F, accent, WHITE);
    }

    void draw(GuiGraphics graphics, int width, int y, long elapsed, int progress, Component message) {
        int half = halfWidth(width);
        if (half < 6) return;
        // 以条身中线为缩放原点，长译文缩小后仍然居中。
        Font font = Minecraft.getInstance().font;
        float scale = Math.min(1F, 2F * half / Math.max(1, font.width(message)));
        graphics.pose().pushPose();
        graphics.pose().translate(width / 2, y - 13 - font.lineHeight, 0);
        graphics.pose().scale(scale, scale, 1);
        graphics.drawCenteredString(font, message, 0, 0, WHITE);
        graphics.pose().popPose();

        Matrix4f pose = new Matrix4f(graphics.pose().last().pose()).translate(width / 2, y, 0);
        VertexConsumer buffer = graphics.bufferSource().getBuffer(RenderType.gui());
        // 整条星轨共用一次提交，避免每个像素块都刷新缓冲。
        paint((x1, y1, x2, y2, color) -> {
            buffer.vertex(pose, x1, y1, 0).color(color).endVertex();
            buffer.vertex(pose, x1, y2, 0).color(color).endVertex();
            buffer.vertex(pose, x2, y2, 0).color(color).endVertex();
            buffer.vertex(pose, x2, y1, 0).color(color).endVertex();
        }, half, elapsed, progress);
        graphics.flush();
    }

    @FunctionalInterface
    interface Pixels {
        void fill(int x1, int y1, int x2, int y2, int color);
    }

    static int halfWidth(int width) {
        return Math.min(width * 3 / 10, width / 2 - END_MARGIN);
    }

    void paint(Pixels pixels, int half, long elapsed, int progress) {
        pixels.fill(-half - 2, -5, half + 2, 7, INK);
        pixels.fill(-half - 2, -4, half + 2, -3, light);
        pixels.fill(-half - 2, 4, half + 2, 5, accent);
        pixels.fill(-half, -2, half, 3, 0xFF30263E);
        for (int side = -1; side <= 1; side += 2) {
            int x = side * (half + 7);
            diamond(pixels, x, 7, INK);
            diamond(pixels, x, 5, accent);
            diamond(pixels, x, 3, shade);
            diamond(pixels, x, 1, WHITE);
            diamond(pixels, x + side * 11, 1, light);
        }

        int star;
        if (progress >= 0) {
            star = -half + Math.round(2 * half * progress / 100F);
            if (star > -half) {
                pixels.fill(-half, -2, star, 3, shade);
                pixels.fill(-half, -2, star, 2, fill);
                pixels.fill(-half, -2, star, -1, light);
            }
        } else {
            double phase = elapsed * Math.PI / 1600;
            star = (int) Math.round(-half * Math.cos(phase));
            // 按过去的星位绘制彗尾，转向时自然收短。
            for (int i = 3; i > 0; i--) {
                int tail = (int) Math.round(-half * Math.cos(phase - i * 0.12));
                pixels.fill(Math.min(tail, star), i - 3, Math.max(tail, star) + 1, 4 - i,
                        i == 3 ? shade : i == 2 ? fill : light);
            }
        }
        int ray = 8 + (int) Math.round(Math.sin(elapsed * Math.PI / 550));
        pixels.fill(star - 1, -ray, star + 2, ray + 1, shade);
        diamond(pixels, star, 5, accent);
        diamond(pixels, star, 3, light);
        pixels.fill(star, 1 - ray, star + 1, ray, WHITE);
        pixels.fill(star - 5, 0, star + 6, 1, WHITE);
        pixels.fill(star - 1, -1, star + 2, 2, WHITE);
    }

    private static void diamond(Pixels pixels, int x, int radius, int color) {
        for (int y = -radius; y <= radius; y++) {
            int span = radius - Math.abs(y);
            pixels.fill(x - span, y, x + span + 1, y + 1, color);
        }
    }
}
