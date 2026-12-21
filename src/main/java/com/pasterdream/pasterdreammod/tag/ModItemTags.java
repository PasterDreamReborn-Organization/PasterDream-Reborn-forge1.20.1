package com.pasterdream.pasterdreammod.tag;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {

    public static final TagKey<Item> MOD_GLASS_PANE = create("glass_panes");
    public static final TagKey<Item> MOD_GLASS = create("glass");
    public static final TagKey<Item> STRIPPED_LOGS = createForgeTag("stripped_logs");
    public static final TagKey<Item> STRIPPED_WOOD = createForgeTag("stripped_wood");
    /** 可放入堆肥桶的物品标签，通过 TagsUpdatedEvent 自动注册到 ComposterBlock */
    public static final TagKey<Item> COMPOSTABLE = create("compostable");
    /** 技能武器共享冷却标签 —— 持有此标签的武器使用技能时所有同类武器一同进入冷却 */
    public static final TagKey<Item> SKILL_COOLDOWN = create("skill_cooldown");
    /** 星河果冻强化标签 —— 饰品栏或胸甲栏有此标签的物品时触发强化弹射效果 */
    public static final TagKey<Item> GALAXY_JELLY_BOOST = create("galaxy_jelly_boost");
    /** 可转化为纯粹恐惧的物品标签 —— 亚伦柯斯重复挑战溢出的饰品与核心材料 */
    public static final TagKey<Item> PURE_HORROR_SOURCES = create("pure_horror_sources");
    /** 灯影之下的武器标签 —— 满套暗影合金盔甲时其造成伤害 +30% */
    public static final TagKey<Item> LAMP_SHADOW_WEAPON = create("lamp_shadow_weapon");
    /**
     * 猪灵交易货币标签 —— 持有此标签的物品都能与猪灵交易，每种货币对应一张战利品表。
     * 该标签同时嵌套进 {@code minecraft:piglin_loved}，掉落在地上的货币也会被猪灵捡起检视。
     */
    public static final TagKey<Item> PIGLIN_BARTERING_CURRENCY = create("piglin_bartering_currency");

    public static final TagKey<Item> DYEDREAM_DIRT = create("dyedream_dirt");
    public static final TagKey<Item> WHITE_COROLLA_CAN_PLACE_ON = create("white_corolla_can_place_on");
    public static final TagKey<Item> DREAM_NOTES = create("dream_notes");

    public static TagKey<Item> create(String pName)
    {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(PasterDreamMod.MOD_ID, pName));
    }

    public static TagKey<Item> createForgeTag(String pName)
    {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("forge", pName));
    }

}
