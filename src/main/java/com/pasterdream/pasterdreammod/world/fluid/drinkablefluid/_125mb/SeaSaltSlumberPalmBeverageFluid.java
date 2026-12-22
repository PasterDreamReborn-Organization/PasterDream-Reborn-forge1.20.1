package com.pasterdream.pasterdreammod.world.fluid.drinkablefluid._125mb;

import com.pasterdream.pasterdreammod.init.ModEffects;
import com.pasterdream.pasterdreammod.init.ModFluids;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraftforge.fluids.FluidType;

public class SeaSaltSlumberPalmBeverageFluid extends _125mbFluid
{
    @Override
    public FluidType getFluidType()
    {
        return ModFluids.SEA_SALT_SLUMBER_PALM_BEVERAGE_TYPE.get();
    }

    @Override
    public FoodProperties getFoodProperties()
    {
        return new FoodProperties.Builder().effect(() -> new MobEffectInstance(ModEffects.COOK.get(), 600, 0), 1.0f).nutrition(3).saturationMod(0.5f).alwaysEat().build();
    }
}
