package com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.shadowchest;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.pasterdream.pasterdreammod.client.renderer.CrateTrimRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public class ShadowChestBlockEntityRenderer extends GeoBlockRenderer<ShadowChestBlockEntity>
{
    public ShadowChestBlockEntityRenderer(BlockEntityRendererProvider.Context context)
    {
        super(new ShadowChestBlockModel());
        addRenderLayer(new GeoRenderLayer<ShadowChestBlockEntity>(this)
        {
            @Override
            public void render(PoseStack pose, ShadowChestBlockEntity crate, BakedGeoModel model,
                               RenderType type, MultiBufferSource buffers, VertexConsumer buffer,
                               float tick, int light, int overlay)
            {
                if (!crate.isPersonal()) return;
                RenderType trim = CrateTrimRenderer.SHADOW_CHEST.layer(crate);
                getRenderer().reRender(model, pose, buffers, crate, trim, buffers.getBuffer(trim),
                        tick, light, overlay, 1, 1, 1, 1);
            }
        });
    }
}
