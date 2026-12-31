package com.pasterdream.pasterdreammod.init;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.picnicbasket.PicnicBasketBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.picnicbasket.PicnicBasketMenu;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.shadowchest.ShadowChestBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.shadowchest.ShadowChestMenu;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.windmoorcrate.WindMoorCrateBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.crate.windmoorcrate.WindMoorCrateMenu;
import com.pasterdream.pasterdreammod.world.block.machine.claypan.ClaypanBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.claypan.ClaypanMenu;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.desk.dyedreamdesk.DyedreamDeskBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.desk.dyedreamdesk.DyedreamDeskMenu;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.desk.shadowdesk.ShadowDeskBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.desk.shadowdesk.ShadowDeskMenu;
import com.pasterdream.pasterdreammod.world.block.machine.dreamaccumulator.DreamAccumulatorBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.dreamaccumulator.DreamAccumulatorMenu;
import com.pasterdream.pasterdreammod.world.block.machine.dreamcauldron.DreamCauldronBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.dreamcauldron.DreamCauldronMenu;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.desk.windmoordesk.WindMoorDeskBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.desk.windmoordesk.WindMoorDeskMenu;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.openedmeltdreamcrystalchest.OpenedMeltDreamCrystalChestBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.itemcontainer.openedmeltdreamcrystalchest.OpenedMeltDreamCrystalChestMenu;
import com.pasterdream.pasterdreammod.world.block.machine.researchtable.ResearchTableBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.researchtable.ResearchTableMenu;
import com.pasterdream.pasterdreammod.world.block.machine.shadowblastfurnace.ShadowBlastFurnaceBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.shadowblastfurnace.ShadowBlastFurnaceMenu;
import com.pasterdream.pasterdreammod.world.block.functionblock.twilightlantern.ShadowSelectEndMenu;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.anvil.WeaponWorkshopAnvilBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.anvil.WeaponWorkshopAnvilMenu;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.blastfurnace.WeaponWorkshopBlastFurnaceBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.blastfurnace.WeaponWorkshopBlastFurnaceMenu;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.coolerpot.WeaponWorkshopCoolerPotBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.coolerpot.WeaponWorkshopCoolerPotMenu;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.craftingtable.WeaponWorkshopCraftingTableBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.craftingtable.WeaponWorkshopCraftingTableMenu;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.grindstone.WeaponWorkshopGrindStoneBlockEntity;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.grindstone.WeaponWorkshopGrindStoneMenu;
import com.pasterdream.pasterdreammod.world.item.curio.rebirthdreamcrystal.RebirthDreamCrystalMenu;
import com.pasterdream.pasterdreammod.world.item.debugitem.debugtool.menu.*;
import com.pasterdream.pasterdreammod.world.item.functionitem.mortar.MortarMenu;
import com.pasterdream.pasterdreammod.world.item.containeritem.storagebagitem.StorageBagMenu;
import com.pasterdream.pasterdreammod.world.item.containeritem.storagebagitem.LargeStorageBagMenu;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModMenus
{
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(ForgeRegistries.MENU_TYPES, PasterDreamMod.MOD_ID);

    public static final RegistryObject<MenuType<ClaypanMenu>> CLAYPAN = MENUS.register("claypan", () -> IForgeMenuType.create((windowId, inv, data) ->
    {
        BlockEntity blockEntity = inv.player.level().getBlockEntity(data.readBlockPos());
        return new ClaypanMenu(windowId, inv, (ClaypanBlockEntity)blockEntity);
    }));

    public static final RegistryObject<MenuType<DreamCauldronMenu>> DREAM_CAULDRON = MENUS.register("dream_cauldron", () -> IForgeMenuType.create((windowId, inv, data) ->
    {
        BlockEntity blockEntity = inv.player.level().getBlockEntity(data.readBlockPos());
        return new DreamCauldronMenu(windowId, inv, (DreamCauldronBlockEntity)blockEntity);
    }));

    public static final RegistryObject<MenuType<MortarMenu>> MORTAR = MENUS.register("mortar", () -> IForgeMenuType.create((id, inventory, data) ->
    {
        InteractionHand hand = data.readBoolean() ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
        ItemStack stack = inventory.player.getItemInHand(hand);
        return new MortarMenu(id, inventory, stack, hand);
    }));

    public static final RegistryObject<MenuType<DyedreamDeskMenu>> DYEDREAM_DESK = MENUS.register("dyedream_desk", () -> IForgeMenuType.create((windowId, inv, data) ->
    {
        BlockEntity blockEntity = inv.player.level().getBlockEntity(data.readBlockPos());
        return new DyedreamDeskMenu(windowId, inv, (DyedreamDeskBlockEntity) blockEntity);
    }));

    public static final RegistryObject<MenuType<ShadowDeskMenu>> SHADOW_DESK = MENUS.register("shadow_desk", () -> IForgeMenuType.create((windowId, inv, data) ->
    {
        BlockEntity blockEntity = inv.player.level().getBlockEntity(data.readBlockPos());
        return new ShadowDeskMenu(windowId, inv, (ShadowDeskBlockEntity) blockEntity);
    }));

    public static final RegistryObject<MenuType<WindMoorDeskMenu>> WIND_MOOR_DESK = MENUS.register("wind_moor_desk", () -> IForgeMenuType.create((windowId, inv, data) ->
    {
        BlockEntity blockEntity = inv.player.level().getBlockEntity(data.readBlockPos());
        return new WindMoorDeskMenu(windowId, inv, (WindMoorDeskBlockEntity) blockEntity);
    }));

    public static final RegistryObject<MenuType<PicnicBasketMenu>> PICNIC_BASKET = MENUS.register("picnic_basket", () -> IForgeMenuType.create((windowId, inv, data) ->
    {
        BlockEntity blockEntity = inv.player.level().getBlockEntity(data.readBlockPos());
        return new PicnicBasketMenu(windowId, inv, (PicnicBasketBlockEntity) blockEntity);
    }));

    public static final RegistryObject<MenuType<ShadowChestMenu>> SHADOW_CHEST = MENUS.register("shadow_chest", () -> IForgeMenuType.create((windowId, inv, data) ->
    {
        BlockEntity blockEntity = inv.player.level().getBlockEntity(data.readBlockPos());
        return new ShadowChestMenu(windowId, inv, (ShadowChestBlockEntity) blockEntity);
    }));

    public static final RegistryObject<MenuType<WindMoorCrateMenu>> WIND_MOOR_CRATE = MENUS.register("wind_moor_crate", () -> IForgeMenuType.create((windowId, inv, data) ->
    {
        BlockEntity blockEntity = inv.player.level().getBlockEntity(data.readBlockPos());
        return new WindMoorCrateMenu(windowId, inv, (WindMoorCrateBlockEntity) blockEntity);
    }));

    public static final RegistryObject<MenuType<ResearchTableMenu>> RESEARCH_TABLE = MENUS.register("research_table", () -> IForgeMenuType.create((windowId, inv, data) ->
    {
        BlockEntity blockEntity = inv.player.level().getBlockEntity(data.readBlockPos());
        return new ResearchTableMenu(windowId, inv, (ResearchTableBlockEntity) blockEntity);
    }));

    public static final RegistryObject<MenuType<StorageBagMenu>> STORAGE_BAG = MENUS.register("storage_bag", () -> IForgeMenuType.create(StorageBagMenu::new));
    public static final RegistryObject<MenuType<LargeStorageBagMenu>> LARGE_STORAGE_BAG = MENUS.register("large_storage_bag", () -> IForgeMenuType.create(LargeStorageBagMenu::new));

    public static final RegistryObject<MenuType<OpenedMeltDreamCrystalChestMenu>> OPENED_MELT_DREAM_CRYSTAL_CHEST = MENUS.register("opened_melt_dream_crystal_chest", () -> IForgeMenuType.create((windowId, inv, data) ->
    {
        BlockEntity blockEntity = inv.player.level().getBlockEntity(data.readBlockPos());
        return new OpenedMeltDreamCrystalChestMenu(windowId, inv, (OpenedMeltDreamCrystalChestBlockEntity) blockEntity);
    }));

    public static final RegistryObject<MenuType<DreamAccumulatorMenu>> DREAM_ACCUMULATOR = MENUS.register("dream_accumulator", () -> IForgeMenuType.create((windowId, inv, data) ->
    {
        BlockEntity blockEntity = inv.player.level().getBlockEntity(data.readBlockPos());
        return new DreamAccumulatorMenu(windowId, inv, (DreamAccumulatorBlockEntity) blockEntity);
    }));

    public static final RegistryObject<MenuType<WeaponWorkshopCraftingTableMenu>> WEAPON_WORKSHOP_CRAFTING_TABLE = MENUS.register("weapon_workshop_crafting_table", () -> IForgeMenuType.create((windowId, inv, data) ->
    {
        BlockEntity blockEntity = inv.player.level().getBlockEntity(data.readBlockPos());
        return new WeaponWorkshopCraftingTableMenu(windowId, inv, (WeaponWorkshopCraftingTableBlockEntity) blockEntity);
    }));

    public static final RegistryObject<MenuType<WeaponWorkshopBlastFurnaceMenu>> WEAPON_WORKSHOP_BLAST_FURNACE = MENUS.register("weapon_workshop_blast_furnace", () -> IForgeMenuType.create((windowId, inv, data) ->
    {
        BlockEntity blockEntity = inv.player.level().getBlockEntity(data.readBlockPos());
        return new WeaponWorkshopBlastFurnaceMenu(windowId, inv, (WeaponWorkshopBlastFurnaceBlockEntity) blockEntity);
    }));

    public static final RegistryObject<MenuType<WeaponWorkshopCoolerPotMenu>> WEAPON_WORKSHOP_COOLER_POT = MENUS.register("weapon_workshop_cooler_pot", () -> IForgeMenuType.create((windowId, inv, data) ->
    {
        BlockEntity blockEntity = inv.player.level().getBlockEntity(data.readBlockPos());
        return new WeaponWorkshopCoolerPotMenu(windowId, inv, (WeaponWorkshopCoolerPotBlockEntity) blockEntity);
    }));

    public static final RegistryObject<MenuType<WeaponWorkshopGrindStoneMenu>> WEAPON_WORKSHOP_GRIND_STONE = MENUS.register("weapon_workshop_grind_stone", () -> IForgeMenuType.create((windowId, inv, data) ->
    {
        BlockEntity blockEntity = inv.player.level().getBlockEntity(data.readBlockPos());
        return new WeaponWorkshopGrindStoneMenu(windowId, inv, (WeaponWorkshopGrindStoneBlockEntity) blockEntity);
    }));

    public static final RegistryObject<MenuType<WeaponWorkshopAnvilMenu>> WEAPON_WORKSHOP_ANVIL = MENUS.register("weapon_workshop_anvil", () -> IForgeMenuType.create((windowId, inv, data) ->
    {
        BlockEntity blockEntity = inv.player.level().getBlockEntity(data.readBlockPos());
        return new WeaponWorkshopAnvilMenu(windowId, inv, (WeaponWorkshopAnvilBlockEntity) blockEntity);
    }));

    public static final RegistryObject<MenuType<ShadowBlastFurnaceMenu>> SHADOW_BLAST_FURNACE = MENUS.register("shadow_blast_furnace", () -> IForgeMenuType.create((windowId, inv, data) ->
    {
        BlockEntity blockEntity = inv.player.level().getBlockEntity(data.readBlockPos());
        return new ShadowBlastFurnaceMenu(windowId, inv, (ShadowBlastFurnaceBlockEntity) blockEntity);
    }));

    public static final RegistryObject<MenuType<ShadowSelectEndMenu>> SHADOW_SELECT_END = MENUS.register("shadow_select_end", () -> IForgeMenuType.create((windowId, inv, data) -> new ShadowSelectEndMenu(windowId, inv)));

    public static final RegistryObject<MenuType<DebugToolItemEditorMenu>> DEBUG_TOOL_ITEM_EDITOR = MENUS.register("debug_tool_item_editor", () -> IForgeMenuType.create((windowId, playerInventory, data) -> new DebugToolItemEditorMenu(windowId, playerInventory)));
    public static final RegistryObject<MenuType<DebugToolBlockEditorMenu>> DEBUG_TOOL_BLOCK_EDITOR = MENUS.register("debug_tool_block_editor", () -> IForgeMenuType.create(DebugToolBlockEditorMenu::new));
    public static final RegistryObject<MenuType<DebugToolEntityEditorMenu>> DEBUG_TOOL_ENTITY_EDITOR = MENUS.register("debug_tool_entity_editor", () -> IForgeMenuType.create(DebugToolEntityEditorMenu::new));
    public static final RegistryObject<MenuType<ItemHandlerMenu>> ITEM_HANDLER = MENUS.register("item_handler", () -> IForgeMenuType.create(ItemHandlerMenu::new));
    public static final RegistryObject<MenuType<FluidHandlerMenu>> FLUID_HANDLER = MENUS.register("fluid_handler", () -> IForgeMenuType.create(FluidHandlerMenu::new));

    public static final RegistryObject<MenuType<RebirthDreamCrystalMenu>> REBIRTH_DREAM_CRYSTAL = MENUS.register("rebirth_dream_crystal", () -> IForgeMenuType.create((windowId, playerInventory, data) -> new RebirthDreamCrystalMenu(windowId, playerInventory)));

    public static void register(IEventBus eventBus)
    {
        MENUS.register(eventBus);
    }
}
