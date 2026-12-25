package com.pasterdream.pasterdreammod.init;

import com.pasterdream.pasterdreammod.client.renderer.CrateTrimRenderer;
import com.pasterdream.pasterdreammod.world.block.functionblock.aaroncoseye.AaroncosEyeTileRenderer;
import com.pasterdream.pasterdreammod.world.block.functionblock.aaroncoshandchest.AaroncosHandChestTileRenderer;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.shadowchest.ShadowChestBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.machine.claypan.ClaypanBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.machine.doll.qymdoll.QYMDollBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.machine.doll.uuzdoll.UUZDollBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.machine.dreamaccumulator.DreamAccumulatorBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.machine.dreamcauldron.DreamCauldronBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.functionblock.meltdreamcrystalchest.MeltDreamCrystalChestBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.openedmeltdreamcrystalchest.OpenedMeltDreamCrystalChestBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.functionblock.lifecrystal.LifeCrystalBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.machine.theendlessbookofdreamseekers.TheEndlessBookOfDreamSeekersBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.functionblock.birdsnest.BirdsNestBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.functionblock.goldenfoxsculpture.GoldenFoxSculptureBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.functionblock.desertherotomb.DesertHeroTombBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.functionblock.foxsculpture.FoxSculptureBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.functionblock.ecologyglassjar.EcologyGlassJarBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.functionblock.fireflyglassjar.FireflyGlassJarBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.functionblock.shadowdungeonportal.broken.BrokenShadowDungeonPortalTileRenderer;
import com.pasterdream.pasterdreammod.world.block.functionblock.shadowdungeonportal.repaired.ShadowDungeonPortalTileRenderer;
import com.pasterdream.pasterdreammod.world.block.functionblock.shadowvortex.ShadowVortexTileRenderer;
import com.pasterdream.pasterdreammod.world.block.functionblock.shadowhandtrap.ShadowHandTrapTileRenderer;
import com.pasterdream.pasterdreammod.world.block.functionblock.shadowbrazier.ShadowBrazierBlockRenderer;
import com.pasterdream.pasterdreammod.world.block.functionblock.twilightlantern.TwilightLanternTileRenderer;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.coolerpot.WeaponWorkshopCoolerPotBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.functionblock.windknightaltar.WindKnightAltarBlockEntityRenderer;
import com.pasterdream.pasterdreammod.world.block.planet.windjourneyplanet.slumberpalm.slumberpalmblock.SlumberPalmBlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import com.pasterdream.pasterdreammod.client.renderer.DyedreamChestRenderer;
import net.minecraft.client.renderer.Sheets;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

public class ModBlockEntityRenderer
{
    public static void FMLClientSetupEventRegister(FMLClientSetupEvent event)
    {
        event.enqueueWork(() ->
        {
            Sheets.addWoodType(ModBlocks.DYEDREAM_WOOD_TYPE);
            BlockEntityRenderers.register(ModBlockEntities.CLAYPAN.get(), ClaypanBlockEntityRenderer::new);
            BlockEntityRenderers.register(ModBlockEntities.WEAPON_WORKSHOP_COOLER_POT.get(), WeaponWorkshopCoolerPotBlockEntityRenderer::new);
        });
    }

    public static void EntityRenderersEventRegister(EntityRenderersEvent.RegisterRenderers event)
    {
        event.registerBlockEntityRenderer(ModBlockEntities.QYM_DOLL.get(), QYMDollBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.UUZ_DOLL.get(), UUZDollBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.DREAM_CAULDRON.get(), DreamCauldronBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.DYEDREAM_CHEST.get(), DyedreamChestRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.WIND_MOOR_CRATE.get(), context -> CrateTrimRenderer.WIND_MOOR_CRATE::render);
        event.registerBlockEntityRenderer(ModBlockEntities.PICNIC_BASKET.get(), context -> CrateTrimRenderer.PICNIC_BASKET::render);
        event.registerBlockEntityRenderer(ModBlockEntities.SHADOW_CHEST.get(), ShadowChestBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.THE_ENDLESS_BOOK_OF_DREAM_SEEKERS.get(), TheEndlessBookOfDreamSeekersBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.BIRDS_NEST.get(), BirdsNestBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.LIFE_CRYSTAL.get(), LifeCrystalBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.GOLDEN_FOX_SCULPTURE.get(), GoldenFoxSculptureBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.DESERT_HERO_TOMB.get(), DesertHeroTombBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.MELT_DREAM_CRYSTAL_CHEST.get(), MeltDreamCrystalChestBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.OPENED_MELT_DREAM_CRYSTAL_CHEST.get(), OpenedMeltDreamCrystalChestBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.FOX_SCULPTURE.get(), FoxSculptureBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.ECOLOGY_GLASS_JAR.get(), EcologyGlassJarBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.FIREFLY_GLASS_JAR.get(), FireflyGlassJarBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.DREAM_ACCUMULATOR.get(), DreamAccumulatorBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.BROKEN_SHADOW_DUNGEON_PORTAL.get(), BrokenShadowDungeonPortalTileRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.SHADOW_DUNGEON_PORTAL.get(), ShadowDungeonPortalTileRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.SHADOW_VORTEX.get(), ShadowVortexTileRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.SHADOW_HAND_TRAP.get(), ShadowHandTrapTileRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.SHADOW_BRAZIER.get(), ShadowBrazierBlockRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.TWILIGHT_LANTERN.get(), TwilightLanternTileRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.BREAK_WIND_KNIGHT_ALTAR.get(), WindKnightAltarBlockEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.AARONCOS_EYE.get(), AaroncosEyeTileRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.AARONCOS_HAND_CHEST.get(), AaroncosHandChestTileRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.SLUMBER_PALM.get(), SlumberPalmBlockEntityRenderer::new);
    }
}
