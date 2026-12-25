package com.pasterdream.pasterdreammod.world.block.natureblock;

import com.pasterdream.pasterdreammod.init.ModParticleTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TorchBlock;
import net.minecraft.world.level.block.WallTorchBlock;
import net.minecraft.world.level.block.state.BlockState;

public class LumenTorchBlock extends TorchBlock {
    public LumenTorchBlock(Properties properties) {
        // 方块注册时自定义粒子尚未就绪，两个形态均在 animateTick 里延迟取用。
        super(properties, ParticleTypes.END_ROD);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        spark(level, pos, random, 0.5, 11.0 / 16, 0.5);
    }

    private static void spark(Level level, BlockPos pos, RandomSource random, double x, double y, double z) {
        level.addParticle(ModParticleTypes.LUMEN_SPARK_PARTICLE.get(),
                pos.getX() + x + random.triangle(0, 0.065), pos.getY() + y, pos.getZ() + z + random.triangle(0, 0.065),
                random.triangle(0, 0.006), 0.012 + random.nextDouble() * 0.008, random.triangle(0, 0.006));
    }

    public static class Wall extends WallTorchBlock {
        public Wall(Properties properties) {
            super(properties, ParticleTypes.END_ROD);
        }

        @Override
        public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
            Direction facing = state.getValue(FACING);
            // 原版贴墙模板绕墙面高 3.5 像素处旋转 22.5°，球顶距墙约 4.2 像素。
            spark(level, pos, random, 0.5 - facing.getStepX() * 3.8 / 16, 13.66 / 16,
                    0.5 - facing.getStepZ() * 3.8 / 16);
        }
    }
}
