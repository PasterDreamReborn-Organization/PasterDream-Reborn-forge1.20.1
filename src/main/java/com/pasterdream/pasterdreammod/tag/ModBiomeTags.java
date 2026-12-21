package com.pasterdream.pasterdreammod.tag;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

public class ModBiomeTags
{
    public static final TagKey<Biome> DYEDREAM_WORLD_BIOME = create("dyedream_world_biome");
    public static final TagKey<Biome> LAMP_SHADOW_WORLD_BIOME = create("lamp_shadow_world_biome");
    public static final TagKey<Biome> WIND_JOURNEY_WORLD_BIOME = create("wind_journey_world_biome");

    public static final TagKey<Biome> CAN_WHITE_COROLLA_SPAWN_BIOME = create("can_white_corolla_spawn_biome");
    public static final TagKey<Biome> CAN_SOUL_ORE_SPAWN_BIOME = create("can_soul_ore_spawn_biome");
    public static final TagKey<Biome> CAN_FISHERMAN_HUT_SPAWN_BIOME = create("can_fisherman_hut_spawn_biome");
    public static final TagKey<Biome> CAN_FLOWER_FIELD_SPAWN_BIOME = create("can_flower_field_spawn_biome");
    public static final TagKey<Biome> CAN_SPAWN_IN_CRIMSON_FOREST = create("can_spawn_in_crimson_forest");
    public static final TagKey<Biome> CAN_REED_SPAWN_BIOMD = create("can_reed_spawn_biome");
    public static final TagKey<Biome> CAN_RYE_SPAWN_BIOME = create("can_rye_spawn_biome");
    public static final TagKey<Biome> CAN_COTTON_SPAWN_BIOME = create("can_cotton_spawn_biome");
    public static final TagKey<Biome> CAN_GOLDENROD_SPAWN_BIOME = create("can_goldenrod_spawn_biome");
    public static final TagKey<Biome> CAN_FOURLEAF_CLOVER_SPAWN_BIOME = create("can_fourleaf_clover_spawn_biome");
    public static final TagKey<Biome> CAN_OATS_SPAWN_BIOME = create("can_oats_spawn_biome");
    public static final TagKey<Biome> CAN_PEBBLE_SPAWN_BIOME = create("can_pebble_spawn_biome");

    public static final TagKey<Biome> DYEDREAM_FISHING_BIOME = create("dyedream_fishing_biomes");
    public static final TagKey<Biome> DYEDREAM_WORLD_LAND_BIOME = create("dyedream_world_land_biome");
    public static final TagKey<Biome> DYEDREAM_WORLD_OCEAN_BIOME = create("dyedream_world_ocean_biome");
    public static final TagKey<Biome> DYEDREAM_WORLD_SNOWY_BIOME = create("dyedream_world_snowy_biome");

    public static final TagKey<Biome> CAN_CAMPSITE_SPAWN_BIOME = create("can_campsite_spawn_biome");
    public static final TagKey<Biome> CAN_DESERT_FORTRESS_SPAWN_BIOME = create("can_desert_fortress_spawn_biome");
    public static final TagKey<Biome> CAN_GARDEN_DECRYPTION_NIPPY_EDELWEISS_SPAWN_BIOME = create("can_garden_decryption_nippy_edelweiss_spawn_biome");
    public static final TagKey<Biome> CAN_DYEDREAM_PAVILION_SNOWY_SPAWN_BIOME = create("can_dyedream_pavilion_snowy_spawn_biome");
    public static final TagKey<Biome> CAN_ECOSYSTEM_BUBBLE_SPAWN_BIOME = create("can_ecosystem_bubble_spawn_biome");
    public static final TagKey<Biome> CAN_DYEDREAM_PLAINS_SPAWN_BIOME = create("can_dyedream_plains_spawn_biome");
    public static final TagKey<Biome> CAN_PINKAGARIC_HOUSE_SPAWN_BIOME = create("can_pinkagaric_house_spawn_biome");

    public static final TagKey<Biome> SHADOW_MOB_SPAWN_BIOME = create("shadow_mob_spawn_biome");
    public static final TagKey<Biome> SHADOW_GHOST_SPAWN_BIOME = create("shadow_ghost_spawn_biome");
    public static final TagKey<Biome> SHADOW_NYLIUM_WASTES_SOAWB_BIOME = create("shadow_nylium_wastes_spawn_biome");
    public static final TagKey<Biome> SHADOW_FOREST_SPAWN_BIOME = create("shadow_forest_spawn_biome");
    public static final TagKey<Biome> SHADOW_RUINS_SPAWN_BIOME = create("shadow_ruins_spawn_biome");
    public static final TagKey<Biome> CAN_SHADOWNOTE_RUIN_SPAWN_BIOME = create("can_shadownote_ruin_spawn_biome");
    public static final TagKey<Biome> CAN_SHADOW_DUNGEON_SPAWN_BIOME = create("can_shadow_dungeon_spawn_biome");

    public static TagKey<Biome> create(String pName)
    {
        return TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, pName));
    }
}
