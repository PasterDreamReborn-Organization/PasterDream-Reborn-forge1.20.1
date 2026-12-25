package com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.shadowchest;

import com.pasterdream.pasterdreammod.init.ModMenus;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.CrateMenu;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.items.IItemHandler;

public class ShadowChestMenu extends CrateMenu<ShadowChestBlockEntity>
{
    public ShadowChestMenu(int id, Inventory inventory, ShadowChestBlockEntity blockEntity)
    {
        this(id, inventory, blockEntity, blockEntity.getItemHandler());
    }

    ShadowChestMenu(int id, Inventory inventory, ShadowChestBlockEntity blockEntity, IItemHandler handler)
    {
        super(ModMenus.SHADOW_CHEST.get(), id, inventory, blockEntity, handler);
    }
}
