package com.pasterdream.pasterdreammod.client.renderer;

import com.mojang.datafixers.util.Pair;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import net.minecraft.client.model.ListModel;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.vehicle.Boat;

public class DyedreamBoatRenderer extends BoatRenderer {
    private final ResourceLocation texture;

    public DyedreamBoatRenderer(EntityRendererProvider.Context context, boolean chest) {
        super(context, chest);
        texture = ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID,
                "textures/entities/" + (chest ? "chest_boat" : "boat") + "/dyedream.png");
    }

    @Override
    public Pair<ResourceLocation, ListModel<Boat>> getModelWithLocation(Boat boat) {
        return Pair.of(texture, super.getModelWithLocation(boat).getSecond());
    }
}
