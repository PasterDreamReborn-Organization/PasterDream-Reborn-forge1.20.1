package com.pasterdream.pasterdreammod.world.effect;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

/** 暗影窥视在入侵完成或竞技场结束时解除。 */
public class ShadowSpyonEffect extends ProtectedRemovalEffect {

    public ShadowSpyonEffect() {
        super(MobEffectCategory.NEUTRAL, -13421773);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        ShadowIntrudeHandler.tick(entity);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}
