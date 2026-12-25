package com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.dyedreamchest;

import com.pasterdream.pasterdreammod.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class DyedreamChestBlock extends ChestBlock {
    public DyedreamChestBlock(Properties properties) {
        super(properties, ModBlockEntities.DYEDREAM_CHEST::get);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new DyedreamChestBlockEntity(pos, state);
    }
}
