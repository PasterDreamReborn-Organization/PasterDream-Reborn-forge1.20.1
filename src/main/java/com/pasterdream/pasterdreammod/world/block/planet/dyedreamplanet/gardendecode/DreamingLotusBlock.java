package com.pasterdream.pasterdreammod.world.block.planet.dyedreamplanet.gardendecode;

import com.pasterdream.pasterdreammod.Config;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModBlocks;
import com.pasterdream.pasterdreammod.init.ModParticleTypes;
import com.pasterdream.pasterdreammod.init.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class DreamingLotusBlock extends DoublePlantBlock implements BonemealableBlock
{
    private static final ResourceKey<Level> DYEDREAM_WORLD = ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_world"));

    private static final GenericPattern[] PATTERN =
    {
        new GenericPattern(-2, 0, -2, ModBlocks.DYEDREAM_LILY_OF_THE_VALLEY),
        new GenericPattern(+2, 0, -2, ModBlocks.CLOUD_CROP),
        new GenericPattern(+2, 0, +2, ModBlocks.PINK_MUSHROOM),
        new GenericPattern(-2, 0, +2, ModBlocks.LIGHT_BALL_CROP),
        new GenericPattern(+2, 0,  0, ModBlocks.STEM_GRASS),
        new GenericPattern(-2, 0,  0, ModBlocks.STEM_GRASS),
        new GenericPattern(0, 0, +2, ModBlocks.STEM_GRASS),
        new GenericPattern(0, 0, -2, ModBlocks.STEM_GRASS)
    };

    private static final GenericPattern[] DESK =
    {
        new GenericPattern(0, -3, 0, ModBlocks.DYEDREAM_DESK)
    };

    public DreamingLotusBlock(Properties properties) {
        super(properties);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        Vec3 offset = state.getOffset(world, pos);
        return box(2, 0, 2, 14, 16, 14).move(offset.x, offset.y, offset.z);
    }

    @Override
    public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player,
                                  InteractionHand hand, BlockHitResult hit) {
        // 点击上半部分时，转换到下半部分的坐标
        BlockPos bottomPos = state.getValue(HALF) == DoubleBlockHalf.UPPER ? pos.below() : pos;
        if (tryConvert(world, bottomPos)) {
            return InteractionResult.sidedSuccess(world.isClientSide);
        }
        // 转化未触发时返回 PASS，让手持物品（如骨粉）继续处理本次交互
        return InteractionResult.PASS;
    }

    private static boolean tryConvert(Level level, BlockPos blockPosition)
    {
        if(level.dimension() == DYEDREAM_WORLD && matchesPattern(level, blockPosition))
        {
            //破坏原材料
            for (GenericPattern pattern : PATTERN)
            {
                level.destroyBlock(blockPosition.offset(new Vec3i(pattern.dx(), pattern.dy(), pattern.dz())), false);
            }

            //根据配置决定是否破坏书桌
            if (Config.destroyDeskOnDreamingLotusConversion)
            {
                for(GenericPattern desk : DESK)
                {
                    level.destroyBlock(blockPosition.offset(new Vec3i(desk.dx(), desk.dy(), desk.dz())), false);
                }
            }

            //粒子效果
            if (level instanceof ServerLevel serverLevel)
            {
                serverLevel.sendParticles(ModParticleTypes.CRACK_0_PARTICLE.get(), blockPosition.getX() + 0.5, blockPosition.getY() + 1, blockPosition.getZ() + 0.5, 32, 0.5, 1, 0.5, 0.05);
                serverLevel.sendParticles(ModParticleTypes.DUST_0_PARTICLE.get(), blockPosition.getX() + 0.5, blockPosition.getY() + 1, blockPosition.getZ() + 0.5, 128, 2, 2, 2, 0.1);
            }

            //音效
            level.playSound(null, blockPosition, ModSounds.AWAKE.get(), SoundSource.BLOCKS, 1, 1);

            //替换为迷梦冶梦莲
            LevelChunk chunk = level.getChunkAt(blockPosition);
            BlockState LOWER_DREAMING_LOTUS = ModBlocks.DREAMING_LOTUS.get().defaultBlockState().setValue(HALF, DoubleBlockHalf.LOWER);
            BlockState UPPER_DREAMING_LOTUS = ModBlocks.DREAMING_LOTUS.get().defaultBlockState().setValue(HALF, DoubleBlockHalf.UPPER);
            BlockState LOWER_MISTY_DREAMING_LOTUS = ModBlocks.MISTY_DREAMING_LOTUS.get().defaultBlockState().setValue(HALF, DoubleBlockHalf.LOWER);
            BlockState UPPER_MISTY_DREAMING_LOTUS = ModBlocks.MISTY_DREAMING_LOTUS.get().defaultBlockState().setValue(HALF, DoubleBlockHalf.UPPER);
            chunk.setBlockState(blockPosition, LOWER_MISTY_DREAMING_LOTUS, false);
            chunk.setBlockState(blockPosition.above(), UPPER_MISTY_DREAMING_LOTUS, false);
            chunk.setUnsaved(true);
            level.sendBlockUpdated(blockPosition, LOWER_DREAMING_LOTUS, LOWER_MISTY_DREAMING_LOTUS, 2);
            level.sendBlockUpdated(blockPosition.above(), UPPER_DREAMING_LOTUS, UPPER_MISTY_DREAMING_LOTUS, 2);

            return true;
        }
            else
            {
                return false;
            }
    }

    private static boolean matchesPattern(Level level, BlockPos blockPosition)
    {
        for (GenericPattern pattern : PATTERN)
        {
            if (!level.getBlockState(blockPosition.offset(new Vec3i(pattern.dx(), pattern.dy(), pattern.dz()))).is(pattern.block().get()))
            {
                return false;
            }
        }

        for (GenericPattern desk : DESK)
        {
            if (!level.getBlockState(blockPosition.offset(new Vec3i(desk.dx(), desk.dy(), desk.dz()))).is(desk.block().get()))
            {
                return false;
            }
        }
        return true;
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos blockPosition, Block block, BlockPos fromPosition, boolean isMoving)
    {
        super.neighborChanged(state, level, blockPosition, block, fromPosition, isMoving);

        if (!level.isClientSide && level.hasNeighborSignal(blockPosition))
        {
            tryConvert(level, blockPosition);
        }
    }

    // ---- BonemealableBlock ----

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, boolean isClient) {
        return true;
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        popResource(level, pos, new ItemStack(this));
    }
}
