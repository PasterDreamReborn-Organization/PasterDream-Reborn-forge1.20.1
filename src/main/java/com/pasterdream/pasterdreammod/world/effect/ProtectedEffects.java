package com.pasterdream.pasterdreammod.world.effect;

import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.mixin.MobEffectInstanceAccessorMixin;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

/** 随服务端实体存活。只为持有过受保护效果的实体分配，不跨死亡、换实体或读档沿用。 */
public final class ProtectedEffects {
    public interface Host {
        ProtectedEffects pasterdream$protectedEffects();
        MobEffectInstance pasterdream$findEffect(MobEffect effect);
    }

    private final Map<MobEffect, MobEffectInstance> active;
    private final Map<MobEffect, Snapshot> tracked = new HashMap<>();
    private final BiConsumer<MobEffectInstance, Entity> added;
    private final BiConsumer<MobEffectInstance, Entity> updated;
    private final Consumer<MobEffectInstance> removed;
    private MobEffect pendingEnd;

    public ProtectedEffects(Map<MobEffect, MobEffectInstance> active,
                            BiConsumer<MobEffectInstance, Entity> added,
                            BiConsumer<MobEffectInstance, Entity> updated,
                            Consumer<MobEffectInstance> removed) {
        this.active = active;
        this.added = added;
        this.updated = updated;
        this.removed = removed;
    }

    public static MobEffectInstance get(LivingEntity entity, MobEffect effect) {
        return ((Host) entity).pasterdream$findEffect(effect);
    }

    /** 管理员纠错入口。只删除无限层，保留同一效果中被临时覆盖的限时层。 */
    public static boolean clearInfinite(LivingEntity entity, MobEffect effect) {
        if (entity.level().isClientSide() || get(entity, effect) == null) return false;
        return ((Host) entity).pasterdream$protectedEffects().clearInfinite(effect);
    }

    boolean clearInfinite(MobEffect effect) {
        if (!(effect instanceof ProtectedRemovalEffect)) return false;
        MobEffectInstance old = find(effect);
        if (old == null) return false;

        MobEffectInstance head = old;
        MobEffectInstanceAccessorMixin previous = null;
        boolean changed = false;
        for (MobEffectInstance layer = old; layer != null; ) {
            var link = (MobEffectInstanceAccessorMixin) layer;
            MobEffectInstance next = link.pasterdream$getHiddenEffect();
            if (layer.isInfiniteDuration()) {
                if (previous == null) head = next;
                else previous.pasterdream$setHiddenEffect(next);
                changed = true;
            } else {
                previous = link;
            }
            layer = next;
        }
        if (!changed) return false;
        if (head == null) {
            finish(effect);
        } else {
            MobEffectInstance current = active.put(effect, head);
            remember(effect, head);
            if (head != current) updated.accept(head, null);
        }
        return true;
    }

    public static void endShadowSpyon(LivingEntity entity) {
        if (!entity.level().isClientSide()) {
            ((Host) entity).pasterdream$protectedEffects().finish(ModEffects.SHADOW_SPYON.get());
        }
    }

    // 入侵完成发生在效果迭代中，延后到 tickEffects 返回再改表，以免跳过同一 tick 的其他效果。
    static void endShadowSpyonAfterTick(LivingEntity entity) {
        ((Host) entity).pasterdream$protectedEffects().finishAfterTick(ModEffects.SHADOW_SPYON.get());
    }

    void finishAfterTick(MobEffect effect) {
        pendingEnd = effect;
    }

    /** 返回消耗前的层数，0 表示未触发。 */
    public static int consumeEvasion(LivingEntity entity) {
        if (entity.level().isClientSide()) return 0;
        MobEffect effect = ModEffects.EVASION.get();
        if (get(entity, effect) == null) return 0;
        return ((Host) entity).pasterdream$protectedEffects().consume(effect);
    }

    int consume(MobEffect effect) {
        MobEffectInstance old = find(effect);
        if (old == null) return 0;
        int layers = old.getAmplifier() + 1;
        if (layers == 1) {
            finish(effect);
        } else {
            // 直接换成剩余层数，避免先删除再施加时丢层，保留当前时长和显示设置。
            MobEffectInstance next = new MobEffectInstance(effect, old.getDuration(), layers - 2,
                    old.isAmbient(), old.isVisible(), old.showIcon());
            active.put(effect, next);
            remember(effect, next);
            updated.accept(next, null);
        }
        return layers;
    }

    private void finish(MobEffect effect) {
        if (pendingEnd == effect) pendingEnd = null;
        MobEffectInstance old = find(effect);
        tracked.remove(effect);
        active.remove(effect);
        if (old != null) removed.accept(old);
    }

    public MobEffectInstance find(MobEffect effect) {
        MobEffectInstance current = active.get(effect);
        Snapshot saved = tracked.get(effect);
        return saved != null && !saved.accepts(current) ? saved.restore(effect) : current;
    }

    /** 保留 Forge 事件和原版合并逻辑。只有施加被短路或结果被削弱时才直接修复。 */
    public boolean apply(MobEffect effect, MobEffectInstance requested, Entity source, BooleanSupplier original) {
        repair(effect);
        MobEffectInstance before = active.get(effect);
        // 先保存需要保证的可见等级和时长，不信任其他注入的返回值或事后改写的参数。
        MobEffectInstance expected = new MobEffectInstance(covers(before, requested.getAmplifier(),
                requested.getDuration()) ? before : requested);

        boolean result = original.getAsBoolean();
        MobEffectInstance current = active.get(effect);
        if (covers(current, expected.getAmplifier(), expected.getDuration())) {
            // 更弱但持续更久的请求可成为隐藏效果，原版即使更新隐藏链也可能返回 false。
            if (!result && current.getAmplifier() > requested.getAmplifier()) current.update(requested);
            remember(effect, current);
            return result;
        }

        // 原版 update 会保存被更高等级暂时覆盖的隐藏效果。
        MobEffectInstance target = current != null ? current : before;
        if (target != null) {
            target.update(expected);
            if (covers(target, expected.getAmplifier(), expected.getDuration())) expected = target;
        }
        active.put(effect, expected);
        remember(effect, expected);
        if (before == null && current == null) added.accept(expected, source);
        else updated.accept(expected, source);
        return true;
    }

    private void remember(MobEffect effect, MobEffectInstance instance) {
        if (instance.getDuration() == 0) return;
        Snapshot saved = tracked.get(effect);
        if (saved == null) tracked.put(effect, new Snapshot(instance));
        else saved.capture(instance);
    }

    public void load() {
        pendingEnd = null;
        tracked.clear();
        active.forEach((effect, instance) -> {
            if (effect instanceof ProtectedRemovalEffect) remember(effect, instance);
        });
    }

    public void repairAll() {
        if (tracked.isEmpty()) return;
        for (var entry : tracked.entrySet()) {
            if (!entry.getValue().accepts(active.get(entry.getKey()))) {
                // 修复会调用原版回调，可能间接增删其他效果。仅异常路径复制键集合。
                for (MobEffect effect : tracked.keySet().toArray(MobEffect[]::new)) repair(effect);
                return;
            }
        }
    }

    private void repair(MobEffect effect) {
        MobEffectInstance current = active.get(effect);
        MobEffectInstance restored = find(effect);
        if (restored == current) return;
        active.put(effect, restored);
        remember(effect, restored);
        // 续期回调会同步属性和客户端，同时保留加护已有的生命快照。
        updated.accept(restored, null);
    }

    public void afterTick() {
        if (tracked.isEmpty() && pendingEnd == null) return;
        boolean needsRepair = false;
        var iterator = tracked.entrySet().iterator();
        while (iterator.hasNext()) {
            var entry = iterator.next();
            Snapshot saved = entry.getValue();
            MobEffectInstance current = active.get(entry.getKey());
            if (saved.remaining > 0) saved.remaining--;
            if (saved.remaining == 0) {
                // 原版可能恰好切回隐藏效果。
                if (current == null || current.getDuration() == 0) iterator.remove();
                else entry.setValue(new Snapshot(current));
            } else if (saved.accepts(current)) {
                saved.capture(current);
            } else {
                needsRepair = true;
            }
        }
        if (pendingEnd != null) {
            MobEffect effect = pendingEnd;
            pendingEnd = null;
            finish(effect);
        }
        if (needsRepair) repairAll();
    }

    private static boolean covers(MobEffectInstance current, int amplifier, int duration) {
        if (current == null || current.getDuration() == 0) return false;
        if (current.getAmplifier() != amplifier) return current.getAmplifier() > amplifier;
        return current.isInfiniteDuration() || (duration >= 0 && current.getDuration() >= duration);
    }

    private static final class Snapshot {
        private MobEffectInstance instance;
        private int amplifier;
        private int remaining;

        Snapshot(MobEffectInstance instance) {
            capture(instance);
        }

        void capture(MobEffectInstance instance) {
            this.instance = instance;
            amplifier = instance.getAmplifier();
            remaining = instance.getDuration();
        }

        boolean accepts(MobEffectInstance current) {
            return current != null && current.getAmplifier() == amplifier && covers(current, amplifier, remaining);
        }

        MobEffectInstance restore(MobEffect effect) {
            if (instance.getDuration() == remaining && instance.getAmplifier() == amplifier) return instance;
            return new MobEffectInstance(effect, remaining, amplifier,
                    instance.isAmbient(), instance.isVisible(), instance.showIcon());
        }
    }
}
