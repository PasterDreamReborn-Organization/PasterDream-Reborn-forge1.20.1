package com.pasterdream.pasterdreammod.world.block.machine.dreamcauldron;

import com.pasterdream.pasterdreammod.Config;
import com.pasterdream.pasterdreammod.helper.multiblockproperties.voxelshapecalculator.VoxelShapeCalculator;
import com.pasterdream.pasterdreammod.init.ModNetwork;
import com.pasterdream.pasterdreammod.network.DreamCauldronMessagePacket;
import com.pasterdream.pasterdreammod.world.block.machine.dreamcauldron.potion.CauldronPotionModule;
import com.pasterdream.pasterdreammod.world.block.blockhelper.horizontaldirectionalblock.blockentity.HorizontalDirectionalGeckolibBaseEntityBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;

import java.util.List;

import static net.minecraft.world.Containers.dropItemStack;

public class DreamCauldronBlock extends HorizontalDirectionalGeckolibBaseEntityBlock
{
    public static final BooleanProperty POWERED = BooleanProperty.create("powered");
    public static List<VoxelShape> ListVoxelShape = VoxelShapeCalculator.calculateAllDirectionVoxelShapeFromEastVoxelShape(-5 / 16.0, 0, -7 / 16.0, 21 / 16.0, 14 / 16.0, 23 / 16.0);

    public DreamCauldronBlock(Properties properties)
    {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(POWERED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        super.createBlockStateDefinition(builder);
        builder.add(POWERED);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos blockPosition, BlockState blockState)
    {
        return new DreamCauldronBlockEntity(blockPosition, blockState);
    }
    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context)
    {
        Direction facing = state.getValue(FACING);
        return switch (facing)
        {
            case EAST  -> ListVoxelShape.get(0);
            case SOUTH -> ListVoxelShape.get(1);
            case WEST  -> ListVoxelShape.get(2);
            case NORTH -> ListVoxelShape.get(3);
            default -> box(0, 0, 0, 16, 16, 16);
        };
    }

    @Override
    public InteractionResult use(BlockState blockState, Level level, BlockPos blockPosition, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult)
    {
        if (!level.isClientSide)
        {
            BlockEntity blockEntity = level.getBlockEntity(blockPosition);
            if (blockEntity instanceof DreamCauldronBlockEntity dreamCauldron)
            {
                // 法术工厂装瓶：手持空灵药瓶右键釜 → 将输出槽成品药水灌入灵药瓶；其余情况打开釜界面
                if (Config.dreamCauldronPotionEnabled)
                {
                    CauldronPotionModule.ActionResult result =
                            CauldronPotionModule.tryBottle(dreamCauldron, player, interactionHand);
                    if (result.outcome() == CauldronPotionModule.Outcome.HANDLED)
                    {
                        if (result.message() != null && player instanceof ServerPlayer serverPlayer)
                        {
                            ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                                    new DreamCauldronMessagePacket(result.message()));
                        }
                        return InteractionResult.SUCCESS;
                    }
                }

                NetworkHooks.openScreen((ServerPlayer) player, dreamCauldron, buf -> buf.writeBlockPos(blockPosition));
                level.playSound(null, blockPosition, SoundEvents.BREWING_STAND_BREW, SoundSource.BLOCKS, 1.0f, 1.0f);
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type)
    {
        return null;
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston)
    {
        if (!state.is(newState.getBlock()))
        {
            BlockEntity blockEntity = level.getBlockEntity(pos);
            if (blockEntity instanceof DreamCauldronBlockEntity dreamCauldron)
            {
                for(int i = 0; i < 4; i++)
                {
                    dropItemStack(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, dreamCauldron.getItemHandler().getStackInSlot(i));
                }

                level.updateNeighbourForOutputSignal(pos, this);
            }
            super.onRemove(state, level, pos, newState, movedByPiston);
        }
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos blockPosition, Block block, BlockPos fromPosition, boolean isMoving)
    {
        super.neighborChanged(state, level, blockPosition, block, fromPosition, isMoving);

        if (!level.isClientSide)
        {
            boolean wasPowered = state.getValue(POWERED);
            boolean powered = level.hasNeighborSignal(blockPosition);

            if (!wasPowered && powered)
            {
                BlockEntity blockEntity = level.getBlockEntity(blockPosition);
                if (blockEntity instanceof DreamCauldronBlockEntity cauldron)
                {
                    cauldron.craft(null);
                }
            }

            if (wasPowered != powered)
            {
                level.setBlock(blockPosition, state.setValue(POWERED, powered), 2);
            }
        }
    }
}
