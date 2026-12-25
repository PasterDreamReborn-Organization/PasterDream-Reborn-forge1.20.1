package com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate;

import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.ItemContainerBlock;
import net.minecraft.core.BlockPos;
import net.minecraftforge.event.level.ChunkWatchEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

@Mod.EventBusSubscriber(modid = PasterDreamMod.MOD_ID)
public abstract class CrateBlock extends ItemContainerBlock
{
    @SubscribeEvent
    public static void onWatch(ChunkWatchEvent.Watch event)
    {
        for (var entity : event.getChunk().getBlockEntities().values())
        {
            if (entity instanceof CrateBlockEntity crate) crate.syncAppearance(event.getPlayer());
        }
    }

    public CrateBlock(Properties properties)
    {
        super(properties);
    }

    public abstract VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context);
}
