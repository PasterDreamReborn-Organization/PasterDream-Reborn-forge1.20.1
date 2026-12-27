package com.pasterdream.pasterdreammod.mixin;

import com.pasterdream.pasterdreammod.world.effect.CeciliaHealthGuard;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(SynchedEntityData.class)
public abstract class CeciliaSynchedEntityDataMixin {
    @Shadow @Final private Entity entity;

    // 两参数 set 也委托至此。仅替换写入值，保留原版的强制同步、变更通知和脏标记。
    @ModifyVariable(method = "set(Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;Z)V",
            at = @At("HEAD"), argsOnly = true, index = 2, require = 1)
    private Object pasterdream$ceciliaFilterWrite(Object value, EntityDataAccessor<?> key) {
        if (entity instanceof ServerPlayer player) {
            return ((CeciliaHealthGuard) player).pasterdream$guardHealthWrite(key, value);
        }
        return value;
    }
}
