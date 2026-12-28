package com.pasterdream.pasterdreammod.helper;

import com.pasterdream.pasterdreammod.world.effect.CeciliaBlessingEffect;
import net.minecraft.server.level.ServerPlayer;

/** 技能与修补共用的生命代价。加护期间免付，效果结束后不补扣。 */
public final class PlayerHealthCost {
    private PlayerHealthCost() {}

    public static void pay(ServerPlayer player, float amount, float minimumHealth) {
        if (!Float.isFinite(amount) || amount <= 0 || !Float.isFinite(minimumHealth) || minimumHealth < 0
                || player.isDeadOrDying() || player.isCreative() || CeciliaBlessingEffect.isActive(player)) return;

        float health = Math.max(minimumHealth, player.getHealth() - amount);
        if (health >= player.getHealth()) return;
        player.setHealth(health);
        if (health == 0 && player.isDeadOrDying()) {
            player.die(player.damageSources().magic());
        }
    }
}
