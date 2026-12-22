package com.pasterdream.pasterdreammod.world.fluid.drinkablefluid;

import com.pasterdream.pasterdreammod.init.ModBlocks;
import com.pasterdream.pasterdreammod.init.ModFluids;
import com.pasterdream.pasterdreammod.init.ModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;

public abstract class MeltDreamLiquidFluid extends ForgeFlowingFluid
{
    public static final ForgeFlowingFluid.Properties PROPERTIES = (new ForgeFlowingFluid.Properties(ModFluids.MELT_DREAM_LIQUID_TYPE, ModFluids.MELT_DREAM_LIQUID, ModFluids.FLOWING_MELT_DREAM_LIQUID)).explosionResistance(100.0F).tickRate(3).bucket(ModItems.MELT_DREAM_LIQUID_BUCKET).block(() -> (LiquidBlock) ModBlocks.MELTDREAM_LIQUID.get());

    private MeltDreamLiquidFluid()
    {
        super(PROPERTIES);
    }

    public static class Source extends MeltDreamLiquidFluid implements IDrinkableFluid
    {
        public int getAmount(FluidState state)
        {
            return 8;
        }

        public boolean isSource(FluidState state)
        {
            return true;
        }

        @Override
        public int getSingleDrinkAmount()
        {
            return 1000;
        }

        @Override
        public FoodProperties getFoodProperties()
        {
            return new FoodProperties.Builder().alwaysEat().build();
        }

        @Override
        public double meltDreamEnergyAdd()
        {
            return 25;
        }

        public static CompoundTag getHaveThisFluidItemNBT(int amount)
        {
            CompoundTag Fluid = new CompoundTag();
            Fluid.putInt("Amount", amount);
            Fluid.putString("FluidName", "pasterdream:melt_dream_liquid");
            return Fluid;
        }
    }

    public static class Flowing extends MeltDreamLiquidFluid
    {
        protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder)
        {
            super.createFluidStateDefinition(builder);
            builder.add(LEVEL);
        }

        public int getAmount(FluidState state)
        {
            return state.getValue(LEVEL);
        }

        public boolean isSource(FluidState state)
        {
            return false;
        }
    }

    @Override
    public FluidType getFluidType()
    {
        return ModFluids.MELT_DREAM_LIQUID_TYPE.get();
    }
}
