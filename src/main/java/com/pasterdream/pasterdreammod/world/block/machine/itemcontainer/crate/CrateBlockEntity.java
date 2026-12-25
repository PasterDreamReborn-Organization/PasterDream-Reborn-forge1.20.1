package com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate;

import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.ItemContainerBlockEntity;
import com.pasterdream.pasterdreammod.compat.lootr.LootrCrateCompat;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.InvWrapper;

import java.util.UUID;

public abstract class CrateBlockEntity extends ItemContainerBlockEntity implements Container
{
    public CrateBlockEntity(BlockEntityType<?> type, BlockPos blockPosition, BlockState state, String nameKey)
    {
        super(type, blockPosition, state, nameKey);
    }

    @Override
    public int setItemStackHandlerSize()
    {
        return 15;
    }

    private static final String LOOTR_ID = "PasterDreamLootrId";
    private UUID lootId;
    private boolean personal;
    private boolean opened;

    public boolean isPersonal()
    {
        if (level == null || level.isClientSide) return personal;
        return lootTable != null && ModList.get().isLoaded("lootr")
                && (lootId != null || LootrCrateCompat.eligible(level, lootTable));
    }

    public boolean isOpened()
    {
        return opened;
    }

    @Override
    public void unpackLootTable(Player player)
    {
        if (!isPersonal()) super.unpackLootTable(player);
    }

    @Override
    public final AbstractContainerMenu createMenu(int id, Inventory inventory, Player player)
    {
        if (!isPersonal()) return createCrateMenu(id, inventory, getItemHandler());
        if (!(player instanceof ServerPlayer serverPlayer) || player.isSpectator()) return null;
        if (lootId == null)
        {
            lootId = UUID.randomUUID();
            setChanged();
        }
        Container contents = LootrCrateCompat.open(this, serverPlayer, lootId, lootTable, lootTableSeed);
        return contents == null ? null : createCrateMenu(id, inventory, new InvWrapper(contents));
    }

    protected abstract AbstractContainerMenu createCrateMenu(int id, Inventory inventory, IItemHandler handler);

    @Override
    public void load(CompoundTag tag)
    {
        super.load(tag);
        lootId = tag.hasUUID(LOOTR_ID) ? tag.getUUID(LOOTR_ID) : null;
    }

    @Override
    public void saveAdditional(CompoundTag tag)
    {
        super.saveAdditional(tag);
        if (lootId != null && lootTable != null && (!ModList.get().isLoaded("lootr") || !LootrCrateCompat.savingStructure()))
        {
            tag.putUUID(LOOTR_ID, lootId);
        }
    }

    @Override
    public void setLootTable(ResourceLocation table, long seed)
    {
        lootId = null;
        super.setLootTable(table, seed);
    }

    // 区块同步只发送外观标记，个人开启状态在追踪区块和开箱时单独发送。
    @Override
    public CompoundTag getUpdateTag()
    {
        CompoundTag tag = new CompoundTag();
        if (isPersonal()) tag.putBoolean("Personal", true);
        return tag;
    }

    @Override
    public void handleUpdateTag(CompoundTag tag)
    {
        personal = tag.getBoolean("Personal");
        opened = tag.getBoolean("Opened");
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket()
    {
        return lootId == null ? ClientboundBlockEntityDataPacket.create(this) : null;
    }

    @Override
    public void onDataPacket(Connection connection, ClientboundBlockEntityDataPacket packet)
    {
        if (packet.getTag() != null) handleUpdateTag(packet.getTag());
    }

    public void syncAppearance(ServerPlayer player)
    {
        if (lootId == null || !isPersonal()) return;
        CompoundTag tag = getUpdateTag();
        tag.putBoolean("Opened", LootrCrateCompat.hasInventory(this, player, lootId));
        player.connection.send(ClientboundBlockEntityDataPacket.create(this, ignored -> tag));
    }

    // Lootr 从 Container 读取存档容量。自动化只能接触普通容器的本地库存。
    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side)
    {
        if (cap == ForgeCapabilities.ITEM_HANDLER && isPersonal()) return LazyOptional.empty();
        return super.getCapability(cap, side);
    }

    @Override
    public int getContainerSize()
    {
        return setItemStackHandlerSize();
    }

    @Override
    public boolean isEmpty()
    {
        for (int i = 0; i < getContainerSize(); i++)
        {
            if (!getItem(i).isEmpty()) return false;
        }
        return true;
    }

    @Override
    public ItemStack getItem(int index)
    {
        return isPersonal() ? ItemStack.EMPTY : getItemHandler().getStackInSlot(index);
    }

    @Override
    public ItemStack removeItem(int index, int count)
    {
        if (isPersonal()) return ItemStack.EMPTY;
        ItemStack stack = getItemHandler().extractItem(index, count, false);
        if (!stack.isEmpty()) setChanged();
        return stack;
    }

    @Override
    public ItemStack removeItemNoUpdate(int index)
    {
        ItemStack stack = getItem(index);
        if (!stack.isEmpty()) getItemHandler().setStackInSlot(index, ItemStack.EMPTY);
        return stack;
    }

    @Override
    public boolean canPlaceItem(int index, ItemStack stack)
    {
        return !isPersonal();
    }

    @Override
    public void setItem(int index, ItemStack stack)
    {
        if (isPersonal()) return;
        getItemHandler().setStackInSlot(index, stack);
        setChanged();
    }

    @Override
    public void clearContent()
    {
        for (int i = 0; i < getContainerSize(); i++) setItem(i, ItemStack.EMPTY);
    }

    @Override
    public boolean stillValid(Player player)
    {
        return Container.stillValidBlockEntity(this, player);
    }
}
