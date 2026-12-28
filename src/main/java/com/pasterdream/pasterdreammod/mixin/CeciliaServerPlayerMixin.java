package com.pasterdream.pasterdreammod.mixin;

import com.pasterdream.pasterdreammod.world.effect.CeciliaBlessingEffect;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** 服务端覆写了 hurt 和 die，须在 PvP 检查和死亡游戏事件之前拦截。 */
@Mixin(ServerPlayer.class)
public abstract class CeciliaServerPlayerMixin {

    @Inject(method = "hurt", at = @At("HEAD"), cancellable = true, require = 1)
    private void pasterdream$ceciliaBlockServerPlayerHit(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (CeciliaBlessingEffect.isActive((ServerPlayer) (Object) this)) cir.setReturnValue(false);
    }

    @Inject(method = "die", at = @At("HEAD"), cancellable = true, require = 1)
    private void pasterdream$ceciliaBlockServerPlayerDeath(DamageSource source, CallbackInfo ci) {
        if (CeciliaBlessingEffect.preventDeath((ServerPlayer) (Object) this)) ci.cancel();
    }
}
