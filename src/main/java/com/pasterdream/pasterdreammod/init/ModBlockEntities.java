package com.pasterdream.pasterdreammod.init;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.world.block.functionblock.aaroncoseye.AaroncosEyeTileEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.aaroncoshandchest.AaroncosHandChestTileEntity;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.picnicbasket.PicnicBasketBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.shadowchest.ShadowChestBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.windmoorcrate.WindMoorCrateBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.claypan.ClaypanBlockEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.dreamtrain.DreamTrainBroadcastBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.desk.dyedreamdesk.DyedreamDeskBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.desk.shadowdesk.ShadowDeskBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.doll.qymdoll.QYMDollBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.doll.uuzdoll.UUZDollBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.dreamaccumulator.DreamAccumulatorBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.dreamcauldron.DreamCauldronBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.desk.windmoordesk.WindMoorDeskBlockEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.meltdreamcrystalchest.MeltDreamCrystalChestBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.openedmeltdreamcrystalchest.OpenedMeltDreamCrystalChestBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.researchtable.ResearchTableAddonBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.researchtable.ResearchTableBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.shadowblastfurnace.ShadowBlastFurnaceAddonBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.shadowblastfurnace.ShadowBlastFurnaceBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.theendlessbookofdreamseekers.TheEndlessBookOfDreamSeekersBlockEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.lifecrystal.LifeCrystalBlockEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.lostswordtomb.LostSwordTombBlockEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.goldenfoxsculpture.GoldenFoxSculptureBlockEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.desertherotomb.DesertHeroTombBlockEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.foxsculpture.FoxSculptureBlockEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.ecologyglassjar.EcologyGlassJarBlockEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.fireflyglassjar.FireflyGlassJarBlockEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.fireflynest.FireflyNestBlockEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.birdsnest.BirdsNestBlockEntity;
import com.pasterdream.pasterdreammod.world.block.planet.dyedreamplanet.nippyedelweiss.NippyEdelweissBlockEntity;
import com.pasterdream.pasterdreammod.world.block.planet.windjourneyplanet.slumberpalm.slumberpalmblock.SlumberPalmBlockEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.dreamspawner.DreamSpawnerBlockEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.shadowdungeonportal.broken.BrokenShadowDungeonPortalTileEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.shadowdungeonportal.repaired.ShadowDungeonPortalTileEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.shadowvortex.ShadowVortexTileEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.shadowhandtrap.ShadowHandTrapBlockEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.shadowbrazier.ShadowBrazierBlockEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.twilightlantern.TwilightLanternBlockEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.shadowbed.ShadowBedBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.anvil.WeaponWorkshopAnvilBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.blastfurnace.WeaponWorkshopBlastFurnaceAddonBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.blastfurnace.WeaponWorkshopBlastFurnaceBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.coolerpot.WeaponWorkshopCoolerPotBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.craftingtable.WeaponWorkshopCraftingTableBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.grindstone.WeaponWorkshopGrindStoneBlockEntity;
import com.pasterdream.pasterdreammod.world.block.functionblock.windknightaltar.WindKnightAltarBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.dyedreamchest.DyedreamChestBlockEntity;
import com.google.common.collect.ImmutableSet;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities
{
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, PasterDreamMod.MOD_ID);
    public static final RegistryObject<BlockEntityType<DyedreamChestBlockEntity>> DYEDREAM_CHEST = BLOCK_ENTITIES.register("dyedream_chest",
            () -> BlockEntityType.Builder.of(DyedreamChestBlockEntity::new, ModBlocks.DYEDREAM_CHEST.get()).build(null));

    // 原版告示牌的编辑、同步和雕纹书架的存档都依赖对应的原版方块实体类型。
    public static void registerDyedreamBlocks() {
        extend(BlockEntityType.SIGN, ModBlocks.DYEDREAM_SIGN.get(), ModBlocks.DYEDREAM_WALL_SIGN.get());
        extend(BlockEntityType.HANGING_SIGN, ModBlocks.DYEDREAM_HANGING_SIGN.get(), ModBlocks.DYEDREAM_WALL_HANGING_SIGN.get());
        extend(BlockEntityType.CHISELED_BOOKSHELF, ModBlocks.DYEDREAM_CHISELED_BOOKSHELF.get());
    }

    private static void extend(BlockEntityType<?> type, Block... blocks) {
        type.validBlocks = ImmutableSet.<Block>builder().addAll(type.validBlocks).add(blocks).build();
    }


    public static final RegistryObject<BlockEntityType<QYMDollBlockEntity>> QYM_DOLL = BLOCK_ENTITIES.register("qym_doll", () -> BlockEntityType.Builder.of(QYMDollBlockEntity::new, ModBlocks.QYM_DOLL.get()).build(null));
    public static final RegistryObject<BlockEntityType<UUZDollBlockEntity>> UUZ_DOLL = BLOCK_ENTITIES.register("uuz_doll", () -> BlockEntityType.Builder.of(UUZDollBlockEntity::new, ModBlocks.UUZ_DOLL.get()).build(null));
    public static final RegistryObject<BlockEntityType<ClaypanBlockEntity>> CLAYPAN = BLOCK_ENTITIES.register("claypan", () -> BlockEntityType.Builder.of(ClaypanBlockEntity::new, ModBlocks.CLAYPAN.get()).build(null));
    public static final RegistryObject<BlockEntityType<DreamCauldronBlockEntity>> DREAM_CAULDRON = BLOCK_ENTITIES.register("dream_cauldron", () -> BlockEntityType.Builder.of(DreamCauldronBlockEntity::new, ModBlocks.DREAM_CAULDRON.get()).build(null));
    public static final RegistryObject<BlockEntityType<DyedreamDeskBlockEntity>> DYEDREAM_DESK = BLOCK_ENTITIES.register("dyedream_desk", () -> BlockEntityType.Builder.of(DyedreamDeskBlockEntity::new, ModBlocks.DYEDREAM_DESK.get()).build(null));
    public static final RegistryObject<BlockEntityType<ShadowDeskBlockEntity>> SHADOW_DESK = BLOCK_ENTITIES.register("shadow_desk", () -> BlockEntityType.Builder.of(ShadowDeskBlockEntity::new, ModBlocks.SHADOW_DESK.get()).build(null));
    public static final RegistryObject<BlockEntityType<WindMoorDeskBlockEntity>> WIND_MOOR_DESK = BLOCK_ENTITIES.register("wind_moot_desk", () -> BlockEntityType.Builder.of(WindMoorDeskBlockEntity::new, ModBlocks.WIND_MOOR_DESK.get()).build(null));
    public static final RegistryObject<BlockEntityType<PicnicBasketBlockEntity>> PICNIC_BASKET = BLOCK_ENTITIES.register("picnic_basket", () -> BlockEntityType.Builder.of(PicnicBasketBlockEntity::new, ModBlocks.PICNIC_BASKET.get()).build(null));
    public static final RegistryObject<BlockEntityType<ShadowChestBlockEntity>> SHADOW_CHEST = BLOCK_ENTITIES.register("shadow_chest", () -> BlockEntityType.Builder.of(ShadowChestBlockEntity::new, ModBlocks.SHADOW_CHEST.get()).build(null));
    public static final RegistryObject<BlockEntityType<WindMoorCrateBlockEntity>> WIND_MOOR_CRATE = BLOCK_ENTITIES.register("wind_moor_crate", () -> BlockEntityType.Builder.of(WindMoorCrateBlockEntity::new, ModBlocks.WIND_MOOR_CRATE.get()).build(null));
    public static final RegistryObject<BlockEntityType<TheEndlessBookOfDreamSeekersBlockEntity>> THE_ENDLESS_BOOK_OF_DREAM_SEEKERS = BLOCK_ENTITIES.register("the_endless_book_of_dream_seekers", () -> BlockEntityType.Builder.of(TheEndlessBookOfDreamSeekersBlockEntity::new, ModBlocks.THE_ENDLESS_BOOK_OF_DREAM_SEEKERS.get()).build(null));
    public static final RegistryObject<BlockEntityType<ResearchTableBlockEntity>> RESEARCH_TABLE = BLOCK_ENTITIES.register("research_table", () -> BlockEntityType.Builder.of(ResearchTableBlockEntity::new, ModBlocks.RESEARCH_TABLE.get()).build(null));
    public static final RegistryObject<BlockEntityType<ResearchTableAddonBlockEntity>> RESEARCH_TABLE_ADDON = BLOCK_ENTITIES.register("research_table_addon", () -> BlockEntityType.Builder.of(ResearchTableAddonBlockEntity::new, ModBlocks.RESEARCH_TABLE.get()).build(null));
    public static final RegistryObject<BlockEntityType<LostSwordTombBlockEntity>> LOST_SWORD_TOMB = BLOCK_ENTITIES.register("lost_sword_tomb", () -> BlockEntityType.Builder.of(LostSwordTombBlockEntity::new, ModBlocks.LOST_SWORD_TOMB.get()).build(null));
    public static final RegistryObject<BlockEntityType<LifeCrystalBlockEntity>> LIFE_CRYSTAL = BLOCK_ENTITIES.register("life_crystal", () -> BlockEntityType.Builder.of(LifeCrystalBlockEntity::new, ModBlocks.LIFE_CRYSTAL.get()).build(null));
    public static final RegistryObject<BlockEntityType<GoldenFoxSculptureBlockEntity>> GOLDEN_FOX_SCULPTURE = BLOCK_ENTITIES.register("golden_fox_sculpture", () -> BlockEntityType.Builder.of(GoldenFoxSculptureBlockEntity::new, ModBlocks.GOLDEN_FOX_SCULPTURE.get()).build(null));
    public static final RegistryObject<BlockEntityType<DesertHeroTombBlockEntity>> DESERT_HERO_TOMB = BLOCK_ENTITIES.register("desert_hero_tomb", () -> BlockEntityType.Builder.of(DesertHeroTombBlockEntity::new, ModBlocks.DESERT_HERO_TOMB.get()).build(null));
    public static final RegistryObject<BlockEntityType<MeltDreamCrystalChestBlockEntity>> MELT_DREAM_CRYSTAL_CHEST = BLOCK_ENTITIES.register("melt_dream_crystal_chest", () -> BlockEntityType.Builder.of(MeltDreamCrystalChestBlockEntity::new, ModBlocks.MELT_DREAM_CRYSTAL_CHEST.get()).build(null));
    public static final RegistryObject<BlockEntityType<OpenedMeltDreamCrystalChestBlockEntity>> OPENED_MELT_DREAM_CRYSTAL_CHEST = BLOCK_ENTITIES.register("opened_melt_dream_crystal_chest", () -> BlockEntityType.Builder.of(OpenedMeltDreamCrystalChestBlockEntity::new, ModBlocks.OPENED_MELT_DREAM_CRYSTAL_CHEST.get()).build(null));
    public static final RegistryObject<BlockEntityType<FoxSculptureBlockEntity>> FOX_SCULPTURE = BLOCK_ENTITIES.register("fox_sculpture", () -> BlockEntityType.Builder.of(FoxSculptureBlockEntity::new, ModBlocks.FOX_SCULPTURE.get()).build(null));
    public static final RegistryObject<BlockEntityType<EcologyGlassJarBlockEntity>> ECOLOGY_GLASS_JAR = BLOCK_ENTITIES.register("ecology_glass_jar", () -> BlockEntityType.Builder.of(EcologyGlassJarBlockEntity::new, ModBlocks.ECOLOGY_GLASS_JAR.get()).build(null));
    public static final RegistryObject<BlockEntityType<FireflyGlassJarBlockEntity>> FIREFLY_GLASS_JAR = BLOCK_ENTITIES.register("firefly_glass_jar", () -> BlockEntityType.Builder.of(FireflyGlassJarBlockEntity::new, ModBlocks.FIREFLY_GLASS_JAR.get()).build(null));
    public static final RegistryObject<BlockEntityType<FireflyNestBlockEntity>> FIREFLY_NEST = BLOCK_ENTITIES.register("firefly_nest", () -> BlockEntityType.Builder.of(FireflyNestBlockEntity::new, ModBlocks.FIREFLY_NEST.get()).build(null));
    public static final RegistryObject<BlockEntityType<BirdsNestBlockEntity>> BIRDS_NEST = BLOCK_ENTITIES.register("birds_nest", () -> BlockEntityType.Builder.of(BirdsNestBlockEntity::new, ModBlocks.BIRDS_NEST.get()).build(null));
    public static final RegistryObject<BlockEntityType<NippyEdelweissBlockEntity>> NIPPY_EDELWEISS = BLOCK_ENTITIES.register("nippy_edelweiss", () -> BlockEntityType.Builder.of(NippyEdelweissBlockEntity::new, ModBlocks.NIPPY_EDELWEISS.get()).build(null));
    public static final RegistryObject<BlockEntityType<DreamAccumulatorBlockEntity>> DREAM_ACCUMULATOR = BLOCK_ENTITIES.register("dream_accumulator", () -> BlockEntityType.Builder.of(DreamAccumulatorBlockEntity::new, ModBlocks.DREAM_ACCUMULATOR.get()).build(null));
    public static final RegistryObject<BlockEntityType<DreamSpawnerBlockEntity>> DREAM_SPAWNER = BLOCK_ENTITIES.register("dream_spawner", () -> BlockEntityType.Builder.of(DreamSpawnerBlockEntity::new, ModBlocks.DREAM_SPAWNER.get()).build(null));
    public static final RegistryObject<BlockEntityType<BrokenShadowDungeonPortalTileEntity>> BROKEN_SHADOW_DUNGEON_PORTAL = BLOCK_ENTITIES.register("broken_shadow_dungeon_portal", () -> BlockEntityType.Builder.of(BrokenShadowDungeonPortalTileEntity::new, ModBlocks.BROKEN_SHADOW_DUNGEON_PORTAL.get()).build(null));
    public static final RegistryObject<BlockEntityType<ShadowDungeonPortalTileEntity>> SHADOW_DUNGEON_PORTAL = BLOCK_ENTITIES.register("shadow_dungeon_portal", () -> BlockEntityType.Builder.of(ShadowDungeonPortalTileEntity::new, ModBlocks.SHADOW_DUNGEON_PORTAL.get()).build(null));
    public static final RegistryObject<BlockEntityType<ShadowVortexTileEntity>> SHADOW_VORTEX = BLOCK_ENTITIES.register("shadow_vortex", () -> BlockEntityType.Builder.of(ShadowVortexTileEntity::new, ModBlocks.SHADOW_VORTEX.get()).build(null));
    public static final RegistryObject<BlockEntityType<ShadowHandTrapBlockEntity>> SHADOW_HAND_TRAP = BLOCK_ENTITIES.register("shadow_hand_trap", () -> BlockEntityType.Builder.of(ShadowHandTrapBlockEntity::new, ModBlocks.SHADOW_HAND_TRAP.get()).build(null));
    public static final RegistryObject<BlockEntityType<ShadowBrazierBlockEntity>> SHADOW_BRAZIER = BLOCK_ENTITIES.register("shadow_brazier", () -> BlockEntityType.Builder.of(ShadowBrazierBlockEntity::new, ModBlocks.SHADOW_BRAZIER.get()).build(null));
    public static final RegistryObject<BlockEntityType<WeaponWorkshopCraftingTableBlockEntity>> WEAPON_WORKSHOP_CRAFTING_TABLE = BLOCK_ENTITIES.register("weapon_workshop_crafting_table", () -> BlockEntityType.Builder.of(WeaponWorkshopCraftingTableBlockEntity::new, ModBlocks.WEAPON_WORKSHOP_CRAFTING_TABLE.get()).build(null));
    public static final RegistryObject<BlockEntityType<WeaponWorkshopAnvilBlockEntity>> WEAPON_WORKSHOP_ANVIL = BLOCK_ENTITIES.register("weapon_workshop_anvil", () -> BlockEntityType.Builder.of(WeaponWorkshopAnvilBlockEntity::new, ModBlocks.WEAPON_WORKSHOP_ANVIL.get()).build(null));
    public static final RegistryObject<BlockEntityType<WeaponWorkshopCoolerPotBlockEntity>> WEAPON_WORKSHOP_COOLER_POT = BLOCK_ENTITIES.register("weapon_workshop_cooler_pot", () -> BlockEntityType.Builder.of(WeaponWorkshopCoolerPotBlockEntity::new, ModBlocks.WEAPON_WORKSHOP_COOLER_POT.get()).build(null));
    public static final RegistryObject<BlockEntityType<WeaponWorkshopGrindStoneBlockEntity>> WEAPON_WORKSHOP_GRIND_STONE = BLOCK_ENTITIES.register("weapon_workshop_grind_stone", () -> BlockEntityType.Builder.of(WeaponWorkshopGrindStoneBlockEntity::new, ModBlocks.WEAPON_WORKSHOP_GRIND_STONE.get()).build(null));
    public static final RegistryObject<BlockEntityType<WeaponWorkshopBlastFurnaceBlockEntity>> WEAPON_WORKSHOP_BLAST_FURNACE = BLOCK_ENTITIES.register("weapon_workshop_blast_furnace", () -> BlockEntityType.Builder.of(WeaponWorkshopBlastFurnaceBlockEntity::new, ModBlocks.WEAPON_WORKSHOP_BLAST_FURNACE.get()).build(null));
    public static final RegistryObject<BlockEntityType<WeaponWorkshopBlastFurnaceAddonBlockEntity>> WEAPON_WORKSHOP_BLAST_FURNACE_ADDON = BLOCK_ENTITIES.register("weapon_workshop_blast_furnace_addon", () -> BlockEntityType.Builder.of(WeaponWorkshopBlastFurnaceAddonBlockEntity::new, ModBlocks.WEAPON_WORKSHOP_BLAST_FURNACE.get()).build(null));
    public static final RegistryObject<BlockEntityType<TwilightLanternBlockEntity>> TWILIGHT_LANTERN = BLOCK_ENTITIES.register("twilight_lantern", () -> BlockEntityType.Builder.of(TwilightLanternBlockEntity::new, ModBlocks.TWILIGHT_LANTERN.get()).build(null));
    public static final RegistryObject<BlockEntityType<ShadowBedBlockEntity>> SHADOW_BED = BLOCK_ENTITIES.register("shadow_bed", () -> BlockEntityType.Builder.of(ShadowBedBlockEntity::new, ModBlocks.SHADOW_BED.get()).build(null));
    public static final RegistryObject<BlockEntityType<ShadowBlastFurnaceBlockEntity>> SHADOW_BLAST_FURNACE = BLOCK_ENTITIES.register("shadow_blast_furnace", () -> BlockEntityType.Builder.of(ShadowBlastFurnaceBlockEntity::new, ModBlocks.SHADOW_BLAST_FURNACE.get()).build(null));
    public static final RegistryObject<BlockEntityType<ShadowBlastFurnaceAddonBlockEntity>> SHADOW_BLAST_FURNACE_ADDON = BLOCK_ENTITIES.register("shadow_blast_furnace_addon", () -> BlockEntityType.Builder.of(ShadowBlastFurnaceAddonBlockEntity::new, ModBlocks.SHADOW_BLAST_FURNACE.get()).build(null));
    public static final RegistryObject<BlockEntityType<WindKnightAltarBlockEntity>> BREAK_WIND_KNIGHT_ALTAR = BLOCK_ENTITIES.register("break_wind_knight_altar", () -> BlockEntityType.Builder.of(WindKnightAltarBlockEntity::new, ModBlocks.BREAK_WIND_KNIGHT_ALTAR.get()).build(null));
    public static final RegistryObject<BlockEntityType<AaroncosEyeTileEntity>> AARONCOS_EYE = BLOCK_ENTITIES.register("aaroncos_eye", () -> BlockEntityType.Builder.of(AaroncosEyeTileEntity::new, ModBlocks.AARONCOS_EYE.get()).build(null));
    public static final RegistryObject<BlockEntityType<AaroncosHandChestTileEntity>> AARONCOS_HAND_CHEST = BLOCK_ENTITIES.register("aaroncos_hand_chest", () -> BlockEntityType.Builder.of(AaroncosHandChestTileEntity::new, ModBlocks.AARONCOS_HAND_CHEST.get()).build(null));
    public static final RegistryObject<BlockEntityType<DreamTrainBroadcastBlockEntity>> DREAM_TRAIN_BROADCAST = BLOCK_ENTITIES.register("dream_train_broadcast", () -> BlockEntityType.Builder.of(DreamTrainBroadcastBlockEntity::new, ModBlocks.DREAM_TRAIN_STRUCTURE.get()).build(null));
    public static final RegistryObject<BlockEntityType<SlumberPalmBlockEntity>> SLUMBER_PALM = BLOCK_ENTITIES.register("slumber_palm_block", () -> BlockEntityType.Builder.of(SlumberPalmBlockEntity::new, ModBlocks.SLUMBER_PALM_BLOCK.get(), ModBlocks.SLUMBER_PALM_WALL_BLOCK.get()).build(null));

    public static void register(IEventBus eventBus)
    {
        BLOCK_ENTITIES.register(eventBus);
    }
}
