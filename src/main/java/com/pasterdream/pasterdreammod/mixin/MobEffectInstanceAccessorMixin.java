package com.pasterdream.pasterdreammod.mixin;

import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** 调试清除时保留同类限时效果，避免低等级的永久效果在稍后重新生效。 */
@Mixin(MobEffectInstance.class)
public interface MobEffectInstanceAccessorMixin {
    @Accessor("hiddenEffect")
    MobEffectInstance pasterdream$getHiddenEffect();

    @Accessor("hiddenEffect")
    void pasterdream$setHiddenEffect(MobEffectInstance instance);
}
