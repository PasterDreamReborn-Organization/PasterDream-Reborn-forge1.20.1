package com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.picnicbasket;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModBlockEntities;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.CrateBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;

public class PicnicBasketBlockEntity extends CrateBlockEntity
{
    public PicnicBasketBlockEntity(BlockPos pos, BlockState state)
    {
        super(ModBlockEntities.PICNIC_BASKET.get(), pos, state, "block." + PasterDreamMod.MOD_ID + ".picnic_basket");
    }

    @Override
    protected AbstractContainerMenu createCrateMenu(int id, Inventory inv, IItemHandler handler)
    {
        return new PicnicBasketMenu(id, inv, this, handler);
    }
}
