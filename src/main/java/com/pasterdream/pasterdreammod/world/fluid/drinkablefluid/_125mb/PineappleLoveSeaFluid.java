package com.pasterdream.pasterdreammod.world.fluid.drinkablefluid._125mb;

import com.pasterdream.pasterdreammod.init.ModFluids;
import net.minecraft.world.food.FoodProperties;
import net.minecraftforge.fluids.FluidType;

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
}
