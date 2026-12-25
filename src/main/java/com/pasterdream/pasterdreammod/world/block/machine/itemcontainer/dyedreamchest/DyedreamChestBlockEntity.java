package com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.dyedreamchest;

import com.pasterdream.pasterdreammod.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class DyedreamChestBlockEntity extends ChestBlockEntity {
    public static final String LOOTR_MARKER = "pasterdream:dyedream_chest";

    public DyedreamChestBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.DYEDREAM_CHEST.get(), pos, state);
    }

    @Override
    protected Component getDefaultName() {
        return getBlockState().getBlock().getName();
    }

    // Lootr 1.20 的 TileTicker 转换容器时会合并旧方块实体的 ForgeData。
    @Override
    public CompoundTag getPersistentData() {
        CompoundTag data = super.getPersistentData();
        data.putBoolean(LOOTR_MARKER, true);
        return data;
    }
}
