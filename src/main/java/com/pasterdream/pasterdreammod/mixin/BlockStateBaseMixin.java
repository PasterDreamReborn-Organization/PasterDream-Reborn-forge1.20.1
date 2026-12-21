package com.pasterdream.pasterdreammod.mixin;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.tag.ModBlockTags;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.BlockStateBase.class)
public class BlockStateBaseMixin
{
    @Inject(method = "isSolid", at = @At("HEAD"), cancellable = true)
    private void pasterdream$forceSolid(CallbackInfoReturnable<Boolean> cir)
    {
        BlockState self = (BlockState) (Object) this;
        if (self.is(ModBlockTags.FLUID_CAN_NOT_BRUSH_NOCOLLISSION_BLOCK))
        {
            cir.setReturnValue(true);
        }
    }
}
