package com.pasterdream.pasterdreammod.world.item.curio;

import com.pasterdream.pasterdreammod.capability.meltdreamenergy.MeltDreamEnergyHelper;
import com.pasterdream.pasterdreammod.world.item.itemhelper.ModRarities;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.List;

public class LightButterflyCurioItem extends Item implements ICurioItem {
    private static final String TAG_ALWAYS_ON = "AlwaysOn";

    public LightButterflyCurioItem() {
        super(new Item.Properties().stacksTo(1).rarity(ModRarities.SUPERIOR));
    }

    private static boolean isAlwaysOn(ItemStack stack) {
        var tag = stack.getTag();
        return tag != null && tag.getBoolean(TAG_ALWAYS_ON);
    }

    private static Component modeText(boolean alwaysOn) {
        return Component.translatable(alwaysOn
                ? "tooltip.pasterdream.light_butterfly_curio.mode.always_on"
                : "tooltip.pasterdream.light_butterfly_curio.mode.auto")
                .withStyle(ChatFormatting.AQUA);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide()) {
            boolean alwaysOn = !isAlwaysOn(stack);
            if (alwaysOn) {
                stack.getOrCreateTag().putBoolean(TAG_ALWAYS_ON, true);
            } else {
                stack.removeTagKey(TAG_ALWAYS_ON);
            }
            player.displayClientMessage(modeText(alwaysOn), true);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        Level level = slotContext.entity().level();
        if (level.isClientSide()) return;

        var entity = slotContext.entity();
        if (entity.tickCount % 20 != 0) return;

        if (!isAlwaysOn(stack) && level.getMaxLocalRawBrightness(entity.blockPosition()) > 7) return;

        if (entity instanceof ServerPlayer sp
                && (sp.isCreative() || MeltDreamEnergyHelper.getPlayerMeltDreamEnergy(sp) >= 0.004)) {
            if (!sp.isCreative()) {
                MeltDreamEnergyHelper.addPlayerMeltDreamEnergyAndSync(sp, -0.004);
            }
            sp.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 240, 0, false, false));
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> list, TooltipFlag flag) {
        boolean alwaysOn = isAlwaysOn(stack);
        list.add(modeText(alwaysOn));
        list.add(Component.translatable(alwaysOn
                ? "tooltip.pasterdream.light_butterfly_curio.effect.always_on"
                : "tooltip.pasterdream.light_butterfly_curio.effect").withStyle(ChatFormatting.BLUE));
        list.add(Component.translatable("tooltip.pasterdream.light_butterfly_curio.energy"));
        list.add(Component.translatable("tooltip.pasterdream.light_butterfly_curio.switch").withStyle(ChatFormatting.GRAY));
    }
}
