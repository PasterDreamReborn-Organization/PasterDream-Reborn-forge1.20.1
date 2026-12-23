package com.pasterdream.pasterdreammod.datagen.common;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.init.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import java.util.Objects;

public class ModItemModelsProvider extends ItemModelProvider {
    public ModItemModelsProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, PasterDreamMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.DYEDREAM_QUARTZ.get());

        basicItem(ModItems.DYEDREAM_DUST.get());
        basicItem(ModItems.DYEDREAM_DUST_PIECE.get());
        basicItem(ModItems.AMBER_CANDY.get());
        basicItem(ModItems.PINK_SLIMEBALL.get());
        withExistingParent(ModItems.SNOWBALL_PEBBLE.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", mcLoc("item/snowball"));

        basicItem(ModItems.MORTAR.get());
        basicItem(ModItems.FEATHER_PEN.get());
        basicItem(ModItems.SORBENT.get());
        basicItem(ModItems.DREAM_TRAIN_TICKET.get());

        handheldItem(ModItems.PLIERS);
        basicItem(ModItems.DYEDREAM_DYE.get());
        basicItem(ModItems.DYEDREAM_BUD_NUGGET.get());
        basicItem(ModItems.DYEDREAM_ALLOY_INGOT.get());
        basicItem(ModItems.RAW_DYEDREAM_ALLOY_INGOT.get());
        basicItem(ModItems.TITANIUM_INGOT.get());
        basicItem(ModItems.TITANIUM_NUGGET.get());
        basicItem(ModItems.RAW_TITANIUM.get());
        basicItem(ModItems.DYEDREAM_ALLOY_NUGGET.get());
        basicItem(ModItems.MOLTEN_GOLD_INGOT.get());
        basicItem(ModItems.MOLTEN_GOLD_NUGGET.get());
        basicItem(ModItems.RAW_MOLTEN_GOLD.get());
        basicItem(ModItems.GLASS_JAR.get());
        basicItem(ModItems.GLASS_JAR_OF_WATER.get());
        basicItem(ModItems.GLASS_JAR_OF_MILK.get());
        basicItem(ModItems.GLASS_JAR_OF_YEAST.get());
        basicItem(ModItems.GLASS_JAR_OF_GUIDING_DRUG.get());
        basicItem(ModItems.GLASS_JAR_OF_WIND_PLANT_EXTRACT.get());
        basicItem(ModItems.GLASS_JAR_OF_DREAM_JUICE.get());
        basicItem(ModItems.GLASS_JAR_OF_GOLDENROD_TEA.get());
        basicItem(ModItems.GLASS_JAR_OF_DYEDREAM_PERFUME.get());
        basicItem(ModItems.GLASS_JAR_OF_INK.get());
        basicItem(ModItems.GLASS_CUP.get());
        basicItem(ModItems.GLASS_CUP_OF_APPLE_JUICE.get());
        basicItem(ModItems.GLASS_CUP_OF_COOKED_DYEDREAM_FLOWER_TEA.get());
        basicItem(ModItems.GLASS_CUP_OF_DYEDREAM_JUICE.get());
        basicItem(ModItems.GLASS_CUP_OF_HONEY_JUICE.get());
        basicItem(ModItems.GLASS_CUP_OF_UNCOOKED_DYEDREAM_FLOWER_TEA.get());
        basicItem(ModItems.GLASS_CUP_OF_WATERMELON_JUICE.get());
        basicItem(ModItems.MARTINI_GLASS.get());
        basicItem(ModItems.SLUMBER_PALM.get());
        basicItem(ModItems.GLASS_CUP_OF_SLUMBER_PALM_CLUB_SODA.get());
        basicItem(ModItems.MARTINI_GLASS_OF_SEA_SALT_SLUMBER_PALM_BEVERAGE.get());
        basicItem(ModItems.BUBBLE_TEA.get());
        basicItem(ModItems.MOLTEN_GOLD_APPLE.get());
        withExistingParent(ModItems.ENCHANTED_MOLTEN_GOLD_APPLE.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("item/molten_gold_apple"));
        basicItem(ModItems.FLOUR.get());
        basicItem(ModItems.DOUGH.get());
        basicItem(ModItems.RYE_SEED.get());
        basicItem(ModItems.DOUGH_WITH_EGG.get());
        basicItem(ModItems.COARSE_SALT.get());
        basicItem(ModItems.SALT.get());
        basicItem(ModItems.PINK_EGG.get());
        ItemModelBuilder chocolateStorageCell = withExistingParent("chocolate_storage_cell", mcLoc("item/generated"))
                .texture("layer0", modLoc("item/chocolate_storage_cell"));
        withExistingParent(ModItems.CHOCOLATE.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("item/chocolate"))
                .override()
                .predicate(ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "storage_cell"), 1.0F)
                .model(chocolateStorageCell)
                .end();
        basicItem(ModItems.DYEDREAM_FRUIT.get());;
        basicItem(ModItems.FIG.get());
        basicItem(ModItems.CAKE_BASE.get());
        basicItem(ModItems.CREAM_BUN_CAKE.get());
        basicItem(ModItems.BERRY_BUN_CAKE.get());
        basicItem(ModItems.TUBER_BUN_CAKE.get());
        basicItem(ModItems.WATERMELON_BUN_CAKE.get());
        basicItem(ModItems.PUMPKIN_BUN_CAKE.get());
        basicItem(ModItems.GLOW_BERRY_BUN_CAKE.get());
        basicItem(ModItems.DYEDREAM_FRUIT_BUN_CAKE.get());
        basicItem(ModItems.CHOCOLATE_MATCHA_CAKE.get());
        basicItem(ModItems.MAGIC_STONE.get());
        basicItem(ModItems.RICE_CAKE.get());
        basicItem(ModItems.DYEDREAM_POPSICLE.get());
        basicItem(ModItems.FRIED_EGG.get());
        basicItem(ModItems.BACON_AND_EGG.get());
        basicItem(ModItems.ODD_BACON_AND_EGG.get());
        basicItem(ModItems.HEART_CHOCOLATE.get());
        basicItem(ModItems.WHITE_HEART_CHOCOLATE.get());
        basicItem(ModItems.PINK_HEART_CHOCOLATE.get());
        basicItem(ModItems.BREAD_SLICE.get());
        basicItem(ModItems.SWISS_ROLL.get());
        basicItem(ModItems.SANDWICH.get());
        basicItem(ModItems.WAFER_BISCUIT.get());
        basicItem(ModItems.STUFFED_WAFER_COOKIES.get());
        basicItem(ModItems.GINGERBREAD_MAN.get());
        basicItem(ModItems.CANDY_CANE.get());
        basicItem(ModItems.POPPING_CANDY.get());
        basicItem(ModItems.YINHUL_COTTON_CANDY.get());
        basicItem(ModItems.MELT_DREAM_COTTON_CANDY.get());
        basicItem(ModItems.BUBBLE_GUM.get());
        basicItem(ModItems.GALAXY_JELLY.get());
        withExistingParent(ModItems.MILKY_WAY_JELLY.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("item/galaxy_jelly"));
        basicItem(ModItems.FORTUNE_JELLY.get());
        basicItem(ModItems.WIND_RUNNER_JELLY.get());
        basicItem(ModItems.SHADOW_JELLY.get());
        basicItem(ModItems.LIGHT_ORGAN.get());
        basicItem(ModItems.JELLYFISH_MUD.get());
        basicItem(ModItems.JELLYFISH_JELLO.get());
        basicItem(ModItems.QUEER_SOUP.get());
        basicItem(ModItems.LEGENDARY_DRAGON_HORN_ICE_CREAM.get());
        basicItem(ModItems.PINEAPPLE_LOVE_SEA.get());
        basicItem(ModItems.ELIXIR_BOTTLE.get());
        basicItem(ModItems.SOUL_DUST.get());
        basicItem(ModItems.SOUL_ESSENCE.get());
        basicItem(ModItems.CHARGED_AMETHYST.get());
        basicItem(ModItems.DYEDREAM_COROLLA.get());
        basicItem(ModItems.WHITE_COROLLA.get());
        basicItem(ModItems.WHITE_CRYSTAL.get());
        basicItem(ModItems.SHADOW_HILT.get());
        basicItem(ModItems.TALENT_LIGHT.get());
        basicItem(ModItems.TALENT_SHADOW.get());
        basicItem(ModItems.CONGEAL_WIND.get());
        basicItem(ModItems.WIND_RUNNER_CRYSTAL.get());
        basicItem(ModItems.PULSE_WIND_RUNNER_CRYSTAL.get());
        basicItem(ModItems.CONGEAL_WIND_IRON_INGOT.get());
        basicItem(ModItems.FLUFFY_WIND_ALLOY_INGOT.get());
        basicItem(ModItems.CONGEAL_WIND_IRON_NUGGET.get());
        basicItem(ModItems.LIGHT_BALL.get());
        basicItem(ModItems.COTTON.get());
        basicItem(ModItems.SCULK_HEART.get());
        basicItem(ModItems.BLACK_STICK.get());
        // 由 blocks 图集在加载时用染梦木色板为原版木棍换色。
        ResourceLocation stick = mcLoc("item/stick_" + PasterDreamMod.MOD_ID + "_dyedream_stick");
        existingFileHelper.trackGenerated(stick, TEXTURE);
        withExistingParent(ModItems.DYEDREAM_STICK.getId().getPath(), mcLoc("item/handheld"))
                .texture("layer0", stick);
        basicItem(ModItems.SPOOL.get());
        basicItem(ModItems.SHADOW_DUNGEON_KEY.get());
        basicItem(ModItems.FABRIC.get());
        basicItem(ModItems.PROTECT_DECK.get());
        handheldItem(ModItems.COPPER_SWORD);
        handheldItem(ModItems.COPPER_PICKAXE);
        handheldItem(ModItems.COPPER_AXE);
        handheldItem(ModItems.COPPER_SHOVEL);
        handheldItem(ModItems.COPPER_HOE);
        handheldItem(ModItems.CONGEAL_WIND_IRON_SWORD);
        handheldItem(ModItems.CONGEAL_WIND_IRON_PICKAXE);
        handheldItem(ModItems.CONGEAL_WIND_IRON_AXE);
        handheldItem(ModItems.CONGEAL_WIND_IRON_SHOVEL);
        handheldItem(ModItems.CONGEAL_WIND_IRON_HOE);
        handheldItem(ModItems.FLUFFY_WIND_ALLOY_SWORD);
        handheldItem(ModItems.FLUFFY_WIND_ALLOY_PICKAXE);
        handheldItem(ModItems.FLUFFY_WIND_ALLOY_AXE);
        handheldItem(ModItems.FLUFFY_WIND_ALLOY_SHOVEL);
        handheldItem(ModItems.FLUFFY_WIND_ALLOY_HOE);
        basicItem(ModItems.FLUFFY_WIND_ALLOY_UPGRADE.get());
        // 萦风合金装备（GEO 模型盔甲）
        basicItem(ModItems.FLUFFY_WIND_ALLOY_HELMET.get());
        basicItem(ModItems.FLUFFY_WIND_ALLOY_CHESTPLATE.get());
        basicItem(ModItems.FLUFFY_WIND_ALLOY_LEGGINGS.get());
        basicItem(ModItems.FLUFFY_WIND_ALLOY_BOOTS.get());
        basicItem(ModItems.COPPER_HELMET.get());
        basicItem(ModItems.COPPER_CHESTPLATE.get());
        basicItem(ModItems.COPPER_LEGGINGS.get());
        basicItem(ModItems.COPPER_BOOTS.get());
        basicItem(ModItems.TITANIUM_HELMET.get());
        basicItem(ModItems.TITANIUM_CHESTPLATE.get());
        basicItem(ModItems.TITANIUM_LEGGINGS.get());
        basicItem(ModItems.TITANIUM_BOOTS.get());
        basicItem(ModItems.SCULK_HELMET.get());
        basicItem(ModItems.SCULK_CHESTPLATE.get());
        basicItem(ModItems.SCULK_LEGGINGS.get());
        basicItem(ModItems.SCULK_BOOTS.get());
        basicItem(ModItems.DYEDREAM_HELMET.get());
        basicItem(ModItems.DYEDREAM_CHESTPLATE.get());
        basicItem(ModItems.DYEDREAM_LEGGINGS.get());
        basicItem(ModItems.DYEDREAM_BOOTS.get());
        basicItem(ModItems.MELT_DREAM_HELMET.get());
        basicItem(ModItems.MELT_DREAM_CHESTPLATE.get());
        basicItem(ModItems.MELT_DREAM_LEGGINGS.get());
        basicItem(ModItems.MELT_DREAM_BOOTS.get());
        basicItem(ModItems.QYM_CAT_EARS.get());
        basicItem(ModItems.QYM_WIND_SHIRT.get());
        basicItem(ModItems.QYM_SWAYING_SKIRT.get());
        basicItem(ModItems.QYM_CLOUD_BOOTS.get());
        basicItem(ModItems.MACHINE_LIGHT_WING.get());
        basicItem(ModItems.ANGEL_WING.get());
        basicItem(ModItems.FORSAKENS_WING.get());
        basicItem(ModItems.TURNBACK_CLOAK.get());
        basicItem(ModItems.EVASION_CLOAK.get());
        handheldItem(ModItems.MOLTEN_GOLD_SWORD);
        handheldItem(ModItems.MOLTEN_GOLD_PICKAXE);
        handheldItem(ModItems.MOLTEN_GOLD_AXE);
        handheldItem(ModItems.MOLTEN_GOLD_SHOVEL);
        handheldItem(ModItems.MOLTEN_GOLD_HOE);
        handheldItem(ModItems.HELLFIRE_SWORD);
        handheldItem(ModItems.HELLFIRE_PICKAXE);
        handheldItem(ModItems.INFERNO_SWORD);
        handheldItem(ModItems.MELT_DREAM_PICKAXE);
        handheldItem(ModItems.MELT_DREAM_AXE);
        handheldItem(ModItems.MELT_DREAM_SHOVEL);
        handheldItem(ModItems.MELT_DREAM_HOE);
        // 融梦弓：弓类模型（含拉弓 0/1/2 覆层）
        ItemModelBuilder meltDreamBow = withExistingParent(ModItems.MELT_DREAM_BOW.getId().getPath(), mcLoc("item/bow"))
                .texture("layer0", modLoc("item/melt_dream_bow"));
        ItemModelBuilder meltDreamBowPulling0 = withExistingParent("melt_dream_bow_pulling_0", mcLoc("item/bow"))
                .texture("layer0", modLoc("item/melt_dream_bow_pulling_0"));
        ItemModelBuilder meltDreamBowPulling1 = withExistingParent("melt_dream_bow_pulling_1", mcLoc("item/bow"))
                .texture("layer0", modLoc("item/melt_dream_bow_pulling_1"));
        ItemModelBuilder meltDreamBowPulling2 = withExistingParent("melt_dream_bow_pulling_2", mcLoc("item/bow"))
                .texture("layer0", modLoc("item/melt_dream_bow_pulling_2"));
        meltDreamBow.override().predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "pulling"), 1.0F)
                .model(meltDreamBowPulling0).end()
                .override().predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "pulling"), 1.0F)
                .predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "pull"), 0.65F)
                .model(meltDreamBowPulling1).end()
                .override().predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "pulling"), 1.0F)
                .predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "pull"), 0.9F)
                .model(meltDreamBowPulling2).end();
        // 萦风弓：弓类模型（含拉弓 0/1/2 覆层）
        ItemModelBuilder fluffyWindBow = withExistingParent(ModItems.FLUFFY_WIND_BOW.getId().getPath(), mcLoc("item/bow"))
                .texture("layer0", modLoc("item/fluffy_wind_bow"));
        ItemModelBuilder fluffyWindBowPulling0 = withExistingParent("fluffy_wind_bow_pulling_0", mcLoc("item/bow"))
                .texture("layer0", modLoc("item/fluffy_wind_bow_pulling_0"));
        ItemModelBuilder fluffyWindBowPulling1 = withExistingParent("fluffy_wind_bow_pulling_1", mcLoc("item/bow"))
                .texture("layer0", modLoc("item/fluffy_wind_bow_pulling_1"));
        ItemModelBuilder fluffyWindBowPulling2 = withExistingParent("fluffy_wind_bow_pulling_2", mcLoc("item/bow"))
                .texture("layer0", modLoc("item/fluffy_wind_bow_pulling_2"));
        fluffyWindBow.override().predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "pulling"), 1.0F)
                .model(fluffyWindBowPulling0).end()
                .override().predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "pulling"), 1.0F)
                .predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "pull"), 0.65F)
                .model(fluffyWindBowPulling1).end()
                .override().predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "pulling"), 1.0F)
                .predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "pull"), 0.9F)
                .model(fluffyWindBowPulling2).end();
        handheldItem(ModItems.TITANIUM_SWORD);
        handheldItem(ModItems.TITANIUM_PICKAXE);
        handheldItem(ModItems.TITANIUM_AXE);
        handheldItem(ModItems.TITANIUM_SHOVEL);
        handheldItem(ModItems.TITANIUM_HOE);
        handheldItem(ModItems.DYEDREAM_SWORD);
        handheldItem(ModItems.DYEDREAM_PICKAXE);
        handheldItem(ModItems.DYEDREAM_AXE);
        handheldItem(ModItems.DYEDREAM_SHOVEL);
        handheldItem(ModItems.DYEDREAM_HOE);
        handheldItem(ModItems.DYEDREAM_HAMMER);
        // star_wish_rod 模型为手动 JSON（含 cast 覆层），不走 datagen
        handheldItem(ModItems.SHARP_MELT_DREAM_SWORD);
        handheldItem(ModItems.TIDE_SWORD);
        handheldItem(ModItems.BEIHAI_RUO_TIDE_SWORD);
        handheldItem(ModItems.KUSANAGI);
        handheldItem(ModItems.MURAKUMO_KUSANAGI);
        handheldItem(ModItems.SWORD_EMBRYO);
        handheldItem(ModItems.ICE_SHADOW_HAMMER);
        handheldItem(ModItems.SHADOW_EROSION_DAGGER);
        handheldItem(ModItems.SHADOW_EROSION_PICKAXE);
        handheldItem(ModItems.SHADOW_EROSION_AXE);
        handheldItem(ModItems.SHADOW_EROSION_SHOVEL);
        handheldItem(ModItems.SHADOW_EROSION_HOE);
        handheldItem(ModItems.SHADOW_ALLOY_PICKAXE);
        handheldItem(ModItems.SHADOW_ALLOY_AXE);
        handheldItem(ModItems.SHADOW_ALLOY_SHOVEL);
        handheldItem(ModItems.SHADOW_ALLOY_HOE);
        // 暗影合金弩：弩类模型（含拉弦 pulling 0/1/2 与装填 arrow/firework 覆层）
        ItemModelBuilder shadowAlloyCrossbow = withExistingParent(ModItems.SHADOW_ALLOY_CROSSBOW.getId().getPath(), mcLoc("item/crossbow"))
                .texture("layer0", modLoc("item/shadow_alloy_crossbow"));
        ItemModelBuilder shadowAlloyCrossbowPulling0 = withExistingParent("shadow_alloy_crossbow_pulling_0", mcLoc("item/crossbow"))
                .texture("layer0", modLoc("item/shadow_alloy_crossbow_pulling_0"));
        ItemModelBuilder shadowAlloyCrossbowPulling1 = withExistingParent("shadow_alloy_crossbow_pulling_1", mcLoc("item/crossbow"))
                .texture("layer0", modLoc("item/shadow_alloy_crossbow_pulling_1"));
        ItemModelBuilder shadowAlloyCrossbowPulling2 = withExistingParent("shadow_alloy_crossbow_pulling_2", mcLoc("item/crossbow"))
                .texture("layer0", modLoc("item/shadow_alloy_crossbow_pulling_2"));
        ItemModelBuilder shadowAlloyCrossbowArrow = withExistingParent("shadow_alloy_crossbow_arrow", mcLoc("item/crossbow"))
                .texture("layer0", modLoc("item/shadow_alloy_crossbow_arrow"));
        ItemModelBuilder shadowAlloyCrossbowFirework = withExistingParent("shadow_alloy_crossbow_firework", mcLoc("item/crossbow"))
                .texture("layer0", modLoc("item/shadow_alloy_crossbow_firework"));
        shadowAlloyCrossbow.override().predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "pulling"), 1.0F)
                .model(shadowAlloyCrossbowPulling0).end()
                .override().predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "pulling"), 1.0F)
                .predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "pull"), 0.58F)
                .model(shadowAlloyCrossbowPulling1).end()
                .override().predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "pulling"), 1.0F)
                .predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "pull"), 1.0F)
                .model(shadowAlloyCrossbowPulling2).end()
                .override().predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "charged"), 1.0F)
                .model(shadowAlloyCrossbowArrow).end()
                .override().predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "charged"), 1.0F)
                .predicate(ResourceLocation.fromNamespaceAndPath("minecraft", "firework"), 1.0F)
                .model(shadowAlloyCrossbowFirework).end();
        // 暗影合金装备（GEO 模型盔甲）
        basicItem(ModItems.SHADOW_ALLOY_HELMET.get());
        basicItem(ModItems.SHADOW_ALLOY_CHESTPLATE.get());
        basicItem(ModItems.SHADOW_ALLOY_LEGGINGS.get());
        basicItem(ModItems.SHADOW_ALLOY_BOOTS.get());
        basicItem(ModItems.WIND_RUNNER_CLOAK.get());
        handheldItem(ModItems.THERMAL_DAGGER);
        handheldItem(ModItems.DESERT_SWORD);
        handheldItem(ModItems.CHENJINGMEN_DESERT_SWORD);
        handheldItem(ModItems.BROKEN_HERO_SWORD);
        handheldItem(ModItems.WHITE_SWORD);
        handheldItem(ModItems.SHADOW_SWORD);
        handheldItem(ModItems.DEBUG_SWORD);
        basicItem(ModItems.TITANIUM_UPGRADE.get());
        basicItem(ModItems.SCULK_UPGRADE.get());
        basicItem(ModItems.DYEDREAM_UPGRADE.get());
        basicItem(ModItems.ATTACK_ENHANCE_STONE.get());
        basicItem(ModItems.LUCK_ENHANCE_STONE.get());
        basicItem(ModItems.DEEP_SEA_TREASURE.get());
        basicItem(ModItems.DYEDREAM_DEEP_SEA_TREASURE.get());
        basicItem(ModItems.SHADOW_DEEP_SEA_TREASURE.get());
        basicItem(ModItems.DREAM_FERTILIZER.get());
        basicItem(ModItems.MELT_DREAM_CRYSTAL_FRAGMENT.get());
        basicItem(ModItems.MELT_DREAM_AURORIAN_STEEL_INGOT.get());
        basicItem(ModItems.DREAM_NOTES_DYEDREAM_WORLD.get());
        basicItem(ModItems.DREAM_NOTES_LAMP_SHADOW_WORLD.get());
        basicItem(ModItems.DREAM_NOTES_WIND_JOURNEY_WORLD.get());
        withExistingParent("lamp_shadow_story_guide", mcLoc("item/generated"))
                .texture("layer0", modLoc("item/dream_notes_lamp_shadow_world"));
        withExistingParent("dyedream_story_guide", mcLoc("item/generated"))
                .texture("layer0", modLoc("item/dream_notes_dyedream_world"));
        basicItem(ModItems.BLUE_PRINT.get());
        basicItem(ModItems.DREAM_NOTES_BOOK.get());
        basicItem(ModItems.REED_ROD.get());
        basicItem(ModItems.BLUE_HEART_OF_THE_SEA.get());
        basicItem(ModItems.ELDER_GUARDIAN_SCALE.get());
        basicItem(ModItems.RED_DEW.get());
        basicItem(ModItems.BLUE_DEW.get());
        basicItem(ModItems.MELT_DREAM_COIN.get());
        basicItem(ModItems.MELT_DREAM_COIN_PILE.get());
        basicItem(ModItems.JUNGLE_SPORE.get());
        basicItem(ModItems.PERGAMYN.get());

        basicItem(ModItems.LAMP_SHADOW_BROKEN_NOTE.get());
        basicItem(ModItems.LAMP_SHADOW_UNKNOWN_NOTE.get());
        basicItem(ModItems.DYEDREAM_BROKEN_NOTE.get());
        basicItem(ModItems.DYEDREAM_UNKNOWN_NOTE.get());

        basicItem(ModItems.PALE_BONENEEDLE.get());
        basicItem(ModItems.ROOTS_PALE_BONENEEDLE.get());

        basicItem(ModItems.DYEDREAM_COROLLA_CROP_AGE_0.get());
        basicItem(ModItems.WHITE_COROLLA_CROP_AGE_0.get());
        basicItem(ModItems.LIGHT_BALL_CROP_AGE_0.get());
        basicItem(ModItems.CLOUD_CROP_AGE_0.get());
        basicItem(ModItems.COTTON_CROP_AGE_0.get());

        itemModelWithResource(ModItems.DYEDREAM_COROLLA_CROP_AGE_1.get(), "dyedream_corolla_crop");
        itemModelWithResource(ModItems.WHITE_COROLLA_CROP_AGE_1.get(), "white_corolla_crop");
        itemModelWithResource(ModItems.LIGHT_BALL_CROP_AGE_1.get(), "light_ball_crop");
        itemModelWithResource(ModItems.CLOUD_CROP_AGE_1.get(), "cloud_crop");
        itemModelWithResource(ModItems.COTTON_CROP_AGE_1.get(), "cotton_crop");

        basicItem(ModItems.EMBRYO_CHARM.get());
        basicItem(ModItems.GOLD_CHARM.get());
        basicItem(ModItems.ENDEYE_CHARM.get());
        basicItem(ModItems.SEA_CHARM.get());
        basicItem(ModItems.CARAPAX_CHARM.get());
        basicItem(ModItems.TERRA_FLOATING_ISLAND.get());
        basicItem(ModItems.WORLDTREE_SEEDPOD.get());
        basicItem(ModItems.GARLAND.get());
        basicItem(ModItems.WIND_SPIRIT.get());
        basicItem(ModItems.REST_ICON.get());
        basicItem(ModItems.CHEER_UP_ICON.get());
        basicItem(ModItems.LETHARGY_ICON.get());
        basicItem(ModItems.TRANCE_ICON.get());
        basicItem(ModItems.INSANE_ICON.get());
        basicItem(ModItems.CHAOS_ICON.get());
        basicItem(ModItems.DREAM_WISH_ICON.get());
        basicItem(ModItems.COOK_ICON.get());
        basicItem(ModItems.SHADOW_SILENCE_ICON.get());
        basicItem(ModItems.BIND_ICON.get());
        withExistingParent(ModItems.FOURLEAF_CLOVER_CURIO.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/fourleaf_clover"));
        basicItem(ModItems.SNOW_VOW_HEAD.get());
        basicItem(ModItems.QYM_BUTTERFLY_STAR_HAIRPIN.get());
        basicItem(ModItems.HIYORI_BUTTERFLY_HAIRPIN.get());
        basicItem(ModItems.LIGHT_BUTTERFLY_CURIO.get());
        basicItem(ModItems.BRIGHT_BUTTERFLY_CURIO.get());
        basicItem(ModItems.ICE_SHADOW_CURIO.get());
        basicItem(ModItems.BOBOJI_CURIO.get());
        basicItem(ModItems.SHADOW_BREATH.get());
        basicItem(ModItems.MOSS_PHANTOM_MEMBRANE.get());
        basicItem(ModItems.LIGHT_MOSS_PHANTOM_MEMBRANE.get());
        basicItem(ModItems.EMBRYO_NECKLACE.get());
        basicItem(ModItems.EMBRYO_RING.get());
        basicItem(ModItems.ALLKINDS_RING.get());
        basicItem(ModItems.COUNTER_RING.get());
        basicItem(ModItems.MELT_DREAM_ENERGY_RING.get());
        basicItem(ModItems.EMBRYO_BELT.get());
        basicItem(ModItems.RABBIT_FOOT_NECKLACE.get());
        basicItem(ModItems.FEATHER_NECKLACE.get());
        basicItem(ModItems.HEALTH_NECKLACE.get());
        basicItem(ModItems.FIRE_NECKLACE.get());
        basicItem(ModItems.CROSS_NECKLACE.get());
        basicItem(ModItems.NATURE_BELT.get());
        basicItem(ModItems.TRAVELER_BELT.get());
        basicItem(ModItems.DREAM_TRAVELER_BELT.get());
        basicItem(ModItems.DUKE_COIN_CURIO.get());
        basicItem(ModItems.KAICHU_OMAMORI.get());
        basicItem(ModItems.BROOCH_OF_WHITE_ORCHID.get());
        basicItem(ModItems.SEAL_OF_THE_CORRUPTED.get());
        basicItem(ModItems.SOUL_GEM_OF_AKIZUKI_AYANE.get());
        handheldItem(ModItems.MAGNIFYING_GLASS_OF_SHERRY);
        basicItem(ModItems.BLESSING_OF_CECILIA.get());
        basicItem(ModItems.FADED_BLESSING_OF_CECILIA.get());
        basicItem(ModItems.WAR_FLAG.get());
        basicItem(ModItems.WIND_KNIGHT_FLAG.get());
        basicItem(ModItems.FRACTURED_ANGEL_STATUE.get());
        basicItem(ModItems.PAPER_PLANE.get());
        basicItem(ModItems.WIND_VANE.get());
        basicItem(ModItems.CALAIS_SPICE_BOTTLE.get());
        basicItem(ModItems.GHOST_FACE.get());
        basicItem(ModItems.PALE_BONE_NEEDLE_TALISMAN.get());

        basicItem(ModItems.DEBUG_SWORD.get());
        basicItem(ModItems.LOOT_GENERATOR.get());
        basicItem(ModItems.MELT_DREAM_CRYSTAL_CHEST_RESET_TOOL.get());

        basicItem(ModItems.SWEET_DREAM_MUSIC_DISC.get());
        basicItem(ModItems.SNOWFALL_DREAM_MUSIC_DISC.get());
        basicItem(ModItems.WIND_JOURNEY_MUSIC_DISC.get());

        basicItem(ModItems.SAND_OF_TIME.get());
        basicItem(ModItems.MEMORY_GEM.get());
        basicItem(ModItems.ORIGIN_DREAM_DICTIONARY.get());
        basicItem(ModItems.EMPTY_VESSEL.get());
        basicItem(ModItems.REBIRTH_DREAM_CRYSTAL.get());
        handheldItem(ModItems.DREAM_HARP_OF_WANDERER);
        basicItem(ModItems.STORAGE_BAG.get());
        basicItem(ModItems.LARGE_STORAGE_BAG.get());
        basicItem(ModItems.STRAWBERRY_HEART.get());
        basicItem(ModItems.SLIVER_BELL.get());
        basicItem(ModItems.EMPTY_PROPHECY_CARD.get());
        basicItem(ModItems.DEBUG_TOOL.get());
        basicItem(ModItems.IRIDESCENT_FAIRY_JADE.get());

        basicItem(ModItems.BLACK_METAL_INGOT.get());
        basicItem(ModItems.BLACK_METAL_NUGGET.get());
        basicItem(ModItems.RUST_BLACK_METAL_GRAIN.get());
        basicItem(ModItems.SHADOW_ALLOY_INGOT.get());

        withExistingParent(ModItems.PINK_MUSHROOM.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("item/pink_mushroom"));
        withExistingParent(ModItems.TALL_PINK_MUSHROOM.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("item/tall_pink_mushroom"));

        withExistingParent(ModItems.DYEDREAM_SAPLING.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/dyedream_sapling"));

        withExistingParent(ModItems.SLUMBER_PALM_SAPLING.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/slumber_palm_sapling"));

        withExistingParent(ModItems.SLUMBER_PALM_BLOCK.getId().getPath(), modLoc("block/slumber_palm_block"));

        withExistingParent(ModItems.WIND_MOOR_SAPLING.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/wind_moor_sapling"));

        fenceItem(ModBlocks.DYEDREAM_FENCE, ModBlocks.DYEDREAM_PLANKS);
        buttonItem(ModBlocks.DYEDREAM_BUTTON, ModBlocks.DYEDREAM_PLANKS);
        basicItem(ModItems.DYEDREAM_DOOR.get());
        basicItem(ModItems.DYEDREAM_BOAT.get());
        basicItem(ModItems.DYEDREAM_CHEST_BOAT.get());
        basicItem(ModItems.DYEDREAM_SIGN.get());
        basicItem(ModItems.DYEDREAM_HANGING_SIGN.get());
        withExistingParent("dyedream_chest", mcLoc("item/chest")).texture("particle", modLoc("block/dyedream_planks"));
        withExistingParent(ModItems.DYEDREAM_PANE.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/dyedream_trapdoor"));

        fenceItem(ModBlocks.SHADOW_FENCE, ModBlocks.SHADOW_PLANKS);
        buttonItem(ModBlocks.SHADOW_BUTTON, ModBlocks.SHADOW_PLANKS);
        basicItem(ModItems.SHADOW_DOOR.get());
        withExistingParent(ModItems.SHADOW_PANE.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/shadow_trapdoor"));

        fenceItem(ModBlocks.WIND_MOOR_FENCE, ModBlocks.WIND_MOOR_PLANKS);
        buttonItem(ModBlocks.WIND_MOOR_BUTTON, ModBlocks.WIND_MOOR_PLANKS);
        basicItem(ModItems.WIND_MOOR_DOOR.get());
        buttonItem(ModBlocks.CYAN_STONE_BUTTON, ModBlocks.CYAN_STONE);
        withExistingParent(ModItems.WIND_MOOR_PANE.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/wind_moor_trapdoor"));

        wallItem(ModBlocks.DYEDREAM_QUARTZ_BLOCK_WALL, ModBlocks.DYEDREAM_QUARTZ_BLOCK);

        wallItem(ModBlocks.DYEDREAM_SANDSTONE_WALL, ModBlocks.DYEDREAM_SANDSTONE);
        wallItem(ModBlocks.CUT_DYEDREAM_SANDSTONE_WALL, ModBlocks.CUT_DYEDREAM_SANDSTONE);
        withExistingParent(ModBlocks.SMOOTH_DYEDREAM_SANDSTONE_WALL.getId().getPath(), mcLoc("block/wall_inventory"))
                .texture("wall", modLoc("block/dyedream_sandstone_top"));

        wallItem(ModBlocks.WHITE_SANDSTONE_WALL, ModBlocks.WHITE_SANDSTONE);
        wallItem(ModBlocks.CUT_WHITE_SANDSTONE_WALL, ModBlocks.CUT_WHITE_SANDSTONE);
        withExistingParent(ModBlocks.SMOOTH_WHITE_SANDSTONE_WALL.getId().getPath(), mcLoc("block/wall_inventory"))
                .texture("wall", modLoc("block/white_sandstone_top"));

        wallItem(ModBlocks.DYEDREAM_BUD_WALL, ModBlocks.DYEDREAM_BUD_BRICKS);
        wallItem(ModBlocks.POLISHED_CALCITE_WALL, ModBlocks.POLISHED_CALCITE);
        wallItem(ModBlocks.CALCITE_TILES_WALL, ModBlocks.CALCITE_TILES);
        wallItem(ModBlocks.SHADOW_STONE_BRICK_WALL, ModBlocks.SHADOW_STONE_BRICK);
        wallItem(ModBlocks.NARROW_SHADOW_STONE_BRICK_WALL, ModBlocks.NARROW_SHADOW_STONE_BRICK);
        wallItem(ModBlocks.SHADOW_STONE_TILES_WALL, ModBlocks.SHADOW_STONE_TILES);
        wallItem(ModBlocks.CYAN_STONE_BRICK_WALL, ModBlocks.CYAN_STONE_BRICKS);
        wallItem(ModBlocks.MOSSY_CYAN_STONE_BRICK_WALL, ModBlocks.MOSSY_CYAN_STONE_BRICKS);
        wallItem(ModBlocks.POLISHED_CYAN_STONE_WALL, ModBlocks.POLISHED_CYAN_STONE);

        wallItem(ModBlocks.RUST_BLACK_METAL_WALL, ModBlocks.RUST_BLACK_METAL_BLOCK);

        withExistingParent(ModItems.DYEDREAM_GLASS_PANE.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/dyedream_glass"));
        withExistingParent(ModItems.CARVE_DYEDREAM_GLASS_PANE.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/carve_dyedream_glass"));
        withExistingParent(ModItems.GOLD_CARVE_DYEDREAM_GLASS_PANE.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/gold_carve_dyedream_glass"));

        withExistingParent(ModItems.CLARITY_GLASS_PANE.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/clarity_glass"));
        withExistingParent(ModItems.CARVE_CLARITY_GLASS_PANE.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/carve_clarity_glass"));
        withExistingParent(ModItems.FRAME_CLARITY_GLASS_PANE.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/frame_clarity_glass"));

        withExistingParent(ModItems.SMALL_DYEDREAM_BUD.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/small_dyedream_bud"));
        withExistingParent(ModItems.MEDIUM_DYEDREAM_BUD.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/medium_dyedream_bud"));
        withExistingParent(ModItems.LARGE_DYEDREAM_BUD.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/large_dyedream_bud"));

        withExistingParent(ModItems.ICE_BUD.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/ice_bud"));

        withExistingParent(ModItems.LOST_SWORD_TOMB.getId().getPath(), modLoc("block/lost_sword_tomb"));

        withExistingParent(ModItems.GOLDENROD.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/goldenrod"));
        withExistingParent(ModItems.FERRARIA_CRISPA.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/ferraria_crispa"));
        withExistingParent(ModItems.EUSTOMA.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/eustoma"));
        withExistingParent(ModItems.MALVA_SINENSIS_CAVAN.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/malva_sinensis_cavan"));
        withExistingParent(ModItems.LINHT_FLOWER.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/linht_flower"));
        withExistingParent(ModItems.DREAMING_LOTUS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/dreaming_lotus_top"));
        withExistingParent(ModItems.MISTY_DREAMING_LOTUS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/misty_dreaming_lotus_top"));
        withExistingParent(ModItems.DYEDREAM_LILY_OF_THE_VALLEY.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/dyedream_lily_of_the_valley"));
        withExistingParent(ModItems.GOLDEN_LEAF_LILY_OF_THE_VALLEY.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/golden_leaf_lily_of_the_valley"));
        withExistingParent(ModItems.BLAZE_FLOWER.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/blaze_flower"));
        withExistingParent(ModItems.WHITE_ORCHID_FLOWER.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/white_orchid_flower"));
        withExistingParent(ModItems.EDELWEISS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/edelweiss"));
        withExistingParent(ModItems.NIPPY_EDELWEISS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/nippy_edelweiss"));
        withExistingParent(ModItems.LIGHT_BALL.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/light_ball"));
        withExistingParent(ModItems.LUMEN_TORCH.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/lumen_torch"));

        withExistingParent(ModItems.DYEDREAM_MOSS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/dyedream_moss"));
        withExistingParent(ModItems.STEM_GRASS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/stem_grass"));
        withExistingParent(ModItems.TALL_STEM_GRASS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/stem_grass"));
        withExistingParent(ModItems.SINGULARITY_FERN.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/singularity_fern"));
        withExistingParent(ModItems.CRIMSON_THORNS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/crimson_thorns_top"));
        withExistingParent(ModItems.OATS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/oats"));
        withExistingParent(ModItems.RYE.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/rye"));
        withExistingParent(ModItems.POLISHED_CALCITE_STALICRIPE.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/polished_calcite_stalicripe"));
        withExistingParent(ModItems.SMALL_POLISHED_CALCITE_STALICRIPE.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/small_polished_calcite_stalicripe"));
        withExistingParent(ModItems.DYEDREAM_SEAGRASS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/dyedream_seagrass"));
        withExistingParent(ModItems.REED.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/reed"));
        withExistingParent(ModItems.DYEDREAM_VINE.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/dyedream_vine"));
        withExistingParent(ModItems.JUNGLE_SPORANGIUM.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/jungle_sporangium"));
        withExistingParent(ModItems.FOURLEAF_CLOVER.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/fourleaf_clover"));

        // 风之植物系列
        withExistingParent(ModItems.HAIRY_MOSS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/hairy_moss"));
        withExistingParent(ModItems.WIND_CLEAVING_GRASS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/wind_cleaving_grass"));
        withExistingParent(ModItems.WIND_FEATHER_GRASS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/wind_feather_grass_top"));
        withExistingParent(ModItems.WIND_ISLAND_REED.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/wind_island_reed_top"));

        // 风之旅途飞行挑战进度图标（模型复用效果图标贴图）
        withExistingParent(ModItems.WIND_TAILWIND_ICON.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("item/wind_tailwind_icon"));
        withExistingParent(ModItems.WIND_DEADWIND_ICON.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("item/wind_deadwind_icon"));

        // 阴影植物系列
        withExistingParent(ModItems.SHADOW_SHORT_ROOTS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/shadow_short_roots"));
        withExistingParent(ModItems.SHADOW_ROOTS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/shadow_roots"));
        withExistingParent(ModItems.SHADOW_STEM_FERN.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/shadow_stem_fern_top"));
        withExistingParent(ModItems.SHADOW_SPROUTS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/shadow_sprouts"));
        withExistingParent(ModItems.SHADOW_FERN.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/shadow_fern"));

        withExistingParent(ModItems.SHADOW_FUNGUS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/shadow_fungus"));

        withExistingParent(ModItems.RUST_BLACK_METAL_BARS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/rust_black_metal_bars"));

        withExistingParent(ModItems.CONGEAL_WIND_IRON_BARS.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("block/congeal_wind_iron_bars"));

        withExistingParent(ModItems.CONGEAL_WIND_IRON_LANTERN.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("item/congeal_wind_iron_lantern"));

        chainItem(ModItems.CONGEAL_WIND_IRON_CHAIN);
        chainItem(ModItems.TITANIUM_CHAIN);

        basicItem(ModItems.NIGHTMARE_FUEL.get());

        withExistingParent(ModItems.SHADOW_CANDLE.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc("item/shadow_candle"));

        // 陶罐
        withExistingParent(ModItems.CLAY_POT.getId().getPath(), modLoc("block/clay_pot"));
        // 阴影陶罐（复用陶罐模型）
        withExistingParent(ModItems.SHADOW_CLAY_POT.getId().getPath(), modLoc("block/clay_pot"));
        basicItem(ModItems.PEBBLE.get());
        // 方解石锥
        withExistingParent(ModItems.CALCITE_CONE.getId().getPath(), modLoc("block/calcite_cone_tip"));

        // 破风幕帐
        withExistingParent(ModItems.BREAK_WIND_CURTAIN.getId().getPath(), modLoc("block/break_wind_curtain"));

        // 圣诞彩灯（2D 图标，动画纹理）
        basicItem(ModItems.CHRISTMAS_LIGHTS.get());

        // 刷怪蛋
        spawnEggItem(ModItems.PINK_CHICKEN_SPAWN_EGG);
        spawnEggItem(ModItems.PINK_SLIME_SPAWN_EGG);
        spawnEggItem(ModItems.GOLDEN_FOX_SPAWN_EGG);
        spawnEggItem(ModItems.NAMELESS_SPAWN_EGG);
        spawnEggItem(ModItems.FIREFLY_SPAWN_EGG);
        spawnEggItem(ModItems.WIND_KNIGHT_SPAWN_EGG);
        spawnEggItem(ModItems.THUNDERCLOUD_SPAWN_EGG);
        spawnEggItem(ModItems.HIGHVOLTAGE_THUNDERCLOUD_SPAWN_EGG);
        spawnEggItem(ModItems.BONE_WING_SPAWN_EGG);
        spawnEggItem(ModItems.ASH_BONE_WING_SPAWN_EGG);
        spawnEggItem(ModItems.JELLYFISH_SPAWN_EGG);
        spawnEggItem(ModItems.SMALL_STONE_SPIRIT_SPAWN_EGG);
        spawnEggItem(ModItems.SHADOW_GOLEM_SPAWN_EGG);
        spawnEggItem(ModItems.TERRORBEAK_SPAWN_EGG);
        spawnEggItem(ModItems.CRAZY_TERRORBEAK_SPAWN_EGG);
        spawnEggItem(ModItems.WEAKNESS_TERRORBEAK_SPAWN_EGG);
        spawnEggItem(ModItems.SHADOW_HAND_SPAWN_EGG);
        spawnEggItem(ModItems.SHADOW_GHOST_SPAWN_EGG);
        spawnEggItem(ModItems.SHADOW_SQUEAL_GHOST_SPAWN_EGG);
        spawnEggItem(ModItems.WAILING_SHADOW_GHOST_SPAWN_EGG);
        spawnEggItem(ModItems.FRIENDLY_SHADOW_GHOST_SPAWN_EGG);
        spawnEggItem(ModItems.BLACK_BEETLE_SPAWN_EGG);
        spawnEggItem(ModItems.BLACK_BEETLE_MOTHER_SPAWN_EGG);

        basicItem(ModItems.BLACK_BEETLE_CARAPACE.get());
        basicItem(ModItems.BLACK_BEETLE_VOCALCORD.get());

        //箭
        basicItem(ModItems.TOXIC_SPORE_ARROW.get());
        basicItem(ModItems.FRAGDREAM_ARROW.get());
        basicItem(ModItems.MAGICAL_ARROW.get());
        basicItem(ModItems.CHARGED_ARROW.get());
        basicItem(ModItems.BLACKSTONE_ARROW.get());
        basicItem(ModItems.CHAOTIC_ARROW.get());
        basicItem(ModItems.BLAST_ARROW.get());
        basicItem(ModItems.CONGEAL_WIND_ARROW.get());
        basicItem(ModItems.DEW_ARROW.get());
    }

    @Override
    public ItemModelBuilder basicItem(Item item) {
        return basicItem(Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(item)));
    }

    @Override
    public ItemModelBuilder basicItem(ResourceLocation item) {
        String path = item.getPath();

        if (path.contains("/")) {
            path = folder + "/" + path;
        }
        return getBuilder(path)
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", ResourceLocation.tryParse(item.getNamespace() + ":" + "item/" + item.getPath()));
    }

    public ItemModelBuilder itemModelWithResource(Item item, String resource)
    {
        String path = Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(item)).getPath();
        if (path.contains("/"))
        {
            path = folder + "/" + path;
        }
        return getBuilder(path).parent(new ModelFile.UncheckedModelFile("item/generated")).texture("layer0", ResourceLocation.tryParse(PasterDreamMod.MOD_ID + ":" + "item/" + resource));
    }

    private void chainItem(RegistryObject<Item> chain) {
        // 由 minecraft/atlases/blocks.json 在加载图集时为原版锁链换色。
        String name = chain.getId().getPath();
        ResourceLocation sprite = mcLoc("item/chain_" + PasterDreamMod.MOD_ID + "_" + name);
        existingFileHelper.trackGenerated(sprite, TEXTURE);
        withExistingParent(name, mcLoc("item/generated")).texture("layer0", sprite);
    }

    private <T extends Block> void buttonItem(RegistryObject<T> block, RegistryObject<Block> base) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/button_inventory"))
                .texture("texture", ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID,
                        "block/" + base.getId().getPath()));
    }

    private <T extends Block> void fenceItem(RegistryObject<T> block, RegistryObject<Block> base) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/fence_inventory"))
                .texture("texture", ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID,
                        "block/" + base.getId().getPath()));
    }

    private <T extends Block> void wallItem(RegistryObject<T> block, RegistryObject<Block> base) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/wall_inventory"))
                .texture("wall", ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID,
                        "block/" + base.getId().getPath()));
    }

    private ItemModelBuilder handheldItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.fromNamespaceAndPath("minecraft", "item/handheld")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "item/" + item.getId().getPath()));
    }

    private ItemModelBuilder spawnEggItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.fromNamespaceAndPath("minecraft", "item/template_spawn_egg"));
    }

}
