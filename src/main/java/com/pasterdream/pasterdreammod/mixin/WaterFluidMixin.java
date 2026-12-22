package com.pasterdream.pasterdreammod.mixin;

import com.pasterdream.pasterdreammod.world.fluid.drinkablefluid.IDrinkableFluid;
import net.minecraft.world.level.material.WaterFluid;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(WaterFluid.Source.class)
public class WaterFluidMixin implements IDrinkableFluid
{
    @Override
    public int getSingleDrinkAmount()
    {
        return 125;
    }
}
