package com.pasterdream.pasterdreammod.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.pasterdream.pasterdreammod.helper.CeciliaHealthSnapshot;
import com.pasterdream.pasterdreammod.world.effect.CeciliaBlessingEffect;
import com.pasterdream.pasterdreammod.world.effect.CeciliaHealthGuard;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class CeciliaLivingEntityMixin implements CeciliaHealthGuard {
    @Shadow @Final private static EntityDataAccessor<Float> DATA_HEALTH_ID;
    @Shadow protected boolean dead;
    @Shadow public int deathTime;

    @Unique private CeciliaHealthSnapshot pasterdream$ceciliaHealth;

    @ModifyReturnValue(method = "isAlive", at = @At("RETURN"), require = 1)
    private boolean pasterdream$ceciliaAlive(boolean original) {
        return original || CeciliaBlessingEffect.protectsPlayer((LivingEntity) (Object) this);
    }

    @ModifyReturnValue(method = "isDeadOrDying", at = @At("RETURN"), require = 1)
    private boolean pasterdream$ceciliaNotDying(boolean original) {
        return original && !CeciliaBlessingEffect.protectsPlayer((LivingEntity) (Object) this);
    }

    @Inject(method = "tickDeath", at = @At("HEAD"), cancellable = true, require = 1)
    private void pasterdream$ceciliaStopDeath(CallbackInfo ci) {
        if ((Object) this instanceof Player player && CeciliaBlessingEffect.preventDeath(player)) ci.cancel();
    }

    @Inject(method = "baseTick", at = @At("HEAD"), require = 1)
    private void pasterdream$ceciliaCheckLife(CallbackInfo ci) {
        if (!((Object) this instanceof Player player)) return;
        if (CeciliaBlessingEffect.protectsPlayer(player)) {
            pasterdream$restoreLife();
        } else if (pasterdream$ceciliaHealth != null && !CeciliaBlessingEffect.isActive(player)) {
            pasterdream$ceciliaHealth = null;
        }
    }

    @Override
    public void pasterdream$restoreLife() {
        dead = false;
        deathTime = 0;
        if ((Object) this instanceof ServerPlayer player) {
            float raw = player.getEntityData().get(DATA_HEALTH_ID);
            float health = pasterdream$observeHealth(player, raw);
            if (raw != health) player.setHealth(health);
        }
    }

    @Unique
    private float pasterdream$observeHealth(ServerPlayer player, float raw) {
        if (pasterdream$ceciliaHealth == null) pasterdream$ceciliaHealth = new CeciliaHealthSnapshot();
        return pasterdream$ceciliaHealth.observe(raw, player.getMaxHealth());
    }

    // 续期走 onEffectUpdated，不会重置快照。读档则在入世后首次读取或 tick 时建立快照。
    @Inject(method = "onEffectAdded", at = @At("HEAD"), require = 1)
    private void pasterdream$ceciliaStart(MobEffectInstance effect, Entity source, CallbackInfo ci) {
        if (effect.getEffect() instanceof CeciliaBlessingEffect
                && CeciliaBlessingEffect.protectsPlayer((LivingEntity) (Object) this)) {
            pasterdream$ceciliaHealth = null;
            pasterdream$restoreLife();
        }
    }

    @Inject(method = "onEffectRemoved", at = @At("HEAD"), require = 1)
    private void pasterdream$ceciliaEnd(MobEffectInstance effect, CallbackInfo ci) {
        if (!(effect.getEffect() instanceof CeciliaBlessingEffect)) return;
        // 自然到期时原版已从效果表移除加护，最后校正一次本 tick 内绕开 set 的写入。
        if ((Object) this instanceof ServerPlayer player && player.isAddedToWorld()
                && !player.isRemoved() && pasterdream$ceciliaHealth != null) {
            pasterdream$restoreLife();
        }
        pasterdream$ceciliaHealth = null;
    }

    @ModifyReturnValue(method = "getHealth", at = @At("RETURN"), require = 1)
    private float pasterdream$ceciliaReadHealth(float original) {
        if ((Object) this instanceof ServerPlayer player && CeciliaBlessingEffect.protectsPlayer(player)) {
            return pasterdream$observeHealth(player, original);
        }
        return original;
    }

    @ModifyVariable(method = "setHealth", at = @At("HEAD"), argsOnly = true, index = 1, require = 1)
    private float pasterdream$ceciliaProtectHealth(float requested) {
        if ((Object) this instanceof ServerPlayer player && CeciliaBlessingEffect.protectsPlayer(player)) {
            return pasterdream$filterHealth(player, requested);
        }
        return requested;
    }

    @Override
    public Object pasterdream$guardHealthWrite(EntityDataAccessor<?> key, Object value) {
        if (!DATA_HEALTH_ID.equals(key) || !((Object) this instanceof ServerPlayer player)
                || !CeciliaBlessingEffect.protectsPlayer(player)) return value;
        return pasterdream$filterHealth(player, value instanceof Float health ? health : Float.NaN);
    }

    // 写入路径直接读同步数据，避免其它模组对 getHealth 的改写影响下限。
    @Unique
    private float pasterdream$filterHealth(ServerPlayer player, float requested) {
        float current = pasterdream$observeHealth(player, player.getEntityData().get(DATA_HEALTH_ID));
        return CeciliaHealthSnapshot.filter(current, requested, player.getMaxHealth());
    }

    @Inject(method = "onSyncedDataUpdated(Lnet/minecraft/network/syncher/EntityDataAccessor;)V",
            at = @At("HEAD"), require = 1)
    private void pasterdream$ceciliaRecordHealth(EntityDataAccessor<?> key, CallbackInfo ci) {
        if (DATA_HEALTH_ID.equals(key) && (Object) this instanceof ServerPlayer player
                && CeciliaBlessingEffect.protectsPlayer(player)) {
            pasterdream$observeHealth(player, player.getEntityData().get(DATA_HEALTH_ID));
        }
    }

    // removeEffectNoUpdate 可绕过 removeEffect 和 Forge 事件。客户端仍需接收自然到期的移除包。
    @Inject(method = "removeEffectNoUpdate", at = @At("HEAD"), cancellable = true, require = 1)
    private void pasterdream$ceciliaKeepEffect(MobEffect effect, CallbackInfoReturnable<MobEffectInstance> cir) {
        if (effect instanceof CeciliaBlessingEffect && !((LivingEntity) (Object) this).level().isClientSide()) {
            cir.setReturnValue(null);
        }
    }
}
