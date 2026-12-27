package com.pasterdream.pasterdreammod.world.effect;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.List;

/** 强制施加、免疫外部清除，保留原版计时和隐藏效果。 */
@Mod.EventBusSubscriber(modid = PasterDreamMod.MOD_ID)
public abstract class ProtectedRemovalEffect extends MobEffect {
    protected ProtectedRemovalEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public final List<ItemStack> getCurativeItems() {
        return new ArrayList<>(); // Forge 允许其他模组通过 addCurativeItem 修改实例列表。
    }

    // 旧存档或其他模组可能直接给实例设置治愈物品，Forge 会通过迭代器移除。
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onRemove(MobEffectEvent.Remove event) {
        if (event.getEffect() instanceof ProtectedRemovalEffect && !event.getEntity().level().isClientSide()) {
            event.setCanceled(true);
        }
    }
}
