package com.pasterdream.pasterdreammod.world.entity;

import com.pasterdream.pasterdreammod.helper.BossDamageLimiter;

/** 接入 BOSS 限伤的实体必须在 hurt 中通过 BossDamageEvents.hurt 调用父类。 */
public interface IBossDamageLimited {
    BossDamageLimiter getBossDamageLimiter();

    /** 只在服务端、实际扣血且仍存活时触发。 */
    void onBossDamageTaken();
}
