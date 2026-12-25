package com.pasterdream.pasterdreammod.world.block.planet.dyedreamplanet;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.state.BlockState;

public class GoldenLeafLilyOfTheValleyBlock extends FlowerBlock
{
    public GoldenLeafLilyOfTheValleyBlock(Properties properties)
    {
        super(() -> MobEffects.MOVEMENT_SPEED, 100, properties);
    }

    // Forge 1.20.1 没有按方块公开设置易燃度/火势的 API，只能覆写
    @Override
    public int getFlammability(BlockState state, BlockGetter world, BlockPos pos, Direction face)
    {
        return 100;
    }

    @Override
    public int getFireSpreadSpeed(BlockState state, BlockGetter world, BlockPos pos, Direction face)
    {
        return 60;
    }
}
