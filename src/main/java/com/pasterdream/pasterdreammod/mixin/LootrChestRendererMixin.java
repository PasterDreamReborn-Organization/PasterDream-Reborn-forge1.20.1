package com.pasterdream.pasterdreammod.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.pasterdream.pasterdreammod.client.renderer.DyedreamChestRenderer;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.dyedreamchest.DyedreamChestBlockEntity;
import net.minecraft.client.renderer.blockentity.ChestRenderer;
import net.minecraft.client.resources.model.Material;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.properties.ChestType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** 在 Forge 材质钩子返回后读取 Lootr 为当前玩家选择的贴图，无需加载可选模组的类。 */
@Mixin(ChestRenderer.class)
public abstract class LootrChestRendererMixin {
    @ModifyExpressionValue(
            method = "render(Lnet/minecraft/world/level/block/entity/BlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V",
            at = @At(value = "INVOKE", remap = false,
                    target = "Lnet/minecraft/client/renderer/blockentity/ChestRenderer;getMaterial(Lnet/minecraft/world/level/block/entity/BlockEntity;Lnet/minecraft/world/level/block/state/properties/ChestType;)Lnet/minecraft/client/resources/model/Material;"))
    private Material pasterdream$dyedreamMaterial(Material original, BlockEntity chest) {
        var texture = original.texture();
        if (!texture.getNamespace().equals("lootr")
                || !chest.getPersistentData().getBoolean(DyedreamChestBlockEntity.LOOTR_MARKER)
                || chest.getBlockState().getOptionalValue(ChestBlock.TYPE).orElse(ChestType.SINGLE) != ChestType.SINGLE) {
            return original;
        }
        return switch (texture.getPath()) {
            case "chest", "old_chest" -> DyedreamChestRenderer.GOLD;
            case "chest_opened", "old_chest_opened" -> DyedreamChestRenderer.SILVER;
            default -> original;
        };
    }
}
