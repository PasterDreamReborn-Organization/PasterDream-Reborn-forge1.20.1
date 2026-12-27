package com.pasterdream.pasterdreammod.mixin;

import com.pasterdream.pasterdreammod.world.effect.CeciliaBlessingEffect;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class CeciliaLivingEntityMixin {

    // 读档先恢复效果再写入 Health。只保护已入世的服务端玩家，放行读档和客户端同步。
    @ModifyVariable(method = "setHealth", at = @At("HEAD"), argsOnly = true, index = 1, require = 1)
    private float pasterdream$ceciliaProtectHealth(float requested) {
        if (!((Object) this instanceof ServerPlayer player) || !player.isAddedToWorld()
                || !CeciliaBlessingEffect.isActive(player)) {
            return requested;
        }
        // 原版 setHealth 仍会按最新生命上限截断，允许卸装等正常上限变化。
        float current = player.getHealth();
        float floor = Float.isFinite(current) && current > 0 ? current : 1.0F;
        return Float.isFinite(requested) ? Math.max(requested, floor) : floor;
    }

    // removeEffectNoUpdate 可绕过 removeEffect 和 Forge 事件。客户端仍需接收自然到期的移除包。
    @Inject(method = "removeEffectNoUpdate", at = @At("HEAD"), cancellable = true, require = 1)
    private void pasterdream$ceciliaKeepEffect(MobEffect effect, CallbackInfoReturnable<MobEffectInstance> cir) {
        if (effect instanceof CeciliaBlessingEffect && !((LivingEntity) (Object) this).level().isClientSide()) {
            cir.setReturnValue(null);
        }
    }
}
