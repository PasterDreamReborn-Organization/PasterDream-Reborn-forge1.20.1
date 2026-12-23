package com.pasterdream.pasterdreammod.world.fluid.drinkablefluid._1000mb;

import com.pasterdream.pasterdreammod.world.fluid.PasterDreamBaseFluid;
import com.pasterdream.pasterdreammod.world.fluid.drinkablefluid.IDrinkableFluid;

public abstract class _1000mbFluid extends PasterDreamBaseFluid implements IDrinkableFluid
{
    @Override
    public int getSingleDrinkAmount()
    {
        return 1000;
    }
}
