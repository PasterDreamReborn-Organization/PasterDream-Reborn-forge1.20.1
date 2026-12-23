package com.pasterdream.pasterdreammod.world.fluid.drinkablefluid._125mb;

import com.pasterdream.pasterdreammod.world.fluid.PasterDreamBaseFluid;
import com.pasterdream.pasterdreammod.world.fluid.drinkablefluid.IDrinkableFluid;

public abstract class _125mbFluid extends PasterDreamBaseFluid implements IDrinkableFluid
{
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
}
