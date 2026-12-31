package com.pasterdream.pasterdreammod.world.item.curio;

import com.pasterdream.pasterdreammod.world.item.itemhelper.ModRarities;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.List;

public class CrossNecklaceItem extends Item implements ICurioItem {
    /**
     * 瞬身术的回避时长延长值（tick）：0.5s。
     *
     * <p>只在瞬身术施放时把回避时长改长一次，见 {@code BlinkSkill#applyEvasionBuff}。
     * 不要在 {@code curioTick} 里按剩余时长续期：那样回避被无限刷新，
     * 会永远挂在玩家身上（HUD 常驻 0:00，且无敌帧永不结束）。
     */
    public static final int BLINK_EVASION_DURATION = 10;

    public CrossNecklaceItem() {
        super(new Item.Properties().stacksTo(1).rarity(ModRarities.SUPERIOR));
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> list, TooltipFlag flag) {
        list.add(Component.translatable("tooltip.pasterdream.cross_necklace.effect"));
    }
}
