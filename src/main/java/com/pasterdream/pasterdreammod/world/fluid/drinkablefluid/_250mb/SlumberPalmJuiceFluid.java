package com.pasterdream.pasterdreammod.world.fluid.drinkablefluid._250mb;

import com.pasterdream.pasterdreammod.init.ModFluids;
import net.minecraft.world.food.FoodProperties;
import net.minecraftforge.fluids.FluidType;

public class SlumberPalmJuiceFluid extends _250mbFluid
{
    @Override
    public FluidType getFluidType()
    {
        return ModFluids.SLUMBER_PALM_JUICE_TYPE.get();
    }

    @Override
    public FoodProperties getFoodProperties()
    {
        return new FoodProperties.Builder().nutrition(3).saturationMod(0.5f).alwaysEat().build();
    }
}
