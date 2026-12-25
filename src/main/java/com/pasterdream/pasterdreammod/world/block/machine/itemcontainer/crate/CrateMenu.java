package com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate;

import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.ItemContainerMenu;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraft.world.inventory.Slot;

public abstract class CrateMenu<T extends CrateBlockEntity> extends ItemContainerMenu<T>
{
    public CrateMenu(MenuType<?> type, int id, Inventory playerInventory, T blockEntity, IItemHandler handler)
    {
        super(type, id, playerInventory, blockEntity, handler);
    }

    public int getPlayerInventoryX()
    {
        return 5;
    }

    public int getPlayerInventoryY()
    {
        return 111;
    }

    public void addContainerSlot(IItemHandler handler)
    {
        for(int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 5; j++)
            {
                int index = i * 5 + j;
                int x = 40 + j * 18;
                int y = 20 + i * 18;
                // 原版 Slot 会将原地堆叠变更同步到 Lootr 的 SavedData。
                addSlot(handler instanceof InvWrapper wrapper
                        ? new Slot(wrapper.getInv(), index, x, y)
                        : new SlotItemHandler(handler, index, x, y));
            }
        }
    }

    public int getContainerSlotCount()
    {
        return 15;
    }
}
