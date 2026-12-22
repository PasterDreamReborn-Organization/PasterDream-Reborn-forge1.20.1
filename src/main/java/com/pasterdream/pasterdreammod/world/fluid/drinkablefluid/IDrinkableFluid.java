package com.pasterdream.pasterdreammod.world.fluid.drinkablefluid;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidStack;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public interface IDrinkableFluid
{
    int getSingleDrinkAmount();

    default boolean isCanDrink(LivingEntity livingEntity, FluidStack fluidStack)
    {
        return true;
    }

    default int getSingleDrinkTicks()
    {
        return 32;
    }

    default FoodProperties getFoodProperties()
    {
        return null;
    }

    default double sanAdd()
    {
        return 0;
    }

    default double meltDreamEnergyAdd()
    {
        return 0;
    }

    default void onDrinkSuccess(ItemStack itemStack, LivingEntity livingEntity, Level level)
    {

    }

    default void onDrinkFail(ItemStack itemStack, LivingEntity livingEntity, Level level)
    {

    }

    default boolean isShowFluidName()
    {
        return true;
    }

    default void addonTooltip(ItemStack itemStack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {

    }
}
