package com.pasterdream.pasterdreammod.world.skill;

import com.pasterdream.pasterdreammod.helper.cooldown.CooldownReductionHelper;
import com.pasterdream.pasterdreammod.init.ModAttributes;
import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.world.item.curio.CrossNecklaceItem;
import com.pasterdream.pasterdreammod.world.item.curio.FracturedAngelStatueHandler;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import top.theillusivec4.curios.api.CuriosApi;

public class BlinkSkill {

    /**
     * 瞬身术回避时长（tick）：基础 0.3s；激活的回避衣装延长至 0.6s；
     * 佩戴十字章项链延长至 0.5s（三者取最长）。
     */
    private static final int EVASION_DURATION = 6;
    private static final int EVASION_CLOAK_DURATION = 12;
    /** 最近一次瞬身术施放的游戏时间，供依赖「刚瞬身」判定的饰品读取（如啵啵鸡） */
    private static final String TAG_LAST_BLINK = "pasterdream:last_blink";

    public static void execute(ServerPlayer player) {
        if (player == null || player.level().isClientSide()) return;

        boolean creative = player.getAbilities().instabuild;

        if (!creative) {
            if (player.getFoodData().getFoodLevel() <= 6) return;
            if (player.hasEffect(ModEffects.BLINK_COOLDOWN.get())) return;

            double consume = getAttributeValue(player, ModAttributes.BLINK_CONSUME.get(), 1.0);
            player.causeFoodExhaustion((float) (3 * consume));

            doDisplacement(player);
            applyCooldown(player);
        } else {
            doDisplacement(player);
        }

        player.getPersistentData().putLong(TAG_LAST_BLINK, player.level().getGameTime());
        FracturedAngelStatueHandler.onBlink(player);
        applyEvasionBuff(player);
    }

    /** 最近一次瞬身术施放的 {@code Level#getGameTime()}；从未施放过则为 0。 */
    public static long getLastBlinkGameTime(Entity entity) {
        return entity.getPersistentData().getLong(TAG_LAST_BLINK);
    }

    private static void doDisplacement(Player player) {
        double range = getAttributeValue(player, ModAttributes.BLINK_RANGE.get(), 1.0);
        Vec3 look = player.getLookAngle();
        Vec3 delta;

        if (!player.isShiftKeyDown()) {
            if (player.isInWater()) {
                delta = new Vec3(look.x * range, look.y, look.z * range);
            } else {
                delta = new Vec3(look.x * range, look.y * 0.1 + 0.4, look.z * range);
            }
        } else {
            delta = new Vec3(-look.x * range, -look.y * 0.1 + 0.4, -look.z * range);
        }

        player.setDeltaMovement(delta);
        player.hurtMarked = true;
    }

    private static void applyCooldown(Player player) {
        double factor = CooldownReductionHelper.getCooldownFactor(
                player, ModAttributes.BLINK_COOLDOWN_REDUCTION.get());
        boolean hasElytra = player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
        int baseTicks = hasElytra ? 100 : 50;
        int duration = (int) Math.round(baseTicks * factor);
        if (duration <= 0) return;
        player.addEffect(new MobEffectInstance(ModEffects.BLINK_COOLDOWN.get(), duration, 0,
                false, false, false));
    }

    private static void applyEvasionBuff(Player player) {
        int duration = player.hasEffect(ModEffects.EVASION_CLOAK.get())
                ? EVASION_CLOAK_DURATION : EVASION_DURATION;
        if (hasCrossNecklace(player)) {
            duration = Math.max(duration, CrossNecklaceItem.BLINK_EVASION_DURATION);
        }
        player.addEffect(new MobEffectInstance(ModEffects.EVASION.get(), duration, 0,
                false, false));
    }

    private static boolean hasCrossNecklace(Player player) {
        return CuriosApi.getCuriosInventory(player)
                .map(handler -> handler.findFirstCurio(ModItems.CROSS_NECKLACE.get()).isPresent())
                .orElse(false);
    }

    private static double getAttributeValue(Player player, net.minecraft.world.entity.ai.attributes.Attribute attr, double fallback) {
        AttributeInstance inst = player.getAttribute(attr);
        return inst != null ? inst.getValue() : fallback;
    }
}
