package com.pasterdream.pasterdreammod.world.item.functionitem;

import com.pasterdream.pasterdreammod.client.renderer.DyedreamChestItemRenderer;
import com.pasterdream.pasterdreammod.init.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

public class DyedreamChestItem extends BlockItem {
    public DyedreamChestItem() {
        super(ModBlocks.DYEDREAM_CHEST.get(), new Properties());
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(DyedreamChestItemRenderer.extensions());
    }
}
