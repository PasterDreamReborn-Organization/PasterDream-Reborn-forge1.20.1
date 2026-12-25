package com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.picnicbasket;

import com.pasterdream.pasterdreammod.init.ModMenus;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.CrateMenu;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.items.IItemHandler;

public class PicnicBasketMenu extends CrateMenu<PicnicBasketBlockEntity>
{
    public PicnicBasketMenu(int id, Inventory inventory, PicnicBasketBlockEntity blockEntity)
    {
        this(id, inventory, blockEntity, blockEntity.getItemHandler());
    }

    PicnicBasketMenu(int id, Inventory inventory, PicnicBasketBlockEntity blockEntity, IItemHandler handler)
    {
        super(ModMenus.PICNIC_BASKET.get(), id, inventory, blockEntity, handler);
    }
}
