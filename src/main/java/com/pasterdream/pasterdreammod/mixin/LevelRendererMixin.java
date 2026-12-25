package com.pasterdream.pasterdreammod.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.world.dimension.AaroncosArenaWorldDimension;
import com.pasterdream.pasterdreammod.world.dimension.LampShadowDimension;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
public class LevelRendererMixin
{
    /** 灯影之下维度专用的黑色降雨纹理 */
    private static final ResourceLocation PASTERDREAM$BLACK_RAIN =
            ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "textures/environment/black_rain.png");

    /**
     * 灯影之下维度降雨时改用黑色雨纹理。重定向原版静态字段读取而非整段覆写，
     * 与其他模组对 renderSnowAndRain 的注入天然兼容。
     */
    @ModifyExpressionValue(method = "renderSnowAndRain", at = @At(value = "FIELD",
            target = "Lnet/minecraft/client/renderer/LevelRenderer;RAIN_LOCATION:Lnet/minecraft/resources/ResourceLocation;",
            opcode = Opcodes.GETSTATIC))
    private ResourceLocation pasterdream$useBlackRainInLampShadow(ResourceLocation original)
    {
        ClientLevel level = Minecraft.getInstance().level;
        if (level != null && level.dimension().equals(LampShadowDimension.LAMP_SHADOW_WORLD))
        {
            return PASTERDREAM$BLACK_RAIN;
        }
        return original;
    }

    @Inject(method = "renderSky", at = @At("HEAD"), cancellable = true)
    private void setBlackRenderSky(PoseStack poseStack, Matrix4f projectionMatrix, float partialTick, Camera camera, boolean isFoggy, Runnable setupFog, CallbackInfo ci)
    {
        if (Minecraft.getInstance().level == null)
        {
            return;
        }

        // 保留竞技场雾色清屏背景，避免回退到主世界天空。
        if (Minecraft.getInstance().level.dimension().equals(AaroncosArenaWorldDimension.AARONCOS_ARENA_WORLD))
        {
            setupFog.run();
            ci.cancel();
            return;
        }

        if (Minecraft.getInstance().level.dimension().location().equals(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "lamp_shadow_world")))
        {
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(GameRenderer::getPositionColorShader);
            Tesselator tesselator = Tesselator.getInstance();
            BufferBuilder builder = tesselator.getBuilder();
            builder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
            builder.vertex(poseStack.last().pose(), -1, -1, 0).color(0f, 0f, 0f, 1f).endVertex();
            builder.vertex(poseStack.last().pose(),  1, -1, 0).color(0f, 0f, 0f, 1f).endVertex();
            builder.vertex(poseStack.last().pose(),  1,  1, 0).color(0f, 0f, 0f, 1f).endVertex();
            builder.vertex(poseStack.last().pose(), -1,  1, 0).color(0f, 0f, 0f, 1f).endVertex();
            tesselator.end();
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            ci.cancel();
        }
    }

    @Inject(method = "renderSky", at = @At("HEAD"), cancellable = true)
    private void setCyanRenderSky(PoseStack poseStack, Matrix4f projectionMatrix, float partialTick, Camera camera, boolean isFoggy, Runnable setupFog, CallbackInfo ci)
    {
        if (Minecraft.getInstance().level == null)
        {
            return;
        }

        if (Minecraft.getInstance().level.dimension().location().equals(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_journey_world")))
        {
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(GameRenderer::getPositionColorShader);
            Tesselator tesselator = Tesselator.getInstance();
            BufferBuilder builder = tesselator.getBuilder();
            builder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
            builder.vertex(poseStack.last().pose(), -1, -1, 0).color(0.5333333333f, 0.9568627451f, 0.9215686275f, 1f).endVertex();
            builder.vertex(poseStack.last().pose(),  1, -1, 0).color(0.5333333333f, 0.9568627451f, 0.9215686275f, 1f).endVertex();
            builder.vertex(poseStack.last().pose(),  1,  1, 0).color(0.5333333333f, 0.9568627451f, 0.9215686275f, 1f).endVertex();
            builder.vertex(poseStack.last().pose(), -1,  1, 0).color(0.5333333333f, 0.9568627451f, 0.9215686275f, 1f).endVertex();
            tesselator.end();
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            ci.cancel();
        }
    }

    @Inject(method = "renderClouds", at = @At("HEAD"), cancellable = true)
    private void pasterdream$cancelDimensionClouds(PoseStack poseStack, Matrix4f projectionMatrix, float partialTick, double camX, double camY, double camZ, CallbackInfo ci)
    {
        ClientLevel level = Minecraft.getInstance().level;
        if (level != null && (level.dimension().equals(AaroncosArenaWorldDimension.AARONCOS_ARENA_WORLD)
                || level.dimension().location().equals(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_journey_world"))))
        {
            ci.cancel();
        }
    }
}
