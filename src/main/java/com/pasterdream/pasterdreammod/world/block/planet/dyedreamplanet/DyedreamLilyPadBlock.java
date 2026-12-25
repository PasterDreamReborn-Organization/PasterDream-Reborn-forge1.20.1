package com.pasterdream.pasterdreammod.world.block.planet.dyedreamplanet;

import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class DyedreamLilyPadBlock extends FlowerBlock {
    public DyedreamLilyPadBlock() {
        super(() -> MobEffects.WATER_BREATHING, 100,
                BlockBehaviour.Properties.of()
                        .mapColor(MapColor.COLOR_PINK)
                        .sound(SoundType.LILY_PAD)
                        .instabreak()
                        .noCollission()
                        .offsetType(BlockBehaviour.OffsetType.XZ)
                        .pushReaction(PushReaction.DESTROY));
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        Vec3 offset = state.getOffset(world, pos);
        return box(1, 0, 1, 15, 1, 15).move(offset.x, offset.y, offset.z);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return mayPlaceOn(level.getBlockState(pos.below()), level, pos.below());
    }

    @Override
    public boolean mayPlaceOn(BlockState groundState, BlockGetter level, BlockPos pos) {
        FluidState fluidBelow = level.getFluidState(pos);
        FluidState fluidAbove = level.getFluidState(pos.above());
        return fluidBelow.getType() == Fluids.WATER && fluidBelow.isSource()
                && fluidAbove.getType() == Fluids.EMPTY;
    }
}
