package com.pasterdream.pasterdreammod.helper;

/** 不加载 Forge 或游戏，模拟 hurt → LivingHurtEvent → LivingDamageEvent → 扣血的顺序。 */
public final class BossDamageLimiterTest {
    private static final BossLimitValues HAND = new BossLimitValues(
            false, true, true, true, 25, 50, 55, 55 / 1.5, 16, 32);

    public static void main(String[] args) {
        softCapAndRange();
        recoveryAndBurst();
        for (int span = 0; span <= 4; span++) {
            whiteSwordRain(span, false);
            whiteSwordRain(span, true);
        }
        cancellationAndNestedHits();
        independentSwitches();
    }

    private static void softCapAndRange() {
        equal(0, HAND.beforeArmor(Float.NaN, 1, 1));
        equal(25, HAND.beforeArmor(25, 1, 1));
        equal(37.5f, HAND.beforeArmor(50, 1, 1));
        equal(43.75f, HAND.beforeArmor(100, 1, 1));
        equal(50, HAND.beforeArmor(Float.MAX_VALUE, 1, 1));
        equal(50, HAND.beforeArmor(Float.POSITIVE_INFINITY, 1, 1));
        equal(18.75f, HAND.beforeArmor(25, 0.5f, 1));
        equal(1, HAND.rangeFactor(16 * 16));
        equal(0.5f, HAND.rangeFactor(24 * 24));
        equal(0, HAND.rangeFactor(32 * 32));
        equal(18.75f, HAND.beforeArmor(50, 1, HAND.rangeFactor(24 * 24)));
    }

    private static void recoveryAndBurst() {
        BossDamageLimiter left = new BossDamageLimiter(BossLimitProfile.AARONCOS);
        BossDamageLimiter right = new BossDamageLimiter(BossLimitProfile.AARONCOS);
        require(!left.begin(HAND, 100, 1, 0));
        equal(50, hit(left, HAND, 100, 90));
        equal(5, hit(left, HAND, 100, 50));
        require(!left.begin(HAND, 100, 1, 1));
        equal(50, hit(right, HAND, 100, 50));
        equal(55f / 3, hit(left, HAND, 110, 50));
        require(!left.begin(HAND, 110, 1, 1));
        equal(50, hit(left, HAND, 139, 50));
        equal(55f * 29 / 30 - 50, hit(left, HAND, 139, 50));
        equal(50, hit(left, HAND, 169, 50));
        equal(5, hit(left, HAND, 169, 50));
        require(!left.begin(HAND, 169, 1, 1));
    }

    /** 白板白厄剑，54 剑集中命中。分别模拟沉默期间无抗性和低血量获得抗性 III。 */
    private static void whiteSwordRain(int span, boolean lowHealthResistance) {
        BossDamageLimiter hand = new BossDamageLimiter(BossLimitProfile.AARONCOS);
        float health = 250;
        float damage = 9 * 0.15f * 1.5f;
        for (int cast = 0; cast < 5; cast++) {
            for (int tick = 0; tick <= span; tick++) {
                float resistance = lowHealthResistance && health <= 100 ? 0.4f : 1;
                int hits = (tick + 1) * 54 / (span + 1) - tick * 54 / (span + 1);
                for (int i = 0; i < hits && health > 0; i++) {
                    if (!hand.begin(HAND, cast * 40L + tick, 1, 1)) break;
                    float dealt = hand.limitFinal(hand.beforeArmor(damage) * resistance, health);
                    health = Math.max(0, health - dealt);
                    hand.finish(health);
                }
            }
            if (cast == 3) require(health > 0);
        }
        equal(0, health);
    }

    private static void cancellationAndNestedHits() {
        BossDamageLimiter limiter = new BossDamageLimiter(BossLimitProfile.AARONCOS);
        require(limiter.begin(HAND, 0, 1, 1));
        require(!limiter.finish(250)); // 原版拒绝，未进入伤害事件
        require(limiter.begin(HAND, 0, 1, 1));
        equal(50, limiter.limitFinal(60, 250));
        require(!limiter.finish(250)); // 同优先级监听器取消
        require(limiter.begin(HAND, 0, 1, 1));
        equal(37.5f, limiter.beforeArmor(50));
        equal(20, hit(limiter, HAND, 0, 20)); // 外层结算前追加伤害
        equal(35, limiter.limitFinal(100, 230));
        require(limiter.finish(200)); // 后续减伤，实际只扣 30
        equal(5, hit(limiter, HAND, 0, 50));

        require(limiter.begin(HAND, 30, 1, 1));
        equal(40, limiter.limitFinal(40, 200));
        equal(15, hit(limiter, HAND, 30, 50)); // 外层预留后再追加
        require(!limiter.finish(185)); // 外层取消，不能把内层扣血重复记账
        equal(40, hit(limiter, HAND, 30, 50));
    }

    private static void independentSwitches() {
        BossDamageLimiter limiter = new BossDamageLimiter(BossLimitProfile.WIND_KNIGHT);
        BossLimitValues dpsOnly = new BossLimitValues(false, false, true, false, 20, 40, 55, 55 / 1.5, 12, 24);
        BossLimitValues hitOnly = new BossLimitValues(false, true, false, false, 40, 40, 55, 55 / 1.5, 12, 24);
        equal(1, dpsOnly.rangeFactor(10000));
        equal(500, dpsOnly.beforeArmor(500, 1, 1));
        equal(55, hit(limiter, dpsOnly, 0, 500));
        equal(55, hit(limiter, dpsOnly, 30, 500));
        equal(40, hitOnly.beforeArmor(500, 1, 1));
        equal(40, hit(limiter, hitOnly, 30, 500));
        equal(40, hit(limiter, hitOnly, 30, 500));
    }

    private static float hit(BossDamageLimiter limiter, BossLimitValues values, long tick, float finalDamage) {
        require(limiter.begin(values, tick, 1, 1));
        float damage = limiter.limitFinal(finalDamage, 250);
        require(limiter.finish(250 - damage));
        return damage;
    }

    private static void require(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    private static void equal(float expected, float actual) {
        if (!(Math.abs(expected - actual) < 0.0001f)) throw new AssertionError(expected + " != " + actual);
    }
}
