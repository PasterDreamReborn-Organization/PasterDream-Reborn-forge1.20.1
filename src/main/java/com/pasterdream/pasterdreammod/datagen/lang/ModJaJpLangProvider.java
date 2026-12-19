package com.pasterdream.pasterdreammod.datagen.lang;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModBlocks;
import com.pasterdream.pasterdreammod.init.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModJaJpLangProvider extends LanguageProvider
{
    public ModJaJpLangProvider(PackOutput output)
    {
        super(output, PasterDreamMod.MOD_ID, "ja_jp");
    }

    @Override
    protected void addTranslations()
    {
        add(ModBlocks.PEBBLE.get(), "小石");
        add(ModItems.SNOWBALL_PEBBLE.get(), "雪玉");
        add(ModBlocks.SMALL_STONE_SPIRIT_BLOCK.get(), "小石の山");
        add("tooltip.pasterdream.pebble.throw", "§7右クリックで投げる");
        add("tooltip.pasterdream.pebble.place", "§7スニーク+右クリックで置く");
        add(ModItems.LIFE_CRYSTAL.get(), "生命水晶");
        add("message.pasterdream.life_crystal.already_used", "あなたは生命水晶を吸収した！");
        add("message.pasterdream.life_crystal.already_absorbing", "あなたはもう一つの生命水晶を吸収しています！");
        add("message.pasterdream.life_crystal.absorbed", "生命水晶が壊れてあなたの体に入りました §aライフ値の上限+2");
        add("death.pasterdream.lamp_shadow_world", "%sは影の囁くに融解した");
        add(ModItems.DYEDREAM_QUARTZ.get(), "夢染めるクォーツ");
        add(ModItems.DYEDREAM_DUST.get(), "夢染めるダスト");
        add(ModItems.DYEDREAM_DUST_PIECE.get(), "ひとつまみの夢染めるダスト");
        add(ModItems.AMBER_CANDY.get(), "琥珀お菓子");
        add(ModItems.PINK_SLIMEBALL.get(), "ピンク色のスライムボール");
        add(ModItems.RAW_DYEDREAM_ALLOY_INGOT.get(),"夢染まる合金の粗胚");
        add(ModItems.DYEDREAM_ALLOY_INGOT.get(), "夢染まる合金");
        add(ModItems.TITANIUM_INGOT.get(), "チタンインゴット");
        add(ModItems.TITANIUM_NUGGET.get(), "チタン塊");
        add(ModItems.RAW_TITANIUM.get(), "チタンの原石");
        add(ModItems.DYEDREAM_ALLOY_NUGGET.get(), "夢染まる合金塊");
        add(ModItems.MORTAR.get(), "すり鉢");
        add(ModItems.PLIERS.get(), "やっとこ");
        add(ModItems.DYEDREAM_DYE.get(), "夢染まる染料");
        add(ModItems.DYEDREAM_BUD_NUGGET.get(), "夢染まる芽塊");
        add(ModItems.GLASS_JAR_OF_YEAST.get(), "酵母");
        add(ModItems.MOLTEN_GOLD_INGOT.get(), "融解する金インゴット");
        add(ModItems.MOLTEN_GOLD_NUGGET.get(), "融解する金塊");
        add(ModItems.RAW_MOLTEN_GOLD.get(), "融解する金の原石");
        add(ModItems.GLASS_JAR.get(), "ガラス缶");
        add(ModItems.GLASS_JAR_OF_WATER.get(), "水入り缶");
        add(ModItems.GLASS_JAR_OF_MILK.get(), "牛乳入り缶");
        add(ModItems.GLASS_JAR_OF_GUIDING_DRUG.get(), "薬導く入り缶");
        add(ModItems.GLASS_JAR_OF_WIND_PLANT_EXTRACT.get(), "風植物抽出した流体入り缶");
        add(ModItems.GLASS_JAR_OF_DREAM_JUICE.get(), "夢ジュウス入り缶");
        add("tooltip.pasterdreammod.glass_jar_of_dream_juice", "§7§o--甘くて夢幻的な味　あなたに夢を融合させています");
        add(ModItems.GLASS_JAR_OF_GOLDENROD_TEA.get(), "秋キリンティー入り缶");
        add(ModItems.GLASS_JAR_OF_DYEDREAM_PERFUME.get(), "夢染まる香水入り缶");
        add(ModItems.GLASS_JAR_OF_INK.get(), "インキ入り缶");
        add(ModItems.FEATHER_PEN.get(), "羽ペン");
        add(ModItems.MELT_DREAM_LIQUID_BUCKET.get(), "夢溶ける流体入りバケツ");
        add(ModItems.SHADOW_LIQUID_BUCKET.get(), "影溶ける流体入りバケツ");
        add(ModItems.GLASS_CUP.get(), "ガラスコップ");
        add(ModItems.GLASS_CUP_OF_APPLE_JUICE.get(), "林檎ジュウス入りガラスコップ");
        add(ModItems.GLASS_CUP_OF_COOKED_DYEDREAM_FLOWER_TEA.get(), "夢染まる花ティー入りガラスコップ");
        add(ModItems.GLASS_CUP_OF_DYEDREAM_JUICE.get(), "夢染まるジュウス入りガラスコップ");
        add(ModItems.GLASS_CUP_OF_HONEY_JUICE.get(), "蜂蜜ジュウス入りガラスコップ");
        add(ModItems.GLASS_CUP_OF_UNCOOKED_DYEDREAM_FLOWER_TEA.get(), "煮えていない夢染まる花ティー入りガラスコップ");
        add(ModItems.GLASS_CUP_OF_WATERMELON_JUICE.get(), "西瓜ジュウス入りガラスコップ");
        add(ModItems.MARTINI_GLASS.get(), "マティーニ杯");
        add(ModItems.SLUMBER_PALM.get(), "眠りにつくココナッツ");
        add(ModItems.GLASS_CUP_OF_SLUMBER_PALM_CLUB_SODA.get(), "眠りにつくココナッツソーダ水");
        add(ModItems.MARTINI_GLASS_OF_SEA_SALT_SLUMBER_PALM_BEVERAGE.get(), "海塩眠りにつくココナッツ飲み物入りマティーニ杯");
        add(ModItems.FLOUR.get(), "小麦粉");
        add(ModItems.DOUGH.get(), "生地");
        add(ModItems.RYE_SEED.get(), "ライ麦");
        add(ModItems.DOUGH_WITH_EGG.get(), "玉子生地");
        add(ModItems.COARSE_SALT.get(), "粗塩");
        add(ModItems.SALT.get(), "塩");
        add(ModItems.PINK_EGG.get(), "ピンク色玉子");
        add(ModItems.CHOCOLATE.get(), "チョコレート");
        add(ModItems.DYEDREAM_FRUIT.get(), "夢染まる果物");

    }
}
