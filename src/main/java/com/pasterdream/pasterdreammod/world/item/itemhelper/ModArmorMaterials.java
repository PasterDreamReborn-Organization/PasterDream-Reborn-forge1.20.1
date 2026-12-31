package com.pasterdream.pasterdreammod.world.item.itemhelper;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModItems;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.function.Supplier;

public enum ModArmorMaterials implements ArmorMaterial {

    // 铜
    COPPER("copper", 14, new int[]{2, 5, 3, 1}, 8,
            SoundEvents.ARMOR_EQUIP_IRON, 0.0F, 0.0F,
            () -> Ingredient.of(Items.COPPER_INGOT)),

    // 钛金
    TITANIUM("titanium", 25, new int[]{3, 8, 6, 3}, 17,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 3.0F, 0.1F,
            () -> Ingredient.of(ModItems.TITANIUM_INGOT.get())),

    // 染梦合金
    DYEDREAM("dyedream", 40, new int[]{3, 8, 6, 3}, 22,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 3.0F, 0.1F,
            () -> Ingredient.of(ModItems.DYEDREAM_ALLOY_INGOT.get())),

    // 融梦水晶
    MELT_DREAM("melt_dream", 45, new int[]{4, 9, 7, 4}, 18,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 4.0F, 0.15F,
            () -> Ingredient.of(ModItems.MELT_DREAM_CRYSTAL_FRAGMENT.get())),

    // 幽匿回响
    SCULK("sculk", 42, new int[]{3, 8, 6, 3}, 9,
            SoundEvents.EMPTY, 3.5F, 0.15F,
            () -> Ingredient.of(ModItems.SCULK_HEART.get())),

    // 琴雨梦
    QYM("qym", 0, new int[]{2, 10, 10, 10}, 99,
            SoundEvents.EMPTY, 10.0F, 1.0F,
            () -> Ingredient.of(ModItems.MEMORY_GEM.get())),

    // 暗影合金（灯影之下毕业装备，全部件；面板略高于融梦水晶）
    SHADOW_ALLOY("shadow_alloy", 47, new int[]{4, 10, 8, 4}, 20,
            SoundEvents.ARMOR_EQUIP_NETHERITE, 4.0F, 0.15F,
            () -> Ingredient.of(ModItems.SHADOW_ALLOY_INGOT.get())),

    // 萦风合金（风之旅途毕业装备，与暗影合金同档）
    FLUFFY_WIND_ALLOY("fluffy_wind_alloy", 46, new int[]{4, 10, 8, 4}, 22,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 4.0F, 0.15F,
            () -> Ingredient.of(ModItems.FLUFFY_WIND_ALLOY_INGOT.get())),

    // 风行者披风（GEO 模型披风，胸甲槽耐久 480 = 16 × 30）
    WIND_RUNNER_CLOAK("wind_runner_cloak", 30, new int[]{2, 5, 4, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(ModItems.FLUFFY_WIND_ALLOY_INGOT.get()));

    // 天使之翼已改为背饰，不再使用盔甲材质

    // 机械光翼已改为背饰，不再使用盔甲材质

    private static final int[] BASE_DURABILITY = {11, 16, 15, 13};

    private final String name;
    private final int durabilityMultiplier;
    private final int[] protection;
    private final int enchantability;
    private final SoundEvent equipSound;
    private final float toughness;
    private final float knockbackResistance;
    private final Supplier<Ingredient> repairIngredient;

    ModArmorMaterials(String name, int durabilityMultiplier, int[] protection, int enchantability,
                      SoundEvent equipSound, float toughness, float knockbackResistance,
                      Supplier<Ingredient> repairIngredient) {
        this.name = name;
        this.durabilityMultiplier = durabilityMultiplier;
        this.protection = protection;
        this.enchantability = enchantability;
        this.equipSound = equipSound;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
        this.repairIngredient = repairIngredient;
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        return BASE_DURABILITY[type.ordinal()] * this.durabilityMultiplier;
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        return this.protection[type.ordinal()];
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantability;
    }

    @Override
    public SoundEvent getEquipSound() {
        return this.equipSound;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }

    @Override
    public String getName() {
        return PasterDreamMod.MOD_ID + ":" + this.name;
    }

    @Override
    public float getToughness() {
        return this.toughness;
    }

    @Override
    public float getKnockbackResistance() {
        return this.knockbackResistance;
    }
}
