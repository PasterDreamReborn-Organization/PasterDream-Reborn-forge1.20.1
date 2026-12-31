package com.pasterdream.pasterdreammod.init;

import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.picnicbasket.PicnicBasketScreen;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.shadowchest.ShadowChestScreen;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.windmoorcrate.WindMoorCrateScreen;
import com.pasterdream.pasterdreammod.world.block.machine.claypan.ClaypanScreen;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.desk.dyedreamdesk.DyedreamDeskScreen;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.desk.shadowdesk.ShadowDeskScreen;
import com.pasterdream.pasterdreammod.world.block.machine.dreamaccumulator.DreamAccumulatorScreen;
import com.pasterdream.pasterdreammod.world.block.machine.dreamcauldron.DreamCauldronScreen;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.desk.windmoordesk.WindMoorDeskScreen;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.openedmeltdreamcrystalchest.OpenedMeltDreamCrystalChestScreen;
import com.pasterdream.pasterdreammod.world.block.machine.researchtable.ResearchTableScreen;
import com.pasterdream.pasterdreammod.world.block.machine.shadowblastfurnace.ShadowBlastFurnaceScreen;
import com.pasterdream.pasterdreammod.world.block.functionblock.twilightlantern.ShadowSelectEndScreen;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.anvil.WeaponWorkshopAnvilScreen;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.blastfurnace.WeaponWorkshopBlastFurnaceScreen;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.coolerpot.WeaponWorkshopCoolerPotScreen;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.craftingtable.WeaponWorkshopCraftingTableScreen;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.grindstone.WeaponWorkshopGrindStoneScreen;
import com.pasterdream.pasterdreammod.world.item.curio.rebirthdreamcrystal.RebirthDreamCrystalScreen;
import com.pasterdream.pasterdreammod.world.item.debugitem.debugtool.screen.*;
import com.pasterdream.pasterdreammod.world.item.functionitem.mortar.MortarScreen;
import com.pasterdream.pasterdreammod.world.item.containeritem.storagebagitem.StorageBagScreen;
import com.pasterdream.pasterdreammod.world.item.containeritem.storagebagitem.LargeStorageBagScreen;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

public class ModScreens
{
    public static void register(FMLClientSetupEvent event)
    {
        event.enqueueWork(() ->
        {
            MenuScreens.register(ModMenus.CLAYPAN.get(), ClaypanScreen::new);
            MenuScreens.register(ModMenus.DREAM_CAULDRON.get(), DreamCauldronScreen::new);
            MenuScreens.register(ModMenus.MORTAR.get(), MortarScreen::new);
            MenuScreens.register(ModMenus.DYEDREAM_DESK.get(), DyedreamDeskScreen::new);
            MenuScreens.register(ModMenus.SHADOW_DESK.get(), ShadowDeskScreen::new);
            MenuScreens.register(ModMenus.WIND_MOOR_DESK.get(), WindMoorDeskScreen::new);
            MenuScreens.register(ModMenus.PICNIC_BASKET.get(), PicnicBasketScreen::new);
            MenuScreens.register(ModMenus.SHADOW_CHEST.get(), ShadowChestScreen::new);
            MenuScreens.register(ModMenus.WIND_MOOR_CRATE.get(), WindMoorCrateScreen::new);
            MenuScreens.register(ModMenus.RESEARCH_TABLE.get(), ResearchTableScreen::new);
            MenuScreens.register(ModMenus.STORAGE_BAG.get(), StorageBagScreen::new);
            MenuScreens.register(ModMenus.LARGE_STORAGE_BAG.get(), LargeStorageBagScreen::new);
            MenuScreens.register(ModMenus.OPENED_MELT_DREAM_CRYSTAL_CHEST.get(), OpenedMeltDreamCrystalChestScreen::new);
            MenuScreens.register(ModMenus.DREAM_ACCUMULATOR.get(), DreamAccumulatorScreen::new);
            MenuScreens.register(ModMenus.WEAPON_WORKSHOP_CRAFTING_TABLE.get(), WeaponWorkshopCraftingTableScreen::new);
            MenuScreens.register(ModMenus.WEAPON_WORKSHOP_BLAST_FURNACE.get(), WeaponWorkshopBlastFurnaceScreen::new);
            MenuScreens.register(ModMenus.WEAPON_WORKSHOP_COOLER_POT.get(), WeaponWorkshopCoolerPotScreen::new);
            MenuScreens.register(ModMenus.WEAPON_WORKSHOP_GRIND_STONE.get(), WeaponWorkshopGrindStoneScreen::new);
            MenuScreens.register(ModMenus.WEAPON_WORKSHOP_ANVIL.get(), WeaponWorkshopAnvilScreen::new);
            MenuScreens.register(ModMenus.SHADOW_BLAST_FURNACE.get(), ShadowBlastFurnaceScreen::new);
            MenuScreens.register(ModMenus.SHADOW_SELECT_END.get(), ShadowSelectEndScreen::new);
            MenuScreens.register(ModMenus.DEBUG_TOOL_ITEM_EDITOR.get(), DebugToolItemEditorScreen::new);
            MenuScreens.register(ModMenus.DEBUG_TOOL_BLOCK_EDITOR.get(), DebugToolBlockEditorScreen::new);
            MenuScreens.register(ModMenus.DEBUG_TOOL_ENTITY_EDITOR.get(), DebugToolEntityEditorScreen::new);
            MenuScreens.register(ModMenus.ITEM_HANDLER.get(), ItemHandlerScreen::new);
            MenuScreens.register(ModMenus.FLUID_HANDLER.get(), FluidHandlerScreen::new);
            MenuScreens.register(ModMenus.REBIRTH_DREAM_CRYSTAL.get(), RebirthDreamCrystalScreen::new);
        });
    }
}
