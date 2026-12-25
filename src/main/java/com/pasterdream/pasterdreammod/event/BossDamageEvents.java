package com.pasterdream.pasterdreammod.event;

import com.pasterdream.pasterdreammod.Config;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.helper.BossDamageLimiter;
import com.pasterdream.pasterdreammod.helper.BossLimitValues;
import com.pasterdream.pasterdreammod.helper.ShadowDifficultyHelper;
import com.pasterdream.pasterdreammod.world.entity.IBossDamageLimited;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = PasterDreamMod.MOD_ID)
public final class BossDamageEvents {
    private BossDamageEvents() {}

    @FunctionalInterface
    public interface HurtHandler {
        boolean hurt(DamageSource source, float amount);
    }

    /** 保留原版 hurt 的返回语义，受击技能另按实际扣血判定。 */
    public static <T extends LivingEntity & IBossDamageLimited> boolean hurt(
            T boss, DamageSource source, float amount, HurtHandler vanillaHurt) {
        if (boss.level().isClientSide() || source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            return vanillaHurt.hurt(source, amount);
        }
        if (!(amount > 0)) return false;

        BossDamageLimiter limiter = boss.getBossDamageLimiter();
        BossLimitValues values = Config.getBossLimitValues(limiter.profile());
        Entity attacker = source.getEntity();
        float range = values.rangeCapEnabled() && attacker != null
                ? values.rangeFactor(boss.distanceToSqr(attacker)) : 1;
        float scale = 1;
        if (values.damageCapEnabled() && values.shadowDifficultyAffectsDamageCap()) {
            scale = ShadowDifficultyHelper.getBossDamageCapMultiplier(boss);
        }
        if (!limiter.begin(values, boss.level().getGameTime(), scale, range)) return false;

        boolean result;
        boolean damaged;
        try {
            result = vanillaHurt.hurt(source, amount);
        } finally {
            damaged = limiter.finish(boss.getHealth());
        }
        if (damaged && boss.isAlive()) boss.onBossDamageTaken();
        return result;
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onLivingHurt(LivingHurtEvent event) {
        if (event.getEntity() instanceof IBossDamageLimited boss && !event.getEntity().level().isClientSide()
                && !event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            event.setAmount(boss.getBossDamageLimiter().beforeArmor(event.getAmount()));
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onLivingDamage(LivingDamageEvent event) {
        if (event.getEntity() instanceof IBossDamageLimited boss && !event.getEntity().level().isClientSide()
                && !event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            event.setAmount(boss.getBossDamageLimiter().limitFinal(event.getAmount(), event.getEntity().getHealth()));
        }
    }
}
