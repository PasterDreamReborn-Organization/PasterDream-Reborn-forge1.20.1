package com.pasterdream.pasterdreammod.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.world.entity.aaroncos.AbstractAaroncosEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.lang.ref.WeakReference;

public final class AaroncosRainRenderer {
    private static final int FANCY_RADIUS = 15;
    private static final int FAST_RADIUS = 8;
    private static final int FALL_CYCLE_TICKS = 128;
    private static final int ABOVE_CAMERA = 56;
    private static final int BELOW_CAMERA = 8;
    private static final int HEIGHT = ABOVE_CAMERA + BELOW_CAMERA;
    private static final int STREAKS_PER_COLUMN = 6 * HEIGHT / 16;
    private static final int FADE_TICKS = 40;
    private static WeakReference<ClientLevel> rainLevel = new WeakReference<>(null);
    private static int previousStrength;
    private static int strength;
    private static final ResourceLocation RAIN = ResourceLocation.fromNamespaceAndPath(
            PasterDreamMod.MOD_ID, "textures/environment/aaroncos_black_rain.png");

    private AaroncosRainRenderer() {}

    public static void tick(ClientLevel level) {
        if (rainLevel.get() != level) {
            rainLevel = new WeakReference<>(level);
            strength = 0;
        }
        boolean active = false;
        for (var entity : level.entitiesForRendering()) {
            if (entity instanceof AbstractAaroncosEntity hand && hand.hasBlackRain()) {
                active = true;
                break;
            }
        }
        previousStrength = strength;
        strength = Mth.clamp(strength + (active ? 1 : -1), 0, FADE_TICKS);
    }

    public static void render(ClientLevel level, int ticks, float partialTick, double x, double y, double z) {
        if (rainLevel.get() != level) return;
        double progress = Mth.lerp(partialTick, (float) previousStrength, (float) strength) / FADE_TICKS;
        if (progress <= 0) return;
        double density = progress * progress * (3 - 2 * progress);
        int radius = Minecraft.useFancyGraphics() ? FANCY_RADIUS : FAST_RADIUS;
        RenderSystem.disableCull();
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderTexture(0, RAIN);
        Tesselator tess = Tesselator.getInstance();
        BufferBuilder buffer = tess.getBuilder();
        buffer.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        // 每条雨丝独立绘制，间隙不提交顶点，避免不透明贴图遮挡整个视野。
        double fall = ((ticks % FALL_CYCLE_TICKS) + partialTick) * HEIGHT / (double) FALL_CYCLE_TICKS;
        for (int i = Mth.floor(x) - radius; i <= Mth.floor(x) + radius; i++) {
            for (int j = Mth.floor(z) - radius; j <= Mth.floor(z) + radius; j++) {
                long seed = Mth.getSeed(i, 0, j);
                for (int k = 0; k < STREAKS_PER_COLUMN; k++) {
                    seed = seed * 25214903917L + 11L;
                    // 每条雨丝使用固定阈值，渐变时只改变数量，避免逐帧随机闪烁。
                    if ((seed >>> 52) >= density * 4096) continue;
                    double dx = i + ((seed >>> 16) & 255) / 256.0 - x;
                    double dz = j + ((seed >>> 24) & 255) / 256.0 - z;
                    double distance = Math.sqrt(dx * dx + dz * dz);
                    if (distance >= radius || distance == 0) continue;

                    // 固定世界坐标下的相位，按整段高度循环，镜头移动不改变下落速度。
                    double phase = ((seed >>> 32) & 4095) * (HEIGHT / 4096.0);
                    double bottom = Mth.positiveModulo(phase - fall - y + BELOW_CAMERA, HEIGHT) - BELOW_CAMERA;
                    // 仅在镜头附近裁掉贴脸雨丝，保留正上方的高空雨丝。
                    if (distance < 0.65 && Math.abs(bottom) < 4) continue;
                    double top = bottom + 0.35 + ((seed >>> 44) & 255) / 640.0;
                    double width = 0.014 / distance;
                    double wx = -dz * width;
                    double wz = dx * width;
                    buffer.vertex(dx - wx, bottom, dz - wz).uv(0, 1).endVertex();
                    buffer.vertex(dx + wx, bottom, dz + wz).uv(1, 1).endVertex();
                    buffer.vertex(dx + wx, top, dz + wz).uv(1, 0).endVertex();
                    buffer.vertex(dx - wx, top, dz - wz).uv(0, 0).endVertex();
                }
            }
        }
        tess.end();
        RenderSystem.enableCull();
    }
}
