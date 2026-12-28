package com.pasterdream.pasterdreammod.world.effect;

import net.minecraft.network.syncher.EntityDataAccessor;

/** 由 CeciliaLivingEntityMixin 实现，供同步数据和死亡入口共用。 */
public interface CeciliaHealthGuard {
    Object pasterdream$guardHealthWrite(EntityDataAccessor<?> key, Object value);

    void pasterdream$restoreLife();
}
