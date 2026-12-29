package com.pasterdream.pasterdreammod.mixin;

import com.pasterdream.pasterdreammod.world.effect.CeciliaBlessingEffect;
import com.pasterdream.pasterdreammod.world.item.curio.FracturedAngelStatueHandler;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class CeciliaPlayerMixin {

    @Inject(method = "isInvulnerableTo", at = @At("HEAD"), cancellable = true, require = 1)
    private void pasterdream$ceciliaInvulnerable(DamageSource source, CallbackInfoReturnable<Boolean> cir) {
        if (CeciliaBlessingEffect.isActive((Player) (Object) this)) cir.setReturnValue(true);
    }

    @Inject(method = "actuallyHurt", at = @At("HEAD"), cancellable = true, require = 1)
    private void pasterdream$ceciliaBlockDamage(DamageSource source, float amount, CallbackInfo ci) {
        if (CeciliaBlessingEffect.isActive((Player) (Object) this)) ci.cancel();
    }

    // LivingDamageEvent 仍早于 setHealth，提前施加加护会把触发雕像的这一击也挡掉。
    @Inject(method = "actuallyHurt", at = @At("TAIL"), require = 1)
    private void pasterdream$afterPlayerDamage(DamageSource source, float amount, CallbackInfo ci) {
        if ((Object) this instanceof ServerPlayer player && player.isAlive() && !player.isInvulnerableTo(source)) {
            FracturedAngelStatueHandler.afterDamage(player, source);
        }
    }

    @Inject(method = "hurt", at = @At("HEAD"), cancellable = true, require = 1)
    private void pasterdream$ceciliaBlockPlayerHit(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (CeciliaBlessingEffect.isActive((Player) (Object) this)) cir.setReturnValue(false);
    }

    @Inject(method = "die", at = @At("HEAD"), cancellable = true, require = 1)
    private void pasterdream$ceciliaBlockPlayerDeath(DamageSource source, CallbackInfo ci) {
        if (CeciliaBlessingEffect.preventDeath((Player) (Object) this)) ci.cancel();
    }
}
