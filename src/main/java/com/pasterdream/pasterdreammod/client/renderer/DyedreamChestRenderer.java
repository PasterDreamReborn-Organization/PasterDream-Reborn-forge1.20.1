package com.pasterdream.pasterdreammod.client.renderer;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.dyedreamchest.DyedreamChestBlockEntity;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.ChestRenderer;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.properties.ChestType;

public class DyedreamChestRenderer extends ChestRenderer<DyedreamChestBlockEntity> {
    private static final Material SINGLE = material("dyedream");
    private static final Material LEFT = material("dyedream_left");
    private static final Material RIGHT = material("dyedream_right");
    public static final Material GOLD = material("dyedream_gold");
    public static final Material SILVER = material("dyedream_silver");

    public DyedreamChestRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    private static Material material(String name) {
        return new Material(Sheets.CHEST_SHEET, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "entity/chest/" + name));
    }

    @Override
    protected Material getMaterial(DyedreamChestBlockEntity chest, ChestType type) {
        return switch (type) {
            case LEFT -> LEFT;
            case RIGHT -> RIGHT;
            case SINGLE -> SINGLE;
        };
    }
}
