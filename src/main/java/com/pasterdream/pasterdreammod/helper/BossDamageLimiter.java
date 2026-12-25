package com.pasterdream.pasterdreammod.helper;

/**
 * 每只 BOSS 持有一个实例。只在尝试受击时恢复额度，不需要逐 tick 更新。
 * 同一实体的追加伤害可能在外层 LivingHurtEvent 中再次进入 hurt。
 */
public final class BossDamageLimiter {
    private final BossLimitProfile profile;
    private double spent;
    private long lastTick;
    private Hit current;

    public BossDamageLimiter(BossLimitProfile profile) {
        this.profile = profile;
    }

    public BossLimitProfile profile() {
        return profile;
    }

    /** 只做预检。真正的额度要等护甲、抗性、吸收和追加伤害都结算后再确定。 */
    public boolean begin(BossLimitValues values, long tick, float scale, float rangeFactor) {
        if (!(rangeFactor > 0)) return false;
        if (values.dpsCapEnabled()) {
            long elapsed = Math.max(0L, tick - lastTick);
            spent = Math.max(0, Math.min(spent, values.burstCapacity()) - elapsed * values.dpsCap() / 20.0);
            lastTick = tick;
            if (spent >= values.burstCapacity()) return false;
        } else {
            spent = 0;
        }
        current = new Hit(current, values, scale, rangeFactor);
        return true;
    }

    public float beforeArmor(float amount) {
        if (current == null) return amount;
        return current.values.beforeArmor(amount, current.scale, current.rangeFactor);
    }

    /** 在 LivingDamageEvent 末尾预留额度，避免后续嵌套命中重复使用。 */
    public float limitFinal(float amount, float health) {
        if (current == null) return amount;
        if (!(amount > 0)) return 0;
        BossLimitValues values = current.values;
        if (values.damageCapEnabled()) amount = Math.min(amount, values.damageCap() * current.scale);
        if (values.dpsCapEnabled()) {
            double room = Math.max(0, values.burstCapacity() - spent);
            if (amount >= (float) room) {
                amount = (float) room;
                spent = values.burstCapacity();
            } else {
                spent += amount;
            }
        }
        current.reserved = amount;
        current.healthBefore = health;
        return amount;
    }

    /** 与成功的 begin 配对。取消、免疫、过量伤害均只按本次实际扣血记账。 */
    public boolean finish(float health) {
        Hit hit = current;
        current = hit.parent;
        float lost = Math.max(0, hit.healthBefore - health - hit.nestedLoss);
        float actual = Math.min(hit.reserved, lost);
        // float 生命值相减会损失精度，避免几百万分之一点的余额让耗尽判定失效。
        if (hit.values.dpsCapEnabled() && (actual == 0 || hit.reserved - actual > Math.ulp(hit.healthBefore))) {
            spent = Math.max(0, spent - (hit.reserved - actual));
        }
        for (Hit parent = current; parent != null; parent = parent.parent) {
            if (parent.reserved > 0) parent.nestedLoss += actual;
        }
        return actual > 0;
    }

    private static final class Hit {
        final Hit parent;
        final BossLimitValues values;
        final float scale;
        final float rangeFactor;
        float healthBefore;
        float reserved;
        float nestedLoss;

        Hit(Hit parent, BossLimitValues values, float scale, float rangeFactor) {
            this.parent = parent;
            this.values = values;
            this.scale = scale;
            this.rangeFactor = rangeFactor;
        }
    }
}
