package com.pasterdream.pasterdreammod.world.fluid.drinkablefluid._125mb;

import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.init.ModFluids;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidType;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class DreamJuiceFluid extends _125mbFluid
{
    @Override
    public FluidType getFluidType()
    {
        return ModFluids.DREAM_JUICE_TYPE.get();
    }

    @Override
    public boolean isCanDrink(LivingEntity livingEntity, FluidStack fluidStack)
    {
        return fluidStack.getAmount() >= 125;
    }

    @Override
    public FoodProperties getFoodProperties()
    {
        return new FoodProperties.Builder().alwaysEat().build();
    }

    @Override
    public void onDrinkSuccess(ItemStack itemStack, LivingEntity livingEntity, Level level)
    {
        livingEntity.getPersistentData().putBoolean("pasterdream:dream_juice_drank", true);
        if (!level.isClientSide())
        {
            livingEntity.addEffect(new MobEffectInstance(ModEffects.DREAM_WISH.get(), 1800, 0));
        }
    }

    @Override
    public void onDrinkFail(ItemStack itemStack, LivingEntity livingEntity, Level level)
    {
        if(!level.isClientSide() && livingEntity instanceof Player player)
        {
            player.displayClientMessage(Component.translatable("fluid.pasterdream.流体不足，需要").append("125mB"), false);
        }
    }

    @Override
    public void addonTooltip(ItemStack itemStack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("tooltip.pasterdreammod.glass_jar_of_dream_juice"));
    }
}
