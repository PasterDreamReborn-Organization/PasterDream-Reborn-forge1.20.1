package com.pasterdream.pasterdreammod.world.fluid.drinkablefluid;

import net.minecraft.world.food.FoodProperties;
import net.minecraftforge.fluids.ForgeFlowingFluid;

public class DrinkableForgeMilkFluid extends ForgeFlowingFluid.Source implements IDrinkableFluid
{
    public DrinkableForgeMilkFluid(Properties properties)
    {
        super(properties);
    }

    @Override
    public int getSingleDrinkAmount()
    {
        return 125;
    }

    @Override
    public int getSingleDrinkTicks()
    {
        return 24;
    }

    @Override
    public FoodProperties getFoodProperties()
    {
        return new FoodProperties.Builder().alwaysEat().build();
    }


}
