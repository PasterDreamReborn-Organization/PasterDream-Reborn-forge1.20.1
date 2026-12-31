package com.pasterdream.pasterdreammod.compat.jei;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.config.PasterDreamClientConfig;
import com.pasterdream.pasterdreammod.compat.jei.brewingrecipe.FortuneJellyJeiBrewingRecipe;
import com.pasterdream.pasterdreammod.compat.jei.info.ModJEIInfoRegistry;
import com.pasterdream.pasterdreammod.compat.jei.fluidcontainerrelation.FluidContainerRecipeCategory;
import com.pasterdream.pasterdreammod.compat.jei.shadowblastfurnacerecipe.ShadowBlastFurnaceJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.shadowblastfurnacerecipe.ShadowBlastFurnaceRecipeCategory;
import com.pasterdream.pasterdreammod.compat.jei.weaponworkshopcraftingtablerecipe.WeaponWorkshopCraftingTableJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.weaponworkshopcraftingtablerecipe.WeaponWorkshopCraftingTableRecipeCategory;
import com.pasterdream.pasterdreammod.helper.fluidcontainercapability.FluidContainerRelation;
import com.pasterdream.pasterdreammod.helper.fluidcontainercapability.GetAllFluidContainerCapability;
import com.pasterdream.pasterdreammod.helper.potionhelper.GenericMobEffect;
import com.pasterdream.pasterdreammod.helper.potionhelper.PotionHelper;
import com.pasterdream.pasterdreammod.world.block.machine.shadowblastfurnace.ShadowBlastFurnaceRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.shadowblastfurnace.ShadowBlastFurnaceScreen;
import com.pasterdream.pasterdreammod.world.block.machine.weaponworkshop.craftingtable.WeaponWorkshopCraftingTableRecipe;
import mezz.jei.api.recipe.vanilla.IJeiBrewingRecipe;
import com.pasterdream.pasterdreammod.compat.jei.claypanrecipe.ClaypanJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.claypanrecipe.ClaypanRecipeCategory;
import com.pasterdream.pasterdreammod.compat.jei.dreamaccumulatorrecipe.DreamAccumulatorJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.dreamaccumulatorrecipe.DreamAccumulatorRecipeCategory;
import com.pasterdream.pasterdreammod.compat.jei.dreamcauldronrecipe.CauldronBrewRecipeCatalog;
import com.pasterdream.pasterdreammod.compat.jei.dreamcauldronrecipe.DreamCauldronJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.dreamcauldronrecipe.DreamCauldronRecipeCategory;
import com.pasterdream.pasterdreammod.compat.jei.dreamcauldronrecipe.ElixirBottleSubtypeInterpreter;
import com.pasterdream.pasterdreammod.compat.jei.mortarrecipe.MortarJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.mortarrecipe.MortarRecipeCategory;
import com.pasterdream.pasterdreammod.compat.jei.dyedreamcontamination.DyedreamContaminationJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.dyedreamcontamination.DyedreamContaminationRecipeCategory;
import com.pasterdream.pasterdreammod.world.block.functionblock.portal.dyedreamcrack.DyedreamContaminationRecipe;
import com.pasterdream.pasterdreammod.compat.jei.researchtablecopy.ResearchTableCopyJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.researchtablecopy.ResearchTableCopyRecipeCategory;
import com.pasterdream.pasterdreammod.compat.jei.researchtableresearch.ResearchTableResearchJEIRecipe;
import com.pasterdream.pasterdreammod.compat.jei.researchtableresearch.ResearchTableResearchRecipeCategory;
import com.pasterdream.pasterdreammod.init.ModBlocks;
import com.pasterdream.pasterdreammod.init.ModFluids;
import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.init.ModPotions;
import com.pasterdream.pasterdreammod.init.ModRecipes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import com.pasterdream.pasterdreammod.world.block.machine.claypan.ClaypanRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.claypan.ClaypanScreen;
import com.pasterdream.pasterdreammod.world.block.machine.dreamaccumulator.DreamAccumulatorRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.dreamaccumulator.DreamAccumulatorScreen;
import com.pasterdream.pasterdreammod.world.block.machine.dreamcauldron.DreamCauldronRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.dreamcauldron.potion.PotionEffectCodec;
import com.pasterdream.pasterdreammod.world.item.containeritem.fluidcontainer.elixirbottle.ElixirBottleItem;
import com.pasterdream.pasterdreammod.world.block.machine.researchtable.ResearchTableCopyRecipe;
import com.pasterdream.pasterdreammod.world.block.machine.researchtable.ResearchTableResearchRecipe;
import com.pasterdream.pasterdreammod.world.item.curio.RedDewRingItem;
import com.pasterdream.pasterdreammod.world.item.curio.StrikeRingItem;
import com.pasterdream.pasterdreammod.world.item.debugitem.lootgenerator.LootGeneratorItem;
import com.pasterdream.pasterdreammod.world.item.functionitem.mortar.MortarRecipe;
import com.pasterdream.pasterdreammod.world.item.functionitem.mortar.MortarScreen;
import com.pasterdream.pasterdreammod.world.item.functionitem.prophecycard.ProphecyCardItem;
import com.pasterdream.pasterdreammod.world.item.functionitem.potionbottle.PotionBottleItem;
import com.pasterdream.pasterdreammod.world.item.functionitem.potionbottle.PotionBottleRegistry;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.forge.ForgeTypes;
import mezz.jei.api.ingredients.subtypes.IIngredientSubtypeInterpreter;
import mezz.jei.api.registration.*;
import mezz.jei.api.runtime.IEditModeConfig;
import mezz.jei.api.runtime.IJeiRuntime;
import mezz.jei.api.runtime.IIngredientManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraftforge.fluids.FluidStack;


import java.util.ArrayList;

import java.util.List;
import java.util.stream.Collectors;

@JeiPlugin
public class ModJEIPlugin implements IModPlugin
{
    @Override
    public ResourceLocation getPluginUid()
    {
        return ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, "jei_plugin");
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration)
    {
        ClientLevel level = Minecraft.getInstance().level;
        if (level != null)
        {
            RecipeManager recipeManager = level.getRecipeManager();

            List<ClaypanRecipe> claypanRecipes = recipeManager.getAllRecipesFor(ModRecipes.CLAYPAN.get());
            List<DreamCauldronRecipe> dreamCauldronRecipes = recipeManager.getAllRecipesFor(ModRecipes.DREAM_CAULDRON.get());
            List<MortarRecipe> mortarRecipes = recipeManager.getAllRecipesFor(ModRecipes.MORTAR.get());
            List<ResearchTableCopyRecipe> researchTableCopyRecipes = recipeManager.getAllRecipesFor(ModRecipes.RESEARCH_TABLE_COPY.get());
            List<ResearchTableResearchRecipe> researchTableResearchRecipes = recipeManager.getAllRecipesFor(ModRecipes.RESEARCH_TABLE_RESEARCH.get());
            List<DreamAccumulatorRecipe> dreamAccumulatorRecipes = recipeManager.getAllRecipesFor(ModRecipes.DREAM_ACCUMULATOR.get());
            List<ShadowBlastFurnaceRecipe> shadowBlastFurnaceRecipes = recipeManager.getAllRecipesFor(ModRecipes.SHADOW_BLAST_FURNACE.get());
            List<WeaponWorkshopCraftingTableRecipe> weaponWorkshopCraftingTableRecipes = recipeManager.getAllRecipesFor(ModRecipes.WEAPON_WORKSHOP_CRAFTING_TABLE.get());
            List<DyedreamContaminationRecipe> dyedreamContaminationRecipes = recipeManager.getAllRecipesFor(ModRecipes.DYEDREAM_CONTAMINATION.get());
            List<FluidContainerRelation> fluidContainerRelations = GetAllFluidContainerCapability.getAllContainer();

            registration.addRecipes(ClaypanRecipeCategory.CLAYPAN_RECIPE_TYPE, claypanRecipes.stream().map(ClaypanJEIRecipe::new).collect(Collectors.toList()));
            // 法术工厂：通用配方 + 药水模块模板页（酿造/融合/勾兑）合并注册到同一分类
            List<DreamCauldronJEIRecipe> cauldronJeiRecipes = new ArrayList<>(
                    dreamCauldronRecipes.stream().map(DreamCauldronJEIRecipe::new).collect(Collectors.toList()));
            cauldronJeiRecipes.addAll(CauldronBrewRecipeCatalog.createAll().stream()
                    .map(DreamCauldronJEIRecipe::new).collect(Collectors.toList()));
            registration.addRecipes(DreamCauldronRecipeCategory.DREAM_CAULDRON_RECIPE_TYPE, cauldronJeiRecipes);
            registration.addRecipes(MortarRecipeCategory.MORTAR_RECIPE_TYPE, mortarRecipes.stream().map(MortarJEIRecipe::new).collect(Collectors.toList()));
            registration.addRecipes(ResearchTableCopyRecipeCategory.RESEARCH_TABLE_COPY_RECIPE_TYPE, researchTableCopyRecipes.stream().map(ResearchTableCopyJEIRecipe::new).collect(Collectors.toList()));
            registration.addRecipes(ResearchTableResearchRecipeCategory.RESEARCH_TABLE_RESEARCH_RECIPE_TYPE, researchTableResearchRecipes.stream().map(ResearchTableResearchJEIRecipe::new).collect(Collectors.toList()));
            registration.addRecipes(DreamAccumulatorRecipeCategory.DREAM_ACCUMULATOR_RECIPE_TYPE, dreamAccumulatorRecipes.stream().map(DreamAccumulatorJEIRecipe::new).collect(Collectors.toList()));
            registration.addRecipes(ShadowBlastFurnaceRecipeCategory.SHADOW_BLAST_FURNACE_RECIPE_TYPE, shadowBlastFurnaceRecipes.stream().map(ShadowBlastFurnaceJEIRecipe::new).collect(Collectors.toList()));
            registration.addRecipes(WeaponWorkshopCraftingTableRecipeCategory.WEAPON_WORKSHOP_CRAFTING_TABLE_RECIPE_TYPE, weaponWorkshopCraftingTableRecipes.stream().map(WeaponWorkshopCraftingTableJEIRecipe::new).collect(Collectors.toList()));
            registration.addRecipes(DyedreamContaminationRecipeCategory.RECIPE_TYPE, dyedreamContaminationRecipes.stream().map(DyedreamContaminationJEIRecipe::new).collect(Collectors.toList()));
            registration.addRecipes(FluidContainerRecipeCategory.FLUID_CONTAINER_RELATION, fluidContainerRelations);

            // ===== 幸运药水酿造配方（原版样式，每步独立注册）=====
            Item[] potionTypes = {Items.POTION, Items.SPLASH_POTION, Items.LINGERING_POTION};
            List<IJeiBrewingRecipe> brewingRecipes = new ArrayList<>();
            for (Item type : potionTypes) {
                // 福灵果冻：粗制药水 → 幸运药水
                brewingRecipes.add(new FortuneJellyJeiBrewingRecipe(
                        List.of(PotionUtils.setPotion(new ItemStack(type), Potions.AWKWARD)),
                        List.of(new ItemStack(ModItems.FORTUNE_JELLY.get())),
                        PotionUtils.setPotion(new ItemStack(type), ModPotions.LUCK.get()),
                        1
                ));
                // 荧石粉：幸运药水 → 幸运药水 II
                brewingRecipes.add(new FortuneJellyJeiBrewingRecipe(
                        List.of(PotionUtils.setPotion(new ItemStack(type), ModPotions.LUCK.get())),
                        List.of(new ItemStack(Items.GLOWSTONE_DUST)),
                        PotionUtils.setPotion(new ItemStack(type), ModPotions.STRONG_LUCK.get()),
                        1
                ));
                // 红石粉：幸运药水 → 长效幸运药水
                brewingRecipes.add(new FortuneJellyJeiBrewingRecipe(
                        List.of(PotionUtils.setPotion(new ItemStack(type), ModPotions.LUCK.get())),
                        List.of(new ItemStack(Items.REDSTONE)),
                        PotionUtils.setPotion(new ItemStack(type), ModPotions.LONG_LUCK.get()),
                        1
                ));
            }
            registration.addRecipes(RecipeTypes.BREWING, brewingRecipes);
        }

        // ===== 物品信息页（JEI 中按 R/U 查看）=====
        ModJEIInfoRegistry.register(registration);
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration)
    {
        registration.addRecipeClickArea(ClaypanScreen.class, 74, 7, 22, 15, ClaypanRecipeCategory.CLAYPAN_RECIPE_TYPE);
        registration.addRecipeClickArea(MortarScreen.class, 26, 43, 15, 22, MortarRecipeCategory.MORTAR_RECIPE_TYPE);
        registration.addRecipeClickArea(DreamAccumulatorScreen.class, 75, 27, 14, 29, DreamAccumulatorRecipeCategory.DREAM_ACCUMULATOR_RECIPE_TYPE);
        registration.addRecipeClickArea(ShadowBlastFurnaceScreen.class, 65, 51, 40, 36, ShadowBlastFurnaceRecipeCategory.SHADOW_BLAST_FURNACE_RECIPE_TYPE);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration)
    {
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.CLAYPAN.get()), ClaypanRecipeCategory.CLAYPAN_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.DREAM_CAULDRON.get()), DreamCauldronRecipeCategory.DREAM_CAULDRON_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModItems.MORTAR.get()), MortarRecipeCategory.MORTAR_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.RESEARCH_TABLE.get()), ResearchTableCopyRecipeCategory.RESEARCH_TABLE_COPY_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.RESEARCH_TABLE.get()), ResearchTableResearchRecipeCategory.RESEARCH_TABLE_RESEARCH_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.DREAM_ACCUMULATOR.get()), DreamAccumulatorRecipeCategory.DREAM_ACCUMULATOR_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.SHADOW_BLAST_FURNACE.get()), ShadowBlastFurnaceRecipeCategory.SHADOW_BLAST_FURNACE_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.WEAPON_WORKSHOP_CRAFTING_TABLE.get()), WeaponWorkshopCraftingTableRecipeCategory.WEAPON_WORKSHOP_CRAFTING_TABLE_RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.DYEDREAM_WORLD_LEAPSTONE.get()), DyedreamContaminationRecipeCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.DYEDREAM_CRACK.get()), DyedreamContaminationRecipeCategory.RECIPE_TYPE);
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration)
    {
        registration.addRecipeCategories(new ClaypanRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new DreamCauldronRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new MortarRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new ResearchTableCopyRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new ResearchTableResearchRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new DreamAccumulatorRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new ShadowBlastFurnaceRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new WeaponWorkshopCraftingTableRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new FluidContainerRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new DyedreamContaminationRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration)
    {
        registration.registerSubtypeInterpreter(
                ModItems.RED_DEW_RING.get(),
                (stack, context) -> String.valueOf(RedDewRingItem.getLv(stack)));

        registration.registerSubtypeInterpreter(
                ModItems.STRIKE_RING.get(),
                (stack, context) -> String.valueOf(StrikeRingItem.getLv(stack)));

        registration.registerSubtypeInterpreter(
                ModItems.LOOT_GENERATOR.get(),
                (stack, context) -> {
                    ResourceLocation table = LootGeneratorItem.getToolLootTable(stack);
                    return table != null ? table.toString() : IIngredientSubtypeInterpreter.NONE;
                });

        registration.registerSubtypeInterpreter(
                ModItems.PROPHECY_CARD.get(),
                (stack, context) -> ProphecyCardItem.getType(stack));

        registration.registerSubtypeInterpreter(
                ModItems.EMPTY_PROPHECY_CARD.get(),
                (stack, context) -> IIngredientSubtypeInterpreter.NONE);

        registration.registerSubtypeInterpreter(
                PotionBottleRegistry.POTION_BOTTLE.get(),
                (stack, context) -> PotionBottleItem.getPotionType(stack));

        // 灵药瓶按药水效果区分，让 R 查询精确命中对应法术工厂酿造配方
        registration.registerSubtypeInterpreter(
                ModItems.ELIXIR_BOTTLE.get(), ElixirBottleSubtypeInterpreter.INSTANCE);

        // 通用「药水」流体：按 NBT 中的 "Potion" 键区分不同药水流体
        registration.registerSubtypeInterpreter(ForgeTypes.FLUID_STACK, ModFluids.POTION.get(), (fluidStack, context) ->
        {
            CompoundTag compoundTag = fluidStack.getTag();

            if (compoundTag != null && compoundTag.contains("EffectList"))
            {
                List<GenericMobEffect> effectList = PotionHelper.getEffectType(fluidStack);
                StringBuilder effectString = new StringBuilder();

                for(GenericMobEffect effect : effectList)
                {
                    effectString.append(effect.effectType().getDisplayName());
                }

                return effectString.toString();
            }
                else
                {
                    return IIngredientSubtypeInterpreter.NONE;
                }
        });

        // 深海宝藏系列：区分普通 / 超级（附魔闪烁）变体
        for (Item item : List.of(
                ModItems.DEEP_SEA_TREASURE.get(),
                ModItems.DYEDREAM_DEEP_SEA_TREASURE.get(),
                ModItems.SHADOW_DEEP_SEA_TREASURE.get())) {
            registration.registerSubtypeInterpreter(item,
                    (stack, context) -> stack.getTag() != null && stack.getTag().getBoolean("deep_treasure_super")
                            ? "super" : IIngredientSubtypeInterpreter.NONE);
        }

        // 梦笔记系列 / 蓝图 / 梦笔记书：按 NBT "content" 区分不同内容
        for (Item item : List.of(
                ModItems.DREAM_NOTES_DYEDREAM_WORLD.get(),
                ModItems.DREAM_NOTES_LAMP_SHADOW_WORLD.get(),
                ModItems.DREAM_NOTES_WIND_JOURNEY_WORLD.get(),
                ModItems.DREAM_NOTES_BOOK.get(),
                ModItems.BLUE_PRINT.get())) {
            registration.registerSubtypeInterpreter(item,
                    (stack, context) -> {
                        CompoundTag tag = stack.getTag();
                        return tag != null && tag.contains("content") ? tag.getString("content") : IIngredientSubtypeInterpreter.NONE;
                    });
        }

        // 原版成书：按 NBT "title" 区分不同书（笔记标签内加入多本不同内容的成书）
        registration.registerSubtypeInterpreter(
                Items.WRITTEN_BOOK,
                (stack, context) -> {
                    CompoundTag tag = stack.getTag();
                    return tag != null && tag.contains("title") ? tag.getString("title") : IIngredientSubtypeInterpreter.NONE;
                });

        // 融梦水晶宝箱 / 重置工具：按 NBT "LootTables" 列表中的战利品表区分不同配置
        for (Item item : List.of(
                ModItems.MELT_DREAM_CRYSTAL_CHEST.get(),
                ModItems.MELT_DREAM_CRYSTAL_CHEST_RESET_TOOL.get())) {
            registration.registerSubtypeInterpreter(item,
                    (stack, context) -> {
                        CompoundTag tag = stack.getTag();
                        if (tag == null || !tag.contains("LootTables")) {
                            return IIngredientSubtypeInterpreter.NONE;
                        }
                        ListTag lootTables = tag.getList("LootTables", Tag.TAG_COMPOUND);
                        StringBuilder key = new StringBuilder();
                        for (int i = 0; i < lootTables.size(); i++) {
                            if (i > 0) {
                                key.append(',');
                            }
                            key.append(lootTables.getCompound(i).getString("LootTable"));
                        }
                        return key.toString();
                    });
        }
    }

    //将流体添加至JEI物品列表
    @Override
    public void registerExtraIngredients(IExtraIngredientRegistration registration)
    {
        List<FluidStack> fluidStacks = new ArrayList<>();

        fluidStacks.add(new FluidStack(ModFluids.FLOWING_MELT_DREAM_LIQUID.get(), 1000));
        fluidStacks.add(new FluidStack(ModFluids.FLOWING_SHADOW_LIQUID.get(), 1000));

        fluidStacks.add(new FluidStack(ModFluids.APPLE_JUICE.get(), 1000));
        fluidStacks.add(new FluidStack(ModFluids.DREAM_JUICE.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.DYEDREAM_FLOWER_TEA.get(), 1000));
        fluidStacks.add(new FluidStack(ModFluids.DYEDREAM_JUICE.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.DYEDREAM_PERFUME.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.GOLDENROD_TEA.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.GUIDING_DRUG.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.HONEY_JUICE.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.RAGE_ELIXIR.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.UNCOOKED_DYEDREAM_FLOWER_TEA.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.WATERMELON_JUICE.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.WIND_PLANT_EXTRACT.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.YEAST.get(),1000));
        fluidStacks.add(new FluidStack(ModFluids.INK.get(), 1000));
        fluidStacks.add(new FluidStack(ModFluids.SEA_SALT_SLUMBER_PALM_BEVERAGE.get(), 1000));
        fluidStacks.add(new FluidStack(ModFluids.SLUMBER_PALM_JUICE.get(), 1000));
        fluidStacks.add(new FluidStack(ModFluids.SLUMBER_PALM_CLUB_SODA.get(), 1000));

        for (MobEffect effect : BuiltInRegistries.MOB_EFFECT)
        {
            List<GenericMobEffect> effectList = new ArrayList<>();
            effectList.add(new GenericMobEffect(effect, 2, 18000)); //3级15分钟（实际等级是level+1,例如level=2的实际上是3级）
            fluidStacks.add(PotionHelper.createNBTPotion(effectList, 1000));
        }

        registration.addExtraIngredients(ForgeTypes.FLUID_STACK, fluidStacks);
    }

    //按配置控制本模组流体是否出现在 JEI 原料列表中（配方显示不受影响）
    @Override
    public void onRuntimeAvailable(IJeiRuntime runtime)
    {
        IIngredientManager ingredientManager = runtime.getIngredientManager();
        IEditModeConfig editModeConfig = runtime.getEditModeConfig();

        boolean showFluids = PasterDreamClientConfig.showFluidsInJei;

        for (FluidStack fluidStack : ingredientManager.getAllIngredients(ForgeTypes.FLUID_STACK))
        {
            ResourceLocation key = BuiltInRegistries.FLUID.getKey(fluidStack.getFluid());
            if (key == null || !PasterDreamMod.MOD_ID.equals(key.getNamespace()))
            {
                continue;
            }

            ingredientManager.createTypedIngredient(ForgeTypes.FLUID_STACK, fluidStack).ifPresent(typed ->
            {
                if (showFluids)
                {
                    editModeConfig.showIngredientUsingConfigFile(typed, IEditModeConfig.HideMode.WILDCARD);
                }
                else
                {
                    editModeConfig.hideIngredientUsingConfigFile(typed, IEditModeConfig.HideMode.WILDCARD);
                }
            });
        }

        // 按配置控制装满药水的灵药瓶是否出现在 JEI 原料列表（仅隐藏药水变体，空灵药瓶保留）
        boolean showPotionElixir = PasterDreamClientConfig.showPotionElixirBottlesInJei;

        for (ItemStack stack : ingredientManager.getAllIngredients(VanillaTypes.ITEM_STACK))
        {
            if (!isPotionElixirBottle(stack))
            {
                continue;
            }

            ingredientManager.createTypedIngredient(VanillaTypes.ITEM_STACK, stack).ifPresent(typed ->
            {
                if (showPotionElixir)
                {
                    editModeConfig.showIngredientUsingConfigFile(typed, IEditModeConfig.HideMode.SINGLE);
                }
                else
                {
                    editModeConfig.hideIngredientUsingConfigFile(typed, IEditModeConfig.HideMode.SINGLE);
                }
            });
        }
    }

    /** 是否为装满药水的灵药瓶（灵药瓶物品且瓶内为成品药水流体） */
    private static boolean isPotionElixirBottle(ItemStack stack)
    {
        if (!stack.is(ModItems.ELIXIR_BOTTLE.get()))
        {
            return false;
        }
        return PotionEffectCodec.isPotionFluid(ElixirBottleItem.getElixirBottleFluidStack(stack));
    }
}
