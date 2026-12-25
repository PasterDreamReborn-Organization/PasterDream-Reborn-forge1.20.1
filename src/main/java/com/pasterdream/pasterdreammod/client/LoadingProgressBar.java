package com.pasterdream.pasterdreammod.client;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.config.PasterDreamClientConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

/** 维度加载页的像素星轨。每个主题在同一张材质中占 48 行。 */
enum LoadingProgressBar {
    DYEDREAM(0),
    LAMP_SHADOW(48),
    AARONCOS_ARENA(96),
    WIND_JOURNEY(144),
    REALITY(192);

    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            PasterDreamMod.MOD_ID, "textures/gui/loading_progress.png");
    private static final int TEXTURE_WIDTH = 128;
    private static final int TEXTURE_HEIGHT = 240;
    private static final int CAP_WIDTH = 13;
    private static final int TILE_WIDTH = 80;
    private static final int FRAME_HEIGHT = 17;
    private static final int FILL_HEIGHT = 5;
    private static final int TAIL_WIDTH = 48;
    private static final int STAR_SIZE = 15;
    private final int textureY;

    LoadingProgressBar(int textureY) {
        this.textureY = textureY;
    }

    void draw(GuiGraphics graphics, int width, int y, long elapsed, int progress, Component message) {
        int half = Math.min(width * 3 / 10, width / 2 - CAP_WIDTH);
        if (half < 6) return;
        // 以条身中线为缩放原点，长译文缩小后仍然居中。
        Font font = Minecraft.getInstance().font;
        float scale = Math.min(1F, 2F * half / Math.max(1, font.width(message)));
        graphics.pose().pushPose();
        graphics.pose().translate(width / 2, y - 13 - font.lineHeight, 0);
        graphics.pose().scale(scale, scale, 1);
        graphics.drawCenteredString(font, message, 0, 0, 0xFFFFFAF5);
        graphics.pose().popPose();

        int left = width / 2 - half;
        int length = 2 * half;
        int top = y - FRAME_HEIGHT / 2;
        int filled = progress < 0 ? 0 : Math.round(length * progress / 100F);
        // 每个主题的第 30 行起，三帧流星右侧依次存放三对左右端饰。
        var style = PasterDreamClientConfig.DIMENSION_LOADING_BAR_STYLE.get();
        int capU = switch (style) {
            case D -> 48;
            case E -> 48 + 2 * CAP_WIDTH;
            case F -> 48 + 4 * CAP_WIDTH;
        };
        blit(graphics, left - CAP_WIDTH, top, capU, 30, CAP_WIDTH, FRAME_HEIGHT);
        blit(graphics, left + length, top, capU + CAP_WIDTH, 30, CAP_WIDTH, FRAME_HEIGHT);
        if (style == PasterDreamClientConfig.LoadingBarStyle.D) {
            drawDiamondEdges(graphics, left, left + length, y, filled > 0, filled == length);
        }
        // 中段与填充同步平铺，最后一片仅裁宽度。
        for (int offset = 0; offset < length; offset += TILE_WIDTH) {
            int tile = Math.min(TILE_WIDTH, length - offset);
            blit(graphics, left + offset, top, 0, 0, tile, FRAME_HEIGHT);
            if (offset < filled) {
                blit(graphics, left + offset, y - FILL_HEIGHT / 2, 0, 18, Math.min(tile, filled - offset), FILL_HEIGHT);
            }
        }

        int star = progress < 0 ? drawComet(graphics, left, y, length, elapsed)
                : left + Math.min(filled, length - 1);
        int frame = 1 + (int) Math.round(Math.sin(elapsed * Math.PI / 550));
        blit(graphics, star - STAR_SIZE / 2, y - STAR_SIZE / 2, frame * 16, 30, STAR_SIZE, STAR_SIZE);
    }

    // D 型端饰的上边框已包含斜边起点，下端需画到管道阴影行。
    private void drawDiamondEdges(GuiGraphics graphics, int left, int right, int y,
                                  boolean fillLeft, boolean fillRight) {
        // 下斜边外紧邻的一格沿用条身阴影色。
        blit(graphics, left - 5, y + 5, 0, FRAME_HEIGHT / 2 + 5, 1, 1);
        blit(graphics, right + 4, y + 5, 0, FRAME_HEIGHT / 2 + 5, 1, 1);
        for (int dy = -4; dy <= 5; dy++) {
            int inset = Math.abs(dy);
            // 进度开始时填到左侧斜边，满进度时填到右侧斜边。
            if (inset > 0 && inset <= FILL_HEIGHT / 2 + 1) {
                int row = FRAME_HEIGHT / 2 + dy;
                int fillRow = inset <= FILL_HEIGHT / 2 ? 18 + FILL_HEIGHT / 2 + dy : row;
                blit(graphics, left - inset, y + dy, TILE_WIDTH - inset, fillLeft ? fillRow : row, inset, 1);
                blit(graphics, right, y + dy, 0, fillRight ? fillRow : row, inset, 1);
            }
            graphics.fill(left - inset - 1, y + dy, left - inset, y + dy + 1, 0xFF201529);
            graphics.fill(right + inset, y + dy, right + inset + 1, y + dy + 1, 0xFF201529);
        }
    }

    private int drawComet(GuiGraphics graphics, int left, int y, int length, long elapsed) {
        double phase = elapsed * Math.PI / 1600;
        double speed = Math.sin(phase);
        int offset = (int) Math.round((length - 1) * (1 - Math.cos(phase)) / 2);
        // 两个方向各有一条彗尾。折返时从尾端裁短，始终让亮端贴住星心。
        int available = speed > 0 ? offset : length - 1 - offset;
        int tail = Math.min(available, (int) Math.round(TAIL_WIDTH * Math.abs(speed)));
        if (tail > 0) {
            int x = left + offset + (speed > 0 ? -tail : 1);
            int u = speed > 0 ? TAIL_WIDTH - tail : TEXTURE_WIDTH - TAIL_WIDTH;
            blit(graphics, x, y - FILL_HEIGHT / 2, u, 24, tail, FILL_HEIGHT);
        }
        return left + offset;
    }

    private void blit(GuiGraphics graphics, int x, int y, int u, int v, int width, int height) {
        graphics.blit(TEXTURE, x, y, u, textureY + v, width, height, TEXTURE_WIDTH, TEXTURE_HEIGHT);
    }
}
