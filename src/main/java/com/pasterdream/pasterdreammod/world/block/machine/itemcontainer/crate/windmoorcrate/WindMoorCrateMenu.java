package com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.windmoorcrate;

import com.pasterdream.pasterdreammod.init.ModMenus;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.CrateMenu;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.items.IItemHandler;

public class WindMoorCrateMenu extends CrateMenu<WindMoorCrateBlockEntity>
{
    public WindMoorCrateMenu(int id, Inventory inventory, WindMoorCrateBlockEntity blockEntity)
    {
        this(id, inventory, blockEntity, blockEntity.getItemHandler());
    }

    WindMoorCrateMenu(int id, Inventory inventory, WindMoorCrateBlockEntity blockEntity, IItemHandler handler)
    {
        super(ModMenus.WIND_MOOR_CRATE.get(), id, inventory, blockEntity, handler);
    }
}
