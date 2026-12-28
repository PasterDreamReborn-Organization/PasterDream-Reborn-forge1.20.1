package com.pasterdream.pasterdreammod.mixin;

import com.pasterdream.pasterdreammod.world.effect.CeciliaBlessingEffect;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** 本地玩家单独覆写了 tickDeath，不会进入 LivingEntity 的实现。 */
@Mixin(LocalPlayer.class)
public abstract class CeciliaLocalPlayerMixin {
    @Inject(method = "tickDeath", at = @At("HEAD"), cancellable = true, require = 1)
    private void pasterdream$ceciliaStopLocalDeath(CallbackInfo ci) {
        if (CeciliaBlessingEffect.preventDeath((LocalPlayer) (Object) this)) ci.cancel();
    }
}
