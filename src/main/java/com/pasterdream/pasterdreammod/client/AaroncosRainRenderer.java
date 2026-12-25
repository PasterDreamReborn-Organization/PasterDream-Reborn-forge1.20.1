package com.pasterdream.pasterdreammod.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexSorting;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.compat.shaders.ShaderCompat;
import com.pasterdream.pasterdreammod.world.entity.aaroncos.AbstractAaroncosEntity;
import com.pasterdream.pasterdreammod.world.dimension.AaroncosArenaWorldDimension;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.material.FogType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

import java.lang.ref.WeakReference;

@Mod.EventBusSubscriber(modid = PasterDreamMod.MOD_ID, value = Dist.CLIENT)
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

    private static boolean inArena(ClientLevel level) {
        return level != null && level.dimension().equals(AaroncosArenaWorldDimension.AARONCOS_ARENA_WORLD);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onFogColor(ViewportEvent.ComputeFogColor event) {
        if (!inArena(Minecraft.getInstance().level) || event.getCamera().getFluidInCamera() != FogType.NONE) return;
        event.setRed(0.2F);
        event.setGreen(0.2F);
        event.setBlue(0.2F);
    }

    // 天气渲染可能被优化模组跳过，战斗特效独立于原版降雨更新。
    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        if (!inArena(level) || minecraft.isPaused()) return;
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

    // Photon 在合成阶段重新生成天空。AFTER_LEVEL 位于光影合成之后、手部清深度之前。
    @SubscribeEvent
    public static void onArenaSky(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_LEVEL
                || !inArena(Minecraft.getInstance().level)
                || event.getCamera().getFluidInCamera() != FogType.NONE
                || !ShaderCompat.isShaderPackInUse()) return;

        var modelView = RenderSystem.getModelViewStack();
        var shader = RenderSystem.getShader();
        modelView.pushPose();
        RenderSystem.backupProjectionMatrix();
        try {
            modelView.setIdentity();
            RenderSystem.applyModelViewMatrix();
            RenderSystem.setProjectionMatrix(new Matrix4f(), VertexSorting.ORTHOGRAPHIC_Z);
            RenderSystem.setShader(GameRenderer::getPositionColorShader);
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(false);
            // 裁剪空间 z = w = 1，仅匹配没有几何体写入的远平面，保留建筑、实体和黑雨。
            RenderSystem.depthFunc(GL11.GL_EQUAL);
            Tesselator tess = Tesselator.getInstance();
            BufferBuilder buffer = tess.getBuilder();
            buffer.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
            buffer.vertex(-1, -1, 1).color(51, 51, 51, 255).endVertex();
            buffer.vertex( 1, -1, 1).color(51, 51, 51, 255).endVertex();
            buffer.vertex( 1,  1, 1).color(51, 51, 51, 255).endVertex();
            buffer.vertex(-1,  1, 1).color(51, 51, 51, 255).endVertex();
            tess.end();
        } finally {
            RenderSystem.depthFunc(GL11.GL_LEQUAL);
            RenderSystem.depthMask(true);
            RenderSystem.setShader(() -> shader);
            RenderSystem.restoreProjectionMatrix();
            modelView.popPose();
            RenderSystem.applyModelViewMatrix();
        }
    }

    @SubscribeEvent
    public static void onRenderStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_PARTICLES) return;
        ClientLevel level = Minecraft.getInstance().level;
        if (!inArena(level) || rainLevel.get() != level) return;
        float partialTick = event.getPartialTick();
        double progress = Mth.lerp(partialTick, (float) previousStrength, (float) strength) / FADE_TICKS;
        if (progress <= 0) return;
        var camera = event.getCamera().getPosition();
        double x = camera.x, y = camera.y, z = camera.z;
        var pose = event.getPoseStack().last().pose();
        double density = progress * progress * (3 - 2 * progress);
        int radius = Minecraft.useFancyGraphics() ? FANCY_RADIUS : FAST_RADIUS;
        RenderSystem.disableCull();
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderTexture(0, RAIN);
        Tesselator tess = Tesselator.getInstance();
        BufferBuilder buffer = tess.getBuilder();
        buffer.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        // 每条雨丝独立绘制，间隙不提交顶点，避免不透明贴图遮挡整个视野。
        double fall = ((event.getRenderTick() % FALL_CYCLE_TICKS) + partialTick) * HEIGHT / (double) FALL_CYCLE_TICKS;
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
                    buffer.vertex(pose, (float) (dx - wx), (float) bottom, (float) (dz - wz)).uv(0, 1).endVertex();
                    buffer.vertex(pose, (float) (dx + wx), (float) bottom, (float) (dz + wz)).uv(1, 1).endVertex();
                    buffer.vertex(pose, (float) (dx + wx), (float) top, (float) (dz + wz)).uv(1, 0).endVertex();
                    buffer.vertex(pose, (float) (dx - wx), (float) top, (float) (dz - wz)).uv(0, 0).endVertex();
                }
            }
        }
        tess.end();
        RenderSystem.enableCull();
    }
}
