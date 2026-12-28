package com.pasterdream.pasterdreammod.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.pasterdream.pasterdreammod.world.effect.ProtectedEffects;
import com.pasterdream.pasterdreammod.world.effect.ProtectedRemovalEffect;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(LivingEntity.class)
public abstract class ProtectedEffectRemovalMixin implements ProtectedEffects.Host {
    @Shadow @Final private Map<MobEffect, MobEffectInstance> activeEffects;
    @Shadow protected abstract void onEffectAdded(MobEffectInstance instance, Entity source);
    @Shadow protected abstract void onEffectUpdated(MobEffectInstance instance, boolean reapply, Entity source);
    @Shadow protected abstract void onEffectRemoved(MobEffectInstance instance);

    @Unique private ProtectedEffects pasterdream$effects;

    @Override
    public ProtectedEffects pasterdream$protectedEffects() {
        if (pasterdream$effects == null) {
            pasterdream$effects = new ProtectedEffects(activeEffects, this::onEffectAdded,
                    (instance, source) -> onEffectUpdated(instance, true, source), this::onEffectRemoved);
        }
        return pasterdream$effects;
    }

    @Override
    public MobEffectInstance pasterdream$findEffect(MobEffect effect) {
        return pasterdream$effects == null ? activeEffects.get(effect) : pasterdream$effects.find(effect);
    }

    @Unique
    private boolean pasterdream$protect(MobEffect effect) {
        return effect instanceof ProtectedRemovalEffect && !((LivingEntity) (Object) this).level().isClientSide();
    }

    @Inject(method = "canBeAffected", at = @At("HEAD"), cancellable = true, require = 1)
    private void pasterdream$forceApplicable(MobEffectInstance instance, CallbackInfoReturnable<Boolean> cir) {
        if (instance.getEffect() instanceof ProtectedRemovalEffect) cir.setReturnValue(true);
    }

    @WrapMethod(method = "addEffect(Lnet/minecraft/world/effect/MobEffectInstance;)Z", require = 1)
    private boolean pasterdream$apply(MobEffectInstance instance, Operation<Boolean> original) {
        MobEffect effect = instance.getEffect();
        if (!pasterdream$protect(effect)) return original.call(instance);
        return pasterdream$protectedEffects().apply(effect, instance, null, () -> original.call(instance));
    }

    @WrapMethod(method = "addEffect(Lnet/minecraft/world/effect/MobEffectInstance;Lnet/minecraft/world/entity/Entity;)Z",
            require = 1)
    private boolean pasterdream$applyFrom(MobEffectInstance instance, Entity source, Operation<Boolean> original) {
        MobEffect effect = instance.getEffect();
        if (!pasterdream$protect(effect)) return original.call(instance, source);
        return pasterdream$protectedEffects().apply(effect, instance, source, () -> original.call(instance, source));
    }

    @WrapMethod(method = "forceAddEffect", require = 1)
    private void pasterdream$forceAdd(MobEffectInstance instance, Entity source, Operation<Void> original) {
        MobEffect effect = instance.getEffect();
        if (!pasterdream$protect(effect)) {
            original.call(instance, source);
            return;
        }
        pasterdream$protectedEffects().apply(effect, instance, source, () -> {
            original.call(instance, source);
            return true;
        });
    }

    @Inject(method = "removeEffect", at = @At("HEAD"), cancellable = true, require = 1)
    private void pasterdream$blockRemoval(MobEffect effect, CallbackInfoReturnable<Boolean> cir) {
        if (pasterdream$protect(effect)) cir.setReturnValue(false);
    }

    // 客户端必须正常处理自然到期和合法移除包。
    @Inject(method = "removeEffectNoUpdate", at = @At("HEAD"), cancellable = true, require = 1)
    private void pasterdream$blockSilentRemoval(MobEffect effect, CallbackInfoReturnable<MobEffectInstance> cir) {
        if (pasterdream$protect(effect)) cir.setReturnValue(null);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("RETURN"), require = 1)
    private void pasterdream$loadEffects(CompoundTag tag, CallbackInfo ci) {
        if (pasterdream$effects != null || (!activeEffects.isEmpty()
                && activeEffects.keySet().stream().anyMatch(this::pasterdream$protect))) {
            pasterdream$protectedEffects().load();
        }
    }

    @Inject(method = "addAdditionalSaveData", at = @At("HEAD"), require = 1)
    private void pasterdream$beforeSave(CompoundTag tag, CallbackInfo ci) {
        if (pasterdream$effects != null) pasterdream$effects.repairAll();
    }

    @Inject(method = "tickEffects", at = @At("HEAD"), require = 1)
    private void pasterdream$beforeEffects(CallbackInfo ci) {
        if (pasterdream$effects != null) pasterdream$effects.repairAll();
    }

    @Inject(method = "tickEffects", at = @At("RETURN"), require = 1)
    private void pasterdream$afterEffects(CallbackInfo ci) {
        if (pasterdream$effects != null) pasterdream$effects.afterTick();
    }
}
