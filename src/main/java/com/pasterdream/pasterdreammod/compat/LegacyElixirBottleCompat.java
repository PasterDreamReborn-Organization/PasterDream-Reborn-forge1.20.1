package com.pasterdream.pasterdreammod.compat;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;

import java.util.Map;

/** 原模组和重置版 #1413 前的独立灵药瓶。旧物品 ID 同时标识了瓶内流体。 */
public final class LegacyElixirBottleCompat {

    private static final Map<String, String> FLUIDS = Map.of(
            "pasterdream:meltdream_elixir_bottle", "pasterdream:melt_dream_liquid",
            "pasterdream:elixir_bottle_of_melt_dream", "pasterdream:melt_dream_liquid",
            "pasterdream:rage_elixir_0", "pasterdream:rage_elixir",
            "pasterdream:elixir_bottle_of_rage_elixir", "pasterdream:rage_elixir");

    private LegacyElixirBottleCompat() {
    }

    static boolean isLegacyBottle(ResourceLocation id) {
        return FLUIDS.containsKey(id.toString());
    }

    /** 仅复制命中的旧栈，保留数量、自定义名、ForgeCaps 和已有流体数据。 */
    public static CompoundTag migrate(CompoundTag stack) {
        String fluidName = FLUIDS.get(stack.getString("id"));
        if (fluidName == null) {
            return stack;
        }

        CompoundTag migrated = stack.copy();
        migrated.putString("id", "pasterdream:elixir_bottle");
        CompoundTag tag = migrated.getCompound("tag");
        if (!tag.contains("Fluid", Tag.TAG_COMPOUND)) {
            CompoundTag fluid = new CompoundTag();
            fluid.putString("FluidName", fluidName);
            fluid.putInt("Amount", 1000);
            tag.put("Fluid", fluid);
            migrated.put("tag", tag);
        }
        return migrated;
    }
}
