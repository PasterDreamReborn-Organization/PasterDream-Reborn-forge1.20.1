package com.pasterdream.pasterdreammod.worldgen;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModBlocks;
import com.pasterdream.pasterdreammod.init.ModFeatures;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.levelgen.GeodeBlockSettings;
import net.minecraft.world.level.levelgen.GeodeCrackSettings;
import net.minecraft.world.level.levelgen.GeodeLayerSettings;
import net.minecraft.world.level.levelgen.feature.HugeFungusConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import com.pasterdream.pasterdreammod.worldgen.feature.foliageplacers.DreamFoliagePlacer;
import com.pasterdream.pasterdreammod.worldgen.feature.SlumberPalmTreeConfiguration;
import com.pasterdream.pasterdreammod.worldgen.feature.WindJourneyWaterPoolConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.AcaciaFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.MegaJungleFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.SpruceFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.LakeFeature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RuleBasedBlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.MegaJungleTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import com.pasterdream.pasterdreammod.worldgen.feature.LightBallTreeDecorator;
import com.pasterdream.pasterdreammod.worldgen.feature.WindMoorDroopingDecorator;
import com.pasterdream.pasterdreammod.worldgen.feature.PinkShroomlightTreeDecorator;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import com.pasterdream.pasterdreammod.world.block.blockhelper.cropblock.PasterDreamCropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.NoiseProvider;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import net.minecraft.util.random.SimpleWeightedRandomList;

import java.util.List;

public class ModConfiguredFeatures {

    // ===== 染梦世界 =====
    // 染梦树
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_TREE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_tree"));
    // 染梦树 — 寒冷群系云杉形态变体
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_TREE_COLD_SPRUCE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_tree_cold_spruce"));
    // 眠椰树 — 双螺旋树干 + 焦点椭圆树冠（自定义 SlumberPalmTreeFeature）
    public static final ResourceKey<ConfiguredFeature<?, ?>> SLUMBER_PALM_TREE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "slumber_palm_tree"));
    // 小型风泊树 — 风泊树苗生长（金合欢树干/树冠塑形器 + WindMoorDroopingDecorator）
    public static final ResourceKey<ConfiguredFeature<?, ?>> SMALL_WIND_MOOR_TREE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "small_wind_moor_tree"));
    // 粉顶菌巨树 (丛林树形态, 2×2)
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINK_MUSHROOM_TREE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "pink_mushroom_tree"));
    // 粉顶菌巨菇 (红蘑菇形态, 单株)
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINK_HUGE_MUSHROOM =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "pink_huge_mushroom"));
    // 染梦冰柱
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_ICE_PILLAR =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_ice_pillar"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_PACKED_ICE_PILLAR =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_packed_ice_pillar"));
    // 雪块底水池 — 原作 ground_feature_dyedream_1
    public static final ResourceKey<ConfiguredFeature<?, ?>> SNOWY_WATER_POOL =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "snowy_water_pool"));
    // ===== 团块 =====
    // 冰晶石团块
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_ICE_STONE_BLOBS =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_ice_stone_blobs"));
    // 方解石尖锥 — 原作 stone_pillar_0 / stone_pillar_1 结构, 使用自定义 CalciteSpikeFeature
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_SPIKE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_spike"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_CONE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_cone"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_CONE_CLUSTER =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_cone_cluster"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> LUSH_CAVE_SHROOM_BLOCK_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "lush_cave_shroom_block_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> LUSH_CAVE_MUSHROOM =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "lush_cave_mushroom"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> SMALL_PINK_MUSHROOM =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "small_pink_mushroom"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINK_MUSHROOM_CURTAIN =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "pink_mushroom_curtain"));
    // 方解石尖锥（海洋变体）— 原作 stone_pillar_0/1 NBT 结构放置，浮于海面
    public static final ResourceKey<ConfiguredFeature<?, ?>> STONE_PILLAR_OCEAN =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "stone_pillar_ocean"));
    // 方解石团块 — 原作 ground_feature_dyedream_15
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_BOULDER =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_boulder"));
    // 染梦冰团块
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_ICE_BLOBS =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_ice_blobs"));
    // 染梦浮冰团块
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_PACKED_ICE_BLOBS =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_packed_ice_blobs"));
    // 原版冰团块
    public static final ResourceKey<ConfiguredFeature<?, ?>> VANILLA_ICE_BLOBS =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "vanilla_ice_blobs"));
    // 原版浮冰团块
    public static final ResourceKey<ConfiguredFeature<?, ?>> VANILLA_PACKED_ICE_BLOBS =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "vanilla_packed_ice_blobs"));

    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_MOSS_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_moss_patch"));
    // 染梦藤蔓
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_VINE_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_vine_patch"));
    // ===== 云团柱 =====
    public static final ResourceKey<ConfiguredFeature<?, ?>> CLOUD_PILLAR_SMALL = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "cloud_pillar_small"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> CLOUD_PILLAR_LARGE = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "cloud_pillar_large"));
    // ===== 水下装饰 =====
    public static final ResourceKey<ConfiguredFeature<?, ?>> CORAL_TREE_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "coral_tree_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> CORAL_CLAW_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "coral_claw_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> CORAL_MUSHROOM_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "coral_mushroom_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> SEA_PICKLE_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "sea_pickle_patch"));
    // 染梦海草 — 原作 ground_feature_dyedream_5
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_SEAGRASS_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_seagrass_patch"));
    // 河流粘土 — 镜像原版 minecraft:disk_clay（替换染梦泥土/染梦沙/白沙）
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_RIVER_CLAY = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_river_clay"));
    // ===== 洞穴晶芽 =====
    public static final ResourceKey<ConfiguredFeature<?, ?>> SMALL_DYEDREAM_BUD_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "small_dyedream_bud_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> MEDIUM_DYEDREAM_BUD_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "medium_dyedream_bud_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> LARGE_DYEDREAM_BUD_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "large_dyedream_bud_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> ICE_BUD_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "ice_bud_patch"));
    // ===== 染梦晶洞 =====
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_GEODE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_geode"));

    // 茎草
    public static final ResourceKey<ConfiguredFeature<?, ?>> STEM_GRASS_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "stem_grass_patch"));
    // 高茎草
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_STEM_GRASS_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "tall_stem_grass_patch"));
    // 梦染茶花
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_COROLLA_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_corolla_patch"));
    // 梦染茶花（花海密集变体）— 花海专用，成片密集
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_COROLLA_PATCH_DENSE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_corolla_patch_dense"));
    // 浮空流明光球（花海特殊地物）
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOATING_LIGHT_BALL =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "floating_light_ball"));
    // 流明堇
    public static final ResourceKey<ConfiguredFeature<?, ?>> LIGHT_BALL_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "light_ball_patch"));
    // 玲云花
    public static final ResourceKey<ConfiguredFeature<?, ?>> CLOUD_CROP_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "cloud_crop_patch"));
    // 染梦铃兰
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_LILY_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_lily_patch"));
    // 粉顶菌 (小型, 地表)
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINK_MUSHROOM_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "pink_mushroom_patch"));
    // 高粉顶菌 (高草丛形态, 地表)
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_PINK_MUSHROOM_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "tall_pink_mushroom_patch"));
    // 冶梦莲
    public static final ResourceKey<ConfiguredFeature<?, ?>> DREAMING_LOTUS_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dreaming_lotus_patch"));
    // 雪绒花
    public static final ResourceKey<ConfiguredFeature<?, ?>> EDELWEISS_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "edelweiss_patch"));
    // 奇异蕨
    public static final ResourceKey<ConfiguredFeature<?, ?>> SINGULARITY_FERN_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "singularity_fern_patch"));
    // 苓灯花
    public static final ResourceKey<ConfiguredFeature<?, ?>> LINHT_FLOWER_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "linht_flower_patch"));
    // 花海混合花卉 — 原作繁花森林式：按坐标噪声选择流明堇/玲云花/苓灯花/染梦铃兰
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOWER_FIELD_FLOWERS =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "flower_field_flowers"));


    // ===== 方解石笋 =====
    // 方解石笋
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_STALICRIPE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_stalicripe"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> SMALL_CALCITE_STALICRIPE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "small_calcite_stalicripe"));

    // ===== 染梦维度矿石 =====
    // 钛矿
    public static final ResourceKey<ConfiguredFeature<?, ?>> TITANIUM_ORE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "titanium_ore"));
    // 琥珀糖矿
    public static final ResourceKey<ConfiguredFeature<?, ?>> AMBER_CANDY_ORE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "amber_candy_ore"));
    // 染梦粉尘矿
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_DUST_ORE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_dust_ore"));
    // 染梦石英矿
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_QUARTZ_ORE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_quartz_ore"));

    // ===== 染梦世界·方解石原版矿物（复刻原版非深层配置，替换方解石） =====
    // 煤矿（原版 ore_coal size=17 / ore_coal_buried size=17,0.5）
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_COAL_ORE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_coal_ore"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_COAL_ORE_BURIED =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_coal_ore_buried"));
    // 铁矿（原版 ore_iron size=9 / ore_iron_small size=4）
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_IRON_ORE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_iron_ore"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_IRON_ORE_SMALL =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_iron_ore_small"));
    // 铜矿（原版 ore_copper_small size=10 / ore_copper_large size=20）
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_COPPER_ORE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_copper_ore"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_COPPER_ORE_LARGE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_copper_ore_large"));
    // 金矿（原版 ore_gold_buried size=9,0.5，无 ore_gold_extra/深层变体）
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_GOLD_ORE_BURIED =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_gold_ore_buried"));
    // 红石矿（原版 ore_redstone size=8）
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_REDSTONE_ORE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_redstone_ore"));
    // 青金石矿（原版 ore_lapis size=7 / ore_lapis_buried size=7,1.0）
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_LAPIS_ORE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_lapis_ore"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_LAPIS_ORE_BURIED =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_lapis_ore_buried"));
    // 钻石矿（原版 ore_diamond_small size=4,0.5 / ore_diamond_large size=12,0.7 / ore_diamond_buried size=8,1.0）
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_DIAMOND_ORE_SMALL =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_diamond_ore_small"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_DIAMOND_ORE_LARGE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_diamond_ore_large"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_DIAMOND_ORE_BURIED =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_diamond_ore_buried"));
    // 绿宝石矿（原版 ore_emerald size=3）
    public static final ResourceKey<ConfiguredFeature<?, ?>> CALCITE_EMERALD_ORE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "calcite_emerald_ore"));
    // ===== 染梦睡莲 / 染梦莲花 =====
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_LILY_PAD_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_lily_pad"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_LOTUS_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_lotus"));


    // ========= 灯影之下 =========
    // 阴影真菌树 (骨粉催熟，诡异菌形态)
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHADOW_FUNGUS_TREE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "shadow_fungus_tree"));
    // 影芽 — 分散地表植被
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHADOW_SPROUTS_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "shadow_sprouts_patch"));
    // 影蕨 — 分散地表植被
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHADOW_FERN_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "shadow_fern_patch"));
    // 阴影矮菌索 — 分散地表植被
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHADOW_SHORT_ROOTS_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "shadow_short_roots_patch"));
    // 阴影菌索 — 分散地表植被
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHADOW_ROOTS_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "shadow_roots_patch"));
    // 影茎蕨 — 分散地表植被
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHADOW_STEM_FERN_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "shadow_stem_fern_patch"));
    // 影菌 — 分散地表植被
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHADOW_FUNGUS_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "shadow_fungus_patch"));
    // 白厄花 — 分散地表植被
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_ORCHID_FLOWER_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "white_orchid_flower_patch"));

    // 阴影残垣断壁 — 散落的破败墙体
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHADOW_RUIN_WALL =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "shadow_ruin_wall"));

    // 阴影锁链柱 — 交替朝向的镂空矩形单元堆叠
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHADOW_CHAIN_PILLAR =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "shadow_chain_pillar"));

    // 暗影之手 — NBT 结构物 Feature
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHADOW_HAND =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "shadow_hand"));

    // 阴影古墓 — NBT 结构物 Feature（shadow_tomb_0/1 随机变体）
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHADOW_TOMB =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "shadow_tomb"));


    // ===== 风之旅途 =====
    // 凝风矿 — 原作 congeal_wind_ore，替换 thick_cloud
    public static final ResourceKey<ConfiguredFeature<?, ?>> CONGEAL_WIND_ORE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "congeal_wind_ore"));
    // 破风骑士水晶矿 — 原作 windrunner_crystal_ore，替换 cyan_stone
    public static final ResourceKey<ConfiguredFeature<?, ?>> WIND_RUNNER_CRYSTAL_ORE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_runner_crystal_ore"));
    // 风之旅途云团（高位）— 原作 ground_feature_wind_journey_0
    public static final ResourceKey<ConfiguredFeature<?, ?>> WIND_JOURNEY_CLOUD_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_journey_cloud_patch"));
    // 风之旅途云团（低位）— 原作 ground_feature_wind_journey_2
    public static final ResourceKey<ConfiguredFeature<?, ?>> WIND_JOURNEY_CLOUD_PATCH_LOW =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_journey_cloud_patch_low"));
    // 风之旅途水池 — 原作 ground_feature_wind_journey_1
    public static final ResourceKey<ConfiguredFeature<?, ?>> WIND_JOURNEY_WATER_POOL =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_journey_water_pool"));
    // 风之旅途小石子 — 原作 ground_feature_wind_journey_3
    public static final ResourceKey<ConfiguredFeature<?, ?>> WIND_JOURNEY_PEBBLE_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_journey_pebble_patch"));
    // 风之旅途萤火虫巢 — 原作 ground_feature_wind_journey_4
    public static final ResourceKey<ConfiguredFeature<?, ?>> WIND_JOURNEY_FIREFLY_NEST =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_journey_firefly_nest"));
    // 染梦森林萤火虫巢 — 底部仅限染梦草/染梦土，避免刷在树叶上
    public static final ResourceKey<ConfiguredFeature<?, ?>> DYEDREAM_FIREFLY_NEST =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "dyedream_firefly_nest"));
    // 风之旅途苍青苔石团块 — 原作 ground_feature_wind_journey_5（替换泥）
    public static final ResourceKey<ConfiguredFeature<?, ?>> WIND_JOURNEY_CYAN_MOSS_STONE_BLOB =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_journey_cyan_moss_stone_blob"));
    // 风之旅途小石堆 — 原作 ground_feature_wind_journey_6
    public static final ResourceKey<ConfiguredFeature<?, ?>> WIND_JOURNEY_SMALL_STONE_SPIRIT =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_journey_small_stone_spirit"));
    // 风之旅途茸毛苔 — 原作 grass_13
    public static final ResourceKey<ConfiguredFeature<?, ?>> WIND_JOURNEY_HAIRY_MOSS_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_journey_hairy_moss_patch"));
    // 风之旅途斩风草 — 原作 grass_14
    public static final ResourceKey<ConfiguredFeature<?, ?>> WIND_JOURNEY_CLEAVING_GRASS_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_journey_cleaving_grass_patch"));
    // 风之旅途风羽草 — 原作 grass_15
    public static final ResourceKey<ConfiguredFeature<?, ?>> WIND_JOURNEY_FEATHER_GRASS_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_journey_feather_grass_patch"));
    // 风之旅途风岛芦苇 — 原作 flower_18
    public static final ResourceKey<ConfiguredFeature<?, ?>> WIND_JOURNEY_REED_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "wind_journey_reed_patch"));


    // ===== 原版维度花草 =====
    // 四叶草 — 原作 fourleaf_clover_plant 结构，主世界稀有生成
    public static final ResourceKey<ConfiguredFeature<?, ?>> FOURLEAF_CLOVER_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "fourleaf_clover_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> GOLDENROD_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "goldenrod_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> FERRARIA_CRISPA_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "ferraria_crispa_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> MALVA_SINENSIS_CAVAN_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "malva_sinensis_cavan_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> EUSTOMA_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "eustoma_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> OATS_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "oats_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> RYE_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "rye_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_COROLLA_CROP_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "white_corolla_crop_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> COTTON_CROP_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "cotton_crop_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> JUNGLE_SPORANGIUM_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "jungle_sporangium_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> REED_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "reed_patch"));

    // 小石子 — 原作 ground_overworld_0: random_patch tries=6, 主世界地表生成
    public static final ResourceKey<ConfiguredFeature<?, ?>> PEBBLE_PATCH =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "pebble_patch"));

    // ===== 下界维度两种植物 =====
    public static final ResourceKey<ConfiguredFeature<?, ?>> BLAZE_FLOWER_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "blaze_flower_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> CRIMSON_THORNS_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "crimson_thorns_patch"));

    //原版维度矿石
    public static final ResourceKey<ConfiguredFeature<?, ?>> DEEPSLATE_TITANIUM_ORE_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "deepslate_titanium_ore_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> MOLTEN_GOLD_ORE_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "molten_gold_ore_patch"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> SOUL_ORE_PATCH = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "soul_ore_patch"));



    private static Holder<PlacedFeature> simpleBlockInAir(BlockStateProvider provider) {
        return PlacementUtils.inlinePlaced(
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(provider),
                BlockPredicateFilter.forPredicate(BlockPredicate.matchesBlocks(Blocks.AIR))
        );
    }

    /** 目标格为空气且下方为染梦草/染梦土（防止浮空生成） */
    private static Holder<PlacedFeature> simpleBlockOnDyedreamGround(BlockStateProvider provider) {
        return PlacementUtils.inlinePlaced(
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(provider),
                BlockPredicateFilter.forPredicate(BlockPredicate.allOf(
                        BlockPredicate.matchesBlocks(Blocks.AIR),
                        BlockPredicate.matchesBlocks(Direction.DOWN.getNormal(),
                                ModBlocks.DYEDREAM_GRASS_BLOCK.get(), ModBlocks.DYEDREAM_DIRT.get()))));
    }

    /** 染梦藤蔓柱 — 向上生长 2-4 格，仅生成在染梦地表方块上 */
    private static Holder<PlacedFeature> dyedreamVineColumn() {
        return PlacementUtils.inlinePlaced(
                Feature.BLOCK_COLUMN,
                new BlockColumnConfiguration(
                        List.of(new BlockColumnConfiguration.Layer(
                                UniformInt.of(2, 4),
                                BlockStateProvider.simple(ModBlocks.DYEDREAM_VINE.get())
                        )),
                        Direction.UP,
                        BlockPredicate.matchesBlocks(Blocks.AIR),
                        false
                ),
                BlockPredicateFilter.forPredicate(BlockPredicate.matchesBlocks(Blocks.AIR)),
                BlockPredicateFilter.forPredicate(
                        BlockPredicate.matchesBlocks(
                                Direction.DOWN.getNormal(),
                                ModBlocks.DYEDREAM_GRASS_BLOCK.get(),
                                ModBlocks.DYEDREAM_DIRT.get()))
        );
    }

    private static final List<Block> DYEDREAM_BUD_GROUND = List.of(
            ModBlocks.DYEDREAM_DIRT.get(),
            ModBlocks.DYEDREAM_GRASS_BLOCK.get(),
            Blocks.CALCITE,
            ModBlocks.DYEDREAM_BUDDING_BLOCK.get()
    );

    /** 风之旅途萤火虫巢地面 — 仅苍青岩/苍青苔岩 */
    private static final List<Block> WIND_JOURNEY_GROUND = List.of(
            ModBlocks.CYAN_STONE.get(),
            ModBlocks.CYAN_MOSS_STONE.get()
    );

    /** 绯红森林地面（可生成在绯红菌岩，下界岩，岩浆块上） */
    private static final List<Block> CRIMSON_FOREST_GROUND = List.of(
            Blocks.CRIMSON_NYLIUM,Blocks.NETHERRACK,Blocks.MAGMA_BLOCK
    );

    /** 冰晶芽地面：不含母岩 */
    private static final List<Block> ICE_BUD_GROUND = List.of(
            ModBlocks.DYEDREAM_DIRT.get(),
            ModBlocks.DYEDREAM_GRASS_BLOCK.get(),
            ModBlocks.ICE_STONE.get(),
            Blocks.CALCITE
    );

    /** 晶芽专用的生成辅助：同时检查目标位置为空气、下方方块在允许列表内 */
    private static Holder<PlacedFeature> simpleBudInAir(BlockStateProvider provider, List<Block> groundBlocks) {
        return PlacementUtils.inlinePlaced(
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(provider),
                BlockPredicateFilter.forPredicate(
                        BlockPredicate.allOf(List.of(
                                BlockPredicate.matchesBlocks(Blocks.AIR),
                                BlockPredicate.matchesBlocks(Direction.DOWN.getNormal(), groundBlocks)
                        ))
                )
        );
    }

    private static Holder<PlacedFeature> simpleBlockInWater(BlockStateProvider provider) {
        return PlacementUtils.inlinePlaced(
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(provider),
                BlockPredicateFilter.forPredicate(
                        BlockPredicate.allOf(List.of(
                                BlockPredicate.matchesBlocks(Blocks.WATER),
                                BlockPredicate.solid(Direction.DOWN.getNormal())
                        ))
                )
        );
    }

    /** 放置在固体方块上的简单方块（同时要求目标为空气） */
    private static Holder<PlacedFeature> simpleBlockOnSolidGround(BlockStateProvider provider) {
        return PlacementUtils.inlinePlaced(
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(provider),
                BlockPredicateFilter.forPredicate(
                        BlockPredicate.allOf(List.of(
                                BlockPredicate.matchesBlocks(Blocks.AIR),
                                BlockPredicate.solid(Direction.DOWN.getNormal())
                        ))
                )
        );
    }

    /** 风之旅途云团 — 变体 A（原作内层: tries=64, xz=4, y=2） */
    private static Holder<PlacedFeature> windCloudBlobA() {
        return PlacementUtils.inlinePlaced(
                Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(64, 4, 2,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.CLOUD.get()))));
    }

    /** 风之旅途云团 — 变体 B（原作内层仅 xz=5，tries/y 走原版默认 128/3） */
    private static Holder<PlacedFeature> windCloudBlobB() {
        return PlacementUtils.inlinePlaced(
                Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(128, 5, 3,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.CLOUD.get()))));
    }

    /** 风之旅途云团选择器 — 两种云簇二选一 */
    private static Holder<PlacedFeature> windCloudSelector() {
        return PlacementUtils.inlinePlaced(
                Feature.SIMPLE_RANDOM_SELECTOR,
                new SimpleRandomFeatureConfiguration(HolderSet.direct(windCloudBlobA(), windCloudBlobB())));
    }

    /** 方解石替换目标（单一目标） */
    private static final RuleTest TARGET_CALCITE = new BlockMatchTest(Blocks.CALCITE);
    /** 方解石 + 石头变种替换目标 */
    private static final List<RuleTest> TARGET_CALCITE_AND_STONES = List.of(
            new BlockMatchTest(Blocks.CALCITE),
            new BlockMatchTest(Blocks.STONE),
            new BlockMatchTest(Blocks.GRANITE),
            new BlockMatchTest(Blocks.DIORITE),
            new BlockMatchTest(Blocks.ANDESITE)
    );

    //深层钛矿石替换：深板岩，花岗岩，闪长岩，安山岩
    private static final List<RuleTest> DEEPSLATE_TITANIUM_ORE_CAN_REPLACE = List.of(new BlockMatchTest(Blocks.DEEPSLATE), new BlockMatchTest(Blocks.GRANITE), new BlockMatchTest(Blocks.DIORITE), new BlockMatchTest(Blocks.ANDESITE));

    //炙焰金矿石替换：下界岩
    private static final List<RuleTest> MOLTEN_GOLD_ORE_CAN_REPLACE = List.of(new BlockMatchTest(Blocks.NETHERRACK));

    //灵魂矿土替换：灵魂土
    private static final List<RuleTest> SOUL_ORE_CAN_REPLACE = List.of(new BlockMatchTest(Blocks.SOUL_SOIL));

    private static List<OreConfiguration.TargetBlockState> oreTargets(Block oreBlock, List<RuleTest> ruleTests) {
        return ruleTests.stream()
                .<OreConfiguration.TargetBlockState>map(rt -> OreConfiguration.target(rt, oreBlock.defaultBlockState()))
                .toList();
    }

    public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> context) {
        context.register(DYEDREAM_TREE, new ConfiguredFeature<>(Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(ModBlocks.DYEDREAM_LOG.get()),
                        new ForkingTrunkPlacer(7, 2, 2),
                        BlockStateProvider.simple(ModBlocks.DYEDREAM_LEAVES.get()),
                        new DreamFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 0.16666667F, 0.33333334F),
                        new TwoLayersFeatureSize(1, 0, 2))
                        .decorators(List.of(LightBallTreeDecorator.INSTANCE))
                        .ignoreVines()
                        .build()));

        // 眠椰树 — GT 椰子树风格（参数可经 JSON 调整）
        context.register(SLUMBER_PALM_TREE, new ConfiguredFeature<>(ModFeatures.SLUMBER_PALM_TREE.get(),
                new SlumberPalmTreeConfiguration(
                        UniformInt.of(8, 12),  // trunk_height：主干 8~12 格（GT 同款）
                        2,                     // branch_count：叉开时为 2 根枝
                        0.4,                   // fork_chance：40% 概率叉开，否则单干
                        UniformInt.of(3, 4),   // branch_length：分叉时每条枝 3~4 格
                        0.5,                   // branch_spread：分叉时每格向外倾斜 0.5 格
                        UniformInt.of(3, 4),   // arm_length：每条分支上树冠星臂 3~4 格
                        8,                     // arm_count：每条树冠 8 条星臂（GT 同款）
                        2,                     // max_droop：臂末最多下垂 2 格
                        false)));              // center_fill：不填充中心（GT 同款）

        // 小型风泊树 — 风泊树苗生长，直接采用金合欢的树干/树冠塑形器（同染梦树的 TreeConfiguration 写法），
        // 再用 WindMoorDroopingDecorator 在冠底垂挂较长无花果藤与下垂风泊树叶
        context.register(SMALL_WIND_MOOR_TREE, new ConfiguredFeature<>(Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(ModBlocks.WIND_MOOR_LOG.get()),
                        new ForkingTrunkPlacer(7, 2, 2),
                        new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder()
                                .add(ModBlocks.WIND_MOOR_LEAVES_0.get().defaultBlockState(), 1)
                                .add(ModBlocks.WIND_MOOR_LEAVES_1.get().defaultBlockState(), 1)),
                        new AcaciaFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)),
                        new TwoLayersFeatureSize(1, 0, 2))
                        .decorators(List.of(WindMoorDroopingDecorator.INSTANCE))
                        .ignoreVines()
                        .build()));

        // 染梦树 — 寒冷群系云杉形态变体 (使用染梦原木/树叶, 云杉树干+针叶塑形器)
        context.register(DYEDREAM_TREE_COLD_SPRUCE, new ConfiguredFeature<>(Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(ModBlocks.DYEDREAM_LOG.get()),
                        new StraightTrunkPlacer(9, 2, 2),
                        BlockStateProvider.simple(ModBlocks.DYEDREAM_LEAVES.get()),
                        new SpruceFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), ConstantInt.of(3)),
                        new TwoLayersFeatureSize(2, 0, 2))
                        .ignoreVines()
                        .build()));

        // 粉顶菌菌盖：底面为菌孔面（其余面为菌盖，内部相邻面由 updateShape 自动隐藏）
        BlockState pinkMushroomCap = ModBlocks.PINK_MUSHROOM_BLOCK.get().defaultBlockState()
                .setValue(HugeMushroomBlock.DOWN, false);

        // 粉顶菌巨树 — 2×2 骨粉催熟，丛林树形态
        context.register(PINK_MUSHROOM_TREE, new ConfiguredFeature<>(Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(ModBlocks.PINK_MUSHROOM_STEM.get()),
                        new MegaJungleTrunkPlacer(7, 2, 12),  // 7~21 格
                        BlockStateProvider.simple(pinkMushroomCap),
                        new MegaJungleFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 2),
                        new TwoLayersFeatureSize(1, 0, 2))
                        .decorators(List.of(PinkShroomlightTreeDecorator.INSTANCE))
                        .ignoreVines()
                        .dirt(BlockStateProvider.simple(ModBlocks.DYEDREAM_DIRT.get()))
                        .build()));

        // 粉顶菌巨菇 — 单株骨粉催熟，使用自定义特征附加菌光体
        context.register(PINK_HUGE_MUSHROOM, new ConfiguredFeature<>(ModFeatures.PINK_HUGE_MUSHROOM.get(),
                new HugeMushroomFeatureConfiguration(
                        BlockStateProvider.simple(pinkMushroomCap),
                        BlockStateProvider.simple(ModBlocks.PINK_MUSHROOM_STEM.get()),
                        3)));


        context.register(DYEDREAM_ICE_PILLAR, new ConfiguredFeature<>(Feature.BLOCK_COLUMN,
                new BlockColumnConfiguration(
                        List.of(new BlockColumnConfiguration.Layer(
                                UniformInt.of(4, 11),
                                BlockStateProvider.simple(ModBlocks.DYEDREAM_ICE.get())
                        )),
                        Direction.UP,
                        BlockPredicate.matchesBlocks(Blocks.AIR),
                        false
                )));

        context.register(DYEDREAM_PACKED_ICE_PILLAR, new ConfiguredFeature<>(Feature.BLOCK_COLUMN,
                new BlockColumnConfiguration(
                        List.of(new BlockColumnConfiguration.Layer(
                                UniformInt.of(4, 11),
                                BlockStateProvider.simple(ModBlocks.DYEDREAM_PACKED_ICE.get())
                        )),
                        Direction.UP,
                        BlockPredicate.matchesBlocks(Blocks.AIR),
                        false
                )));

        // 方解石尖锥 — 原作 stone_pillar_0 / stone_pillar_1 结构, 使用自定义 CalciteSpikeFeature
        context.register(CALCITE_SPIKE, new ConfiguredFeature<>(ModFeatures.CALCITE_SPIKE.get(),
                NoneFeatureConfiguration.INSTANCE));

        // 方解石锥（钟乳石/石笋）— 使用自定义 CalciteConeFeature 放置锥柱
        context.register(CALCITE_CONE, new ConfiguredFeature<>(ModFeatures.CALCITE_CONE.get(),
                NoneFeatureConfiguration.INSTANCE));

        // 方解石锥簇 — 使用自定义 CalciteConeClusterFeature 成片生成锥柱群落
        context.register(CALCITE_CONE_CLUSTER, new ConfiguredFeature<>(ModFeatures.CALCITE_CONE_CLUSTER.get(),
                NoneFeatureConfiguration.INSTANCE));

        // 繁茂洞穴粉顶菌巨菇 — 自定义特征搜索洞穴地面并调用 PINK_HUGE_MUSHROOM 放置
        context.register(LUSH_CAVE_MUSHROOM, new ConfiguredFeature<>(ModFeatures.LUSH_CAVE_MUSHROOM.get(),
                NoneFeatureConfiguration.INSTANCE));

        // 小粉顶菌平菇 — 3~6 格高，菌盖直径 3~5，菌盖方块按概率替换为菌光体
        context.register(SMALL_PINK_MUSHROOM, new ConfiguredFeature<>(ModFeatures.SMALL_PINK_MUSHROOM.get(),
                NoneFeatureConfiguration.INSTANCE));

        // 粉顶菌垂帘 — 1 格宽竖直悬挂结构，从洞穴天花板垂下，菌盖方块+菌光体混合
        context.register(PINK_MUSHROOM_CURTAIN, new ConfiguredFeature<>(ModFeatures.PINK_MUSHROOM_CURTAIN.get(),
                NoneFeatureConfiguration.INSTANCE));

        // 繁茂洞穴地表装饰 — 随机粉顶菌菌光体 / 菌顶方块（菌盖），只生成在染梦草地面上（不浮空）
        context.register(LUSH_CAVE_SHROOM_BLOCK_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(64, 8, 3,
                        simpleBlockOnDyedreamGround(new WeightedStateProvider(
                                SimpleWeightedRandomList.<BlockState>builder()
                                        .add(ModBlocks.PINK_SHROOMLIGHT.get().defaultBlockState(), 2)
                                        .add(ModBlocks.PINK_MUSHROOM_BLOCK.get().defaultBlockState(), 4))))));

        // 方解石尖锥（海洋变体）— 使用 StonePillarFeature 放置 NBT 结构，浮于海面
        context.register(STONE_PILLAR_OCEAN, new ConfiguredFeature<>(ModFeatures.STONE_PILLAR.get(),
                NoneFeatureConfiguration.INSTANCE));



        // 雪块底水池 — 原作 ground_feature_dyedream_1
        context.register(SNOWY_WATER_POOL, new ConfiguredFeature<>(Feature.LAKE,
                new LakeFeature.Configuration(
                        BlockStateProvider.simple(Blocks.WATER),
                        BlockStateProvider.simple(Blocks.SNOW_BLOCK)
                )));


        context.register(DYEDREAM_ICE_STONE_BLOBS, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(
                        List.of(OreConfiguration.target(
                                new BlockMatchTest(Blocks.CALCITE),
                                ModBlocks.ICE_STONE.get().defaultBlockState()
                        )),
                        64,
                        0.5f
                )));
        // 染梦冰团块 — size=60, PL + MM
        context.register(DYEDREAM_ICE_BLOBS, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(
                        List.of(OreConfiguration.target(
                                new BlockMatchTest(Blocks.CALCITE),
                                ModBlocks.DYEDREAM_ICE.get().defaultBlockState()
                        )),
                        64,
                        0.5f
                )));
        // 染梦浮冰团块 — size=6, PL + MM
        context.register(DYEDREAM_PACKED_ICE_BLOBS, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(
                        List.of(OreConfiguration.target(
                                new BlockMatchTest(Blocks.CALCITE),
                                ModBlocks.DYEDREAM_PACKED_ICE.get().defaultBlockState()
                        )),
                        64,
                        0.5f
                )));
        // 原版冰团块 — size=6, SP + FO
        context.register(VANILLA_ICE_BLOBS, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(
                        List.of(OreConfiguration.target(
                                new BlockMatchTest(Blocks.CALCITE),
                                Blocks.ICE.defaultBlockState()
                        )),
                        64,
                        0.5f
                )));
        // 原版浮冰团块 — size=6, SP + FO
        context.register(VANILLA_PACKED_ICE_BLOBS, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(
                        List.of(OreConfiguration.target(
                                new BlockMatchTest(Blocks.CALCITE),
                                Blocks.PACKED_ICE.defaultBlockState()
                        )),
                        64,
                        0.5f
                )));
        // 方解石团块 — 原作 ground_feature_dyedream_15，使用原版 forest_rock 模板
        context.register(CALCITE_BOULDER, new ConfiguredFeature<>(Feature.FOREST_ROCK,
                new BlockStateConfiguration(Blocks.CALCITE.defaultBlockState())));

        // 茎草 — 原作 grass_3（分散生成）
        // 三个参数是：尝试生成次数，水平扩散半径，垂直扩散半径
        context.register(STEM_GRASS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(32, 16, 5,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.STEM_GRASS.get())))));

        // 高茎草 — 原作 grass_4（分散生成）
        context.register(TALL_STEM_GRASS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(24, 16, 5,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.TALL_STEM_GRASS.get())))));

        // 粉顶菌 — 分散生成，类似草
        context.register(PINK_MUSHROOM_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(32, 16, 5,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.PINK_MUSHROOM.get())))));

        // 高粉顶菌 — 分散生成，类似高草
        context.register(TALL_PINK_MUSHROOM_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(24, 16, 5,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.TALL_PINK_MUSHROOM.get())))));

        // 野生梦染茶花 — 原作 crop_0a（团簇生成）
        context.register(DYEDREAM_COROLLA_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(48, 6, 2,
                        simpleBlockInAir(BlockStateProvider.simple(
                        ModBlocks.DYEDREAM_COROLLA_CROP.get().defaultBlockState().setValue(PasterDreamCropBlock.AGE, 1))))));

        // 梦染茶花（花海密集变体）— 更大团簇、更高尝试次数，形成成片花海
        context.register(DYEDREAM_COROLLA_PATCH_DENSE, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(96, 10, 4,
                        simpleBlockInAir(BlockStateProvider.simple(
                        ModBlocks.DYEDREAM_COROLLA_CROP.get().defaultBlockState().setValue(PasterDreamCropBlock.AGE, 1))))));

        // 浮空流明光球（花海特殊地物）— 贴近地表悬浮
        context.register(FLOATING_LIGHT_BALL, new ConfiguredFeature<>(ModFeatures.FLOATING_LIGHT_BALL.get(),
                NoneFeatureConfiguration.INSTANCE));

        // 野生流明堇 — 原作 crop_2a（团簇生成）
        context.register(LIGHT_BALL_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(48, 6, 2,
                        simpleBlockInAir(BlockStateProvider.simple(
                        ModBlocks.LIGHT_BALL_CROP.get().defaultBlockState().setValue(PasterDreamCropBlock.AGE, 1))))));

        // 野生玲云花 — 原作 crop_3a（团簇生成）
        context.register(CLOUD_CROP_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(48, 6, 2,
                        simpleBlockInAir(BlockStateProvider.simple(
                        ModBlocks.CLOUD_CROP.get().defaultBlockState().setValue(PasterDreamCropBlock.AGE, 1))))));

        // 染梦铃兰 - 原作 flower_13
        context.register(DYEDREAM_LILY_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(48, 6, 2,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.DYEDREAM_LILY_OF_THE_VALLEY.get())))));

        // 冶梦莲 - 原作 flower_11
        context.register(DREAMING_LOTUS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(64, 6, 3,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.DREAMING_LOTUS.get())))));

        //雪绒花 — 原作 flower_16
        context.register(EDELWEISS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(64, 6, 2,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.EDELWEISS.get())))));
        //奇异蕨 — 原作 flower_14
        context.register(SINGULARITY_FERN_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(48, 5, 2,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.SINGULARITY_FERN.get())))));
        //苓灯花 — 原作 flower_9
        context.register(LINHT_FLOWER_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(48, 5, 2,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.LINHT_FLOWER.get())))));

        // 花海混合花卉 — 仿原版繁花森林：按坐标噪声在五种花卉间选择，形成成片错落花海
        // 梦染茶花/流明堇/玲云花为成熟作物（AGE=1），苓灯花/染梦铃兰为普通花
        context.register(FLOWER_FIELD_FLOWERS, new ConfiguredFeature<>(Feature.FLOWER,
                new RandomPatchConfiguration(96, 6, 2,
                        PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                                new SimpleBlockConfiguration(
                                        new NoiseProvider(2345L,
                                                new NormalNoise.NoiseParameters(0, 1.0),
                                                0.020833334F,
                                                List.of(
                                                        ModBlocks.DYEDREAM_COROLLA_CROP.get().defaultBlockState().setValue(PasterDreamCropBlock.AGE, 1),
                                                        ModBlocks.LIGHT_BALL_CROP.get().defaultBlockState().setValue(PasterDreamCropBlock.AGE, 1),
                                                        ModBlocks.CLOUD_CROP.get().defaultBlockState().setValue(PasterDreamCropBlock.AGE, 1),
                                                        ModBlocks.LINHT_FLOWER.get().defaultBlockState(),
                                                        ModBlocks.DYEDREAM_LILY_OF_THE_VALLEY.get().defaultBlockState())))))));

        // ========= 灯影之下 =========
        // 阴影真菌树 — 骨粉催熟+自然生成，诡异菌形态
        context.register(SHADOW_FUNGUS_TREE, new ConfiguredFeature<>(Feature.HUGE_FUNGUS,
                new HugeFungusConfiguration(
                        ModBlocks.SHADOW_NYLIUM.get().defaultBlockState(),
                        ModBlocks.SHADOW_STEM.get().defaultBlockState(),
                        ModBlocks.SHADOW_WART_BLOCK.get().defaultBlockState(),
                        ModBlocks.SHADOW_SHROOMLIGHT.get().defaultBlockState(),
                        BlockPredicate.matchesBlocks(ModBlocks.SHADOW_NYLIUM.get()),
                        true)));

        // 影芽 — 分散地表植被，比染梦茎草更稀疏
        context.register(SHADOW_SPROUTS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(16, 8, 3,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.SHADOW_SPROUTS.get())))));
        // 影蕨 — 分散地表植被，比染梦茎草更稀疏
        context.register(SHADOW_FERN_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(12, 8, 3,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.SHADOW_FERN.get())))));
        // 阴影矮菌索 — 分散地表植被
        context.register(SHADOW_SHORT_ROOTS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(16, 8, 3,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.SHADOW_SHORT_ROOTS.get())))));
        // 阴影菌索 — 分散地表植被
        context.register(SHADOW_ROOTS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(12, 8, 3,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.SHADOW_ROOTS.get())))));
        // 影茎蕨 — 分散地表植被
        context.register(SHADOW_STEM_FERN_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(8, 8, 3,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.SHADOW_STEM_FERN.get())))));
        // 影菌 — 分散地表植被
        context.register(SHADOW_FUNGUS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(8, 4, 2,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.SHADOW_FUNGUS.get())))));
        // 白厄花 — 分散地表植被
        context.register(WHITE_ORCHID_FLOWER_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(8, 4, 3,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.WHITE_ORCHID_FLOWER.get())))));

        // 阴影残垣断壁 — 散落的破败墙体
        context.register(SHADOW_RUIN_WALL, new ConfiguredFeature<>(ModFeatures.SHADOW_RUIN_WALL.get(),
                NoneFeatureConfiguration.INSTANCE));

        // 阴影锁链柱 — 交替朝向镂空矩形单元堆叠，3-8 单元随机高度
        context.register(SHADOW_CHAIN_PILLAR, new ConfiguredFeature<>(ModFeatures.SHADOW_CHAIN_PILLAR.get(),
                NoneFeatureConfiguration.INSTANCE));

        // 暗影之手 — NBT 结构地物
        context.register(SHADOW_HAND, new ConfiguredFeature<>(ModFeatures.SHADOW_HAND.get(),
                NoneFeatureConfiguration.INSTANCE));

        // 阴影古墓 — NBT 结构地物（shadow_tomb_0/1 随机变体，下陷2格）
        context.register(SHADOW_TOMB, new ConfiguredFeature<>(ModFeatures.SHADOW_TOMB.get(),
                NoneFeatureConfiguration.INSTANCE));


        //四叶草 — 主世界稀有簇（原作 fourleaf_clover_plant 结构）
        context.register(FOURLEAF_CLOVER_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(24, 8, 3, simpleBlockInAir(BlockStateProvider.simple(ModBlocks.FOURLEAF_CLOVER.get())))));

        //秋麒麟
        context.register(GOLDENROD_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(12, 6, 3, simpleBlockInAir(BlockStateProvider.simple(ModBlocks.GOLDENROD.get())))));

        //魔星兰
        context.register(FERRARIA_CRISPA_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(12, 6, 3, simpleBlockInAir(BlockStateProvider.simple(ModBlocks.FERRARIA_CRISPA.get())))));

        //锦葵
        context.register(MALVA_SINENSIS_CAVAN_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(12, 6, 3, simpleBlockInAir(BlockStateProvider.simple(ModBlocks.MALVA_SINENSIS_CAVAN.get())))));

        //洋桔梗
        context.register(EUSTOMA_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(12, 6, 3, simpleBlockInAir(BlockStateProvider.simple(ModBlocks.EUSTOMA.get())))));

        //洋麦
        context.register(OATS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(12, 6, 3, simpleBlockInAir(BlockStateProvider.simple(ModBlocks.OATS.get())))));

        //兰麦
        context.register(RYE_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(12, 6, 3, simpleBlockInAir(BlockStateProvider.simple(ModBlocks.RYE.get())))));

        //苍白雪莲植株
        context.register(WHITE_COROLLA_CROP_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(8, 4, 1, simpleBlockInAir(BlockStateProvider.simple(ModBlocks.WHITE_COROLLA_CROP.get().defaultBlockState().setValue(PasterDreamCropBlock.AGE, 1))))));

        //棉花植株
        context.register(COTTON_CROP_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(12, 6, 3, simpleBlockInAir(BlockStateProvider.simple(ModBlocks.COTTON_CROP.get().defaultBlockState().setValue(PasterDreamCropBlock.AGE, 1))))));

        //丛林孢子囊
        context.register(JUNGLE_SPORANGIUM_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(12, 6, 3, simpleBlockInAir(BlockStateProvider.simple(ModBlocks.JUNGLE_SPORANGIUM.get())))));

        //芦苇
        context.register(REED_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(24, 6, 5, simpleBlockInAir(BlockStateProvider.simple(ModBlocks.REED.get())))));

        // 小石子 — 原作 ground_overworld_0: random_patch tries=6, 放置于有固体支撑的空气上
        context.register(PEBBLE_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(6, 7, 3,
                        PlacementUtils.inlinePlaced(
                                Feature.SIMPLE_BLOCK,
                                new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.PEBBLE.get())),
                                BlockPredicateFilter.forPredicate(
                                        BlockPredicate.allOf(List.of(
                                                BlockPredicate.matchesBlocks(Blocks.AIR),
                                                BlockPredicate.solid(Direction.DOWN.getNormal())
                                        ))
                                )
                        ))));

        //烈焰花
        context.register(BLAZE_FLOWER_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(12, 6, 7, simpleBudInAir(BlockStateProvider.simple(ModBlocks.BLAZE_FLOWER.get()), CRIMSON_FOREST_GROUND))));
        //赤荆棘
        context.register(CRIMSON_THORNS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(24, 16, 10, simpleBudInAir(BlockStateProvider.simple(ModBlocks.CRIMSON_THORNS.get()), CRIMSON_FOREST_GROUND))));

        //深层钛矿石
        context.register(DEEPSLATE_TITANIUM_ORE_PATCH, new ConfiguredFeature<>(Feature.ORE, new OreConfiguration(oreTargets(ModBlocks.DEEPSLATE_TITANIUM_ORE.get(), DEEPSLATE_TITANIUM_ORE_CAN_REPLACE), 8, 0f)));

        //炙焰金矿石
        context.register(MOLTEN_GOLD_ORE_PATCH, new ConfiguredFeature<>(Feature.ORE, new OreConfiguration(oreTargets(ModBlocks.MOLTEN_GOLD_ORE.get(), MOLTEN_GOLD_ORE_CAN_REPLACE), 16, 0f)));

        //灵魂矿土
        context.register(SOUL_ORE_PATCH, new ConfiguredFeature<>(Feature.ORE, new OreConfiguration(oreTargets(ModBlocks.SOUL_ORE.get(), SOUL_ORE_CAN_REPLACE), 16, 0f)));

        // ===== 染梦维度矿石 =====
        // 钛矿 — 原作 size=3, 钻石分布
        context.register(TITANIUM_ORE, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.TITANIUM_ORE.get(), List.of(TARGET_CALCITE)), 8, 0f)));
        // 琥珀糖矿 — size=24
        context.register(AMBER_CANDY_ORE, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.AMBER_CANDY_ORE.get(), List.of(TARGET_CALCITE)), 24, 0f)));
        // 染梦尘矿 — size=16
        context.register(DYEDREAM_DUST_ORE, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.DYEDREAM_DUST_ORE.get(), TARGET_CALCITE_AND_STONES), 16, 0f)));
        // 染梦石英矿 — size=28
        context.register(DYEDREAM_QUARTZ_ORE, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.DYEDREAM_QUARTZ_ORE.get(), TARGET_CALCITE_AND_STONES), 28, 0f)));

        // ===== 染梦世界·方解石原版矿物（复刻原版非深层配置） =====
        // 煤矿 — ore_coal(size=17) / ore_coal_buried(size=17,0.5)
        context.register(CALCITE_COAL_ORE, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.CALCITE_COAL_ORE.get(), List.of(TARGET_CALCITE)), 17, 0f)));
        context.register(CALCITE_COAL_ORE_BURIED, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.CALCITE_COAL_ORE.get(), List.of(TARGET_CALCITE)), 17, 0.5f)));
        // 铁矿 — ore_iron(size=9) / ore_iron_small(size=4)
        context.register(CALCITE_IRON_ORE, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.CALCITE_IRON_ORE.get(), List.of(TARGET_CALCITE)), 9, 0f)));
        context.register(CALCITE_IRON_ORE_SMALL, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.CALCITE_IRON_ORE.get(), List.of(TARGET_CALCITE)), 4, 0f)));
        // 铜矿 — ore_copper_small(size=10) / ore_copper_large(size=20)
        context.register(CALCITE_COPPER_ORE, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.CALCITE_COPPER_ORE.get(), List.of(TARGET_CALCITE)), 10, 0f)));
        context.register(CALCITE_COPPER_ORE_LARGE, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.CALCITE_COPPER_ORE.get(), List.of(TARGET_CALCITE)), 20, 0f)));
        // 金矿 — ore_gold_buried(size=9,0.5)
        context.register(CALCITE_GOLD_ORE_BURIED, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.CALCITE_GOLD_ORE.get(), List.of(TARGET_CALCITE)), 9, 0.5f)));
        // 红石矿 — ore_redstone(size=8)
        context.register(CALCITE_REDSTONE_ORE, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.CALCITE_REDSTONE_ORE.get(), List.of(TARGET_CALCITE)), 8, 0f)));
        // 青金石矿 — ore_lapis(size=7) / ore_lapis_buried(size=7,1.0)
        context.register(CALCITE_LAPIS_ORE, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.CALCITE_LAPIS_ORE.get(), List.of(TARGET_CALCITE)), 7, 0f)));
        context.register(CALCITE_LAPIS_ORE_BURIED, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.CALCITE_LAPIS_ORE.get(), List.of(TARGET_CALCITE)), 7, 1.0f)));
        // 钻石矿 — ore_diamond_small(size=4,0.5) / ore_diamond_large(size=12,0.7) / ore_diamond_buried(size=8,1.0)
        context.register(CALCITE_DIAMOND_ORE_SMALL, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.CALCITE_DIAMOND_ORE.get(), List.of(TARGET_CALCITE)), 4, 0.5f)));
        context.register(CALCITE_DIAMOND_ORE_LARGE, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.CALCITE_DIAMOND_ORE.get(), List.of(TARGET_CALCITE)), 12, 0.7f)));
        context.register(CALCITE_DIAMOND_ORE_BURIED, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.CALCITE_DIAMOND_ORE.get(), List.of(TARGET_CALCITE)), 8, 1.0f)));
        // 绿宝石矿 — ore_emerald(size=3)
        context.register(CALCITE_EMERALD_ORE, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.CALCITE_EMERALD_ORE.get(), List.of(TARGET_CALCITE)), 3, 0f)));

        // 染梦睡莲 — 原作 dyedream_lily_pad: tries=32
        context.register(DYEDREAM_LILY_PAD_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(32, 7, 5,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.DYEDREAM_LILY_PAD.get())))));
        // 染梦莲花 — 原作 dyedream_lotus: tries=24
        context.register(DYEDREAM_LOTUS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(24, 6, 5,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.DYEDREAM_LOTUS.get())))));

        // ===== 方解石笋（同草类分散生成） =====
        context.register(CALCITE_STALICRIPE, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(48, 8, 8,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.POLISHED_CALCITE_STALICRIPE.get())))));
        context.register(SMALL_CALCITE_STALICRIPE, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(48, 8, 8,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.SMALL_POLISHED_CALCITE_STALICRIPE.get())))));

        // 染梦苔藓 — 原作 grass_7，同方解石笋
        context.register(DYEDREAM_MOSS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(48, 8, 8,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.DYEDREAM_MOSS.get())))));

        // 染梦藤蔓 — 原作 vine_0: random_patch tries=64 xz=7 y=3, block_column 2-4格
        context.register(DYEDREAM_VINE_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(64, 7, 3,
                        dyedreamVineColumn())));

        // ===== 云团柱 =====
        // 小云团柱 — 原作 ground_feature_dyedream_2: tries=64, xz=2, y=24
        context.register(CLOUD_PILLAR_SMALL, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(64, 2, 24,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.CLOUD.get())))));
        // 大云团柱 — 原作 ground_feature_dyedream_4: tries=256, xz=5, y=48
        context.register(CLOUD_PILLAR_LARGE, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(256, 5, 48,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.CLOUD.get())))));

        // ===== 水下装饰 =====
        context.register(CORAL_TREE_PATCH, new ConfiguredFeature<>(Feature.CORAL_TREE,
                NoneFeatureConfiguration.INSTANCE));
        context.register(CORAL_CLAW_PATCH, new ConfiguredFeature<>(Feature.CORAL_CLAW,
                NoneFeatureConfiguration.INSTANCE));
        context.register(CORAL_MUSHROOM_PATCH, new ConfiguredFeature<>(Feature.CORAL_MUSHROOM,
                NoneFeatureConfiguration.INSTANCE));
        context.register(SEA_PICKLE_PATCH, new ConfiguredFeature<>(Feature.SEA_PICKLE,
                new CountConfiguration(UniformInt.of(1, 4))));
        // 染梦海草 — 原作 ground_feature_dyedream_5: tries=7
        context.register(DYEDREAM_SEAGRASS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(7, 7, 3,
                        simpleBlockInWater(BlockStateProvider.simple(
                                ModBlocks.DYEDREAM_SEAGRASS.get().defaultBlockState()
                                        .setValue(BlockStateProperties.WATERLOGGED, true))))));

        // 河流粘土 — 镜像原版 minecraft:disk_clay（radius 2~3, half_height 1），替换染梦泥土/染梦沙/白沙
        context.register(DYEDREAM_RIVER_CLAY, new ConfiguredFeature<>(Feature.DISK,
                new DiskConfiguration(
                        RuleBasedBlockStateProvider.simple(Blocks.CLAY),
                        BlockPredicate.matchesBlocks(List.of(
                                ModBlocks.DYEDREAM_DIRT.get(),
                                ModBlocks.DYEDREAM_SAND.get(),
                                ModBlocks.WHITE_SAND.get())),
                        UniformInt.of(2, 3),
                        1)));

        // ===== 洞穴晶芽 =====
        context.register(SMALL_DYEDREAM_BUD_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(12, 4, 4,
                        simpleBudInAir(BlockStateProvider.simple(ModBlocks.SMALL_DYEDREAM_BUD.get()), DYEDREAM_BUD_GROUND))));
        context.register(MEDIUM_DYEDREAM_BUD_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(12, 4, 4,
                        simpleBudInAir(BlockStateProvider.simple(ModBlocks.MEDIUM_DYEDREAM_BUD.get()), DYEDREAM_BUD_GROUND))));
        context.register(LARGE_DYEDREAM_BUD_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(12, 4, 4,
                        simpleBudInAir(BlockStateProvider.simple(ModBlocks.LARGE_DYEDREAM_BUD.get()), DYEDREAM_BUD_GROUND))));
        context.register(ICE_BUD_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(25, 5, 5,
                        simpleBudInAir(BlockStateProvider.simple(ModBlocks.ICE_BUD.get()), ICE_BUD_GROUND))));

        // ===== 染梦晶洞 =====
        // 结构与原版紫水晶洞一致：外层闪长岩、中层方解石、内层染梦水晶块（含染梦母岩）
        context.register(DYEDREAM_GEODE, new ConfiguredFeature<>(Feature.GEODE,
                new GeodeConfiguration(
                        new GeodeBlockSettings(
                                BlockStateProvider.simple(Blocks.AIR),
                                BlockStateProvider.simple(ModBlocks.DYEDREAM_BUD_BLOCK.get()),
                                BlockStateProvider.simple(ModBlocks.DYEDREAM_BUDDING_BLOCK.get()),
                                BlockStateProvider.simple(Blocks.CALCITE),
                                BlockStateProvider.simple(Blocks.DIORITE),
                                List.of(
                                        ModBlocks.SMALL_DYEDREAM_BUD.get().defaultBlockState(),
                                        ModBlocks.MEDIUM_DYEDREAM_BUD.get().defaultBlockState(),
                                        ModBlocks.LARGE_DYEDREAM_BUD.get().defaultBlockState()
                                ),
                                BlockTags.FEATURES_CANNOT_REPLACE,
                                BlockTags.GEODE_INVALID_BLOCKS
                        ),
                        new GeodeLayerSettings(1.7, 2.2, 3.2, 4.2),
                        new GeodeCrackSettings(0.95, 2.0, 2),
                        0.35,
                        0.083,
                        true,
                        UniformInt.of(4, 6),
                        UniformInt.of(3, 4),
                        UniformInt.of(1, 2),
                        -16,
                        16,
                        0.05,
                        1
                )));

        // ===== 风之旅途 =====
        // 凝风矿 — 原作 congeal_wind_ore: size=11, 替换 thick_cloud
        context.register(CONGEAL_WIND_ORE, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.CONGEAL_WIND_ORE.get(),
                        List.of(new BlockMatchTest(ModBlocks.THICK_CLOUD.get()))), 11, 0f)));
        // 破风骑士水晶矿 — 原作 windrunner_crystal_ore: size=6, 替换 cyan_stone
        context.register(WIND_RUNNER_CRYSTAL_ORE, new ConfiguredFeature<>(Feature.ORE,
                new OreConfiguration(oreTargets(ModBlocks.WIND_RUNNER_CRYSTAL_ORE.get(),
                        List.of(new BlockMatchTest(ModBlocks.CYAN_STONE.get()))), 6, 0f)));
        // 云团（高位）— 原作 ground_feature_wind_journey_0: tries=5, xz=11, y=4
        context.register(WIND_JOURNEY_CLOUD_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(5, 11, 4, windCloudSelector())));
        // 云团（低位）— 原作 ground_feature_wind_journey_2: tries=4, xz=11, y=4
        context.register(WIND_JOURNEY_CLOUD_PATCH_LOW, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(4, 11, 4, windCloudSelector())));
        // 水池 — 原作 ground_feature_wind_journey_1: lake, 水 + cyan_stone 围边
        // 每池 20% 概率在岸边生成 1~2 棵眠椰树（见 WindJourneyWaterPoolFeature）
        context.register(WIND_JOURNEY_WATER_POOL, new ConfiguredFeature<>(ModFeatures.WIND_JOURNEY_WATER_POOL.get(),
                new WindJourneyWaterPoolConfiguration(
                        new LakeFeature.Configuration(
                                BlockStateProvider.simple(Blocks.WATER),
                                BlockStateProvider.simple(ModBlocks.CYAN_STONE.get())),
                        0.2f,
                        UniformInt.of(1, 2))));
        // 小石子 — 原作 ground_feature_wind_journey_3: tries=5（xz/y 默认 7/3）
        context.register(WIND_JOURNEY_PEBBLE_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(5, 7, 3,
                        simpleBlockOnSolidGround(BlockStateProvider.simple(ModBlocks.PEBBLE.get())))));
        // 萤火虫巢 — 原作 ground_feature_wind_journey_4: tries=1, xz=2, y=1，底部仅限苍青岩/苍青苔岩
        context.register(WIND_JOURNEY_FIREFLY_NEST, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(1, 2, 1,
                        simpleBudInAir(BlockStateProvider.simple(ModBlocks.FIREFLY_NEST.get()),
                                WIND_JOURNEY_GROUND))));
        // 染梦森林萤火虫巢 — 底部仅限染梦草/染梦土，不会刷在树叶上
        context.register(DYEDREAM_FIREFLY_NEST, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(1, 2, 1,
                        simpleBlockOnDyedreamGround(BlockStateProvider.simple(ModBlocks.FIREFLY_NEST.get())))));
        // 苍青苔石团块 — 原作 ground_feature_wind_journey_5: 替换泥为 cyan_moss_stone, radius 1~1
        context.register(WIND_JOURNEY_CYAN_MOSS_STONE_BLOB, new ConfiguredFeature<>(Feature.REPLACE_BLOBS,
                new ReplaceSphereConfiguration(
                        Blocks.MUD.defaultBlockState(),
                        ModBlocks.CYAN_MOSS_STONE.get().defaultBlockState(),
                        UniformInt.of(1, 1))));
        // 小石堆 — 原作 ground_feature_wind_journey_6: tries=2, xz=5, y=2，底部仅限苍青岩/苍青苔岩
        context.register(WIND_JOURNEY_SMALL_STONE_SPIRIT, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(2, 5, 2,
                        simpleBudInAir(BlockStateProvider.simple(
                                ModBlocks.SMALL_STONE_SPIRIT_BLOCK.get().defaultBlockState()),
                                WIND_JOURNEY_GROUND))));
        // 茸毛苔 — 原作 grass_13: tries=48（xz/y 走默认 7/3），仅替换空气
        context.register(WIND_JOURNEY_HAIRY_MOSS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(48, 7, 3,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.HAIRY_MOSS.get().defaultBlockState())))));
        // 斩风草 — 原作 grass_14: tries=48
        context.register(WIND_JOURNEY_CLEAVING_GRASS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(48, 7, 3,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.WIND_CLEAVING_GRASS.get().defaultBlockState())))));
        // 风羽草 — 原作 grass_15: tries=48
        context.register(WIND_JOURNEY_FEATHER_GRASS_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(48, 7, 3,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.WIND_FEATHER_GRASS.get().defaultBlockState())))));
        // 风岛芦苇 — 原作 flower_18: tries=64
        context.register(WIND_JOURNEY_REED_PATCH, new ConfiguredFeature<>(Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(64, 7, 3,
                        simpleBlockInAir(BlockStateProvider.simple(ModBlocks.WIND_ISLAND_REED.get().defaultBlockState())))));
    }
}
