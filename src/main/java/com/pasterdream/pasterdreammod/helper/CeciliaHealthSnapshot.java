package com.pasterdream.pasterdreammod.helper;

/** 每段加护独立记录已生效的治疗。读值时不回写实体，避免触发同步回调递归。 */
public final class CeciliaHealthSnapshot {
    private float health;

    public float observe(float actual, float maxHealth) {
        if (Float.isFinite(actual) && actual > health) health = actual;
        if (health <= 0) health = 1.0F;
        if (Float.isFinite(maxHealth) && maxHealth > 0) health = Math.min(health, maxHealth);
        return health;
    }

    /** 只校验请求。直到同步数据确实写入，才将治疗记入快照。 */
    public static float filter(float current, float requested, float maxHealth) {
        if (!Float.isFinite(requested) || !Float.isFinite(maxHealth) || maxHealth <= 0) return current;
        return Math.max(current, Math.min(requested, maxHealth));
    }
}
