package com.pasterdream.pasterdreammod.world.entity;

import com.pasterdream.pasterdreammod.init.ModBlocks;
import com.pasterdream.pasterdreammod.init.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.vehicle.ChestBoat;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;

public class DyedreamChestBoat extends ChestBoat {
    public DyedreamChestBoat(EntityType<? extends DyedreamChestBoat> type, Level level) {
        super(type, level);
    }

    @Override
    public Item getDropItem() {
        return ModItems.DYEDREAM_CHEST_BOAT.get();
    }

    // 原版摔碎时直接取枚举中的木板，保留其摔落判定和木棍掉落。
    @Override
    public ItemEntity spawnAtLocation(ItemLike item) {
        return super.spawnAtLocation(item == getVariant().getPlanks() ? ModBlocks.DYEDREAM_PLANKS.get() : item);
    }
}
