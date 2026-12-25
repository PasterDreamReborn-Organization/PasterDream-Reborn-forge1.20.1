package com.pasterdream.pasterdreammod.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.CrateBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.client.model.pipeline.VertexConsumerWrapper;

/** 按本地玩家的开启状态叠加金银饰边，普通方块和物品不绘制。 */
public enum CrateTrimRenderer
{
    WIND_MOOR_CRATE("wind_moor_crate"),
    PICNIC_BASKET("picnic_basket"),
    SHADOW_CHEST("shadow_chest");

    private final RenderType gold;
    private final RenderType silver;

    CrateTrimRenderer(String name)
    {
        String path = "textures/block/lootr/" + name;
        gold = RenderType.entityCutoutNoCullZOffset(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, path + "_gold.png"));
        silver = RenderType.entityCutoutNoCullZOffset(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, path + "_silver.png"));
    }

    public RenderType layer(CrateBlockEntity crate)
    {
        return crate.isOpened() ? silver : gold;
    }

    public void render(CrateBlockEntity crate, float tick, PoseStack pose, MultiBufferSource buffers, int light, int overlay)
    {
        if (!crate.isPersonal()) return;
        var state = crate.getBlockState();
        var model = Minecraft.getInstance().getBlockRenderer().getBlockModel(state);
        var consumer = new TrimConsumer(buffers.getBuffer(layer(crate)));
        // 两个 JSON 模型的所有面都没有 cullface，烘焙模型已包含方块朝向。
        var random = RandomSource.create(state.getSeed(crate.getBlockPos()));
        for (var quad : model.getQuads(state, null, random, ModelData.EMPTY, null))
        {
            consumer.sprite = quad.getSprite();
            consumer.putBulkData(pose.last(), quad, 1, 1, 1, light, overlay);
        }
    }

    private static final class TrimConsumer extends VertexConsumerWrapper
    {
        private TextureAtlasSprite sprite;

        private TrimConsumer(VertexConsumer parent)
        {
            super(parent);
        }

        @Override
        public VertexConsumer uv(float u, float v)
        {
            // 饰边和原贴图共用 UV 展开，先从方块图集坐标还原到独立贴图坐标。
            return super.uv((u - sprite.getU0()) / (sprite.getU1() - sprite.getU0()),
                    (v - sprite.getV0()) / (sprite.getV1() - sprite.getV0()));
        }
    }
}
