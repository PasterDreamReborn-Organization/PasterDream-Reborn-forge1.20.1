package com.pasterdream.pasterdreammod.helper;

/** 配置加载时生成的只读档位。距离以格计，恢复量以每 20 个游戏 tick 计。 */
public record BossLimitValues(
        boolean shadowDifficultyAffectsDamageCap,
        boolean damageCapEnabled,
        boolean dpsCapEnabled,
        boolean rangeCapEnabled,
        float softCap,
        float damageCap,
        double burstCapacity,
        double dpsCap,
        double rangeCap,
        double rangeEnd) {

    /** 软阈值不低于硬上限时只做硬截断。先计算比例，避免超大伤害相乘溢出。 */
    public float beforeArmor(float amount, float scale, float rangeFactor) {
        if (!(amount > 0) || !(rangeFactor > 0)) return 0;
        if (damageCapEnabled) {
            float hard = damageCap * scale;
            float soft = Math.min(softCap * scale, hard);
            if (amount > soft) {
                float width = hard - soft;
                double excess = (double) amount - soft;
                amount = Float.isInfinite(amount) ? hard : soft + width * (float) (excess / (excess + width));
            }
        }
        return amount * rangeFactor;
    }

    public float rangeFactor(double distanceSqr) {
        if (!rangeCapEnabled || distanceSqr <= rangeCap * rangeCap) return 1;
        if (distanceSqr >= rangeEnd * rangeEnd) return 0;
        return (float) ((rangeEnd - Math.sqrt(distanceSqr)) / (rangeEnd - rangeCap));
    }
}
