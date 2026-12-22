package com.pasterdream.pasterdreammod.world.fluid.drinkablefluid._250mb;

import com.pasterdream.pasterdreammod.world.fluid.PasterDreamBaseFluid;
import com.pasterdream.pasterdreammod.world.fluid.drinkablefluid.IDrinkableFluid;

public abstract class _250mbFluid extends PasterDreamBaseFluid implements IDrinkableFluid
{
    @Override
    public int getSingleDrinkAmount()
    {
        return 250;
    }
}
