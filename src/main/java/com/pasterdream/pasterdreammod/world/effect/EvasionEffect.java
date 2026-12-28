package com.pasterdream.pasterdreammod.world.effect;

import net.minecraft.world.effect.MobEffectCategory;

/** 回避每级抵挡一次伤害，扣层由 ProtectedEffects 统一处理。 */
public class EvasionEffect extends ProtectedRemovalEffect {

    public EvasionEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xD5F5E3);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}
