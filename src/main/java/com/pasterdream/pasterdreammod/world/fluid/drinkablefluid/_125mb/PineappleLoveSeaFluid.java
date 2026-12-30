package com.pasterdream.pasterdreammod.world.fluid.drinkablefluid._125mb;

import com.pasterdream.pasterdreammod.init.ModFluids;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidType;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class PineappleLoveSeaFluid extends _125mbFluid
{
    @Override
    public FluidType getFluidType()
    {
        return ModFluids.PINEAPPLE_LOVE_SEA_TYPE.get();
    }

    @Override
    public FoodProperties getFoodProperties()
    {
        return new FoodProperties.Builder().alwaysEat().build();
    }

    @Override
    public double sanAdd()
    {
        return 15;
    }

    @Override
    public void addonTooltip(ItemStack itemStack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("tooltip.pasterdream.pineapple_love_sea"));
    }
}
