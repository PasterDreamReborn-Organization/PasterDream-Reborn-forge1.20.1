package com.pasterdream.pasterdreammod.datagen.lang;

import com.pasterdream.pasterdreammod.PasterDreamMod;
import com.pasterdream.pasterdreammod.init.ModEntities;
import com.pasterdream.pasterdreammod.init.ModItems;
import com.pasterdream.pasterdreammod.world.item.functionitem.potionbottle.PotionBottleRegistry;
import com.pasterdream.pasterdreammod.init.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModZhCnLangProvider extends LanguageProvider {
    public ModZhCnLangProvider(PackOutput output) {
        super(output, PasterDreamMod.MOD_ID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        add(ModBlocks.PEBBLE.get(), "小石子");
        add(ModItems.SNOWBALL_PEBBLE.get(), "雪球");
        add(ModBlocks.SMALL_STONE_SPIRIT_BLOCK.get(), "小石堆");
        add("tooltip.pasterdream.pebble.throw", "§7右键投掷");
        add("tooltip.pasterdream.pebble.place", "§7潜行+右键放置");
        add(ModItems.LIFE_CRYSTAL.get(), "生命水晶");
        add("message.pasterdream.life_crystal.already_used", "你已经吸收过生命水晶了！");
        add("message.pasterdream.life_crystal.already_absorbing", "你已经在吸收另一个生命水晶了！");
        add("message.pasterdream.life_crystal.absorbed", "生命水晶破碎并涌入你的体内 §a最大生命值+2");
        add("death.pasterdream.lamp_shadow_world", "%s融化在了影子的呢喃里");
        add(ModItems.DYEDREAM_QUARTZ.get(), "染梦石英");
        add(ModItems.DYEDREAM_DUST.get(), "染梦粉尘");
        add(ModItems.DYEDREAM_DUST_PIECE.get(), "小撮染梦粉尘");
        add(ModItems.AMBER_CANDY.get(), "琥珀糖");
        add(ModItems.PINK_SLIMEBALL.get(), "粉色粘液球");
        add(ModItems.RAW_DYEDREAM_ALLOY_INGOT.get(),"染梦合金锭粗胚");
        add(ModItems.DYEDREAM_ALLOY_INGOT.get(), "染梦合金锭");
        add(ModItems.TITANIUM_INGOT.get(), "钛金锭");
        add(ModItems.TITANIUM_NUGGET.get(), "钛金粒");
        add(ModItems.RAW_TITANIUM.get(), "粗钛");
        add(ModItems.DYEDREAM_ALLOY_NUGGET.get(), "染梦合金粒");
        add(ModItems.MORTAR.get(), "研钵");
        add(ModItems.PLIERS.get(), "园艺钳");
        add(ModItems.DYEDREAM_DYE.get(), "染梦染料");
        add(ModItems.DYEDREAM_BUD_NUGGET.get(), "染梦晶芽粒");
        add(ModItems.GLASS_JAR_OF_YEAST.get(), "酵母");
        add(ModItems.MOLTEN_GOLD_INGOT.get(), "炙焰金锭");
        add(ModItems.MOLTEN_GOLD_NUGGET.get(), "炙焰金粒");
        add(ModItems.RAW_MOLTEN_GOLD.get(), "粗炙焰金");
        add(ModItems.GLASS_JAR.get(), "玻璃罐");
        add(ModItems.GLASS_JAR_OF_WATER.get(), "水罐");
        add(ModItems.GLASS_JAR_OF_MILK.get(), "牛奶罐");
        add(ModItems.GLASS_JAR_OF_GUIDING_DRUG.get(), "药引瓶");
        add(ModItems.GLASS_JAR_OF_WIND_PLANT_EXTRACT.get(), "风植萃取液");
        add(ModItems.GLASS_JAR_OF_DREAM_JUICE.get(), "梦境果汁");
        add("tooltip.pasterdreammod.glass_jar_of_dream_juice", "§7§o--甜美而梦幻的味道 让你交融与梦");
        add(ModItems.GLASS_JAR_OF_GOLDENROD_TEA.get(), "秋麒麟茶");
        add(ModItems.GLASS_JAR_OF_DYEDREAM_PERFUME.get(), "染梦香水");
        add(ModItems.GLASS_JAR_OF_INK.get(), "墨水罐");
        add(ModItems.FEATHER_PEN.get(), "羽毛笔");
        add(ModItems.MELT_DREAM_LIQUID_BUCKET.get(), "融梦涌泉桶");
        add(ModItems.SHADOW_LIQUID_BUCKET.get(), "熔融阴影桶");
        add(ModItems.GLASS_CUP.get(), "玻璃杯");
        add(ModItems.GLASS_CUP_OF_APPLE_JUICE.get(), "苹果汁");
        add(ModItems.GLASS_CUP_OF_COOKED_DYEDREAM_FLOWER_TEA.get(), "染梦花茶");
        add(ModItems.GLASS_CUP_OF_DYEDREAM_JUICE.get(), "染梦果汁");
        add(ModItems.GLASS_CUP_OF_HONEY_JUICE.get(), "蜂蜜汁");
        add(ModItems.GLASS_CUP_OF_UNCOOKED_DYEDREAM_FLOWER_TEA.get(), "未烹调的染梦花茶");
        add(ModItems.GLASS_CUP_OF_WATERMELON_JUICE.get(), "西瓜汁");
        add(ModItems.MARTINI_GLASS.get(), "马天尼杯");
        add(ModItems.SLUMBER_PALM.get(), "眠椰");
        add(ModItems.GLASS_CUP_OF_SLUMBER_PALM_CLUB_SODA.get(), "眠椰苏打水");
        add(ModItems.MARTINI_GLASS_OF_SEA_SALT_SLUMBER_PALM_BEVERAGE.get(), "海盐眠椰饮");
        add(ModItems.FLOUR.get(), "面粉");
        add(ModItems.DOUGH.get(), "面团");
        add(ModItems.RYE_SEED.get(), "野麦粒");
        add(ModItems.DOUGH_WITH_EGG.get(), "蛋液面团");
        add(ModItems.COARSE_SALT.get(), "粗盐");
        add(ModItems.SALT.get(), "盐");
        add(ModItems.PINK_EGG.get(), "粉红蛋");
        add(ModItems.CHOCOLATE.get(), "巧克力");
        add(ModItems.DYEDREAM_FRUIT.get(), "染梦果");
        add(ModItems.MOLTEN_GOLD_APPLE.get(), "炙焰金苹果");
        add(ModItems.ENCHANTED_MOLTEN_GOLD_APPLE.get(), "附魔炙焰金苹果");
        add(ModItems.FIG.get(), "无花果");
        add(ModItems.CAKE_BASE.get(), "蛋糕胚");
        add(ModItems.CREAM_BUN_CAKE.get(), "奶油小蛋糕");
        add(ModItems.BERRY_BUN_CAKE.get(), "甜浆果小蛋糕");
        add(ModItems.TUBER_BUN_CAKE.get(), "块茎小蛋糕");
        add(ModItems.WATERMELON_BUN_CAKE.get(), "西瓜小蛋糕");
        add(ModItems.PUMPKIN_BUN_CAKE.get(), "南瓜小蛋糕");
        add(ModItems.GLOW_BERRY_BUN_CAKE.get(), "发光浆果小蛋糕");
        add(ModItems.DYEDREAM_FRUIT_BUN_CAKE.get(), "染梦果小蛋糕");
        add(ModItems.CHOCOLATE_MATCHA_CAKE.get(), "巧克力抹茶蛋糕");
        add(ModItems.MAGIC_STONE.get(), "魔法石");
        add(ModItems.RICE_CAKE.get(), "年糕");
        add("item.pasterdream.rice_cake.describe", "§7§o某个沙漠遗魂可能对这个感兴趣……");
        add(ModItems.DYEDREAM_POPSICLE.get(), "染梦冰棒");
        add("tooltip.pasterdreammod.dyedream_popsicle", "§9食用后，减少玩家5秒燃烧时间");
        add(ModItems.FRIED_EGG.get(), "煎蛋");
        add(ModItems.BACON_AND_EGG.get(), "培根煎蛋");
        add(ModItems.ODD_BACON_AND_EGG.get(), "奇怪的培根煎蛋");
        add(ModItems.HEART_CHOCOLATE.get(), "心形巧克力");
        add(ModItems.WHITE_HEART_CHOCOLATE.get(), "白心形巧克力");
        add(ModItems.PINK_HEART_CHOCOLATE.get(), "粉心形巧克力");
        add(ModItems.BREAD_SLICE.get(), "面包片");
        add(ModItems.SWISS_ROLL.get(), "瑞士卷");
        add(ModItems.SANDWICH.get(), "三明治");
        add(ModItems.WAFER_BISCUIT.get(), "威化饼干");
        add(ModItems.STUFFED_WAFER_COOKIES.get(), "威化夹心");
        add(ModItems.GINGERBREAD_MAN.get(), "姜饼人");
        add(ModItems.CANDY_CANE.get(), "拐杖糖");
        add(ModItems.POPPING_CANDY.get(), "跳跳糖");
        add(ModItems.YINHUL_COTTON_CANDY.get(), "银狐棉花糖");
        add(ModItems.MELT_DREAM_COTTON_CANDY.get(), "融梦棉花糖");
        add(ModItems.BUBBLE_GUM.get(), "泡泡糖");
        add(ModItems.GALAXY_JELLY.get(), "星河果冻");
        add("tooltip.pasterdreammod.galaxy_jelly", "§9食用后，将玩家抛到空中并获得7秒缓降");
        add("tooltip.pasterdreammod.galaxy_jelly.flavor", "§7§o--将星河捧入手中");
        add(ModItems.MILKY_WAY_JELLY.get(), "银河果冻");
        add("tooltip.pasterdreammod.milky_way_jelly", "§9食用后，将玩家传送至维度建筑限高顶部并获得30秒缓降");
        add("tooltip.pasterdreammod.milky_way_jelly.flavor", "§7§o--银河无际，星海无涯");
        add(ModItems.FORTUNE_JELLY.get(), "福灵果冻");
        add("tooltip.pasterdreammod.fortune_jelly", "§9食用后，获得幸运I（1:00）");
        add(ModItems.WIND_RUNNER_JELLY.get(), "风行者果冻");
        add("tooltip.pasterdreammod.wind_runner_jelly", "§9启用鞘翅飞行");
        add("tooltip.pasterdreammod.wind_runner_jelly.flavor", "§7§o--无翼鸟终有一日也能展翅飞翔");
        add(ModItems.SHADOW_JELLY.get(), "暗影果冻");
        add("tooltip.pasterdreammod.shadow_jelly", "§9食用后会使自身的暗影难度升高或降低1级");
        add("tooltip.pasterdreammod.shadow_jelly.flavor", "§7§o--傻子和疯子才会吃的令人难以下咽的果冻");
        add("message.pasterdream.shadow_jelly.up", "§5你的暗影难度提升了！当前难度：%s 级（%s）");
        add("message.pasterdream.shadow_jelly.down", "§7你的暗影难度降低了！当前难度：%s 级（%s）");
        add("message.pasterdream.shadow_jelly.unchanged", "§7你的暗影难度没有变化（当前：%s 级）");
        add("message.pasterdream.shadow_difficulty.tier.0", "极简单");
        add("message.pasterdream.shadow_difficulty.tier.1", "简单");
        add("message.pasterdream.shadow_difficulty.tier.2", "普通");
        add("message.pasterdream.shadow_difficulty.tier.3", "困难");
        add("item.minecraft.potion.effect.luck", "幸运药水");
        add("item.minecraft.splash_potion.effect.luck", "喷溅型幸运药水");
        add("item.minecraft.lingering_potion.effect.luck", "滞留型幸运药水");
        add(ModItems.LIGHT_ORGAN.get(), "发光器官");
        add(ModItems.JELLYFISH_MUD.get(), "水母泥");
        add(ModItems.JELLYFISH_JELLO.get(), "水母果冻");
        add(ModItems.QUEER_SOUP.get(), "奇异炖菜");
        add("item.pasterdream.queer_soup.describe", "§7§o——这会让人产生幻觉……");
        add(ModItems.LEGENDARY_DRAGON_HORN_ICE_CREAM.get(), "传说龙角冰淇淋");
        add("item.pasterdream.legendary_dragon_horn_ice_cream.describe.0", "§9幸运值永久+10（直至死亡）");
        add("item.pasterdream.legendary_dragon_horn_ice_cream.describe.1", "§9效果不叠加");
        add("item.pasterdream.legendary_dragon_horn_ice_cream.client.success", "§e味道有些熟悉，好像是来自雪泪寒……等等？");
        add("item.pasterdream.legendary_dragon_horn_ice_cream.client.fail", "§7你已经品尝过这个冰淇淋的味道了");
        add(ModItems.ELIXIR_BOTTLE.get(), "灵药瓶");
        add("tooltip.pasterdreammod.elixir_bottle_of_rage_elixir.1", "§7饮用后获得效果：");
        add("tooltip.pasterdreammod.elixir_bottle_of_rage_elixir.2", "§7▪ §9技能冷却时间-15%，攻击伤害+20%（直至死亡）");
        add("item.pasterdream.elixir_bottle_of_rage_elixir.client.success", "§5你感到一股力量在身体内涌动……");
        add("item.pasterdream.elixir_bottle_of_rage_elixir.client.fail", "§7你已经饮用过这个药水了");
        add(ModItems.BUBBLE_TEA.get(), "珍珠奶茶");
        add(ModItems.SWEET_DREAM_MUSIC_DISC.get(), "音乐唱片");
        add(ModItems.SWEET_DREAM_MUSIC_DISC.get().getDescriptionId() + ".desc", "§dPasterDream§7 - 甜蜜的梦");
        add(ModItems.SNOWFALL_DREAM_MUSIC_DISC.get(), "音乐唱片");
        add(ModItems.SNOWFALL_DREAM_MUSIC_DISC.get().getDescriptionId() + ".desc", "§dPasterDream§7 - 落雪之梦");
        add(ModItems.WIND_JOURNEY_MUSIC_DISC.get(), "音乐唱片");
        add(ModItems.WIND_JOURNEY_MUSIC_DISC.get().getDescriptionId() + ".desc", "§dPasterDream§7 - 风之旅途");
        add(ModItems.PINEAPPLE_LOVE_SEA.get(), "凤梨爱琴海");
        add("tooltip.pasterdream.pineapple_love_sea", "§7§o--仅需一口，就能让狼狼迷醉");
        add(ModItems.BLUE_HEART_OF_THE_SEA.get(), "蔚蓝海洋之心");
        add(ModItems.ELDER_GUARDIAN_SCALE.get(), "远古守卫者鳞片");
        add(ModItems.RED_DEW.get(), "鲜红露滴");
        add(ModItems.BLUE_DEW.get(), "蔚蓝露滴");


        add(ModItems.SOUL_DUST.get(), "灵魂粉尘");
        add(ModItems.SOUL_ESSENCE.get(), "灵魂精华");
        add(ModItems.CHARGED_AMETHYST.get(), "盈能紫水晶");
        add(ModItems.RUST_BLACK_METAL_GRAIN.get(), "锈蚀金属碎屑");
        add(ModItems.BLACK_METAL_INGOT.get(), "黑金属锭");
        add(ModItems.BLACK_METAL_NUGGET.get(), "黑金属粒");
        add(ModItems.SHADOW_ALLOY_INGOT.get(), "暗影合金锭");
        add(ModItems.DYEDREAM_COROLLA.get(), "梦染花冠");
        add(ModItems.WHITE_COROLLA.get(), "苍白花冠");
        add(ModItems.WHITE_CRYSTAL.get(), "白厄水晶");
        add(ModItems.SHADOW_HILT.get(), "凝影剑柄");
        add(ModItems.TALENT_LIGHT.get(), "信仰光明");
        add(ModItems.TALENT_SHADOW.get(), "暗影仆从");
        add("tooltip.pasterdream.shadow_hilt", "§7制作影刃的核心材料");
        add(ModItems.DREAM_TRAIN_TICKET.get(), "逐梦列车车票");
        add("tooltip.pasterdream.dream_train_ticket", "§7印有车次与梦境的凭证");
        add("tooltip.pasterdream.dream_train_ticket.usage", "§7在头顶召唤一辆逐梦列车，每个维度只能使用一次");
        add(ModItems.CONGEAL_WIND.get(), "凝结之风");
        add(ModItems.WIND_RUNNER_CRYSTAL.get(), "风行者水晶");
        add(ModItems.PULSE_WIND_RUNNER_CRYSTAL.get(), "脉冲风行者水晶");
        add(ModItems.CONGEAL_WIND_IRON_INGOT.get(), "凝风铁锭");
        add(ModItems.CONGEAL_WIND_IRON_NUGGET.get(), "凝风铁粒");
        add(ModItems.FLUFFY_WIND_ALLOY_INGOT.get(), "萦风合金锭");
        add("tooltip.pasterdream.white_crystal", "§7制作白厄剑的核心材料");
        add(ModItems.LIGHT_BALL.get(), "流明光球");
        add(ModItems.COTTON.get(), "棉花");
        add(ModItems.SCULK_HEART.get(), "回响之心");
        add(ModBlocks.LUMEN_TORCH.get(), "流明火把");
        add(ModItems.BLACK_STICK.get(), "黑石棍");
        add(ModItems.NIGHTMARE_FUEL.get(), "噩梦燃料");
        add("tooltip.pasterdreammod.nightmare_fuel", "§7傻子和疯子使用的邪恶残渣");
        add(ModItems.SPOOL.get(), "线轴");
        add(ModItems.FABRIC.get(), "纺织布料");
        add(ModItems.PROTECT_DECK.get(), "护甲板");
        add(ModItems.TITANIUM_UPGRADE.get(), "钛金升级套件");
        add(ModItems.SCULK_UPGRADE.get(), "回响升级套件");
        add(ModItems.DYEDREAM_UPGRADE.get(), "染梦升级套件");
        add(ModItems.FLUFFY_WIND_ALLOY_UPGRADE.get(), "萦风合金升级套件");
        add(ModItems.DEEP_SEA_TREASURE.get(), "深海秘宝");
        add(ModItems.DYEDREAM_DEEP_SEA_TREASURE.get(), "染梦深海秘宝");
        add(ModItems.SHADOW_DEEP_SEA_TREASURE.get(), "浸影深海秘宝");
        add(ModItems.ATTACK_ENHANCE_STONE.get(), "攻击强化石");
        add(ModItems.LUCK_ENHANCE_STONE.get(), "幸运强化石");
        add(ModItems.COPPER_SWORD.get(), "铜剑");
        add(ModItems.COPPER_PICKAXE.get(), "铜镐");
        add(ModItems.COPPER_AXE.get(), "铜斧");
        add(ModItems.COPPER_SHOVEL.get(), "铜锹");
        add(ModItems.COPPER_HOE.get(), "铜锄");
        add(ModItems.CONGEAL_WIND_IRON_SWORD.get(), "凝风铁剑");
        add(ModItems.CONGEAL_WIND_IRON_PICKAXE.get(), "凝风铁镐");
        add(ModItems.CONGEAL_WIND_IRON_AXE.get(), "凝风铁斧");
        add(ModItems.CONGEAL_WIND_IRON_SHOVEL.get(), "凝风铁锹");
        add(ModItems.CONGEAL_WIND_IRON_HOE.get(), "凝风铁锄");
        add(ModItems.WINDWREATHED_THUNDER_SPEAR.get(), "萦风雷矛");
        add(ModItems.FLUFFY_WIND_ALLOY_SWORD.get(), "萦风合金剑");
        add(ModItems.FLUFFY_WIND_ALLOY_PICKAXE.get(), "萦风合金镐");
        add(ModItems.FLUFFY_WIND_ALLOY_AXE.get(), "萦风合金斧");
        add(ModItems.FLUFFY_WIND_ALLOY_SHOVEL.get(), "萦风合金锹");
        add(ModItems.FLUFFY_WIND_ALLOY_HOE.get(), "萦风合金锄");
        add(ModItems.FLUFFY_WIND_BOW.get(), "萦风弓");
        add(ModItems.FLUFFY_WIND_ALLOY_HELMET.get(), "萦风合金头盔");
        add(ModItems.FLUFFY_WIND_ALLOY_CHESTPLATE.get(), "萦风合金胸甲");
        add(ModItems.FLUFFY_WIND_ALLOY_LEGGINGS.get(), "萦风合金护腿");
        add(ModItems.FLUFFY_WIND_ALLOY_BOOTS.get(), "萦风合金靴子");
        add(ModItems.COPPER_HELMET.get(), "铜头盔");
        add(ModItems.COPPER_CHESTPLATE.get(), "铜胸甲");
        add(ModItems.COPPER_LEGGINGS.get(), "铜护腿");
        add(ModItems.COPPER_BOOTS.get(), "铜靴子");
        add(ModItems.TITANIUM_SWORD.get(), "钛金剑");
        add(ModItems.TITANIUM_PICKAXE.get(), "钛金镐");
        add(ModItems.TITANIUM_AXE.get(), "钛金斧");
        add(ModItems.TITANIUM_SHOVEL.get(), "钛金锹");
        add(ModItems.TITANIUM_HOE.get(), "钛金锄");
        add(ModItems.MOLTEN_GOLD_SWORD.get(), "炙焰金剑");
        add(ModItems.MOLTEN_GOLD_PICKAXE.get(), "炙焰金镐");
        add(ModItems.MOLTEN_GOLD_AXE.get(), "炙焰金斧");
        add(ModItems.MOLTEN_GOLD_SHOVEL.get(), "炙焰金锹");
        add(ModItems.MOLTEN_GOLD_HOE.get(), "炙焰金锄");
        add(ModItems.HELLFIRE_SWORD.get(), "狱炎剑");
        add(ModItems.HELLFIRE_PICKAXE.get(), "狱炎镐");
        add(ModItems.MELT_DREAM_PICKAXE.get(), "融梦水晶镐");
        add(ModItems.MELT_DREAM_AXE.get(), "融梦水晶斧");
        add(ModItems.MELT_DREAM_SHOVEL.get(), "融梦水晶锹");
        add(ModItems.MELT_DREAM_HOE.get(), "融梦水晶锄");
        add(ModItems.MELT_DREAM_BOW.get(), "融梦弓");
        add(ModItems.INFERNO_SWORD.get(), "『融骸』狱炎剑");
        add(ModItems.DYEDREAM_SWORD.get(), "染梦合金剑");
        add(ModItems.DYEDREAM_PICKAXE.get(), "染梦合金镐");
        add(ModItems.DYEDREAM_AXE.get(), "染梦合金斧");
        add(ModItems.DYEDREAM_SHOVEL.get(), "染梦合金锹");
        add(ModItems.DYEDREAM_HOE.get(), "染梦合金锄");
        add(ModItems.DYEDREAM_HAMMER.get(), "染梦合金锤");
        add(ModItems.SHARP_MELT_DREAM_SWORD.get(), "极锋染梦合金剑");
        add(ModItems.TIDE_SWORD.get(), "引潮剑");
        add(ModItems.BEIHAI_RUO_TIDE_SWORD.get(), "『北海若』引潮");
        add(ModItems.KUSANAGI.get(), "草薙");
        add(ModItems.MURAKUMO_KUSANAGI.get(), "『天丛云』草薙");
        add(ModItems.SWORD_EMBRYO.get(), "失落之剑");
        add(ModItems.ICE_SHADOW_HAMMER.get(), "冰影战锤");
        add(ModItems.SHADOW_EROSION_DAGGER.get(), "影蚀匕首");
        add(ModItems.SHADOW_EROSION_PICKAXE.get(), "影蚀镐");
        add(ModItems.SHADOW_EROSION_AXE.get(), "影蚀斧");
        add(ModItems.SHADOW_EROSION_SHOVEL.get(), "影蚀锹");
        add(ModItems.SHADOW_EROSION_HOE.get(), "影蚀锄");
        add(ModItems.SHADOW_ALLOY_PICKAXE.get(), "暗影合金镐");
        add(ModItems.SHADOW_ALLOY_AXE.get(), "暗影合金斧");
        add(ModItems.SHADOW_ALLOY_SHOVEL.get(), "暗影合金锹");
        add(ModItems.SHADOW_ALLOY_HOE.get(), "暗影合金锄");
        add(ModItems.SHADOW_ALLOY_CROSSBOW.get(), "暗影合金弩");
        add("tooltip.pasterdreammod.shadow_alloy_crossbow.1", "被动：§5暗影飞矢");
        add("tooltip.pasterdreammod.shadow_alloy_crossbow.2", "§7▪ §9消耗0.2融梦能量，命中的生物获得 10s 易伤");
        add("tooltip.pasterdreammod.shadow_alloy_crossbow.3", "§7▪ §9命中的生物随机获得 5s 负面效果");
        add("tooltip.pasterdreammod.shadow_alloy_crossbow.4", "§7▪ §9能量不足时照常发射，但不触发被动");
        add("tooltip.pasterdreammod.shadow_alloy_crossbow.5", "特性：");
        add("tooltip.pasterdreammod.shadow_alloy_crossbow.6", "§7▪ §9自带力量 III，可与力量附魔叠加");
        add("tooltip.pasterdreammod.shadow_alloy_crossbow.7", "§7▪ §9可附魔无限");
        add(ModItems.SHADOW_ALLOY_HELMET.get(), "暗影合金头盔");
        add(ModItems.SHADOW_ALLOY_CHESTPLATE.get(), "暗影合金胸甲");
        add(ModItems.SHADOW_ALLOY_LEGGINGS.get(), "暗影合金护腿");
        add(ModItems.SHADOW_ALLOY_BOOTS.get(), "暗影合金靴子");
        add(ModItems.WIND_RUNNER_CLOAK.get(), "风行者披风");
        add("tooltip.pasterdream.wind_runner_cloak.flight", "§7▪ §9可进行鞘翅飞行");
        add("tooltip.pasterdream.wind_runner_cloak.boost", "§7▪ §9飞行时按住[空格]进行助力");
        add("tooltip.pasterdream.wind_runner_cloak.kinetic", "§7▪ §9免疫鞘翅飞行撞击的动能伤害");
        add(ModItems.THERMAL_DAGGER.get(), "热能匕首");
        add(ModItems.DESERT_SWORD.get(), "朔漠大剑");
        add(ModItems.CHENJINGMEN_DESERT_SWORD.get(), "『沉荆门』朔漠");
        add(ModItems.BROKEN_HERO_SWORD.get(), "断裂英雄剑");
        add(ModItems.TITANIUM_HELMET.get(), "钛金头盔");
        add(ModItems.TITANIUM_CHESTPLATE.get(), "钛金胸甲");
        add(ModItems.TITANIUM_LEGGINGS.get(), "钛金护腿");
        add(ModItems.TITANIUM_BOOTS.get(), "钛金靴子");
        add(ModItems.SCULK_HELMET.get(), "回响头盔");
        add(ModItems.SCULK_CHESTPLATE.get(), "回响胸甲");
        add(ModItems.SCULK_LEGGINGS.get(), "回响护腿");
        add(ModItems.SCULK_BOOTS.get(), "回响靴子");
        add(ModItems.DYEDREAM_HELMET.get(), "染梦头盔");
        add(ModItems.DYEDREAM_CHESTPLATE.get(), "染梦胸甲");
        add(ModItems.DYEDREAM_LEGGINGS.get(), "染梦护腿");
        add(ModItems.DYEDREAM_BOOTS.get(), "染梦靴子");
        add(ModItems.MELT_DREAM_HELMET.get(), "融梦水晶头盔");
        add(ModItems.MELT_DREAM_CHESTPLATE.get(), "融梦水晶胸甲");
        add(ModItems.MELT_DREAM_LEGGINGS.get(), "融梦水晶护腿");
        add(ModItems.MELT_DREAM_BOOTS.get(), "融梦水晶靴子");
        add(ModItems.MACHINE_LIGHT_WING.get(), "机械光翼");
        add(ModItems.ANGEL_WING.get(), "天使之翼");
        add(ModItems.FORSAKENS_WING.get(), "遗忘之翼");
        add(ModItems.TURNBACK_CLOAK.get(), "转身衣装");
        add(ModItems.EVASION_CLOAK.get(), "回避衣装");
        add(ModItems.DREAM_FERTILIZER.get(), "衍梦肥泥");
        add(ModItems.MELT_DREAM_CRYSTAL_FRAGMENT.get(), "融梦水晶碎片");
        add(ModItems.MELT_DREAM_AURORIAN_STEEL_INGOT.get(), "融梦极光钢锭");
        add("tooltip.pasterdreammod.melt_dream_aurorian_steel", "§7§o--孩子们，问了吗？");
        add("block.pasterdream.shadow_liquid", "熔融阴影");
        add("block.pasterdream.melt_dream_liquid", "融梦涌泉");

        add(ModItems.DREAM_NOTES_DYEDREAM_WORLD.get(), "寻梦者笔记-染梦世界");
        add(ModItems.DREAM_NOTES_LAMP_SHADOW_WORLD.get(), "寻梦者笔记-灯影之下");
        add(ModItems.DREAM_NOTES_WIND_JOURNEY_WORLD.get(), "寻梦者笔记-风之旅途");
        add(ModItems.LAMP_SHADOW_STORY_GUIDE.get(), "灯影之下已解析的笔记");
        add(ModItems.DYEDREAM_STORY_GUIDE.get(), "染梦世界已解析的笔记");
        add(ModItems.BLUE_PRINT.get(), "蓝图");
        add(ModItems.DREAM_NOTES_BOOK.get(), "寻梦者笔记书");

        add(ModItems.REED_ROD.get(), "芦苇杆");
        add(ModItems.JUNGLE_SPORE.get(), "丛林孢子");
        add(ModItems.MELT_DREAM_COIN.get(), "融梦星币");
        add(ModItems.MELT_DREAM_COIN_PILE.get(), "融梦星币堆");
        add(ModItems.PERGAMYN.get(), "羊皮纸");

        add(ModBlocks.DYEDREAM_DIRT.get(), "染梦泥土");
        add(ModBlocks.DYEDREAM_GRASS_BLOCK.get(), "染梦草方块");
        add(ModBlocks.DYEDREAM_FARMLAND.get(), "染梦耕地");
        add(ModBlocks.DYEDREAM_LOG.get(), "染梦原木");
        add(ModBlocks.DYEDREAM_WOOD.get(), "染梦木头");
        add(ModBlocks.DYEDREAM_LEAVES.get(), "染梦树叶");
        add(ModBlocks.DYEDREAM_WORLDTREE_LEAVES.get(), "染梦世界树树叶");
        add(ModBlocks.DYEDREAM_SAPLING.get(), "染梦树苗");
        add(ModBlocks.SLUMBER_PALM_LOG.get(), "眠椰原木");
        add(ModBlocks.SLUMBER_PALM_WOOD.get(), "眠椰木");
        add(ModBlocks.STRIPPED_SLUMBER_PALM_LOG.get(), "去皮眠椰原木");
        add(ModBlocks.STRIPPED_SLUMBER_PALM_WOOD.get(), "去皮眠椰木");
        add(ModBlocks.SLUMBER_PALM_LEAVES.get(), "眠椰树叶");
        add(ModBlocks.SLUMBER_PALM_PLANKS.get(), "眠椰木板");
        add(ModBlocks.SLUMBER_PALM_SAPLING.get(), "眠椰树苗");
        add(ModBlocks.SLUMBER_PALM_BLOCK.get(), "眠椰块");
        add(ModBlocks.POTTED_SLUMBER_PALM_SAPLING.get(), "盆栽眠椰树苗");
        add(ModBlocks.DYEDREAM_QUARTZ_ORE.get(), "染梦石英矿石");
        add(ModBlocks.DYEDREAM_DUST_ORE.get(), "染梦粉尘矿石");
        add(ModBlocks.DYEDREAM_WORLD_LEAPSTONE.get(), "染梦世界跃迁石");
        add(ModBlocks.DYEDREAM_WORLD_PORTAL.get(), "染梦世界传送门");
        add(ModBlocks.AMBER_CANDY_ORE.get(), "琥珀糖矿石");
        add(ModBlocks.TITANIUM_ORE.get(), "钛矿石");
        add(ModBlocks.DEEPSLATE_TITANIUM_ORE.get(), "深层钛矿石");
        add(ModBlocks.MOLTEN_GOLD_ORE.get(), "炙焰金矿石");
        add(ModBlocks.CALCITE_COAL_ORE.get(), "方解石煤矿石");
        add(ModBlocks.CALCITE_IRON_ORE.get(), "方解石铁矿石");
        add(ModBlocks.CALCITE_COPPER_ORE.get(), "方解石铜矿石");
        add(ModBlocks.CALCITE_GOLD_ORE.get(), "方解石金矿石");
        add(ModBlocks.CALCITE_REDSTONE_ORE.get(), "方解石红石矿石");
        add(ModBlocks.CALCITE_LAPIS_ORE.get(), "方解石青金石矿石");
        add(ModBlocks.CALCITE_DIAMOND_ORE.get(), "方解石钻石矿石");
        add(ModBlocks.CALCITE_EMERALD_ORE.get(), "方解石绿宝石矿石");
        add(ModBlocks.SOUL_ORE.get(), "灵魂矿土");
        add(ModBlocks.CONGEAL_WIND_ORE.get(), "凝结之风云矿");
        add(ModBlocks.WIND_RUNNER_CRYSTAL_ORE.get(), "风行者水晶矿石");
        add(ModBlocks.CONGEAL_WIND_BLOCK.get(), "凝结之风块");
        add(ModBlocks.WIND_RUNNER_CRYSTAL_BLOCK.get(), "风行者水晶块");
        add(ModBlocks.CONGEAL_WIND_IRON_BLOCK.get(), "凝风铁块");
        add(ModBlocks.FLUFFY_WIND_ALLOY_BLOCK.get(), "萦风合金块");
        add(ModBlocks.CONGEAL_WIND_IRON_BARS.get(), "凝风铁栏杆");
        add(ModBlocks.CONGEAL_WIND_IRON_LANTERN.get(), "凝风铁灯笼");
        add(ModBlocks.CONGEAL_WIND_IRON_CHAIN.get(), "凝风铁锁链");
        add(ModBlocks.CONGEAL_WIND_IRON_TRAPDOOR.get(), "凝风铁活板门");
        add(ModBlocks.CONGEAL_WIND_IRON_PRESSURE_PLATE.get(), "凝风铁压力板");
        add(ModBlocks.EJECTION_PRESSURE_PLATE.get(), "弹射压力板");
        add(ModBlocks.EJECTION_PRESSURE_BLOCK.get(), "弹射方块");
        add(ModBlocks.RAW_TITANIUM_BLOCK.get(), "粗钛金块");
        add(ModBlocks.SALT_BLOCK.get(), "盐块");
        add(ModBlocks.TITANIUM_BLOCK.get(), "钛金块");
        add(ModBlocks.TITANIUM_CHAIN.get(), "钛金锁链");
        add(ModBlocks.MOLTEN_GOLD_BLOCK.get(), "炙焰金块");
        add(ModBlocks.CHARGED_AMETHYST_BLOCK.get(), "盈能紫水晶块");
        add(ModBlocks.RUST_BLACK_METAL_BLOCK.get(), "锈蚀金属块");
        add(ModBlocks.BLACK_METAL_BLOCK.get(), "黑金属块");
        add(ModBlocks.RUST_BLACK_METAL_WALL.get(), "锈蚀金属墙");
        add(ModBlocks.RUST_BLACK_METAL_BARS.get(), "锈蚀金属栏杆");
        add(ModBlocks.DYEDREAM_QUARTZ_BLOCK.get(), "染梦石英块");
        add(ModBlocks.SMOOTH_DYEDREAM_QUARTZ_BLOCK.get(), "平滑染梦石英块");
        add(ModBlocks.BRICKS_DYEDREAM_QUARTZ_BLOCK.get(), "染梦石英砖");
        add(ModBlocks.PILLAR_DYEDREAM_QUARTZ_BLOCK.get(), "染梦石英柱");
        add(ModBlocks.CHISELED_DYEDREAM_QUARTZ_BLOCK.get(), "錾制染梦石英块");
        add(ModBlocks.DYEDREAM_QUARTZ_BLOCK_STAIRS.get(), "染梦石英楼梯");
        add(ModBlocks.DYEDREAM_QUARTZ_BLOCK_SLAB.get(), "染梦石英台阶");
        add(ModBlocks.DYEDREAM_QUARTZ_BLOCK_WALL.get(), "染梦石英墙");
        add(ModBlocks.DYEDREAM_SANDSTONE.get(), "染梦砂岩");
        add(ModBlocks.DYEDREAM_SANDSTONE_STAIRS.get(), "染梦砂岩楼梯");
        add(ModBlocks.DYEDREAM_SANDSTONE_SLAB.get(), "染梦砂岩台阶");
        add(ModBlocks.DYEDREAM_SANDSTONE_WALL.get(), "染梦砂岩墙");
        add(ModBlocks.CUT_DYEDREAM_SANDSTONE.get(), "切制染梦砂岩");
        add(ModBlocks.CUT_DYEDREAM_SANDSTONE_STAIRS.get(), "切制染梦砂岩楼梯");
        add(ModBlocks.CUT_DYEDREAM_SANDSTONE_SLAB.get(), "切制染梦砂岩台阶");
        add(ModBlocks.CUT_DYEDREAM_SANDSTONE_WALL.get(), "切制染梦砂岩墙");
        add(ModBlocks.CHISELED_DYEDREAM_SANDSTONE.get(), "雕纹染梦砂岩");
        add(ModBlocks.SMOOTH_DYEDREAM_SANDSTONE.get(), "平滑染梦砂岩");
        add(ModBlocks.SMOOTH_DYEDREAM_SANDSTONE_STAIRS.get(), "平滑染梦砂岩楼梯");
        add(ModBlocks.SMOOTH_DYEDREAM_SANDSTONE_SLAB.get(), "平滑染梦砂岩台阶");
        add(ModBlocks.SMOOTH_DYEDREAM_SANDSTONE_WALL.get(), "平滑染梦砂岩墙");
        add(ModBlocks.DYEDREAM_PLANKS.get(), "染梦木板");
        add(ModBlocks.DYEDREAM_STAIRS.get(), "染梦木楼梯");
        add(ModBlocks.DYEDREAM_SLAB.get(), "染梦木台阶");
        add(ModBlocks.DYEDREAM_FENCE.get(), "染梦木栅栏");
        add(ModBlocks.DYEDREAM_FENCE_GATE.get(), "染梦木栅栏门");
        add(ModBlocks.DYEDREAM_PANE.get(), "染梦木窗格");
        add(ModBlocks.DYEDREAM_DOOR.get(), "染梦木门");
        add(ModBlocks.DYEDREAM_TRAPDOOR.get(), "染梦木活板门");
        add(ModItems.DYEDREAM_BOAT.get(), "染梦木船");
        add(ModItems.DYEDREAM_CHEST_BOAT.get(), "染梦运输船");
        add(ModBlocks.DYEDREAM_SIGN.get(), "染梦告示牌");
        add(ModBlocks.DYEDREAM_HANGING_SIGN.get(), "悬挂式染梦告示牌");
        add(ModBlocks.DYEDREAM_BOOKSHELF.get(), "染梦书架");
        add(ModBlocks.DYEDREAM_CHISELED_BOOKSHELF.get(), "染梦雕纹书架");
        add(ModBlocks.DYEDREAM_CHEST.get(), "染梦箱子");
        add(ModEntities.DYEDREAM_BOAT.get(), "染梦木船");
        add(ModEntities.DYEDREAM_CHEST_BOAT.get(), "染梦运输船");
        add(ModBlocks.DYEDREAM_PRESSURE_PLATE.get(), "染梦木压力板");
        add(ModBlocks.DYEDREAM_BUTTON.get(), "染梦木按钮");
        add(ModBlocks.PINK_SLIME_BLOCK.get(), "粉色粘液块");
        add(ModBlocks.PINK_MUSHROOM_BLOCK.get(), "粉顶菌方块");
        add(ModBlocks.PINK_MUSHROOM_STEM.get(), "粉顶菌菌柄");
        add(ModBlocks.PINK_SHROOMLIGHT.get(), "粉顶菌菌光体");
        add(ModBlocks.PINK_MUSHROOM.get(), "粉顶菇");
        add(ModBlocks.TALL_PINK_MUSHROOM.get(), "高粉顶菇");
        add(ModBlocks.DYEDREAM_SAND.get(), "染梦沙");
        add(ModBlocks.DYEDREAM_GLASS.get(), "染梦玻璃");
        add(ModBlocks.DYEDREAM_GLASS_PANE.get(), "染梦玻璃板");
        add(ModBlocks.CARVE_DYEDREAM_GLASS.get(), "雕花染梦玻璃");
        add(ModBlocks.CARVE_DYEDREAM_GLASS_PANE.get(), "雕花染梦玻璃板");
        add(ModBlocks.GOLD_CARVE_DYEDREAM_GLASS.get(), "镶金雕花染梦玻璃");
        add(ModBlocks.GOLD_CARVE_DYEDREAM_GLASS_PANE.get(), "镶金雕花染梦玻璃板");
        add(ModBlocks.CLARITY_GLASS.get(), "澄澈玻璃");
        add(ModBlocks.CLARITY_GLASS_PANE.get(), "澄澈玻璃板");
        add(ModBlocks.CARVE_CLARITY_GLASS.get(), "雕纹澄澈玻璃");
        add(ModBlocks.CARVE_CLARITY_GLASS_PANE.get(), "雕纹澄澈玻璃板");
        add(ModBlocks.FRAME_CLARITY_GLASS.get(), "镶框澄澈玻璃");
        add(ModBlocks.FRAME_CLARITY_GLASS_PANE.get(), "镶框澄澈玻璃板");
        add(ModBlocks.BREAK_WIND_CURTAIN.get(), "破风幕帐");
        add(ModBlocks.CHRISTMAS_LIGHTS.get(), "圣诞彩灯");
        add(ModBlocks.DYEDREAM_BUDDING_BLOCK.get(), "染梦母岩");
        add(ModBlocks.SMALL_DYEDREAM_BUD.get(), "小型染梦晶芽");
        add(ModBlocks.MEDIUM_DYEDREAM_BUD.get(), "中型染梦晶芽");
        add(ModBlocks.LARGE_DYEDREAM_BUD.get(), "大型染梦晶芽");
        add(ModBlocks.DYEDREAM_BUD_BLOCK.get(), "染梦水晶块");
        add(ModBlocks.DYEDREAM_BUD_BRICKS.get(), "染梦水晶砖");
        add(ModBlocks.DYEDREAM_BUD_STAIRS.get(), "染梦水晶楼梯");
        add(ModBlocks.DYEDREAM_BUD_SLAB.get(), "染梦水晶台阶");
        add(ModBlocks.DYEDREAM_BUD_WALL.get(), "染梦水晶墙");
        add(ModBlocks.DYEDREAM_ICE.get(), "染梦冰");
        add(ModBlocks.DYEDREAM_PACKED_ICE.get(), "染梦浮冰");
        add(ModBlocks.CLOUD.get(), "云朵");
        add(ModBlocks.DARK_CLOUD.get(), "乌云");
        add(ModBlocks.WHITE_SAND.get(), "白沙");
        add(ModBlocks.WHITE_SANDSTONE.get(), "白砂岩");
        add(ModBlocks.WHITE_SANDSTONE_STAIRS.get(), "白砂岩楼梯");
        add(ModBlocks.WHITE_SANDSTONE_SLAB.get(), "白砂岩台阶");
        add(ModBlocks.WHITE_SANDSTONE_WALL.get(), "白砂岩墙");
        add(ModBlocks.CUT_WHITE_SANDSTONE.get(), "切制白砂岩");
        add(ModBlocks.CUT_WHITE_SANDSTONE_STAIRS.get(), "切制白砂岩楼梯");
        add(ModBlocks.CUT_WHITE_SANDSTONE_SLAB.get(), "切制白砂岩台阶");
        add(ModBlocks.CUT_WHITE_SANDSTONE_WALL.get(), "切制白砂岩墙");
        add(ModBlocks.CHISELED_WHITE_SANDSTONE.get(), "雕纹白砂岩");
        add(ModBlocks.SMOOTH_WHITE_SANDSTONE.get(), "平滑白砂岩");
        add(ModBlocks.SMOOTH_WHITE_SANDSTONE_STAIRS.get(), "平滑白砂岩楼梯");
        add(ModBlocks.SMOOTH_WHITE_SANDSTONE_SLAB.get(), "平滑白砂岩台阶");
        add(ModBlocks.SMOOTH_WHITE_SANDSTONE_WALL.get(), "平滑白砂岩墙");
        add(ModBlocks.AZURE_SEA_SAND.get(), "蔚蓝海沙");
        add(ModBlocks.THICK_CLOUD.get(), "厚重云朵");
        add(ModBlocks.SHADOW.get(), "阴影");
        add(ModBlocks.THICK_SHADOW.get(), "厚重阴影");
        add(ModBlocks.SHADOW_STONE.get(), "阴影石");
        add(ModBlocks.SHADOW_STONE_BRICK.get(), "阴影石砖");
        add(ModBlocks.SHADOW_STONE_BRICK_STAIRS.get(), "阴影石砖楼梯");
        add(ModBlocks.SHADOW_STONE_BRICK_SLAB.get(), "阴影石砖台阶");
        add(ModBlocks.SHADOW_STONE_BRICK_WALL.get(), "阴影石砖墙");
        add(ModBlocks.NARROW_SHADOW_STONE_BRICK.get(), "细阴影石砖");
        add(ModBlocks.NARROW_SHADOW_STONE_BRICK_STAIRS.get(), "细阴影石砖楼梯");
        add(ModBlocks.NARROW_SHADOW_STONE_BRICK_SLAB.get(), "细阴影石砖台阶");
        add(ModBlocks.NARROW_SHADOW_STONE_BRICK_WALL.get(), "细阴影石砖墙");
        add(ModBlocks.SHADOW_STONE_TILES.get(), "阴影石瓦");
        add(ModBlocks.SHADOW_STONE_TILES_STAIRS.get(), "阴影石瓦楼梯");
        add(ModBlocks.SHADOW_STONE_TILES_SLAB.get(), "阴影石瓦台阶");
        add(ModBlocks.SHADOW_STONE_TILES_WALL.get(), "阴影石瓦墙");
        add(ModBlocks.CRACKED_SHADOW_STONE_BRICK.get(), "裂阴影石砖");
        add(ModBlocks.CHISELED_SHADOW_STONE_BRICK.get(), "錾制阴影石砖");
        add(ModBlocks.SHADOW_STONE_CAGE_RUNE.get(), "阴影石圣所符文");
        add(ModBlocks.SHADOW_STONE_HOLY_GRAIL_RUNE.get(), "阴影石灵皿符文");
        add(ModBlocks.SHADOW_STONE_OBLATION_RUNE.get(), "阴影石牲礼符文");
        add(ModBlocks.SHADOW_STONE_TRIPOD_CAULDRON_RUNE.get(), "阴影石镬器符文");
        // ===== 暗影地牢方块系列 =====
        add(ModBlocks.SHADOW_DUNGEON_STONE.get(), "暗影地牢石");
        add(ModBlocks.CHISELED_SHADOW_DUNGEON_BRICKS.get(), "雕纹暗影地牢石砖");
        add(ModBlocks.SHADOW_DUNGEON_BRICKS.get(), "暗影地牢石砖");
        add(ModBlocks.CRACKED_SHADOW_DUNGEON_BRICKS.get(), "裂纹暗影地牢石砖");
        add(ModBlocks.FRACTURED_SHADOW_DUNGEON_BRICKS.get(), "开裂暗影地牢石砖");
        add(ModBlocks.SHADOW_DUNGEON_BRICK_STAIRS.get(), "暗影地牢石砖楼梯");
        add(ModBlocks.SHADOW_DUNGEON_BRICK_SLAB.get(), "暗影地牢石砖台阶");
        add(ModBlocks.SHATTERED_SHADOW_DUNGEON_BRICKS.get(), "碎裂暗影地牢石砖");
        add(ModBlocks.SHADOW_DUNGEON_GATE.get(), "暗影地牢门扉");
        add(ModBlocks.SHADOW_DUNGEON_BARRIER.get(), "暗影地牢屏障");
        add(ModBlocks.SHADOW_DUNGEON_WALL_KEY.get(), "暗影地牢钥匙（墙上）");
        add(ModBlocks.SHADOW_DUNGEON_FLOOR_KEY.get(), "暗影地牢钥匙（地上）");
        add(ModBlocks.DREAM_SPAWNER.get(), "构梦刷怪笼");
        add(ModBlocks.FADED_DREAM_SPAWNER.get(), "失色构梦刷怪笼");
        add(ModBlocks.SHADOW_DUNGEON_PORTAL.get(), "暗影地牢传送门核心");
        add(ModBlocks.BROKEN_SHADOW_DUNGEON_PORTAL.get(), "破损暗影地牢传送门核心");
        add(ModBlocks.SHADOW_ARENA_BLOCK.get(), "灯影竞技场方块");
        add(ModBlocks.SHADOW_FISSURE_0.get(), "阴影裂隙");
        add(ModBlocks.SHADOW_FISSURE_1.get(), "阴影裂隙");
        add(ModBlocks.SHADOW_FISSURE_2.get(), "阴影裂隙");
        add(ModBlocks.SHADOW_FISSURE_3.get(), "阴影裂隙");
        add(ModBlocks.SHADOW_FISSURE_4.get(), "阴影裂隙");
        add(ModBlocks.SHADOW_FISSURE_5.get(), "阴影裂隙");
        add(ModBlocks.SHADOW_NYLIUM.get(), "阴影菌岩");
        add(ModBlocks.SHADOW_LIGHT.get(), "影灯");
        add(ModBlocks.SHADOW_SHROOMLIGHT.get(), "阴影菌光体");
        add(ModBlocks.SHADOW_CANDLE.get(), "阴影蜡烛");
        add(ModBlocks.TWILIGHT_LANTERN.get(), "暮影之笼");
        add(ModBlocks.SHADOW_BED.get(), "暮影长床");
        add(ModBlocks.SHADOW_WART_BLOCK.get(), "阴影疣块");
        add(ModBlocks.SHADOW_STEM.get(), "阴影菌柄");
        add(ModBlocks.SHADOW_HYPHAE.get(), "阴影菌核");
        add(ModBlocks.STRIPPED_SHADOW_STEM.get(), "去皮阴影菌柄");
        add(ModBlocks.STRIPPED_SHADOW_HYPHAE.get(), "去皮阴影菌核");
        add(ModBlocks.SHADOW_PLANKS.get(), "阴影木板");
        add(ModBlocks.SHADOW_STAIRS.get(), "阴影木楼梯");
        add(ModBlocks.SHADOW_SLAB.get(), "阴影木台阶");
        add(ModBlocks.SHADOW_FENCE.get(), "阴影木栅栏");
        add(ModBlocks.SHADOW_FENCE_GATE.get(), "阴影木栅栏门");
        add(ModBlocks.SHADOW_PANE.get(), "阴影木窗格");
        add(ModBlocks.SHADOW_DOOR.get(), "阴影木门");
        add(ModBlocks.SHADOW_TRAPDOOR.get(), "阴影木活板门");
        add(ModBlocks.SHADOW_PRESSURE_PLATE.get(), "阴影木压力板");
        add(ModBlocks.SHADOW_BUTTON.get(), "阴影木按钮");
        add(ModBlocks.SHADOW_BOOKSHELF.get(), "阴影书架");
        add(ModBlocks.WORN_SHADOW_BOOKSHELF.get(), "破旧阴影书架");
        add(ModBlocks.COBWEB_SHADOW_BOOKSHELF.get(), "蛛网阴影书架");
        add(ModBlocks.KEY_SHADOW_BOOKSHELF.get(), "钥匙阴影书架");
        add(ModItems.SHADOW_DUNGEON_KEY.get(), "暗影地牢钥匙");
        add("tooltip.pasterdream.shadow_dungeon_key", "§7用于打开暗影地牢下层的大门");
        add(ModBlocks.BIG_BUBBLE.get(), "巨型泡泡");
        add(ModBlocks.DYEDREAM_CRYSTAL_LANTERN.get(), "染梦水晶灯");
        add(ModBlocks.DYEDREAM_LANTERN.get(), "染梦灯笼");
        add(ModBlocks.DYEDREAM_ALLOY_BLOCK.get(), "染梦合金块");
        add(ModBlocks.POLISHED_CALCITE.get(), "磨制方解石");
        add(ModBlocks.POLISHED_CALCITE_STAIRS.get(), "磨制方解石楼梯");
        add(ModBlocks.POLISHED_CALCITE_SLAB.get(), "磨制方解石台阶");
        add(ModBlocks.POLISHED_CALCITE_WALL.get(), "磨制方解石墙");
        add(ModBlocks.CALCITE_TILES.get(), "方解石瓦");
        add(ModBlocks.CALCITE_TILES_STAIRS.get(), "方解石瓦楼梯");
        add(ModBlocks.CALCITE_TILES_SLAB.get(), "方解石瓦台阶");
        add(ModBlocks.CALCITE_TILES_WALL.get(), "方解石瓦墙");
        add(ModBlocks.ICE_STONE.get(), "冰晶岩");
        add(ModBlocks.ICE_BUD.get(), "冰凌晶芽");
        add(ModBlocks.CYAN_STONE.get(), "苍青岩");
        add(ModBlocks.CYAN_MOSS_STONE.get(), "苍青苔岩");
        add(ModBlocks.CYAN_STONE_BRICKS.get(), "苍青岩砖");
        add(ModBlocks.CYAN_STONE_BRICK_STAIRS.get(), "苍青岩砖楼梯");
        add(ModBlocks.CYAN_STONE_BRICK_SLAB.get(), "苍青岩砖台阶");
        add(ModBlocks.CYAN_STONE_BRICK_WALL.get(), "苍青岩砖墙");
        add(ModBlocks.CYAN_STONE_PRESSURE_PLATE.get(), "苍青岩压力板");
        add(ModBlocks.CYAN_STONE_BUTTON.get(), "苍青岩按钮");
        add(ModBlocks.MOSSY_CYAN_STONE_BRICKS.get(), "苔苍青岩砖");
        add(ModBlocks.MOSSY_CYAN_STONE_BRICK_STAIRS.get(), "苔苍青岩砖楼梯");
        add(ModBlocks.MOSSY_CYAN_STONE_BRICK_SLAB.get(), "苔苍青岩砖台阶");
        add(ModBlocks.MOSSY_CYAN_STONE_BRICK_WALL.get(), "苔苍青岩砖墙");
        add(ModBlocks.CHISELED_CYAN_STONE_BRICKS.get(), "雕文苍青岩砖");
        add(ModBlocks.CYAN_STONE_PILLAR.get(), "苍青岩柱");
        add(ModBlocks.POLISHED_CYAN_STONE.get(), "磨制苍青岩");
        add(ModBlocks.POLISHED_CYAN_STONE_STAIRS.get(), "磨制苍青岩楼梯");
        add(ModBlocks.POLISHED_CYAN_STONE_SLAB.get(), "磨制苍青岩台阶");
        add(ModBlocks.POLISHED_CYAN_STONE_WALL.get(), "磨制苍青岩墙");
        add(ModBlocks.QYM_DOLL.get(), "娇小琴雨梦玩偶");
        add(ModBlocks.UUZ_DOLL.get(), "娇小幼幼紫玩偶");
        add(ModBlocks.DYEDREAM_CRACK.get(), "染梦裂隙");
        add(ModBlocks.CLAYPAN.get(), "陶盆");
        add(ModBlocks.CLAY_POT.get(), "陶罐");
        add(ModBlocks.SHADOW_CLAY_POT.get(), "阴影陶罐");
        add(ModBlocks.DREAM_CAULDRON.get(), "梦之釜");
        add(ModBlocks.DYEDREAM_DESK.get(), "染梦书桌");
        add(ModBlocks.SHADOW_DESK.get(), "阴影书桌");
        add(ModBlocks.WIND_MOOR_DESK.get(), "风泊书桌");
        add(ModBlocks.PICNIC_BASKET.get(), "野餐篮");
        add(ModBlocks.SHADOW_CHEST.get(), "浸影宝盒");
        add(ModBlocks.WIND_MOOR_CRATE.get(), "风泊板条筐");
        add(ModBlocks.WIND_MOOR_LOG.get(), "风泊原木");
        add(ModBlocks.WIND_MOOR_WOOD.get(), "风泊木");
        add(ModBlocks.STRIPPED_WIND_MOOR_LOG.get(), "去皮风泊原木");
        add(ModBlocks.STRIPPED_WIND_MOOR_WOOD.get(), "去皮风泊木");
        add(ModBlocks.WIND_MOOR_LEAVES_0.get(), "风泊树叶");
        add(ModBlocks.WIND_MOOR_LEAVES_1.get(), "风泊树叶");
        add(ModBlocks.WIND_MOOR_SAPLING.get(), "风泊树苗");
        add(ModBlocks.POTTED_WIND_MOOR_SAPLING.get(), "盆栽风泊树苗");
        add(ModBlocks.WIND_MOOR_PLANKS.get(), "风泊木板");
        add(ModBlocks.WIND_MOOR_STAIRS.get(), "风泊木楼梯");
        add(ModBlocks.WIND_MOOR_SLAB.get(), "风泊木台阶");
        add(ModBlocks.WIND_MOOR_FENCE.get(), "风泊木栅栏");
        add(ModBlocks.WIND_MOOR_FENCE_GATE.get(), "风泊木栅栏门");
        add(ModBlocks.WIND_MOOR_PANE.get(), "风泊木窗格");
        add(ModBlocks.WIND_MOOR_DOOR.get(), "风泊木门");
        add(ModBlocks.WIND_MOOR_TRAPDOOR.get(), "风泊木活板门");
        add(ModBlocks.WIND_MOOR_PRESSURE_PLATE.get(), "风泊木压力板");
        add(ModBlocks.WIND_MOOR_BUTTON.get(), "风泊木按钮");
        add(ModBlocks.FIG_VINE.get(), "无花果藤");
        add(ModBlocks.THE_ENDLESS_BOOK_OF_DREAM_SEEKERS.get(), "寻梦者的永恒书卷");
        add(ModBlocks.RESEARCH_TABLE.get(), "研究台");
        add(ModBlocks.LOST_SWORD_TOMB.get(), "失落剑冢");
        add(ModBlocks.GOLDEN_FOX_SCULPTURE.get(), "金狐狸雕像");
        add(ModBlocks.BREAK_WIND_KNIGHT_ALTAR.get(), "破风骑士祭坛");
        add("block.pasterdream.break_wind_knight_altar.need_crystal", "需要嵌入 [风行者水晶]");
        add("block.pasterdream.break_wind_knight_altar.need_torso", "需要 [凝风铁锭] 组装躯干");
        add("block.pasterdream.break_wind_knight_altar.need_arms", "需要 [凝风铁锭] 组装手臂");
        add("block.pasterdream.break_wind_knight_altar.need_head", "需要 [凝风铁锭] 组装头颅");
        add("block.pasterdream.break_wind_knight_altar.throw_lightning", "需要 [雷电药剂瓶]：右键祭坛，或将药剂瓶投掷到祭坛附近以唤醒傀儡");
        add("block.pasterdream.golden_fox_sculpture.no_reaction", "雕像没有反应……");
        add("block.pasterdream.golden_fox_sculpture.cooldown", "雕像还在沉睡…… 还需等待 %s 秒");
        add(ModBlocks.FOX_SCULPTURE.get(), "狐狸雕像");
        add(ModBlocks.ECOLOGY_GLASS_JAR.get(), "生态玻璃罐");
        add(ModBlocks.FIREFLY_GLASS_JAR.get(), "萤火虫玻璃罐");
        add(ModBlocks.FIREFLY_NEST.get(), "萤火虫巢");
        add(ModBlocks.BIRDS_NEST.get(), "鸟巢");
        add(ModBlocks.DESERT_HERO_TOMB.get(), "荒漠英雄之墓");
        add(ModBlocks.MELT_DREAM_CRYSTAL_CHEST.get(), "融梦水晶箱");
        add(ModBlocks.OPENED_MELT_DREAM_CRYSTAL_CHEST.get(), "打开的融梦水晶箱");
        add(ModBlocks.DREAM_ACCUMULATOR.get(), "蓄梦池");
        add(ModItems.SORBENT.get(), "吸附剂");
        add(ModBlocks.WEAPON_WORKSHOP_CRAFTING_TABLE.get(), "精铸工坊工作台");
        add(ModBlocks.WEAPON_WORKSHOP_ANVIL.get(), "精铸工坊铁砧");
        add(ModBlocks.WEAPON_WORKSHOP_COOLER_POT.get(), "精铸工坊冷却盆");
        add(ModBlocks.WEAPON_WORKSHOP_HAMMER.get(), "精铸工坊锤子");
        add(ModBlocks.WEAPON_WORKSHOP_GRIND_STONE.get(), "精铸工坊砂轮");
        add(ModBlocks.WEAPON_WORKSHOP_BLAST_FURNACE.get(), "精铸工坊锻炉");
        add(ModBlocks.SHADOW_BLAST_FURNACE.get(), "暗影高炉");

        add(ModBlocks.DYEDREAM_COROLLA_CROP.get(), "梦染茶花植株");
        add(ModItems.DYEDREAM_COROLLA_CROP_AGE_1.get(), "成熟的梦染茶花植株");
        add(ModBlocks.WHITE_COROLLA_CROP.get(), "苍白雪莲植株");
        add(ModItems.WHITE_COROLLA_CROP_AGE_1.get(), "成熟的苍白雪莲植株");
        add(ModBlocks.LIGHT_BALL_CROP.get(), "流明堇植株");
        add(ModItems.LIGHT_BALL_CROP_AGE_1.get(), "成熟的流明堇植株");
        add(ModBlocks.CLOUD_CROP.get(), "玲云花植株");
        add(ModItems.CLOUD_CROP_AGE_1.get(), "成熟的玲云花植株");
        add(ModBlocks.COTTON_CROP.get(), "棉花植株");
        add(ModItems.COTTON_CROP_AGE_1.get(), "成熟的棉花植株");

        add(ModBlocks.GOLDENROD.get(), "秋麒麟");
        add(ModBlocks.FERRARIA_CRISPA.get(), "魔星兰");
        add(ModBlocks.EUSTOMA.get(), "洋桔梗");
        add(ModBlocks.MALVA_SINENSIS_CAVAN.get(), "锦葵");
        add(ModBlocks.LINHT_FLOWER.get(), "苓灯花");
        add(ModBlocks.DREAMING_LOTUS.get(), "冶梦莲");
        add(ModBlocks.MISTY_DREAMING_LOTUS.get(), "迷梦冶梦莲");
        add(ModBlocks.DYEDREAM_LILY_OF_THE_VALLEY.get(), "染梦铃兰");
        add(ModBlocks.GOLDEN_LEAF_LILY_OF_THE_VALLEY.get(), "金叶铃兰");
        add(ModBlocks.BLAZE_FLOWER.get(), "烈焰花");
        add(ModBlocks.WHITE_ORCHID_FLOWER.get(), "白厄花");
        add(ModBlocks.EDELWEISS.get(), "雪绒花");
        add(ModBlocks.NIPPY_EDELWEISS.get(), "凛冽雪绒花");
        add(ModBlocks.DYEDREAM_LILY_PAD.get(), "染梦睡莲");
        add(ModBlocks.DYEDREAM_LOTUS.get(), "染梦莲花");
        add(ModBlocks.DYEDREAM_VINE.get(), "染梦藤蔓");

        add(ModBlocks.DYEDREAM_MOSS.get(), "染梦苔藓");
        add(ModBlocks.STEM_GRASS.get(),"茎草");
        add(ModBlocks.TALL_STEM_GRASS.get(),"高茎草");
        add(ModBlocks.SINGULARITY_FERN.get(), "奇异蕨");
        add(ModBlocks.CRIMSON_THORNS.get(), "赤荆棘");
        add(ModBlocks.OATS.get(), "洋麦");
        add(ModBlocks.RYE.get(), "兰麦");
        add(ModBlocks.POLISHED_CALCITE_STALICRIPE.get(), "方解石笋");
        add(ModBlocks.SMALL_POLISHED_CALCITE_STALICRIPE.get(), "小方解石笋");
        add(ModBlocks.CALCITE_CONE.get(), "方解石锥");
        add(ModBlocks.DYEDREAM_SEAGRASS.get(), "染梦海草");
        add(ModBlocks.REED.get(), "芦苇");
        add(ModBlocks.JUNGLE_SPORANGIUM.get(), "丛林孢子囊");
        add(ModBlocks.FOURLEAF_CLOVER.get(),"四叶草");
        add(ModBlocks.HAIRY_MOSS.get(), "茸毛苔");
        add(ModBlocks.WIND_CLEAVING_GRASS.get(), "斩风草");
        add(ModBlocks.WIND_FEATHER_GRASS.get(), "风羽草");
        add(ModBlocks.WIND_ISLAND_REED.get(), "风岛芦苇");
        add(ModItems.WIND_TAILWIND_ICON.get(), "顺风印记");
        add(ModItems.WIND_DEADWIND_ICON.get(), "逆风印记");

        add(ModBlocks.SHADOW_SHORT_ROOTS.get(), "阴影矮菌索");
        add(ModBlocks.SHADOW_ROOTS.get(), "阴影菌索");
        add(ModBlocks.SHADOW_STEM_FERN.get(), "影茎蕨");
        add(ModBlocks.SHADOW_SPROUTS.get(), "影苗");
        add(ModBlocks.SHADOW_FERN.get(), "影蕨");
        add(ModBlocks.SHADOW_FUNGUS.get(), "阴影蘑菇");

        add(ModBlocks.POTTED_STEM_GRASS.get(), "盆栽茎草");
        add(ModBlocks.POTTED_PINK_MUSHROOM.get(), "盆栽粉顶菇");
        add(ModBlocks.POTTED_DYEDREAM_MOSS.get(), "盆栽染梦苔藓");
        add(ModBlocks.POTTED_LINHT_FLOWER.get(), "盆栽苓灯花");
        add(ModBlocks.POTTED_DYEDREAM_LILY_OF_THE_VALLEY.get(), "盆栽染梦铃兰");
        add(ModBlocks.POTTED_GOLDEN_LEAF_LILY_OF_THE_VALLEY.get(), "盆栽金叶铃兰");
        add(ModBlocks.POTTED_SINGULARITY_FERN.get(), "盆栽奇异蕨");
        add(ModBlocks.POTTED_FERRARIA_CRISPA.get(), "盆栽魔星兰");
        add(ModBlocks.POTTED_EUSTOMA.get(), "盆栽洋桔梗");
        add(ModBlocks.POTTED_JUNGLE_SPORANGIUM.get(), "盆栽丛林孢子囊");
        add(ModBlocks.POTTED_MALVA_SINENSIS_CAVAN.get(), "盆栽锦葵");
        add(ModBlocks.POTTED_GOLDENROD.get(), "盆栽秋麒麟");
        add(ModBlocks.POTTED_FOURLEAF_CLOVER.get(), "盆栽四叶草");
        add(ModBlocks.POTTED_BLAZE_FLOWER.get(), "盆栽烈焰花");
        add(ModBlocks.POTTED_WHITE_ORCHID_FLOWER.get(), "盆栽白厄花");
        add(ModBlocks.POTTED_SHADOW_SHORT_ROOTS.get(), "盆栽阴影矮菌索");
        add(ModBlocks.POTTED_SHADOW_ROOTS.get(), "盆栽阴影菌索");
        add(ModBlocks.POTTED_SHADOW_SPROUTS.get(), "盆栽影苗");
        add(ModBlocks.POTTED_SHADOW_FERN.get(), "盆栽影蕨");
        add(ModBlocks.POTTED_SHADOW_FUNGUS.get(), "盆栽阴影蘑菇");
        add(ModBlocks.POTTED_EDELWEISS.get(), "盆栽雪绒花");
        add(ModBlocks.POTTED_NIPPY_EDELWEISS.get(), "盆栽凛冽雪绒花");
        add(ModBlocks.POTTED_DYEDREAM_SAPLING.get(), "盆栽染梦树苗");
        add(ModBlocks.POTTED_REED.get(), "盆栽芦苇");
        add(ModBlocks.POTTED_RYE.get(), "盆栽兰麦");
        add(ModBlocks.POTTED_OATS.get(), "盆栽洋麦");
        add(ModBlocks.POTTED_DYEDREAM_COROLLA_CROP.get(), "盆栽梦染茶花");
        add(ModBlocks.POTTED_WHITE_COROLLA_CROP.get(), "盆栽苍白雪莲");
        add(ModBlocks.POTTED_LIGHT_BALL_CROP.get(), "盆栽流明堇");
        add(ModBlocks.POTTED_CLOUD_CROP.get(), "盆栽玲云花");
        add(ModBlocks.POTTED_COTTON_CROP.get(), "盆栽棉花");
        add(ModBlocks.POTTED_HAIRY_MOSS.get(), "盆栽茸毛苔");
        add(ModBlocks.POTTED_WIND_CLEAVING_GRASS.get(), "盆栽斩风草");

        add(ModItems.DEBUG_SWORD.get(), "调试之剑");
        add(ModItems.LOOT_GENERATOR.get(), "战利品生成器");
        add(ModItems.MELT_DREAM_CRYSTAL_CHEST_RESET_TOOL.get(), "融梦水晶箱重置工具");
        add(ModBlocks.MODEL_BREAK_PARTICLE_PROVIDER_BLOCK_0.get(), "破碎粒子提供方块0");
        add(ModBlocks.MODEL_BREAK_PARTICLE_PROVIDER_BLOCK_1.get(), "破碎粒子提供方块1");
        add(ModBlocks.MODEL_BREAK_PARTICLE_PROVIDER_BLOCK_2.get(), "破碎粒子提供方块2");
        add(ModBlocks.MODEL_BREAK_PARTICLE_PROVIDER_BLOCK_3.get(), "破碎粒子提供方块3");
        add(ModBlocks.DREAM_TRAIN_STRUCTURE.get(), "逐梦列车结构");

        add("fluid.pasterdream.melt_dream_liquid","融梦涌泉");
        add("fluid.pasterdream.shadow_liquid","熔融阴影");

        add("fluid.pasterdream.apple_juice","苹果汁（流体）");
        add("fluid.pasterdream.dream_juice","梦境果汁（流体）");
        add("fluid.pasterdream.dyedream_flower_tea","染梦花茶（流体）");
        add("fluid.pasterdream.dyedream_juice","染梦果汁（流体）");
        add("fluid.pasterdream.dyedream_perfume","染梦香水（流体）");
        add("fluid.pasterdream.goldenrod_tea","秋麒麟茶（流体）");
        add("fluid.pasterdream.guiding_drug","药引（流体）");
        add("fluid.pasterdream.honey_juice","蜂蜜汁（流体）");
        add("fluid.pasterdream.rage_elixir","狂暴战意灵药（流体）");
        add("fluid.pasterdream.pineapple_love_sea","凤梨爱琴海（流体）");
        add("fluid.pasterdream.potion","药水（流体）");
        add("fluid.pasterdream.uncooked_dyedream_flower_tea","未烹调的染梦花茶（流体）");
        add("fluid.pasterdream.watermelon_juice","西瓜汁（流体）");
        add("fluid.pasterdream.wind_plant_extract","风植萃取液（流体）");
        add("fluid.pasterdream.yeast","酵母（流体）");
        add("fluid.pasterdream.ink","墨水（流体）");
        add("fluid.pasterdream.sea_salt_slumber_palm_beverage","海盐眠椰饮（流体）");
        add("fluid.pasterdream.slumber_palm_juice","眠椰汁（流体）");
        add("fluid.pasterdream.slumber_palm_club_soda","眠椰苏打水（流体）");
        add("fluid.pasterdream.流体不足，需要","流体不足，需要");

        add("jei.pasterdream.流体容器绑定关系", "流体容器绑定关系");
        add("jei.pasterdream.通用流体储罐", "通用流体储罐");
        add("jei.pasterdream.dyedream_contamination", "染梦侵染");
        add("jei.pasterdream.murakumo_kusanagi.info", "使用草薙击杀 %d 个生物即可进化获得。");
        add("jei.pasterdream.pulse_wind_runner_crystal.info", "由破风骑士掉落。");
        add("jei.pasterdream.fractured_angel_statue.info", "由破风骑士概率掉落。");
        add("jei.pasterdream.sword_embryo.info", "携带力量II的玩家从失落剑冢中拔出可获得。\n也许还有其它获取方式……");
        add("jei.pasterdream.lost_sword_tomb.info", "可在丛林中发现。");
        add("jei.pasterdream.desert_sword.info", "接取荒漠英雄的三个任务即可获得。");
        add("jei.pasterdream.chenjingmen_desert_sword.info", "完成荒漠英雄的三个任务，由朔漠大剑升级而来。");
        add("jei.pasterdream.broken_hero_sword.info", "开启融梦水晶箱有概率获得。");
        add("jei.pasterdream.snow_vow_head.info", "开启融梦水晶箱有概率获得。\n也可在圣诞树岛开箱获取。");
        add("jei.pasterdream.kaichu_omamori.info", "与金狐狸交易获得。");
        add("jei.pasterdream.shadow_breath.info", "能够在暗影地牢宝库获取。");
        add("jei.pasterdream.dyedream_corolla.info", "可由剪刀或园艺钳右键收获成熟的梦染茶花植株获得。");
        add("jei.pasterdream.white_corolla.info", "可由剪刀或园艺钳右键收获成熟的苍白雪莲植株获得。");
        add("jei.pasterdream.light_ball.info", "可由剪刀或园艺钳右键收获成熟的流明堇植株获得。");
        add("jei.pasterdream.cloud.info", "可由剪刀或园艺钳右键收获成熟的玲云花植株获得。");
        add("jei.pasterdream.cotton.info", "可由剪刀或园艺钳右键收获成熟的棉花植株获得。");
        add("jei.pasterdream.misty_dreaming_lotus.info", "完成花园解密获得。");
        add("jei.pasterdream.fourleaf_clover_curio.info", "破坏四叶草时低概率掉落。");

        add("itemGroup.pasterdream.pasterdream_food_tab", "帕斯特之梦 | 饮食");
        add("itemGroup.pasterdream.pasterdream_elixir_bottle_tab", "帕斯特之梦 | 灵药瓶");
        add("itemGroup.pasterdream.pasterdream_items_tab", "帕斯特之梦 | 物品");
        add("itemGroup.pasterdream.pasterdream_gear_tab", "帕斯特之梦 | 装备");
        add("itemGroup.pasterdream.pasterdream_equipment_tab", "帕斯特之梦 | 设备");
        add("itemGroup.pasterdream.pasterdream_blocks_tab", "染梦世界");
        add("itemGroup.pasterdream.pasterdream_shadow_tab", "灯影之下");
        add("itemGroup.pasterdream.pasterdream_plants_tab", "帕斯特之梦 | 植物");
        add("itemGroup.pasterdream.pasterdream_dream_notes_tab", "帕斯特之梦 | 笔记");
        add("itemGroup.pasterdream.deprecated_pasterdream_dream_notes_tab", "帕斯特之梦 | 已弃用的笔记");
        add("itemGroup.pasterdream.pasterdream_dream_debug_tab", "帕斯特之梦 | 调试栏");
        add("itemGroup.pasterdream.pasterdream_expansion_tab", "帕斯特之梦 | 拓展栏");
        add("itemGroup.pasterdream.pasterdream_memento_tab", "帕斯特之梦 | 追忆");
        add("itemGroup.pasterdream.wind_journey_world", "风之旅途");
        add("pack.pasterdream.legacy_textures", "帕斯特之梦 · 旧版材质包");
        add("pack.pasterdream.legacy_textures.desc", "帕斯特之梦 · 旧版材质包：将重绘的方块与物品纹理还原为原模组旧材质");
        add("pack.pasterdream.vanilla_ui", "帕斯特之梦 · 原版 UI 材质包");
        add("pack.pasterdream.vanilla_ui.desc", "帕斯特之梦 · 原版 UI 材质包：将原版物品栏、按钮等界面纹理替换为原模组风格");


        add("button.pasterdream.mortarbutton", "研磨");
        add("button.pasterdream.copy_button", "复制");
        add("button.pasterdream.research_button", "研究");
        add("button.pasterdream.锻造", "锻造");

        add("tooltip.pasterdreammod.magic_stone", "§7§o哪个魔法使的兜里不会揣几块魔法石呢？");
        add("tooltip.pasterdreammod.goldenrod_tea", "§d持续移除饥饿与反胃效果");
        add("tooltip.pasterdreammod.glass_cup_of_honey_juice", "§d饮用后清空所有负面效果");
        add("tooltip.pasterdreammod.dyedream_perfume", "§d清空未睡眠天数，幻翼不会攻击你");
        add("tooltip.pasterdreammod.dyedream_perfume.flavor.1", "§7§o当你在思考为什么香水要用来喝时");
        add("tooltip.pasterdreammod.dyedream_perfume.flavor.2", "§7§o或许应该先考虑你现在正在做梦？");
        add("tooltip.pasterdreammod.melt_dream_crystal_fragment", "§7此世间一切拥有灵魂的生物皆有梦\n那些醒来时无法想起的细缕回忆\n破碎并融化被埋藏在世界各处凝结成晶\n等待着被新的灵魂发现");
        add("tooltip.pasterdreammod.upgrade_kit", "§7用于在锻造台处升级装备 可以保留装备的原有强化属性");
        add("tooltip.pasterdream.enhance_stone.usage", "§7用于在精铸工坊工作台中强化武器/工具/装备");
        add("tooltip.pasterdream.thermal_dagger.swim", "§7▪ §9持有时 +0.5 游泳速度（不叠加）");
        add("tooltip.pasterdream.thermal_dagger", "§7§o--深海迷航");
        add("tooltip.pasterdream.deep_treasure", "§7飞溅的浪花将我们推向远方");
        add("tooltip.pasterdream.shadow_deep_treasure", "§7表面似乎还流淌着阴影");
        add("tooltip.pasterdream.attack_enhance_stone.effect", "§7▪ §9攻击力+1~+3");
        add("tooltip.pasterdream.luck_enhance_stone.effect", "§7▪ §9幸运+1~+3");
        add("tooltip.pasterdream.右键打开GUI", "§7右键打开GUI");
        add("tooltip.pasterdream.此方块仅用于提供粒子效果，生存模式无法获取", "§7此方块仅用于提供粒子效果，生存模式无法获取");
        add("tooltip.pasterdream.左键实体：直接删除此实体", "§7左键实体：直接删除此实体");
        add("tooltip.pasterdream.左键方块：模拟破坏此方块", "§7左键方块：模拟破坏此方块");
        add("tooltip.pasterdream.右键实体：在聊天框打印此实体NBT", "§7右键实体：在聊天框打印此实体NBT");
        add("tooltip.pasterdream.右键方块：在聊天框打印此方块BlockState和NBT", "§7右键方块：在聊天框打印此方块BlockState和NBT");
        add("tooltip.pasterdream.用于生成战利品，对着箱子点击右键以生成", "§7用于生成战利品，对着箱子点击右键以生成");
        add("tooltip.pasterdream.当前设置战利品表：", "§7当前设置战利品表：");
        add("tooltip.pasterdream.loot_table.not_set", "§7未设置");
        add("tooltip.pasterdream.loot_generator.usage.shift", "§7对容器使用Shift+右键以在容器生成战利品");
        add("tooltip.pasterdream.右键打开GUI以查看蓝图结构", "右键打开GUI以查看蓝图结构");
        add("tooltip.pasterdream.蓝图搭建消耗规则", "§7创造模式搭建时不消耗物品，生存模式搭建时需要消耗，第一次右键打开GUI，在里面可以点击“放置”按钮，第二次右键即可放置");

        add("tooltip.pasterdream.normal_loot_table", "§3普通战利品：%s，权重：%d，幸运权重倍率：%f");
        add("tooltip.pasterdream.rare_loot_table", "§a稀有战利品：%s，权重：%d，幸运权重倍率：%f");
        add("tooltip.pasterdream.legend_loot_table", "§d史诗战利品：%s，权重：%d，幸运权重倍率：%f");
        add("tooltip.pasterdream.not_have_loot_table", "§c无战利品");
        add("tooltip.pasterdream.按住Shift+右键点击打开的融梦水晶箱可复位（写入此物品NBT中包含的战利品列表）", "§7按住Shift+右键点击打开的融梦水晶箱可复位（写入此物品NBT中包含的战利品列表）");
        add("tooltip.pasterdream.reset_cost_melt_dream_energy", "复位消耗%f融梦能量");
        add("tooltip.pasterdream.melt_dream_crystal_chest.reset_cooldown", "重置冷却剩余：%s");
        add("tooltip.pasterdream.按住[Shift]查看战利品列表", "按住[Shift]查看战利品列表");

        add("tooltip.pasterdream.空", "空");
        add("tooltip.pasterdream.总容量:", "总容量:");
        add("tooltip.pasterdream.每次饮用:", "每次饮用:");
        add("tooltip.pasterdream.饮用时长:", "饮用时长:");
        add("tooltip.pasterdream.不可饮用", "不可饮用");

        add("message.pasterdream.融梦水晶箱重置工具只能重置打开的融梦水晶箱", "融梦水晶箱重置工具只能重置打开的融梦水晶箱");
        add("message.pasterdream.melt_dream_crystal_chest.reset_cooldown", "融梦水晶箱重置冷却中，还需等待 %s");
        add("message.pasterdream.融梦水晶箱战利品品质应为1，2或3，但是此时为", "融梦水晶箱战利品品质应为1，2或3，但是此时为%d");
        add("message.pasterdream.融梦能量不足", "融梦能量不足");

        add("message.pasterdream.loot_generator.no_loot_table", "§c战利品生成器未设置战利品表");
        add("message.pasterdream.loot_generator.not_container", "§c目标方块不是容器");
        add("message.pasterdream.loot_generator.loot_table_not_found", "§c战利品表 %s 不存在");
        add("message.pasterdream.loot_generator.loot_table_set", "§a已清空容器并写入战利品表：%s，下次打开容器时生成战利品");

        add("message.pasterdream.已放置蓝图", "已放置蓝图");
        add("message.pasterdream.取消放置蓝图", "取消放置蓝图");
        add("message.pasterdream.蓝图放置失败", "蓝图放置失败");
        add("message.pasterdream.材料不足", "材料不足");
        add("button.pasterdream.blue_print_button", "放置");

        add("message.pasterdream.需要在本层寻找暗影地牢钥匙以打开大门", "需要在本层寻找暗影地牢钥匙以打开大门");

        add("message.pasterdream.大门紧闭不开", "大门紧闭不开");

        add("option.pasterdream.Q: 模拟无工具破坏", "Q: 模拟无工具破坏");
        add("option.pasterdream.W: 模拟下界合金镐破坏", "W: 模拟下界合金镐破坏");
        add("option.pasterdream.E: 模拟下界合金镐时运III破坏", "E: 模拟下界合金镐时运III破坏");
        add("option.pasterdream.A: 模拟下界合金镐精准采集破坏", "A: 模拟下界合金镐精准采集破坏");
        add("option.pasterdream.S: 获取对应的BlockItem并掉落，并将方块设置为空气", "S: 获取对应的BlockItem并掉落，并将方块设置为空气");
        add("option.pasterdream.D: 将方块设置为空气的同时不触发方块更新", "D: 将方块设置为空气的同时不触发方块更新");

        add("effect.pasterdream.sculk_armor", "幽匿回响");
        add("effect.pasterdream.sculk_armor.description", "穿戴全套回响套装时获得，增加最大生命值，身处深层时获得抗性提升，受到黑暗效果时移除黑暗并给予速度和抗性效果。");
        add("effect.pasterdream.dyedream_armor", "染梦守护");
        add("effect.pasterdream.dyedream_armor.description", "穿戴全套染梦合金套装时获得，增加最大生命值并每30秒获得伤害吸收II。");
        add("effect.pasterdream.titanium_armor", "钛金守护");
        add("effect.pasterdream.titanium_armor.description", "穿戴全套钛金套装时获得，每30秒获得伤害吸收I。");
        add("effect.pasterdream.dyedream_up", "染梦工具增强");
        add("effect.pasterdream.dyedream_up.description", "穿戴全套染梦合金套装时获得，持有染梦（染梦合金与融梦水晶）工具时伤害+50%");
        add("effect.pasterdream.melt_dream_crystal_armor", "融梦守护");
        add("effect.pasterdream.melt_dream_crystal_armor.description", "穿戴全套融梦水晶套装时获得，融梦修补费用-50%，获得生命恢复II与染梦工具增强，融梦能量>50%时理智光环+1.2，否则+0.6。");
        add("effect.pasterdream.dark_watch", "黑暗守望");
        add("effect.pasterdream.dark_watch.description", "穿戴全套暗影合金套装时获得，提高灯影武器的伤害，受到攻击时给予反击buff，并提供对暗影生物的减伤。");
        add("effect.pasterdream.wind_thunder_boon", "风雷之佑");
        add("effect.pasterdream.wind_thunder_boon.description", "穿戴全套萦风合金套装时获得，提高拉弓和弩装填的速度，免疫雷电伤害，在雨天降低10%所受伤害并在雷雨天降低20%所受伤害，概率免疫弹射物伤害，坠落时按住空格消耗饥饿值提供缓降，非晴朗天气时移动速度与战技冷却缩减增益翻倍。");
        add("tooltip.pasterdream.machine_light_wing.flight", "§7▪ §9启用飞行能力");
        add("tooltip.pasterdream.machine_light_wing.energy", "§7▪ §4融梦能量消耗：1.2/min");
        add("tooltip.pasterdream.angel_wing.flight", "§7▪ §9获得飞行能力且免疫摔落伤害");
        add("tooltip.pasterdream.angel_wing.flavor", "§7§o--在宿舍电脑上基于《Angel Player》幻想开发");
        add("tooltip.pasterdream.forsakens_wing.flight", "§7▪ §9获得飞行能力且免疫摔落伤害");
        add("tooltip.pasterdream.forsakens_wing.immune", "§7▪ §9免疫缓慢与凋零效果");
        add("tooltip.pasterdream.forsakens_wing.flavor", "§7§o--我们时空枢纽见");
        add("tooltip.pasterdreammod.titanium_armor.1", "§7套装效果：§e钛金守护");
        add("tooltip.pasterdreammod.titanium_armor.2", "§7▪ §9每 30 秒获得 2 颗吸收之♡");
        add("tooltip.pasterdreammod.sculk_armor.1", "§7套装效果：§2幽匿回响");
        add("tooltip.pasterdreammod.sculk_armor.2", "§7▪ §9最大生命值+4");
        add("tooltip.pasterdreammod.sculk_armor.3", "§7▪ §9身处深层时效果增强");
        add("tooltip.pasterdreammod.sculk_armor.4", "§7▪ §9免疫幽匿的黑暗恐惧");
        add("tooltip.pasterdreammod.sculk_armor.5", "§7▪ §9受到黑暗效果时提高移速和免伤");
        add("tooltip.pasterdreammod.sculk_armor.6", "§7▪ §9免疫失明效果");
        add("tooltip.pasterdreammod.sculk_armor.7", "§7▪ §9监守者不会攻击你");
        add("tooltip.pasterdreammod.dyedream_hammer", "§7▪ §9范围挖掘 3×3×3");
        add("tooltip.pasterdreammod.molten_gold_sword.2", "§7▪ §9攻击将使目标引燃3秒");
        add("tooltip.pasterdreammod.molten_gold_tool.1", "镶嵌：§7无");
        add("tooltip.pasterdreammod.molten_gold_tool.2", "§7▪ §9右键使用将消耗饱食度来获得短暂急迫效果");
        add("tooltip.pasterdreammod.molten_gold_tool.3", "§7▪ §9冷却时间：10秒");
        add("tooltip.pasterdreammod.hellfire_sword.1", "镶嵌：§7无");
        add("tooltip.pasterdreammod.hellfire_sword.2", "§7▪ §9攻击时将使目标引燃4秒");
        add("tooltip.pasterdreammod.hellfire_sword.3", "§7▪ §9若目标已燃烧 则叠加2秒（可重复）");
        add("tooltip.pasterdreammod.hellfire_tool.1", "镶嵌：§7无");
        add("tooltip.pasterdreammod.hellfire_tool.2", "§7▪ §9右键消耗饱食度获得急迫II效果");
        add("tooltip.pasterdreammod.hellfire_tool.3", "§7▪ §9冷却时间：8秒");
        add("tooltip.pasterdreammod.inferno_sword.1", "镶嵌：§6下界之星");
        add("tooltip.pasterdreammod.inferno_sword.2", "战技：§6融骸斩击");
        add("tooltip.pasterdreammod.inferno_sword.3", "§7▪ §9近战命中自动引发范围熔岩爆炸，造成攻击力50%的熔岩伤害");
        add("tooltip.pasterdreammod.inferno_sword.4", "§7▪ §9爆炸半径3格");
        add("tooltip.pasterdreammod.inferno_sword.5", "§7▪ §9冷却：2秒");
        add("tooltip.pasterdreammod.inferno_sword.6", "被动：");
        add("tooltip.pasterdreammod.inferno_sword.7", "§7▪ §9攻击点燃目标4秒或延长3秒时间");
        add("tooltip.pasterdreammod.inferno_sword.8", "特性：");
        add("tooltip.pasterdreammod.inferno_sword.9", "§7▪ §9每级火焰附加使被动燃烧时长+2秒");
        add("tooltip.pasterdreammod.inferno_sword.10", "§7▪ §9每级横扫之刃使爆炸半径+1格（最大6格）");
        add("tooltip.pasterdreammod.melt_dream_tool.1", "在背包中时");
        add("tooltip.pasterdreammod.melt_dream_tool.2", "§7▪ §b融梦修补：0.01E/1耐久");
        add("tooltip.pasterdreammod.dyedream_armor.1", "§7套装效果：§d染梦守护");
        add("tooltip.pasterdreammod.dyedream_armor.2", "§7▪ §9最大生命值+4");
        add("tooltip.pasterdreammod.dyedream_armor.3", "§7▪ §9每 30 秒获得 4 颗吸收之♡");
        add("tooltip.pasterdreammod.dyedream_armor.4", "§7▪ §9增强手持的染梦工具");
        add("tooltip.pasterdreammod.melt_dream_armor.1", "§7▪ §9最大生命值+2");
        add("tooltip.pasterdreammod.melt_dream_armor.2", "§7▪ §9融梦能量 +1/min，能量上限+5");
        add("tooltip.pasterdreammod.melt_dream_armor.3", "§7▪ §b融梦修补：0.01E/1耐久");
        add("tooltip.pasterdreammod.melt_dream_armor.4", "§7套装效果：§d融梦守护");
        add("tooltip.pasterdreammod.melt_dream_armor.5", "§7▪ §b融梦修补费用减少50%");
        add("tooltip.pasterdreammod.melt_dream_armor.6", "§7▪ §9获得生命恢复II");
        add("tooltip.pasterdreammod.melt_dream_armor.7", "§7▪ §9获得染梦工具增强");
        add("tooltip.pasterdreammod.melt_dream_armor.8", "§7▪ §9融梦能量>50%时理智光环+1.2，反之+0.6");
        add("tooltip.pasterdreammod.shadow_alloy_armor.1", "§7▪ §9最大生命值+4，攻击力+1");
        add("tooltip.pasterdreammod.shadow_alloy_armor.2", "§7套装效果：§5黑暗守望");
        add("tooltip.pasterdreammod.shadow_alloy_armor.3", "§7▪ §9灯影之下的武器攻击力+30%");
        add("tooltip.pasterdreammod.shadow_alloy_armor.4", "§7▪ §9受到攻击时获得10s反击，冷却30s");
        add("tooltip.pasterdreammod.shadow_alloy_armor.5", "§7▪ §9对来自暗影生物的攻击获得50%最终减伤");
        add("tooltip.pasterdreammod.sharp_melt_dream_sword.1", "镶嵌：§d融梦水晶碎片");
        add("tooltip.pasterdreammod.sharp_melt_dream_sword.2", "战技：§b凌空斩击");
        add("tooltip.pasterdreammod.sharp_melt_dream_sword.3", "§7▪ §9下次攻击造成额外伤害，并将目标击飞");
        add("tooltip.pasterdreammod.sharp_melt_dream_sword.4", "§7▪ §9冷却：5秒（拥有染梦守护时为3秒）");
        add("tooltip.pasterdreammod.melt_dream_bow.1", "被动：§b凝梦之箭");
        add("tooltip.pasterdreammod.melt_dream_bow.2", "§7▪ §9消耗0.2融梦能量，本次箭矢伤害+30%并转为魔法伤害");
        add("tooltip.pasterdreammod.melt_dream_bow.3", "§7▪ §9融梦能量不足时照常射出，但不触发强化");
        add("tooltip.pasterdreammod.melt_dream_bow.4", "§7▪ §9在染梦世界发射普通箭矢时不消耗箭矢/耐久/融梦能量");
        add("tooltip.pasterdreammod.melt_dream_bow.5", "特性：");
        add("tooltip.pasterdreammod.melt_dream_bow.6", "§7▪ §9可附魔抢夺");
        add("tooltip.pasterdreammod.fluffy_wind_bow.1", "被动：§b萦风之箭");
        add("tooltip.pasterdreammod.fluffy_wind_bow.2", "§7▪ §9消耗0.2融梦能量，本次箭矢不受重力影响");
        add("tooltip.pasterdreammod.fluffy_wind_bow.3", "§7▪ §9命中目标时使其飘浮 1s");
        add("tooltip.pasterdreammod.fluffy_wind_bow.4", "§7▪ §9融梦能量不足时照常射出，但不触发被动");
        add("tooltip.pasterdreammod.fluffy_wind_bow.5", "特性：");
        add("tooltip.pasterdreammod.fluffy_wind_bow.6", "§7▪ §9可附魔引雷，会使融梦能量消耗+0.1");
        add("tooltip.pasterdreammod.tide_sword.1", "镶嵌：§7无");
        add("tooltip.pasterdreammod.tide_sword.2", "§7▪ §9手持武器时获得水下呼吸效果");
        add("tooltip.pasterdreammod.beihai_ruo_tide_sword.1", "镶嵌：§e蔚蓝海洋之心");
        add("tooltip.pasterdreammod.beihai_ruo_tide_sword.2", "战技：§3北海潮涌（右键）");
        add("tooltip.pasterdreammod.beihai_ruo_tide_sword.3", "§7▪ §9在水中或雨中向前方冲刺，期间减免80%伤害");
        add("tooltip.pasterdreammod.beihai_ruo_tide_sword.4", "§7▪ §9下次攻击造成额外伤害");
        add("tooltip.pasterdreammod.beihai_ruo_tide_sword.5", "§7▪ §9冷却：2.5秒");
        add("tooltip.pasterdreammod.beihai_ruo_tide_sword.6", "投掷：§3海若东来（潜行+长按右键）");
        add("tooltip.pasterdreammod.beihai_ruo_tide_sword.7", "§7▪ §9蓄力投掷造成伤害；附魔激流时无法投掷，改为在水中或雨中蓄力突进");
        add("tooltip.pasterdreammod.beihai_ruo_tide_sword.8", "§7▪ §9忠诚、引雷等按原版三叉戟逻辑生效");
        add("tooltip.pasterdreammod.beihai_ruo_tide_sword.9", "被动：");
        add("tooltip.pasterdreammod.beihai_ruo_tide_sword.10", "§7▪ §9手持武器获得潮涌能量II");
        add("tooltip.pasterdreammod.beihai_ruo_tide_sword.11", "特性：");
        add("tooltip.pasterdreammod.beihai_ruo_tide_sword.12", "§7▪ §9可附魔三叉戟专属附魔");
        add("tooltip.pasterdreammod.kusanagi.1", "亡魂: §7%d/%d");
        add("tooltip.pasterdreammod.kusanagi.2", "§7▪ §9攻击施加中毒效果");
        add("tooltip.pasterdreammod.kusanagi.evolve", "武器成长到了新的阶段");
        add("tooltip.pasterdreammod.murakumo_kusanagi.1", "镶嵌：§f%d亡魂");
        add("tooltip.pasterdreammod.murakumo_kusanagi.2", "被动：§a剧毒之刺");
        add("tooltip.pasterdreammod.murakumo_kusanagi.3", "§7▪ §9近战或毒刺命中会叠加剧毒：每层等级 +1、持续 +5 秒（上限 III 级 / 60 秒）");
        add("tooltip.pasterdreammod.murakumo_kusanagi.4", "§7▪ §9每次挥砍向准心方向发射一枚毒刺射弹（每枚最多命中2个目标）");
        add("tooltip.pasterdreammod.murakumo_kusanagi.5", "§7▪ §9射弹沿椭圆轨道飞行，追踪3格内的目标");
        add("tooltip.pasterdreammod.murakumo_kusanagi.6", "§7▪ §9发射冷却：0.5秒");
        add("tooltip.pasterdreammod.murakumo_kusanagi.7", "§7▪ §9射弹造成攻击力50%的魔法伤害");
        add("tooltip.pasterdreammod.murakumo_kusanagi.8", "§7▪ §9剧毒不会使目标低于1点生命");
        add("tooltip.pasterdreammod.murakumo_kusanagi.9", "§7▪ §9剧毒对亡灵、节肢与普通生物均生效");
        add("tooltip.pasterdreammod.desert_sword.1", "镶嵌：§7无");
        add("tooltip.pasterdreammod.desert_sword.2", "§7▪ §9手持武器时移速-15% 抗性+20%");
        add("tooltip.pasterdreammod.chenjingmen_desert_sword.1", "镶嵌：§e沉寂家书");
        add("tooltip.pasterdreammod.chenjingmen_desert_sword.2", "战技：§e绝地反击");
        add("tooltip.pasterdreammod.chenjingmen_desert_sword.3", "§7▪ §9技能开启时获得短暂的生命吸收效果。");
        add("tooltip.pasterdreammod.chenjingmen_desert_sword.4", "§7▪ §9下次攻击造成额外伤害，且已损生命越多，伤害越高");
        add("tooltip.pasterdreammod.chenjingmen_desert_sword.5", "§7▪ §9冷却：10秒");
        add("tooltip.pasterdreammod.chenjingmen_desert_sword.6", "被动：");
        add("tooltip.pasterdreammod.chenjingmen_desert_sword.7", "§7▪ §9手持武器时移速-15%，抗性+20%");
        add("tooltip.pasterdreammod.san_value", "SAN值: ");
        add("tooltip.pasterdreammod.melt_dream_energy", "融梦能量: ");
        add("tooltip.pasterdreammod.nutrition", "饱食度: ");
        add("tooltip.pasterdreammod.saturation", "饱和度: ");
        add("tooltip.pasterdreammod.shadow_erosion_tool.1","§7▪ §9挖掘速率会随着亮度降低而提升");
        add("tooltip.pasterdreammod.shadow_erosion_tool.2","§7▪ §9对于暗影类，深板岩类和幽匿类方块，提供挖掘速率提升");
        add("tooltip.pasterdreammod.shadow_alloy_tool.passive","被动：§5影之侵蚀");
        add("tooltip.pasterdreammod.shadow_alloy_tool.1","§7▪ §9挖掘速率会随着亮度降低而提升，并继承影蚀对暗影类方块的加成");
        add("tooltip.pasterdreammod.shadow_alloy_tool.2","§7▪ §9精神值越低，挖掘速度与攻击伤害越高");
        add("tooltip.pasterdreammod.shadow_alloy_tool.3","§7▪ §9最高+50%挖掘速度与攻击伤害");
        add("tooltip.pasterdreammod.shadow_alloy_tool.repair_header","在背包中时");
        add("tooltip.pasterdreammod.shadow_alloy_tool.repair","§7▪ §5噬心修补：0.1SAN/1耐久");

        add("tooltip.pasterdream.developerNameList", "§d开发者名单");
        add("tooltip.pasterdream.dyedreamCreak", "§d染梦裂隙");
        add("tooltip.pasterdream.dyedreamWorld", "§d染梦世界");
        add("tooltip.pasterdream.pinkSlime", "§d粉红史莱姆");
        add("tooltip.pasterdream.whiteCorolla", "§d苍白雪莲");
        add("tooltip.pasterdream.paleBoneNeedle", "§d苍白骨针");
        add("tooltip.pasterdream.dreamFertilizer", "§d衍梦肥泥");
        add("tooltip.pasterdream.dreamAccumulator", "§d蓄梦池");

        add("tooltip.pasterdream.theLurkersInTheShadow", "§8阴影中的潜藏者");
        add("tooltip.pasterdream.infestedChurch", "§8侵染教堂");
        add("tooltip.pasterdream.depositionShadow", "§8沉淀阴影");
        add("tooltip.pasterdream.lampShadowTravelogue1", "§8灯影游记 其一");
        add("tooltip.pasterdream.shadowDungeon", "§8暗影地牢");
        add("tooltip.pasterdream.scare", "§8恐惧");

        add("tooltip.pasterdream.notHaveWingsBirdHaveSpreadWingsDreamToo", "§a无翼鸟也有展翅的梦");

        add("biome.pasterdream.dyedream_frozen_ocean","染梦冻洋");
        add("biome.pasterdream.dyedream_cold_ocean","染梦冷海");
        add("biome.pasterdream.dyedream_ocean","染梦海洋");
        add("biome.pasterdream.dyedream_beach","染梦沙滩");
        add("biome.pasterdream.dyedream_river","染梦河流");
        add("biome.pasterdream.dyedream_frozen_river","染梦冻河");
        add("biome.pasterdream.dyedream_snowy_peaks","染梦雪山");
        add("biome.pasterdream.dyedream_cherry_grove","染梦樱雪森林");
        add("biome.pasterdream.dyedream_snowy_plains","染梦雪原");
        add("biome.pasterdream.dyedream_mushroom_mountains","染梦菇山");
        add("biome.pasterdream.dyedream_plains","染梦平原");
        add("biome.pasterdream.dyedream_flower_field","染梦花海");
        add("biome.pasterdream.dyedream_forest","染梦森林");
        add("biome.pasterdream.dyedream_caves","染梦洞穴");
        add("biome.pasterdream.dyedream_lush_caves","染梦繁茂洞穴");
        add("biome.pasterdream.dyedream_dripstone_caves","染梦滴水洞穴");
        add("biome.pasterdream.shadow_nylium_wastes","菌索荒原");
        add("biome.pasterdream.shadow_forest","阴影森林");
        add("biome.pasterdream.shadow_ruins","阴影古迹");
        add("biome.pasterdream.shadow_ocean","阴影之海");
        add("biome.pasterdream.wind_moor_archipelago","风泊群岛");
        add("biome.pasterdream.misty_dream_cloud_layer","迷梦云层");
        add("biome.pasterdream.aaroncos_arena","亚伦柯斯竞技场");

        add("recipe.pasterdream.copy", "复制");
        add("recipe.pasterdream.research", "研究");

        add("book.pasterdream.title.使用说明", "使用说明");

        add("book.pasterdream.title.花园解密:迷梦冶梦莲", "花园解密:迷梦冶梦莲");
        add("book.pasterdream.title.花园解密:凛冽雪绒花", "花园解密:凛冽雪绒花");
        add("book.pasterdream.title.花园解密:九尾狐", "花园解密:九尾狐");
        add("book.pasterdream.title.染梦裂隙", "染梦裂隙");
        add("book.pasterdream.title.染梦游记 其一", "染梦游记 其一");
        add("book.pasterdream.title.染梦游记 其二", "染梦游记 其二");
        add("book.pasterdream.title.染梦游记 其三", "染梦游记 其三");
        add("book.pasterdream.title.染梦教堂 其一", "染梦教堂 其一");
        add("book.pasterdream.title.染梦教堂 其二", "染梦教堂 其二");
        add("book.pasterdream.title.染梦水晶球", "染梦水晶球");
        add("book.pasterdream.title.祈愿树", "祈愿树");
        add("book.pasterdream.title.温暖的“寒风”", "温暖的“寒风”");
        add("book.pasterdream.title.粉顶蘑菇屋", "粉顶蘑菇屋");
        add("book.pasterdream.title.融梦涌泉井", "融梦涌泉井");
        add("book.pasterdream.title.浮空岛日记", "浮空岛日记");
        add("book.pasterdream.title.落叶归根 裂荚归冠", "落叶归根 裂荚归冠");
        add("book.pasterdream.title.梦境漂泊", "梦境漂泊");
        add("book.pasterdream.title.气泡生态球", "气泡生态球");
        add("book.pasterdream.title.染梦实验室", "染梦实验室");
        add("book.pasterdream.title.来往于梦", "来往于梦");
        add("book.pasterdream.title.染梦世界树", "染梦世界树");
        add("book.pasterdream.title.星河果冻和浮空岛", "星河果冻和浮空岛");
        add("book.pasterdream.title.融梦釜与融梦炼金术", "融梦釜与融梦炼金术");
        add("book.pasterdream.title.关于美梦世界的研究", "关于美梦世界的研究");
        add("book.pasterdream.title.染梦世界跃迁石", "染梦世界跃迁石（暂时不可获取）");
        add("book.pasterdream.title.梦境世界的本质", "梦境世界的本质");
        add("book.pasterdream.title.苍白雪莲与苍白骨针", "苍白雪莲与苍白骨针");
        add("book.pasterdream.title.魔法使的记录 其一", "魔法使的记录 其一");
        add("book.pasterdream.title.逐梦列车", "逐梦列车");
        add("book.pasterdream.title.灵魂石的现世", "灵魂石的现世");
        add("book.pasterdream.title.灵魂石的现世（假）", "灵魂石的现世");
        add("book.pasterdream.title.魔法使建家记", "魔法使建家记");
        add("book.pasterdream.title.世界树调查记录", "世界树调查记录");

        add("book.pasterdream.title.探求秘辛", "探求秘辛");

        add("book.pasterdream.title.研究笔记:黑金属", "研究笔记:黑金属");
        add("book.pasterdream.title.灯影游记 其二", "灯影游记 其二");
        add("book.pasterdream.title.黑暗之地", "黑暗之地");
        add("book.pasterdream.title.阴影小木屋", "阴影小木屋");
        add("book.pasterdream.title.阴影地下工作室", "阴影地下工作室");
        add("book.pasterdream.title.-被阴影浸染的字迹潦草的笔记-", "-被阴影浸染的字迹潦草的笔记-");
        add("book.pasterdream.title.关于黑暗之手的随笔", "关于黑暗之手的随笔");
        add("book.pasterdream.title.与黑色双手的决战和败北", "与黑色双手的决战和败北");
        add("book.pasterdream.title.侵染教堂-黑面", "侵染教堂-黑面");
        add("book.pasterdream.title.侵染教堂-亮面", "侵染教堂-亮面");
        add("book.pasterdream.title.暮影之笼", "暮影之笼");
        add("book.pasterdream.title.暗影图书馆", "暗影图书馆");
        add("book.pasterdream.title.沉淀阴影", "沉淀阴影");
        add("book.pasterdream.title.灯影游记 其一", "灯影游记 其一");
        add("book.pasterdream.title.暗影地牢", "暗影地牢");
        add("book.pasterdream.title.暗影地牢入口", "暗影地牢入口");
        add("book.pasterdream.title.欺诈", "欺诈");
        add("book.pasterdream.title.交易", "交易");
        add("book.pasterdream.title.破碎", "破碎");
        add("book.pasterdream.title.魔法使的记录 其三", "魔法使的记录 其三");

        add("book.pasterdream.title.无翼鸟也有展翅的梦", "无翼鸟也有展翅的梦");
        add("book.pasterdream.title.破风的骑士", "破风的骑士");
        add("book.pasterdream.title.清晨的新风", "清晨的新风");
        add("book.pasterdream.title.魔法使的记录 其二", "魔法使的记录 其二");
        add("book.pasterdream.title.空岛的圣诞树", "空岛的圣诞树");
        add("book.pasterdream.title.风铃笼", "风铃笼");
        add("book.pasterdream.title.关于风旅生物的研究笔记", "关于风旅生物的研究笔记");

        add("book.pasterdream.title.精铸工坊", "精铸工坊");
        add("book.pasterdream.title.暗影高炉", "暗影高炉");

        add("book.pasterdream.content.使用说明", "    本文为PDR寻梦者笔记的相关使用说明，此寻梦者笔记旨在于解决原版PD使用MC的成书（written_book）导致的相关问题：\n" +
            "    原版PD直接硬编码笔记内容而没有使用翻译键，这导致没有办法使用中文以外的语种，MC的成书本身支持翻译键，但是还有3个问题：\n" +
            "    其中的内容按页手动分成不同的段，按照的是MC原版的字体，但是在安装现代化UI等模组使用其他字体的的时候，就会因为字体大小问题，预设的分段与当前状态下的不匹配（溢出到外面或提前结束），而且还需要手动按照每一页能显示的内容分段翻译键，难以维护，从原则上来讲，文字换页这种东西不应该是手动处理的。\n" +
            "    不同语种文字内容表达密度不一样，比如相同的内容用中文写5页就写完了，但是用英文可能要写7页，这会导致每一页使用的翻译键与不同语种翻译内容的映射不同，而且中文的最后几页会完全空白。\n" +
            "    当笔记内容需要修改的时候，如果笔记的相关内容是直接记录在NBT中的，那么当需要修改笔记内容的时候，所有包含笔记的建筑结构都需要进行修改，维护非常麻烦。\n" +
            "\n" +
            "    所以此笔记书应运而生，支持翻译键（只要有对应的翻译文件，可以显示任何语种）和自动文字换页，内容通过NBT字段与hashmap映射而不是直接写在NBT中，维护难度大幅下降。\n" +
            "\n" +
            "    以下内容为代码层面上的使用方法，如果您是附属模组或整合包制作者，以下内容可能会帮助到您，添加新的寻梦者笔记时，需要准备好以下内容：\n" +
            "    ▪ 书名\n" +
            "    ▪ 作者名称\n" +
            "    ▪ 文本内容\n" +
            "\n" +
            "    以下为可选项，如果使用与本模组相同的内容，则无需准备：\n" +
            "    ▪ 书的GUI材质\n" +
            "    ▪ 自定义笔记物品模型\n" +
            "\n" +
            "    如果需要添加新的寻梦者笔记，在FMLCommonSetup阶段中，调用DreamNotesBookRegistry.register(String contentName, Component title, String author, Component content, ResourceLocation GUI, int GUI_X, int GUI_Y, int contentStartX, int contentStartY, int contentFinalX, int contentFinalY, ResourceLocation itemTexture, int color);（软件包路径为：com.pasterdream.pasterdreammod.world.item.functionitem.dreamnotesbook.DreamNotesBookRegistry）\n" +
            "    参数构造如下：\n" +
            "\n" +
            "    ▪ String contentName\n" +
            "    表示此笔记内容“是哪个”，支持中文，此值需唯一，不能和PDR本体及其附属模组相同，推荐加上mod名称或MOD_ID等一定与其他模组区分的内容。\n" +
            "    例：\"帕斯特之梦附属模组：笔记名称\", \"PasterDream Addon:Note Name\"\n" +
            "\n" +
            "    ▪ Component title\n" +
            "    此笔记书的标题，请使用Component.translatable();以支持翻译，如果是纯数字/纯符号等确实不需要翻译的可以使用Component.literal();\n" +
            "    例：\"book.pasterdreamaddon.title.书名\"\n" +
            "    随后编写相关翻译文件即可，例如：\"book.pasterdream.title.书名\": \"标题名\"\n" +
            "    推荐在Datagen中编写相关的翻译，例如：add(\"book.pasterdreamaddon.title.书名\", \"标题名\");\n" +
            "\n" +
            "    ▪ String author\n" +
            "    此笔记书的作者名称。\n" +
            "    例：\"琴雨梦\"\n" +
            "\n" +
            "    ▪ Component content\n" +
            "    书的内容，和title类似。\n" +
            "    例：\"book.pasterdreamaddon.title.书名\"\n" +
            "\n" +
            "    ▪ ResourceLocation GUI\n" +
            "    打开寻梦者笔记后GUI的纹理文件路径。\n" +
            "    如果需要自定义，请自备此文件，在专门的地方编写public static final ResourceLocation并在此处调用即可。\n" +
            "    如果无需自定义，使用PDR本体的GUI，请参考com.pasterdream.pasterdreammod.helper.renderhelper.GUIBackGroundRender中的内容：\n" +
            "    空白风格（当前风格）：GUIBackGroundRender.EMPTY_NOTES\n" +
            "    主世界风格：GUIBackGroundRender.DREAM_NOTES_BOOK_OVERWORLD_GUI\n" +
            "    染梦世界风格：GUIBackGroundRender.DREAM_NOTES_BOOK_DYEDREAM_WORLD_GUI\n" +
            "    灯影之下风格：GUIBackGroundRender.DREAM_NOTES_BOOK_LAMP_SHADOW_WORLD_GUI\n" +
            "    完全被阴影浸染风格：GUIBackGroundRender.SHADOW_DYED_DREAM_NOTES_BOOK_GUI\n" +
            "    风之旅途风格：GUIBackGroundRender.DREAM_NOTES_BOOK_WIND_JOURNEY_WORLD_GUI\n" +
            "\n" +
            "    ▪ int GUI_X\n" +
            "    寻梦者笔记GUI宽度，如果自备GUI，请根据此纹理宽度编写，如果使用PDR的GUI，则这个值为140。\n" +
            "    例：140\n" +
            "\n" +
            "    ▪ int GUI_Y\n" +
            "    寻梦者笔记GUI高度，如果自备GUI，请根据此纹理高度编写，如果使用PDR的GUI，则这个值为180。\n" +
            "    例：180\n" +
            "\n" +
            "    ▪ int contentStartX\n" +
            "    在GUI中，文字开始显示的起始横坐标，如果自备GUI，请根据纹理的边框等自行推断这个值（边框装饰等部分不适合显示文字），如果使用PDR的GUI，则这个值为20。\n" +
            "    例：20\n" +
            "\n" +
            "    ▪ int contentStartY\n" +
            "   在GUI中，文字开始显示的起始纵坐标，同理，如果使用PDR的GUI，则这个值为20。\n" +
            "    例：20\n" +
            "\n" +
            "    ▪ int contentFinalX\n" +
            "    在GUI中，文字结束显示的终止横坐标，如果使用PDR的GUI，则这个值为120。\n" +
            "    例：120\n" +
            "\n" +
            "    ▪ int contentFinalY\n" +
            "    在GUI中，文字结束显示的终止纵坐标，如果使用PDR的GUI，则这个值为170。\n" +
            "    例：120\n" +
            "\n" +
            "    ▪ ResourceLocation itemTexture\n" +
            "    表示此物品的图标，可以使用PDR的图标或自定义。\n" +
            "    如果使用PDR本体的物品模型，请参考com.pasterdream.pasterdreammod.helper.renderhelper.GUIBackGroundRender中的内容：\n" +
            "    “使用说明”物品模型：USE_GUIDE\n" +
            "    主世界寻梦者笔记物品模型：DREAM_NOTES_BOOK_OVERWORLD\n" +
            "    染梦世界寻梦者笔记物品模型：DREAM_NOTES_BOOK_DYEDREAM_WORLD\n" +
            "    灯影之下寻梦者笔记物品模型：DREAM_NOTES_BOOK_LAMP_SHADOW_WORLD\n" +
            "    完全被阴影浸染寻梦者笔记物品模型：SHADOW_DYED_DREAM_NOTES_BOOK_LAMP_SHADOW_WORLD\n" +
            "    风之旅途寻梦者笔记物品模型：DREAM_NOTES_BOOK_WIND_JOURNEY_WORLD\n" +
            "\n" +
            "    如果自定义物品图标，请自备物品图标png文件，并放入textures\\item中（放在自己模组命名空间中即可，无需放在PDR命名空间下），同时在models\\item中填写模型文件，例如此图标名称为example_dream_notes_book_texture.png，假设你的modid为pasterdream_addon，则新建example_dream_notes_book_texture.json，填写如下内容：\n" +
            "{\n" +
            "    \"parent\": \"item/generated\",\n" +
            "    \"textures\":\n" +
            "    {\n" +
            "        \"layer0\": \"pasterdream_addon:item/example_dream_notes_book_texture\"\n" +
            "    }\n" +
            "}\n" +
            "    随后，在专门的地方编写public static ResourceLocation EXAMPLE_DREAM_NOTES_BOOK = ResourceLocation.fromNamespaceAndPath(PasterDreamAddon.MOD_ID, \"example_dream_notes_book_texture\");并调用即可。\n" +
            "\n" +
            "    ▪ int color\n" +
            "    表示文字颜色，格式为ARGB8888，一般写成16进制格式，写成0xXXXXXXXX，这8个X按照每2个分成4部分，分别表示：不透明度、红、绿、蓝，根据纹理背景决定即可\n" +
            "    常见颜色如下：\n" +
            "    黑色：0xFF000000\n" +
            "    红色：0xFFFF0000\n" +
            "    绿色：0xFF00FF00\n" +
            "    蓝色：0xFF0000FF\n" +
            "    浅黄色：0xFFFFFF00\n" +
            "    紫红色：0xFFFF00FF\n" +
            "    蓝绿色：0xFF00FFFF\n" +
            "    白色：0xFFFFFFFF\n" +
            "\n" +
            "    至此，寻梦者笔记内容就绑定好了，建议将其添加至创造模式物品栏，使用com.pasterdream.pasterdreammod.world.item.functionitem.dreamnotesbook.DreamNotesBookWithNBTToCreativeModeTab.buildNBT(\"String contentName\");可以得到带有NBT的寻梦者笔记ItemStack，可以直接将这个添加至创造模式物品栏。\n" +
            "\n" +
            "    PDR还添加了一套笔记管理/任务系统，使用拭柳喑雨的遗物“重生之梦水晶”右键打开，这里面可以选择笔记进行查阅，可以根据不同的预设分组查看不同部分的笔记（例如按照梦境维度区分，或者按照不同寻梦者区分），同一本书可能同时属于多种预设分组，也可能某一本书不属于任何分组（比如当前这本书），所以我们添加了一套笔记进度关系绑定系统，具有以下内容（软件包路径：com.pasterdream.pasterdreammod.world.item.functionitem.dreamnotesbook.DreamNotesBookProgressRegistry），在FMLCommonSetup阶段中调用：\n" +
            "\n" +
            "    DreamNotesBookProgressRegistry.noteTypeListRegister(String noteType);\n" +
            "    用于注册新的笔记分组，支持中文，需要注意不能和已有笔记分组重名。\n" +
            "    例：\"示例笔记分组\"\n" +
            "\n" +
            "    DreamNotesBookProgressRegistry.noteTypeInfoRegister(String noteType, Component noteTypeName, ResourceLocation GUI, int color, IPasterDreamTaskType singleTypeTask);\n" +
            "    用于设置笔记分组的名称，GUI，文字颜色以及任务组。\n" +
            "\n" +
            "    ▪ String noteType\n" +
            "    表示笔记分组，可以使用PDR本体的，也可以自行注册。\n" +
            "    例：\"dyedream_world\"\n" +
            "\n" +
            "    ▪ Component noteTypeName\n" +
            "    笔记分组的名称，支持翻译键。\n" +
            "    例：\"task_type.pasterdream.染梦世界任务\"\n" +
            "\n" +
            "    ▪ ResourceLocation GUI\n" +
            "    笔记分组的GUI纹理，由于尺寸问题，要求宽度为140，高度为180。\n" +
            "    例：GUIBackGroundRender.DREAM_NOTES_BOOK_DYEDREAM_WORLD_GUI\n" +
            "\n" +
            "    ▪ int color\n" +
            "    笔记分组的文字颜色，格式为ARGB8888。\n" +
            "    例：0xFF000000\n" +
            "\n" +
            "    ▪ IPasterDreamTaskType singleTypeTask\n" +
            "    笔记分组的任务组，详情可查阅com.pasterdream.pasterdreammod.world.item.curio.rebirthdreamcrystal.task软件包路径中的内容，可以自行编写笔记分组的任务组，如果不需要任务组，填null即可。\n" +
            "    例：new DyedreamWorldTask()\n" +
            "\n" +
            "    DreamNotesBookProgressRegistry.notesNoteTypeRegister(String contentName, String noteType);\n" +
            "    用于给笔记分组添加笔记，需要注意不能给同一个笔记分组多次添加同一个笔记。\n" +
            "\n" +
            "    ▪ String contentName\n" +
            "    表示此笔记内容“是哪个”，即在一开始DreamNotesBookRegistry.register中绑定好的那个。\n" +
            "    例：\"落叶归根 裂荚归冠\"\n" +
            "\n" +
            "    ▪ String noteType\n" +
            "    表示笔记分组。\n" +
            "    例：\"dyedream_world\"\n" +
            "\n" +
            "    至此，就已成功将寻梦者笔记添加至笔记管理/任务系统了，最后，祝您开发顺利。");

        add("book.pasterdream.content.花园解密:迷梦冶梦莲", "西北的风吹过叮铃作响\n\n东北的云彩遮住了暖阳\n\n西南的光芒婉流明夕阳\n\n东南的亭亭小伞生其旁\n\n四周的矮草依花微风岸\n\n得以迷醉那冶梦的花莲");
        add("book.pasterdream.content.花园解密:凛冽雪绒花", "北方的大树抵挡了刺骨寒风\n\n南方的花朵染上了梦的颜色\n\n西方的灯笼代替了落日暖阳\n\n东方的草从见证了时间流淌\n\n这座花园的园丁们\n\n是由雪组成的小人\n\n和会飞的蓝色精灵");
        add("book.pasterdream.content.花园解密:九尾狐", "    朝霞如梦似幻，熠熠生辉\n\n    漂浮着的水晶花盆，高大的莲花燃烧着灵魂色的火焰\n\n    浮空岛屿之上的水池中央\n\n    一座九尾狐狸的雕像\n\n    满足她的味蕾\n\n    即可完成你许下的小小愿望\n\n    发出金色光芒的甜蜜浆果\n\n    许愿清单：\n\n    给金色的苹果注入魔力\n\n    让桶里充满融梦的涌泉\n\n    用一堆梦境的硬币换取宝箱\n\n    给她能映射梦的水晶或金色的铃兰花\n\n    将正在睡觉的金色狐狸的梦\n\n    变为现实……\n\n    她会给予你一样特殊的纪念品");
        add("book.pasterdream.content.染梦裂隙", "    就在今早，现在立刻出发！\n    我能透过那个黑色的裂隙里面，看到一个仙境一样的世界。\n    与它所造成周围的环境变化一样，这很可能属于一种侵染。\n    我必须立马动身去一探究竟，与其说是巧合而产生的梦，我更愿意相信这是一种命运。\n    我本以为自己会因为一时冲动的走进那个裂隙而付出代价，但至少现在看起来很安静祥和，像一个少女所做的美梦王国，所以我将这个地方理解为被美梦染色的世界。\n    梦染世间，这是我为自己眼前的景象所做的总结。\n    我现在应该去逛逛探索一下，希望能给我更多的惊喜，祝我好运。\nBy 琴雨梦");
        add("book.pasterdream.content.染梦游记 其一", "    在这个世界中，有一种粉色的晶芽生长在温暖区域的地下。\n    那些像史莱姆一样的生物天生具有保护色，或许可以通过它们发出的声音找到它们。\n    在这里的汪洋之中也潜藏着秘宝。\n    在我们的世界中，有一些宝箱都是藏起来的，这里可能也一样？\n    这里也有种奇怪的花坛，会为能够解开谜题之人奉上独特的鲜花。\n    有些地下洞穴里可能藏着能增加自身生命力的水晶。\n    在这里，有些地方流淌着特殊的泉水。\n    世界树的内部也藏着宝藏……\n    运气是在这里找到宝物的关键。\n    我见到的这一切，都有种似曾相识的感觉……就像经历过……这一切的存在。\nBy 琴雨梦");
        add("book.pasterdream.content.染梦游记 其二", "    这里的地下浅层会有一种可以食用的矿石，还是甜味的。\n    除了这种甜甜的矿石之外，地下也能发现稀有的钛金属，不过因为颜色和环境相近，我们不太容易发现它。\n    地下生长的粉色石英矿物是一种不错的建筑材料！\n    染梦的树叶上生长着一种果实，我们可以把这种果实做成蛋糕，吃起来味道一定很不错！\n    这里有一些本土的作物，想要催熟它们需要特定的软泥肥料。\n    把染梦粉尘与骨粉一同研磨可以制作出一种特殊的染料。\n    某个地下研究所里有一台可以积蓄染梦粉尘的仪器。\nBy 琴雨梦");
        add("book.pasterdream.content.染梦游记 其三", "    在这里探险让我感觉很轻松，即使什么都不做，也可以让我的心情好一些。\n    经过这么久的探险，被我发现的群系也不少了，看景观的话，温带和寒带都有。\n    但是，这里的冰冷海洋下竟然会生长出珊瑚！\n    而且，这里好像会时不时有列车经过，不清楚是否是自己的幻觉……\n    我还在一些遗迹的箱子里翻到了几张好听的唱片~\n    我发现融梦水晶箱的振动次数越多，里面的宝藏也相对越好欸。\n    有些的教堂显得与众不同，建筑的一半像是被什么侵入了一样……\nBy 琴雨梦");
        add("book.pasterdream.content.染梦教堂 其一", "    记录给自己与后来者。\n    我在这个所谓的“世界”里，竟然发现一座悬浮在天上的巨大建筑。 我确定我没有看错！如果未来的你也能看到这本书的话……\n    我下意识地认为我正处于一场梦境之中，但我现在所见所闻的一切是那么的真实……\n    当我想办法登上这座大建筑后，我看清了它的样子。这看起来应该是一座教堂？ 但里面却空无一人。（不过也不会有人住在天上吧）\n    蜡烛看上去已经燃烧了许久，仿佛永不熄灭。 阳光透过教堂正对门的玻璃，照耀着教堂内的一切。\n    在教堂的祭祀台之上有一块正在浮动着的美丽水晶，它在向四周发出光芒……（当时我盯了它很久）\n    我慢慢靠近这块水晶，突然间，它似乎感应到了我的存在，自己落到了地上。（这种好东西我当然是要拿走了，但也许你来的时候可能会再生？也许吧……）\n    我把这块水晶捧在手心里，它好像在对我说话……那虚无缥缈的声音，听起来应该是别的灵魂发自内心的祈愿。\n    我面向教堂背后的大窗，闭眼许下了自己的愿望……\n    哦，对了，还要再写一句，我要把这本书留在这个地方！\n    至于为什么嘛……因为我想让自己的故事留在这个世界上而已啦~\nBy 琴雨梦");
        add("book.pasterdream.content.染梦教堂 其二", "    就在前天，琴雨梦突然告诉了我一个秘密，她说她进到了一个类似梦境的地方，还反复强调这是真实存在的？\n    我起初并不相信她的话，但是她一直坚持要我跟随她去那个神奇的地方冒险，一起去那个什么所谓的教堂许愿。\n    我拒绝了她好几次，但最后实在是拗不过她，我还是决定跟随她一起去看看她口中的世界和那座神奇的教堂到底是什么样的。\n    当我穿过了那个令人震惊的裂隙，看到了眼前的景色后，我还掐了下我的胳膊……这一切好像还真是真的？\n    我跟随着她来到那座教堂，蓝色的灵魂灯笼和高耸的塔楼，哥特风格的西式建筑，很难想象这个地方为什么会有人类文明的痕迹。\n    我决定登上承载这座教堂的浮空岛屿去一探究竟。\n    这座教堂里面漂浮着点燃着的蜡烛，座椅旁摆放着闪烁着光芒的灯笼，这使得这座教堂更加充满了神秘感与不真实感。我不确定我的这些文字是否有意义，但我还是想要记录下我现在的所见所闻。\n    我在教堂里漫步了许久，感受着这里的氛围。这里充满了奇妙的气息，也让人感觉到一种无法形容的神秘感。我无法解释为什么会有这种感觉，但我知道这里有着某种神奇的力量。\n    因为……琴雨梦竟然慢慢飘浮起来了。\n    看着我诧异的眼神，她好像没有惊讶，很自然地接受了自己飘浮起来的事实。她指着教堂书桌上悬浮着的神秘水晶，跟我说：“不知道为什么，我感觉是它就是让我能飞起来的原因。”\n    琴雨梦非常熟练地轻抚水晶，然后这颗水晶就自然地跟随着她的手心飘浮。\n    我看着她，欲言又止：“琴雨梦……”\n    她转头看了看我：“嗯？什么事？”\n    嗯……算了吧，还是不说了，我摇了摇头：“啊，没什么……”\n    我决定把我在这里的所有经历写成一本书，把它留在教堂里，供以后来到这个地方的人阅读。\nBy 夜岚");
        add("book.pasterdream.content.染梦水晶球", "    我小时候也曾幻想过……住在一个属于自己的小天地玻璃球里！\n    有一个属于自己的小生态超酷的欸，再被包裹起来的话那就再好不过了~\n    我自己不怎么喜欢那些特别大的空旷房子，在我看来，有一份属于自己的小世界比大房子有趣多了~\n    就这样躺在这里面，被云朵衬托着，透过粉红色的玻璃看向透过云彩的太阳……\n    嗯……嗯~ 就这样……睡一觉吧……\n    祝我好梦~\nBy 琴雨梦");
        add("book.pasterdream.content.祈愿树", "    这是一棵祈愿树！\n    嘛……至于为什么我说它是祈愿树……其实我也不清楚。\n    一来到这个地方，我似乎本就知道该如何称呼这里的一草一木。\n    我可以非常自然地叫出它们的名字，这只需要遵从我的内心，即使这本就没有任何的正确答案。\n    现在，我有了不同的愿望，除了以往生日时我会许下的愿望……我现在还想知道关于这个梦境的真相。\n    不过在我许下这个愿望后，这棵树没有回应，我也感觉不到它产生了什么回应。\n    所以，如果后来的你对于我的问题有答案的话……请续写这份笔记。\nBy 琴雨梦");
        add("book.pasterdream.content.温暖的“寒风”", "    冰冷还是温暖？\n    这个漂亮的小亭子的作用似乎并不是为了避暑。\n    在这里的气温一直很舒适，说是这附近是冻洋，也只是因为周围存在着冰川，看起来觉得“冷”而已。\n    毕竟那些冰川下面竟然生长着热带的珊瑚，还会有可爱的海豚。怎么看也不算是严格意义上的冻洋吧。\n    嗯……这也许无法用科学理论来解释？\n    或者说，这里其实是某种地理奇观？\n    这些亭子的颜色也有区别，在温带的棚顶会是粉色，寒带的则是蓝色。\n    （蛮合乎地域风情~）\n    温带的地底和寒带的也有所不同，还会生成不同的水晶构造，或许这些水晶会对我们有用……\nBy 琴雨梦");
        add("book.pasterdream.content.粉顶蘑菇屋", "    这是我和夜岚发现的一个生态群系截然不同的地方。\n    虽然我已经见过全是蘑菇的岛屿，但是见到这种全是粉蘑菇的平原还是有些震撼。\n    “这么巨大的蘑菇甚至可以当一座房子！”\n    然后……我们真的找了一个巨大的蘑菇房。\n    这很不可思议，我们站在那个精致的蘑菇房子面前呆住了好几分钟。\n    夜岚:“所以以前真的有人住在蘑菇里啊?”\n    琴雨梦:“因为是做梦嘛，这些都属于正常现象的啦,哈哈哈……” 我这样调侃着。\n    我自己竟然会这样奇怪的接受这个事实……大脑过载了也就干脆不去想好了！\n    之后就是探寻这附近的生态环境，然后在这个蘑菇屋里过了一夜。\n    还是一样，我会把这本书留在这里。\n    如果后来的你发现了，请不要把这个蘑菇房子吃了！我以后还会回来玩呢，也许？\nBy 琴雨梦");
        add("book.pasterdream.content.融梦涌泉井", "    这都被你看到啦？那就先从头说起吧。\n    在我第一次散步来到这里的时候，我发现这里的植被生长状况与其他地方有所不同。\n    在比较小的一块地方有许多不同的植被类型，而且植被密度也是相对比较高的。\n    和其他地方相对比的话确实比较可疑，我便低下头来研究这边的土质。\n    从表层看起来，这里的土层并无什么差别，但越向下挖会发现，捧一把泥土在手里，会发现有些许发光的细小星星点从指缝里流下去。\n    然后就当然是去摇人来了，我回家叫上了夜岚，顺便拿了两把趁手的铲子和她珍藏的钛金镐。\n    之后，我们回到那里，开始向下挖掘，随着我们越挖越深，我们在土壤里发现越来越多细小的光点。\n    我们搭好梯子，一步步下到洞底，我们看到，在一个植被茂盛的洞穴里，有一股发光的泉水在喷涌，也许这个发光的泉水就是支撑这些地下植被生命的太阳。\n    或许这泉水可以一直发光来为植物提供光照？不过按照科学理论来说，不可能存在可以无限发光的东西……我们用手头的材料修了这口“井”。离开的时候，我顺手带了一瓶泉水回到了家，想进行一些实验。希望我的研究能够顺利。\n    至于剩下的这些，就交给后来的你了吧。\n    （取水不忘挖井人，你可要记得感谢我哦~欸嘿嘿~）\nBy 琴雨梦");
        add("book.pasterdream.content.浮空岛日记", "    你说，这些浮在天空上的建筑和岛屿 是怎么产生的呢？\n    是大自然的鬼斧神工？还是有比我们更先来到这里的人呢所为呢……\n    那按道理，这些石头泥土也不应该会飞起来啊，大自然怎么能创造出人类文明的痕迹，而人类又怎么能脱离世界的规律来构造这一切。\n    哎呀，一去认真想这些就会让我长这么大构建的世界观全部崩塌。\n    不过也没必要去纠结这些就是啦~也许和我的直觉想的一样，这一切只是一场梦而已。\n    幻想可是无边无际的，让这座岛屿开口说话都可以！你说对吧~\n    但总会有一天，我要彻底了解这一切……\n    让这趟旅程成为我此生无法忘却的回忆。\nBy 琴雨梦");
        add("book.pasterdream.content.落叶归根 裂荚归冠", "    蓬勃生长的大树，枝叶作为你的孩子，在凋零时会落在你的根旁。\n    其他植物在诞生之初便会抛弃自己的种荚，抛弃它们母亲留给他们最后的躯壳。\n    而你，用自己最顶端的枝叶把种荚顶上高空。\n    用根系和枝叶给予它营养，让它享受最顶端的光芒，笼罩这个世界最顶端的光芒。\n    即使种荚早已完成它的使命，仍将这些养分用于构建自己的梦想。\n    我也将自己的祈愿给予你，作为初次的见面礼。\nBy 琴雨梦");
        add("book.pasterdream.content.梦境漂泊", "    在梦境的海洋，我漂泊无依。\n    像是孤独的旅人，寻觅着未知的奇迹。\n    星空作伴，大地为席。\n    在这安眠之境，我与梦共舞。\n    脚下是迷雾，前方是未知。\n    我用心感受，每一段旅程的韵律。\n    风中有歌声，雨中有故事。\n    每一个瞬间，都是梦境的奇迹。\n    我是漂泊的旅人，无畏也无惧。\n    在梦境的深处，找寻生命的真谛。\n    只为\n    在这无尽的旅途，将我成为自己的传奇。\nBy 琴雨梦");
        add("book.pasterdream.content.气泡生态球", "    正当我划着木舟横渡海洋，寻找漂浮在空中的那些遗迹时，突然，一个神奇的球体吸引了我的注意力。\n    这个球体漂浮在冰冷的海水中，透明的薄膜后依稀可见游鱼的身影。我潜入水中，小心翼翼地伸出手，试图触摸这层薄膜，却在感受到微弱的阻力后直接穿了过去。\n    令人难以置信的是，这个球体的内部十分温暖，与刚刚在球体外面把我浸了个透心凉的冻洋海水形成了鲜明的对比。我蹲下伸手穿过厚厚的云块摸索，果然底下的海水也很暖和。这里的热带鱼不是什么标本，刚刚在船上见到的鲜艳颜色也并非是我在长途跋涉后累得神志不清产生的错觉。\n    仔细确认一下这里的内部环境，我不由得回忆起了曾经见过的生态球。这个奇妙的气泡球到底是由超越人类的存在所建造，还是这个不可思议的世界自然形成的？\n    我不得而知。\n    但至少这里缓慢游动的小鱼和这个世界的其他生物一样对我没有什么敌意，我可以在游回我的船上之前再坐在这里休息片刻。\n    这么想着的我随意地拿木棍轻轻戳了戳边上的气泡壁，气泡壁表面却泛起了剧烈的波浪，险些崩裂，让我心悸了好一阵。果然下次还是小心为妙，这种脆弱的泡泡大概只能在平静的水域里存在，稍受扰动就有可能碎裂开来，让外面的海水倒灌而入。\n    我在笔记空出的标题上写下我给这里取的名字——“气泡生态球”。\n    毕竟它就像小型的生态球一样美丽且易碎，还是少惊扰为好。\nBy 千夜");
        add("book.pasterdream.content.染梦实验室", "    这是一栋残破的建筑，看来我在这梦境之中发现了前人留下的痕迹。\n    应该不止我一人发现了这个奇怪又充满粉色的地方，但是我大声呼喊却没人回应，这里已经人去楼空。\n    昏暗的灯光笼罩着遗迹内部的空间，遗迹中央摆放了一台梯形的未知仪器。\n    我确信这个地方是一位更早到这里的前辈的实验室，而这中心摆放的是他最终的研究成果。\n    令人遗憾的是我没能发现前辈匆忙离开这里的原因。\n    现在，我应该带着这个损坏的仪器，延续他的研究。\nBy 彗星");
        add("book.pasterdream.content.来往于梦", "致后来者：\n    这份文字记录了我在这里的所见所闻和一些推测，我不知道这个世界究竟是怎样的。\n    但（被划去的文字）“奇迹”，我只能用这样一个词语来形容眼前的世界。\n    无处不在的粉色，永明的天空，黑暗中也不会滋生令人厌恶的邪恶，如梦境一般，不，或许它就是梦境\n    虽说在唯物主义教育下长大，可面对这幅完全无法以现有知识解释的景象，我不由自主地发出了疑问：\n    这世界上，会不会真的有什么神明一类的存在。（这样的神明又是唯心的“神”，还是更高级的“存在”）\n    不过，这里也存在不少疑点，任何事物都具有相对性。\n    既然有如此美好的世界，那有没有一个与之截然相反的地方；而且，这个世界无处不有着一种古怪的虚幻感，明明一切都那么真实却处处有种疏离感。（大概类似于清明梦？）\n    这一奇迹究竟由谁创造，又由谁维持。（监管？）\n    §m-大片被划去的文字-\n    或许有人曾在此停留（定居？），毕竟有烟熏炉、花盆、书架这些有着生活气息的物件出现。\n    不过屋主大概已经离开很久了（奇怪的是物品大多崭新如初，窗台上的花甚至还活着）\n    至于这方世界，暂且称其为“梦境”。\n    更多结论仍需进一步的探索才能验明，或许我需要一种更稳定的方式来往于现实和“梦境”间。\nBy 流华");
        add("book.pasterdream.content.染梦世界树", "    偶然远眺风景时，我在视野的尽头发现了这棵参天巨树。走到树底仰望，树干高耸入云，甚至难以望见枝叶。\n    挖掘根部周围的泥土，可以发现其根茎延伸不算很长，似乎难以解释其异常的高度。\n    蜿蜒的树干形成了一条天然的阶梯，可以让人较为轻松地攀爬而上，但有些地方仍要自行徒手攀登。爬到枝干的顶端后，能看到其内部存在一个小空洞。\n    闪烁着光芒的白色涌泉从侧面的树干中流出，无论哪里都显得尤为反常——但是相比于这个世界本身的神奇，这点景象已经不足以使我感到惊奇。\n    回到树下后，我开始思考这棵树得以形成和正常生长的原因。对此，我做出了某种猜想：\n    这个世界属于某种梦境，而其大气中存在的梦境能量的分布是不均匀的。\n    就像大气现象导致天候变化一样，这种融于梦境大气中的能量——融梦能量的分布应该也是不均匀的。\n    融梦能量沉积较多的区域，能量沉积下来化作了实体，形成了大陆、空岛、树木等这个世界的一切。而那些融梦能量小范围大量聚集的结果，就是融梦水晶箱——这也解释了为什么打开箱子时会有融梦能量逸散而出。\n    照这个理论进行推论，在这个梦境世界的中心——融梦能量最为富集的地方，理应会形成一种体积巨大的结构；而丰富的融梦能量会化为大量的融梦水晶箱积蓄其中。\n    想到这里，我回头看向了参天巨木所在的方向。它有可能正是这个梦境世界的世界树，融梦能量的富集场所，有着大量融梦水晶箱的梦幻之地。\n    我理应再次登上这棵树，对其内部结构一探究竟。之前的一无所获一定是我遗漏了什么……\nBy 极星");
        add("book.pasterdream.content.星河果冻和浮空岛", "    在我从那颗参天大树中悻然离开后不久，千夜追上了我，打断了我接下来的探索计划，我认为现在我还是把我的探索计划和她说明了比较好……\n    “看到那些悬浮在半空的岛了吗？我想上去看看那里有没有什么宝藏。”我向千夜提议\n    没想到千夜直接给我泼了桶冷水，“我看你是失了智。我们又不会飞，怎么上去呢？”\n    “关于这点，我有个大胆的想法……”\n    在千夜难以置信的目光中，我拿出了之前在这个世界中的一些建筑中搜寻得到的果冻状物品\n    “这是什么东西？”\n    “这是我从那些建筑中搜寻到的物品，吃了它似乎会‘嗖’地一下飞到天上去，所以……”\n    她很快明白了我的想法：“所以你是想当阿姆斯特朗？”\n    “不，我觉得我顶多是万户，这只是登上浮空岛而已。好了，我们来试试吧”\n    事情超乎寻常的顺利——虽然按照常理来说，现实中并不存在这种只要吃掉就会让人高高飞起的果冻，不过幸亏有这东西，我们很轻松地就飞到了我之前只能抬头仰望的浮空岛上。\n    -抵达岛上后，千夜直接冲进了那间小屋中。我也紧随其后，在这里找了个地儿坐下来，和她交谈起来。\n    “话说回来，这个世界也太超乎常理了吧”千夜也坐了下来，开始整理被风吹乱的头发。\n    “所以我说了，这个世界应该是属于某种梦境或者幻境吧，毕竟我完全搞不懂这种岛屿是怎么安然无恙地悬浮在空中，在我们踩上去后又能纹丝不动的。”\n    “这个房子也是，虽然一看就像是人为制造的，但根本没有人类生活过的迹象。另外，我还是无法理解这种果冻凭什么吃了能让我们飞起来。”\n    “别较真了，梦里啥都有可能嘛。”\nBy 极星");
        add("book.pasterdream.content.融梦釜与融梦炼金术", "    我在那粉色的世界转了很久，直到我在那棵巨型的树下面发现了那个机器，我的炼金研究有了进展。\n    我通过在梦境里面解构分析这台机器，终于明白了这个机器的运行原理，这台机器本质上是使用梦境特殊的能量，来进行炼金合成，而这种能量，在梦境里面某种闪亮的泉水：融梦涌泉中含量最多。\n    接下来是最关键的步骤，融梦涌泉水能为现在那近乎死板的炼金术带来什么？研究这件事是最难的也是最枯燥的。首先，我需要能承载这种药水的容器，通过我不断实验，我最终确定使用耐腐蚀极强的钛金以及和融梦涌泉相性更好的材料，而我叫它：灵药瓶。\n    接下来寻找相性材料也耗费了我一部分时间，在实验中，我才发现我低估了融梦涌泉和这台机器的潜力，融梦涌泉水使用这台机器进行炼金时，可以为原本生效时间很短的药水延长时间，甚至可以加强某些药水的效力，古书写的那死板的炼金术在那台机器面前根本不值一提。不过那么厉害的东西，总得有个名字，我就姑且叫它：融梦釜，而这种炼金术我叫它融梦炼金术。\nBy 青岚");
        add("book.pasterdream.content.魔法使的记录 其一", "    粉红，飞花，云彩，以及各种仅仅存在于幻想中的建筑，这个世界的一切就像一位少女的所有梦幻的具现。\n    这么说来，这个世界确确实实是梦境没错，安宁，惬意，简直就是最美好的美梦……\n    不过，即使这是梦境，我的习惯依然引导着我向自己提出了几个问题：如此美丽的世界是从何而来？那些神秘的建筑是出自何人之手？以及……我所感受到的奇妙感觉是从何而来？\n    搞清楚这些，我或许能掌握更多的秘辛，学习更多的魔法。\n    多么奇妙的世界啊，真是诱人，这个世界的所有谜题都在引诱我探求真相。\nBy 绫苒");
        add("book.pasterdream.content.关于美梦世界的研究", "    根据千夜的叙述，饮用染梦果汁并睡觉的方法进入这里的时候，她看到我的身体也是直接消失，就像穿过裂隙的时候一样。\n    也就是说，与其说这里是梦境，不如说是一个异世界。不同于一般梦境的只有精神——或者说思想可以到达，来到这个世界的时候，是身体和精神一同“穿越”。\n    但是这解释不了为什么骨针带来的疼痛和清醒能让我又在床上醒来。\n    “除非那朵花……”千夜猜测，“本身也凝集了梦境的力量。”\n    “又或者说，是我们已经被梦境影响了……”\nBy 极星");
        add("book.pasterdream.content.染梦世界跃迁石", "    烦，真烦，特别烦人！\n    因为我的研究，我需要长期在染梦世界和主世界之间往返。但是说实话，每次爬上染梦空岛非常累人，用梦境果汁的话每次都需要寻找材料和制作果汁，也很麻烦。离开梦境更是需要用苍白骨针扎自己，很痛啊！\n    啊啊啊烦死了！我得想办法弄一个稳定的通道！\n    借由染梦裂隙的侵染，我想到了能尝试运用染梦世界的能量进行人工侵染，从而建立起稳定的通道。用八块染梦世界的水晶块围绕着染梦粉尘就能发生奇妙的反应，发生反应后产生的新水晶块有着建立人工裂隙的功能。嗯，就叫染梦世界跃迁石吧，听起来挺好听的。这样就能结束每天烦人得要死的爬楼梯上空岛的生活了。\n    但是它现在还有无法克服的问题，虽然是制造人工裂隙，但是毕竟还算是侵染。在主世界会逐步将周围侵染为类似染梦世界的地方。\n    换句话说，有通道，有联系，有交集，就必定会有侵染，这不可避免的。无非是侵染的程度有所不同。\n    唔姆唔姆……这一点我没办法处理了，真没办法了。之后有人用这项技术的话注意一下吧。\n    额，如果它能做到无限侵染的话，我或许会想办法把它做成武器？但是很明显做不到……\n    不对，我为什么要让别人用我的技术，不行不行！\nBy 绫苒");
        add("book.pasterdream.content.梦境世界的本质", "    在复盘之前研究染梦世界跃迁石的时候，我注意一个很奇怪的问题：从各种前人留下的笔记来看，这里应该是梦境。但是如果是梦境的话，为什么它能和作为现实的主世界建立通道，甚至对主世界产生侵染？\n    除非你说这个梦境的主人在主世界有心想事成的能力……扯呢？这种能力在魔法上都算是接近根源，类似神明了，说出这个理论的才是真在做梦吧？\n    这样一想，就能发现好多问题：在梦境世界中探索得来的战利品可以带到主世界，在梦境中受伤乃至濒死也会反映到主世界的身体上，甚至我之前濒临疯狂从灯影返回时，在主世界居然出现了阴影怪物。\n    我用传话魔法找了青岚，和他讨论了一下这个问题，最后我们得出了结论：\n    一切梦境世界的共同本质，是带有梦境性质的异世界，类似于下界和末地，是独立于主世界的异世界。这样就很容易解释为什么梦境世界会和主世界有通道，以及为什么梦境的东西可以带出去了，因为它只是有梦境的性质，本质上它属于异世界。而染梦裂隙和我的跃迁石就相当于起到了类似下界传送门的作用，它们构筑起了两个世界的通道。\n    那么，为什么我们还可以用特殊方式入眠，进入梦境世界呢？问出这个问题的人有点笨，因为它具有梦境性质啊，具有梦境性质的话就可以通过睡眠进入梦境世界了。\n    但是这么看来，在梦境世界中跌落，受伤，乃至濒死都不会让我们脱离这个世界是非常正常的，那么苍白骨针能让我们迅速返回主世界的原理是什么呢？这个问题我们俩一时没有思路，但是我怀疑是苍白雪莲有问题。于是我就拜托青岚去研究一下苍白雪莲了，我暂时抽不开身。\n    这样一来，距离寻觅到梦境的真相就又近了一步，真让人激动啊。\nBy 绫苒");
        add("book.pasterdream.content.苍白雪莲与苍白骨针", "    我一般不愿意去接别人委托，奈何那个小猫正好给了我现在也在探寻的点一个方向，那就不得不去做了。而她这次提出来的是让我去雪山研究一种奇特的白色莲花，也是苍白骨针的原材料：苍白雪莲。\n    雪山很高，采集样本是一个很艰巨的任务，还好雪狐体质，寒冷的环境并没有对我造成太大影响。\n    研究雪莲的事情倒是很快有了进展，我从其中发现了一种奇特的能量，它和我去过的粉色世界的能量及其相似，甚至广义来讲，这种能量存在于多个世界，这也是为什么骨针可以把使用者的意识强制拉回我们所在的现实，只可惜，在使用之后它所含的能量也所剩无几了，想再次使用是不可能了。\n    作为炼金术士，我自然不可能满足于此，我对骨针也进行了无数次的实验研究，最后我发现这种骨针似乎还可以连接末影和幽匿（也就是回响碎片）的力量，可以让骨针记录到现实的特定位置，最后使用时把玩家送到记录位置。\n    p.s.：我在桌子上发现了个很奇怪的石头，不管如何，我都先保存了，直觉告诉我它会有一天派上用场。\n\n    （在笔记的末尾，有着很小的一行字）\n    还有，不要再去一个人做危险的事情了。\nBy 青岚");
        add("book.pasterdream.content.逐梦列车", "    事情要从几天前说起，那天我在住宅里放松冥想，突然听到一阵汽笛的长音响彻天际。嘛，出于安全问题（不是因为什么好奇），我姑且还是出门看看吧。\n    在我的花园里，我看到天空有一辆列车横卧于苍穹之中，它以云为轨，安静地停靠在天空，就像一条梦中的飞龙。它车头的大灯似乎还镶嵌着一枚生命水晶。\n    或许这辆列车曾经在梦境之中穿行，追逐着梦幻；或许响应着车票的呼唤，在世界的各处停靠；它或许运载过梦境各处的，具有特色的货物和乘客。\n    或许，它应该叫做逐梦列车？嗯……想办法上去看看有什么吧。\n    靠着减弱重力的魔法和星河果冻，我很简单地就登上了这辆列车，它的车厢每一节都有非常非常多的箱子，车头和第二节车厢还会有宝藏和拉运的矿石。值得注意的是，车厢之间没有足够安全的连接，跨越车厢还是很危险的。如果能想办法把这里搬空，那我肯定就财富自由了，嘿嘿嘿……\n    算了，本小姐可看不上这里的东西。或许还有人需要这些物资，我就不染指了。\n    总有一天，列车将会继续踏上旅途，在梦中追寻着什么东西。追逐梦境的列车与探寻梦幻的旅者，或许天生就是搭档关系。\nBy 绫苒");
        add("book.pasterdream.content.灵魂石的现世", "    完成了，灵魂的完美物质形态，真正的，没有缺陷的灵魂石。这一刻，我触及了灵魂的根源。\n    我在梦境中消耗的所有时间，受到的所有苦难此时此刻都是值得的。\n    借由梦境世界的梦境性质，我能较为安全地分割我自己的灵魂，并用它们来制作灵魂石……分割的时候真的很难受。\n    如此，我就能补全我天生残缺的灵魂，并用它保护我的灵魂了。\n    正因为比较安全，我制作了好几颗灵魂石，除了这一颗是最完美的之外，第一颗是我相对比较满意的，其他的……都是残次品，我全部都销毁了。\n    有的魔法使会用其他人乃至怪物的灵魂来炼制灵魂石，幸好我在灵魂方面还是有洁癖的。\n    利用其他生物的灵魂是魔法之中最野蛮的行径，而以某种方式来否定自己本身更是人类史上最无知的行为。\n    这么看，误打误撞进入梦境世界简直像神明大人给我提供的命运机遇。\n    那么，我也达成了此行的目的之一，该休息一下了。\n    我把第一颗灵魂石放在了我家里，如果有一天我离开这里，我想找个没人的地方住着……嘛，希望这颗灵魂石能帮到后来的探寻梦境的人。\n    啊，当然，我会把它藏在非常隐蔽的地方，我才不会白给灵魂石呢，肯定要有一点点小考验的。\n    ……好奇怪，我凭什么要把我的一部分灵魂交给其他人！虽然它已经独立在我之外，但是我不能给其他人，我要把两颗灵魂石都拿走！略！\nBy 绫苒");
        add("book.pasterdream.content.灵魂石的现世（假）", "    看到这篇笔记，说明你是个笨蛋～\n    欸等等，你在想什么？你该不会真的以为我会把我宝贵的宝藏藏在这种地方吧？\n    看来看到这篇笔记的你真是一个大笨蛋，嘿嘿。\n    至于真正的宝藏藏在哪里……我凭什么告诉你啊，大笨蛋，略略略。\n    咦嘻嘻，再找找吧。\nBy 绫苒");
        add("book.pasterdream.content.魔法使建家记", "    其实我说实话，主世界居住起来的确不是非常舒服，一到晚上就是到处可见的怪物，有的时候我需要熬夜，时间一长天上就会出现烦人的蓝色大蛾子。\n    因此！本小姐做出了重要决定，我要搬到梦境世界中！这样一是能住得比较舒服，二是能方便我对梦境的研究，至于住在哪，那当然是染梦世界啦！\n    在之前的旅途中，我见过一种在月亮上的魔法小屋，借由梦境的特殊和我的魔法，应该可以相对轻易地给它建出来。\n    当然，把它建在地面上的话，清理地面就很麻烦了，而且月亮在地上就很奇怪叭。那么，天才的我决定把它建在天上！反正咱可以用一点非常规手段通行嘛。\n    呼～弄了这么久终于建好了，住着挺舒服的，而且也很方便我对梦境世界的观察和研究。再弄一个方便上下的魔法阵吧。\n    嗯……当然，我也有可能之后会永远离开这里，魔法阵也会因为失去维护而不再有效……之后也会有像我这样的寻梦者来到这里吧。等我走了，我应该会给他们留点东西吧。\n    ……哼，反正也不会给什么好东西。\nBy 绫苒");
        add("book.pasterdream.content.世界树调查记录", "    前几天，我在染梦世界摸鱼到处晃荡……啊呸呸呸，勘察染梦世界时，发现了一棵通天巨树。并且我能感受到一股十分浓郁的，梦境世界独有的能量。\n    最近终于有动力（划掉）有时间去看看这棵树了，那么，清点一下装备，开始动身～从我的临时营地开始，要历经九九八十一难才到那颗大树欸——（好叭，其实没那么危险，除了差点摔死一次）。\n    从近了看，这棵树真是高大啊……仿佛支撑起了整个梦境，我能感知到一种奇特的感觉从这里出发，飘向四面八方。\n    借着它不知道哪里来的阶梯结构，我很轻松地就能开始调查。唔……搜寻到了一些前辈们的笔记，看样子这棵树就是世界树，而我之前感受到的梦境中独有的能量叫做“融梦能量”……我仅仅是站在世界树附近都感觉灵魂的空洞有被补充，似乎可以考虑从这出手制作一个可以修补灵魂的物品，那之后这种物品应该是可以抽取大量融梦能量供人使用……\n    既然有这样的理论猜想，没道理不能制作出可以抽取周围的融梦能量到人体内的附魔魔咒和利用融梦能量修复装备的附魔魔咒……嘛，之后再说吧。\n    说起来，我有点在意一件事情：我之前发现的那种祈愿树是不是有点像缩小版的世界树了？连树叶都是特殊的。祈愿树到底是已经长成的小型世界树还是终将成为世界树的幼苗……这我就不得而知了，总之，祈愿树一定和世界树存在某种关系。\n    那么，这次调查就到此为止啦，啊好累好想睡觉好想摸鱼，收拾东西回去喽～\n    不对，我怎么把这些字写上去了！啊啊啊怎么去不掉！看到这篇笔记的人给我把这一段忘了！\nBy 绫苒");

        add("book.pasterdream.content.探求秘辛", "    为了收集一些必要的资源，我在长途跋涉后来到了一片沙漠。\n    基于我要寻找的资源相当罕见这一情况，我可能不得不在此停留一段时间，因此，我设法找到了位于沙漠边缘的一座村庄，并建造了这座供我居住的小屋。\n    每天日出时出门探索，日落前回到这座临时居所中；晚上或是刮起沙暴无法出门的时候，则和村中的村民攀谈或者是在家里打发时间——这就是我在这片沙漠的日常。\n    转眼间半年过去了，白天的探索没有任何进展，但我和村民间的关系却日渐熟络起来。\n    大人们对我在夜晚保护他们不受怪物侵扰的行动感激不尽，孩童们则醉心于我分享的游历各方时的冒险故事——渐渐的，村民们开始向我透露一些从未给其他旅者讲述过的“秘辛”：\n    “我们村的铁匠几乎从不出门，所以你应该也没怎么见过他。据说他曾是某个国家的御用工匠，他的家族专门为王室锻造各式各样的精兵利器；但在王国毁灭后，他的家族就此没落，最后流浪到我们这里定居了。他好像还不太能接受自己的处境，把工坊造的离我们村子有点远，我们平时也跟他交往不深，只有工作层面的交流……但如果是你的话，应该能和他打好关系吧……”\n    村民们似乎想让我去开导孤僻的没落锻造贵族（虽然我觉得他们只是指望在我跟那位打好关系后，让他们能用更便宜的价格修理工具罢了）。于是我带着我珍藏多年的陈酿，造访了铁匠的工坊。\n    ……\n    虽然中间经历了许多波折，但我们最终成为了挚友。在一次对饮中，我向年事已高的他表示，希望他家族的精湛锻造技术能流传下去；虽然我已经在与他的相处中对他的锻造技法有所了解，但我无论如何也无法独自还原出他的技术，像他那样锻造出能力优越的装备。\n    他在长时间的沉思后，掏出纸笔，为我绘制了一张设计图，并告诉我：只有严格按照他的工坊的布局，才能最大程度地将大气中的某种……物质？引导并汇聚起来，从而锻造出超凡而新颖的工具。折服于他的慷慨与信任，我将我携带的几乎所有值钱的物件全部留下作为谢礼，并带着这份设计图离开了此处。\n    不知不觉，好像已经在这片沙漠停留太久了啊……\n    是时候踏上新的旅途了——等我下一次在某地停留时，就试着按照这份设计图来建造一座工坊吧。\nBy 极星");

        add("book.pasterdream.content.研究笔记:黑金属", "    要说起这段研究的起因，得归溯于我在这片漆黑的梦境发现的一些古怪的金属。\n    就在那些倒挂的灯笼，遗迹，或者是一些陶罐宝盒里，质地看起来就像铁一样，不过锈迹却不是那种褐色的层皮，而是很多黑色的小洞的那种奇怪金属。\n    但是用一般的熔炉去熔炼它不会有任何的反应，我索性把它丢进了岩浆，当然是不出意外地直接熔化，和岩浆合而为一了。\n    我和夜岚为了研究这个金属，就在这附近去找了一个破旧的梯形房子。\n    在一次巧合中，二楼滴落下来的流体阴影滴进了装有这些金属的罐子，然后这些阴影好像有意识一样，自己填补进了这些锈蚀的洞里。“这些还不够”，“看来这些金属可能只是一种载体，真正缺少的是那些影子”。\n    随着不断地研究，我们得出了以下的配方：“高温，流动的阴影，以及那种影子怪物的身体”。\n    我们从这里醒来，带上了一些材料设备，再一次躺在了前往灯影之下的床上……\n    随着机器的轰鸣声，以及融合，熔化，凝结……最终一块黑色的金属应声落在了地上……\nBy 琴雨梦");
        add("book.pasterdream.content.灯影游记 其二", "    我很好奇这些真菌是怎么长在这个地方的？\n    这里的天空没有光，没有熟悉的太阳，没有任何一种可靠的能量来源，甚至这里的土壤也不见得能提供养料。\n    但这些真菌却能把菌丝扎进这些黑色的石头里，长成比人还大的蘑菇树，甚至还长出可以发光的果实。\n    同时，这些植物还孕育了一些可能是本地的小动物？这些甲虫应该是以这里的真菌为食，成群结队地在这个地方生活。\n    面对黑暗的它们，似乎进化出了白色的眼睛，也许这是能让它们适应黑暗的原因。\n    这些生命组合起来所谓的“生态系统”……只能说完全不能用现代科学去解释。\n    不过好像从那个染上粉色的世界到这个漆黑且遍地都是怪物的地方早就不是所谓科学能解释的了，完全就是主观构想出来的虚幻产物。\n    嗐，我也不是做科研的人。不过嘛，这些蘑菇……会不会很好吃？\n    我觉得我应该去研究一些食谱。（还有去找一个试验品！）\nBy 琴雨梦");
        add("book.pasterdream.content.沉淀阴影", "    沉淀的影子，废弃的文明，以及象征死亡的生机。\n    这里的环境让我感觉异常的压抑，我没法从这个世界中找到一丝属于它自己的颜色。\n    还有许多……不符合常理的怪物，就像是脱离现实的梦一样。\n    不过让人感到奇怪的是……这些影子一样的怪物并不会攻击我，但与我随行的人就没那么幸运。\n    还有散落在这里的一些瓶瓶罐罐，通天的锁链，遍地的骸骨……又是谁建造了这些……或者说，这些只是我的想象罢了……\nBy 琴雨梦");
        add("book.pasterdream.content.暗影地牢", "    还记得之前在探索的时候发现了一种奇怪的遗迹，像是一种仪式供奉着中间的一个东西。\n    但当时我伸手去触碰它，却毫无反应，从残破的结构来看应该是年久失修坏掉了？\n    但我们最近提炼出来的黑金属和那个核心的材质很相似……还有中间那个会发光的白色灯块，我应该尝试去修复它。\n    如果我能成功……我会把修复方法记录下来。以及……我的感觉告诉我这个遗迹不会只有地上的这部分……这个明亮的核心就像是盏灯，它的存在酝生了下面的影子。\nBy 琴雨梦");
        add("book.pasterdream.content.灯影游记 其一", "    这里是一些有关在这里探索的记录：\n    打败黑色透明的怪物会掉落一些……会“蠕动”的黑色胶状物。\n    一种瓦石地形上会有一些陶罐和坟墓，能从里面掏出来一些好东西。\n    部分锁链和遗迹里会有些锈蚀的金属，这种金属貌似并不属于现实存在的元素。\n    长满蘑菇的地方生活着一些甲虫，它们很喜欢吃一种本地的白色花朵，可以和它们成为朋友。\n    液体状的“阴影”小湖会在沉淀阴影的表面流淌。\nBy 未署名");
        add("book.pasterdream.content.暗影地牢入口", "    这不是你应该来的地方，从哪里来就滚回哪里去。\nBy 卡莱");
        add("book.pasterdream.content.欺诈", "    它并不信任我，它留下了我的影子来限制我，如同人类一般，我的影子学习我如何思考，战斗，逐渐向我靠拢，但它听命于暗影，它始终跟随着我，监视着我是否完成交易内容。\n    我在阅读亚伦柯斯遗留的手稿和暗影之书后，我尝试建立一套和暗影沟通的新方式，单方面的。\n    我成功了！我欺骗了我的影子，也包括暗影，逃离前我狂笑着，我在暗影面前大摇大摆的离开了这里。\nBy 卡莱");
        add("book.pasterdream.content.交易", "    我逐渐向深处走去，脚步也逐渐轻快，直到我被淹没在这黑水之间，无数的低语如同海水一般涌来，大脑传来的剧烈疼痛差点让我昏死过去，低语逐渐汇聚，最后只剩下一个声音。\n    “给我你的力量，作为条件，我可以给你做任何事，但不是作为你的奴隶。”\n    此刻低语又散作一团，似乎在激烈讨论着，最后再次凝聚起来。\n    “允。”\n    “但你是门。”\n    “门？”\n    还未等我反应过来是什么，我已经被踹出黑暗之地了。\nBy 卡莱");
        add("book.pasterdream.content.破碎", "    “闭嘴！！我如今变成模样都是拜他所赐，你还有什么脸和我提让我救他！”\n    “你看看我这张脸，还是人的模样吗！！和外面那些怪物有什么区别，而且你知道吗？你不知道，很疼，真的很疼……”\n    “至于伊诺，我为什么要救她？我和蠢货一样……”\n    “不对，不对！不对！！都是你们，你们都该死！！”\n    “如果没有你们，这一切都不会有的。你，既然你一心如此，那就永远待在这里吧。至于亚伦柯斯，我会亲自打开封印，将他挫骨扬灰！”\nBy 卡莱");
        add("book.pasterdream.content.黑暗之地", "    不不不，这里……我很难看清这里的一切，我感觉黑色的迷雾就在我的眼睛上！\n    我只能像无头苍蝇似地大声呼喊：“夜岚！你在哪,听得见吗？”\n    这要说到前几天，我们在那个粉红色的梦境里探索那座被侵染的教堂。我在教堂的漂浮书卷中找到了一位名为卡莱的前辈留下的笔记，末尾那个坐标指向了下界的上层。相信在看这本书的你们也经历过那阵令人不适的低语，那会儿夜岚便领着我穿过了传送门，去寻那盏该死的灯笼。\n    夜岚拿过装备，准备向上攀登：“我先带上装备去看看那个暮影之笼，你在这等我一会，如果那边没问题我再叫你过来。”\n    我回了一句“嗯。”就在下面等着她的消息。\n    然后，突然，应该就是在夜岚触摸灯笼的时候，我感觉有超多黑色的迷雾漫了过来，然后我什么都看不到了……\n    迷雾散去后，我匆忙跑上去找她，但她已不在灯的附近。\n    在我调查暮影之笼附近的时候，突然间，我脑子里全是那个鬼东西的低语，身体根本不受控制。我的最后一段记忆，就是我的手死死按在了那冰冷的灯罩上。之后……我就什么都不记得了。\n    卡莱说得对，它真的会蛊惑人心……\n    不过看现在这种情况，我应该是摸到灯笼之后昏迷，正好倒在那个黑色的床上了，然后就成了现在这个鬼样子。\n    “喂！能听到我说话吗！喂！有人吗——！”\n    就在我这样四处呼喊的时候，一只手突然伸过来捂住了我的嘴，于是我只能像这样：“你在……啊啊啊啊……这什……唔唔！（放开我！）” 发出一些含糊不清的声音。\n    随后，夜岚那熟悉的，刻意压低的声音传入我的耳中：“嘘！别说话！是我。”\n    她见我安静下来，松开了捂住我嘴巴的手——不得不说，她的力气还真不小，按得我痛死了……\n    我瞪着她，发出了我从刚刚就被她的手堵住的抱怨声：“你干什么！很痛的，没轻没重的，我感觉我刚刚被钳子夹住了！”\n    夜岚指着……额，外面，对着我说：“你没看见外面那堆鬼东西吗？想活命就小心点。”\n    我顺着她的手指看过去，只看到了一堵墙隔绝了我的眼睛和她想让我看的东西：“我寻思我也看不见啊……这是哪里？”\n    夜岚摊了下手：“这里是我盖的庇护所，害，其实是借别人的坟用用。”\n    嘶……借别人的坟……我顿时感到一股寒意，正要好好问问她有关这件事呢，刚说出第一个字，她立刻一声：“嘘！”示意我小点声\n    好吧，看来我刚刚差点闯祸了。唉，夜岚同学啊夜岚同学，你居然是会用其他人的坟做庇护所的人。嗯，太坏了。（这一句是开玩笑的~）\n    夜岚坐下后，盯着我看：“话说你竟然会跟过来，我也没给你发信号吧。”\n    我挠了挠头：“这不担心你嘛~突然就起黑色迷雾了，我怕你出事，就马上跟过来了。”\n    夜岚略有点惊疑地看着我：“接着？已经过去差不多3天了。”\n    啊？三……三天吗？原来过去这么久了？这里的时间和下界的时间不一样吗？\n    然后，夜岚向我讲述了在这里的故事……包括这个“坟头”。\n    她的讲述解开了我对这个世界的很多疑惑，我只能感叹道：“这样啊……”\n    不过想了想……最后决定先不记录这些。\n    很多模糊的东西……我需要去认真的求证一下。\nBy 琴雨梦");
        add("book.pasterdream.content.阴影小木屋", "    经过长时间的探索和比对，我对这个黑暗的世界的各环境做了大致的记录。\n    这个世界的绝大多数地域都十分危险。\n    被浓厚阴影覆盖的山地，流淌与凝结的阴影不断催生着可怖的、仅仅望见就会失神的怪物。\n    堆满遗骨和断壁残垣的平原，无尽的怨魂发出凄厉的嚎叫，完全无法久留。\n    唯独这里，这片长满了真菌“树”的“森林”是相对比较安全的。\n    真菌的“树叶”上生长着数个发光体，在这个漆黑的世界里，这样的光芒似乎能驱散暗影，抑制阴影生物的产生。\n    这里的原住民是一种温顺的甲虫，只要不向其发起攻击，就能平安无事。\n    在这片森林中漫步时，我偶然发现了一座房子。\n    有趣的是，这间小屋的墙壁似乎是由真菌树的菌柄做成的。\n    我试着将菌柄表面附着的一层阴影剥离开后，发现其外表与房屋的墙壁别无二致——是一种类似于……去皮原木的材质？\n    这间房屋似乎已经被废置很久了，人类的生活痕迹只剩下了寥寥数片地毯，连身为原住民的甲虫都在这间小屋里安家了，我不得不赶走它们才能细致观察房屋内部。\n    就在我检查房屋的地板时，我发现了数片附着在地板上的不自然的阴影。\n    我站在远处，用一只脚轻踩这片阴影。\n    阴影底下赫然伸出一只由阴影构成的手，抓住了我的脚，试图把我拉进地下。我拼命挣扎，终于把脚从暗影之手中拔了出来，但是，当它的手心触碰到我的脚踝时，我感觉我的理智似乎被剥离了一层。\n    在我试图清扫掉另一片阴影时，它在消尽前改变了形状，变成了我在阴影覆盖的山地见到的那种手型怪物，我费了一番功夫才将其斩碎。\n    我有预感，我会在其他地方再次见到这种“陷阱”。\nBy 极星");
        add("book.pasterdream.content.阴影地下工作室", "    虽然这片森林相对安全，但为了完全根绝阴影生物的打扰，我决定在地下修建一个工作场所。\n    得益于从主世界带来的部分物资，我至少能在卧室里建造一个能冲澡的小房间——毕竟在大片的阴影中游过泳后总会想好好冲个身子。\n    我把这个世界各处能找的植物中的大部分栽进了花坛里。虽然多少有点怪异，但观赏这些植物总能略微放松一下身心。\n    在这些灰黑色的植物中，一种被我称作“阴影蘑菇”的植物尤为特殊——与其他植物不同，这种蘑菇似乎有着和树苗类似的性质：只要有充足的生长空间，它就能长成森林中随处可见的那种菌木。看来这片森林的形成似乎与这种蘑菇息息相关了。\n    不过值得注意的是，这种蘑菇的生长必须要有充足的空间。\n    之前我把它种在花坛里的时候，它突然疯长起来，把我的花坛弄得一塌糊涂。\n    为了防止这种情况再次发生，我将其移出了花坛，并限制了它的生长空间。（旁边那棵已经长好的菌木则被我留了下来，供我继续研究）\n    在不断地捣鼓这个世界的某些材料后，我总算是复现了我来到这个世界所用的那张黑色的长床。看样子，只要在上面躺下就能让我回到原来的世界吧。\n    但这个世界中仍有许多未知等着我去探索；在将这一切究明之前，我不打算轻易回到主世界。\n    啊，好像有一只甲虫爬进来了。虽然这种甲虫并没有什么攻击性，但我还是不太喜欢有生物打扰，该去赶走它了。\nBy 极星");
        add("book.pasterdream.content.-被阴影浸染的字迹潦草的笔记-", "    难以置信，我竟然能从那种恐怖的生物的手中逃出来。\n    那是一对掌心长着一只白色眼睛的黑色大手，仅仅是与其对视，就让我浑身战栗，根本无法涌起与其战斗的欲望。\n    即便如此，我也强行鼓起勇气与其对峙，却发现它可怕的力量远超我的想象。\n    仅仅是对其做出最轻微的攻击，都会引起强烈的反击。\n    由于战斗时实在过于慌张，我甚至没有分清楚我究竟攻击的是哪只手。\n    然而，我清楚地记得，攻击其中一只手会让其长出一根尖刺，并使其疯狂的挥动那根尖刺。\n    而攻击另一只手会让其释放出一座看起来蕴含了极大能量的尖塔，看起来似乎会发生剧烈的爆炸。\n    在见到这种可怕的反击后，我立即仓皇逃窜，逃到最后连我也忘记了自己是如何逃离的。\n    后来者啊，希望我这丢人的经历能为你的探索做出一些贡献。\n    除非你有能足以踏遍这个阴森可怕的世界而不受任何威胁的力量，否则请你千万别前往那“眼睛”的所在之处。\n    -作者名字模糊不清-");
        add("book.pasterdream.content.关于黑暗之手的随笔", "    在对这个世界所有群系的探索大致结束后，我对这个世界的几乎所有结构都有了相当程度上的了解……\n    除了那被四根“手指”包裹的“眼睛”……\n    那中心发光的传送门似乎通向一个结构简单、但并不安全的空间。\n    出于保险起见，我设法将一个装有图像传输装置的坚固机器送进了这个传送门，让它代替我进行勘察。\n    穿过传送门后，它缓缓落在了一个“竞技场”的中心。\n    图像开始变得模糊不清起来，地面大幅震动，随即两只黑色的巨手从空气中浮现。\n    那两只手在发现我投入传送门的这个“异物”后，立即一前一后地向它发起了猛攻。\n    视野中，一只手突然冲撞了过来，将机器掀了个底朝天，随即在一阵黑暗与暴风中，机器的视野彻底暗转并失去了与我的联系。\n    不行，这样的话变数还是太大了——仅凭获取到的这点信息的话，根本没有任何胜算。\n    即便如此，我还是姑且留下这份笔记。虽然几乎没有什么有价值的信息，但应该还是能对给后来者起到一些作用的。\nBy 极星");
        add("book.pasterdream.content.侵染教堂-黑面", "    我很庆幸还能活着回来，离开那永无光明的地方。但很快我就发现，那股阴森冷暗的气息依旧没有消失，直到一道裂缝出现空中，从中逐渐渗出一股黑色粘稠的液体。\n    它，跟过来了……\n    那股液体低落在地面，随后便开始污染周围，逐渐侵蚀教堂。我一边用泉水减缓蔓延的速度，一边回想那本书中的知识。 我不太确定书中的方法是否可以行，但目前只能赌一把了。我在教堂里面找到了所需的蜡烛，线，但还缺少一个关键物品：容器。\n    我放弃了教堂中那几个被侵蚀的箱子，看着那几个破了大洞的灯笼祈祷可以用。灯笼在丢进符文中间，逐渐开始升空，黑液被一股巨大的拉力吸引，不断融入灯笼之中，直到教堂停止了侵染。灯芯忽然点燃，发出渗人的白光。\n    我连忙接住空中掉落的灯笼，一股冰冷刺骨的寒意从怀中传来，低语萦绕着我，传入我的大脑。\nBy 卡莱");
        add("book.pasterdream.content.侵染教堂-亮面", "    竟然是一座教堂……\n    我和伊诺在并没有贸然进入，虽然之前的建筑并未有什么危险，但谨慎起见我们绕着这座教堂好几圈才决定进入。\n    “小姐，这个教堂有点奇怪，和教会要求的并不相同，还有是内饰的东西也差很多”\n    我踹了一脚讲台，教堂的讲台下是没有箱子的。每周的祷告日会持续大半天，讲台下的箱子里面会放一些食物的。除此之外就是，太小了，甚至没有领地内村庄的教堂大，而且里面几乎没有太多有关祷告的物件。\n    在我准备离开时，伊诺发现了异常，讲台下面多了一个白金色的箱子。\n    我确定之前讲台之下没有任何东西，但这个箱子的出现让我感到了一丝紧张。在我犹豫是否要打开这个箱子时，熟悉的风铃声再次响起，从那个箱子处传来……\nBy 卡莱");
        add("book.pasterdream.content.暮影之笼", "    尽管我把它藏在这里，我还是担心会被发现，所以留下这份书信，警告后来的旅行者，不要轻易的靠近这里，里面的东西并不是世间力量可以对抗的，你会被污染，蛊惑，借此引发祸端，将整个世界拖入黑暗。\n    当然，我也并不会担心，如果你拥有超越于我的能力，便可以去探索被我封存的东西，甚至可以去完成我未曾触及之物。\nBy 卡莱");
        add("book.pasterdream.content.与黑色双手的决战和败北", "    我写下这张笔记，以警示那些试图挑战它的旅者：「它」远比想象中的更为强大。\n    关于那个闪光的传送门彼端的世界究竟为何，探索灯影的其他寻梦者们和我的好友留下的笔记给了我答案：门后是一个闭锁的小型世界，里面有形似一双手的恐怖阴影生物。\n    为了战胜它，我用粉红梦境中能获得的最强韧的金属制作了盔甲和武器，并做好了一切我认为能做的准备后，跳入了传送门。\n    然而，即使我认为我已经做好了充足的准备，这场战斗却仍然艰苦至极。\n    无穷无尽的不知从何处涌出的暗影怪物、黑色双手的猛烈进攻无时无刻不在摧残着我的精神、意志和体力。\n    即便如此，我也尽我所能地对他发动攻击，而换来的则是更为强烈的反击——不管怎么说，我还是认为我有对它造成有效伤害。\n    就在我认为这样下去说不定有胜算的时候，可怕的事情发生了。\n    一瞬间我的视野陷入了黑暗，一片漆黑之中好似无穷无尽的阴影生物蠕动而出，而我的攻击甚至无法穿透围绕那双手的厚厚一层阴影。\n    被怪物包围，药水用尽、身受重创的我，在脑海中强烈祈求着这只是一场梦，拿起苍白骨针猛的往自己手臂上扎去。\n    一阵刺痛之后，我的视野被强光夺去。眨眼间，我已身处熟悉的床边。但满身的冷汗、布满裂纹的盔甲和空空如也的药水瓶告诉我，刚才的经历并不是简单的一场梦。\n    果然，要想击败这恐怖的生物，需要能够抑制阴影，或是能融入阴影、从内部破坏它的武器。\n    果然是我还遗漏了什么要点吗。或许，等待其他援助者前来，和他们一同面对它才是更好的选择。\n    在那之前，我得先想办法找到更为强大的武器……\nBy 千夜");
        add("book.pasterdream.content.暗影图书馆", "    我也知道你也会好奇这种地方为何会存在，我将废墟收集到残留之物整理了起来并存储在这里，这里你可以了解到我的故事以及更早的历史。\n    如果你只是想了解暗影，那很可惜了，这类资料被销毁或则藏匿。它很危险，无论如何都不要接触它。\n    当然，我留有保险。（笑脸）\nBy 卡莱");
        add("book.pasterdream.content.魔法使的记录 其三", "    黑，好黑。数不尽的怪物，无数呓语对我呢喃，黑影流淌，汇聚成实体，向我发起攻击。\n    战斗，战斗，战斗。它们铺天盖地，无穷无尽，让人难受的尖啸此起彼伏，恶心的吼叫真是烦人。飞在天上的黑手，巨型的阴影傀儡，真的，超级恶心。\n    这些恶心的东西，我要让它们全部去死。\n    有什么用什么，魔法魔咒此起彼伏，简单的魔法没用就用魔力光炮，我用上了我的所有魔法，乃至梦境中的魔法。此起彼伏，大魔法没法用就用一般的魔法和梦境魔法，我要把它们全部毁灭，全部赐予死亡。\n    痛觉是什么已经感受不到了，呓语在加强，更多的阴影怪物在涌出，拔剑斩杀，拉弓射杀，杀，杀，杀。温热的液体滑过脸庞，不知道是阴影还是我的血。\n    数不尽的怪物包围着我，我爬到一个手状高地上，用爆炸魔法全部消灭它们。它们全部涌了上来，我要和它们战斗，我要用我的魔法送它们去死。\n    每次杀死一个敌人，我的心情就会轻松一点，不知道是因为杀戮的快感还是别的什么，但是它们无穷无尽，根本杀不完，我用剑消灭靠近我的狂妄之徒，用魔法湮灭出现在我眼前的所有会动的东西。\n    杀戮，杀戮，杀戮，我要杀掉所有东西，我要把所有会动的东西送到彼岸。\n    剑断了，衣服也破了，只有魔力还能支撑好一阵，温热的液体在身上流淌，我只闻得到铁锈味，嘴里甜丝丝的。\n    只要我没死，我就要一直战斗，没有痛觉什么的，就是要我不断战斗来终结所有生命吧，这些阴影怪物，一切会动的生物真是恶心，我要灭绝一切存在。\n    突然，脖子上的苍白骨针在我被阴影傀儡击飞时刺入我的胳膊。睁开眼，我已经躺在床上了。\n    洁白的床单被鲜血染红，我猛地坐起来，看着旁边的灯和床头的玩偶，呓语在慢慢消退，我的脑海中恢复清明。远处太阳慢慢升起，公鸡开始打鸣……\n    ……我不是也是大概凌晨时进入灯影的吗？\n    ？！怎么回事？！我怎么伤得这么严重！痛死了……\n    之前的记忆慢慢涌上心头……好恐怖……我为什么会一股脑地和铺天盖地，无穷无尽，完全没有尽头的敌人战斗……不可能是我会做的事情！刚刚就像换了一个人一样……\n    或者，在刚刚我就已经疯了。终结所有生命……这不是我……\n    ……唉，好好休息一下吧，灯影之下还是不要去了……我的身体状态不太适合那里。\n    头好晕……身上好痛……感觉好几根骨头断掉了……好困，想睡觉……呜呜……\n    不行……不能睡……我要先治疗自己……\nBy 绫苒");

        add("book.pasterdream.content.无翼鸟也有展翅的梦", "    像鸟儿一样飞翔，算是我从小以来就有的一个梦想。\n    我想看看在云端之上俯瞰大地的模样，我想知道会不会和童话故事一样，有着遨游云海的神龙，迁移的飞鸟……\n    或者……悬浮在天空的……城堡……以及……zzz……\n    当我从梦乡中醒来之后，感觉自己身体轻飘飘的？背后有一阵风把我吹了起来，脚下的教堂也有一半变成了青绿色，还有……睡觉前没吃完的奇异炖菜撒在了地上……呜呜。\n    收拾好后我便踏出了教堂的门，抬头仰望更高的天空……\n    如果我有办法能够飞上去的话……\nBy 琴雨梦");
        add("book.pasterdream.content.破风的骑士", "    古希腊风格建筑的残垣断壁，围绕成一个圆环的神庙，在这中心供奉着一个并不起眼的祭坛。\n    是用来求雨？还是期望能预测风的方向？还是供奉自己的守护神？\n    我靠近处于中心的那个半砖状祭坛蹲下，发现在祭坛中间留有一个黑色的洞，里面竖放着一张圈起的纸条。\n    上面画着一些潦草的图案，还有数字标号的顺序。一块蓝色的水晶，还有3个类似金属制成的盔甲。\n    以及这张纸最下面的一行写着\n    “破风的骑士”将驱逐其守护之物以外的一切……\nBy 琴雨梦");
        add("book.pasterdream.content.清晨的新风", "    这是新的一天的开始，也是新的风向的到来。\n    伴随着风铃的声音，飘落的羽毛，以及从东方升起的旭光。\n    风是属于这里的恩赐，顺应风的方向将是我们探索的助力，而逆风将可能使我们寸步难行。\n    风不仅指引我们旅途的方向，也是一种特殊的钥匙。\n    风只会在新的一天到来的时候再度吹拂，无法通过任何方式预言。\n    如果错过了清晨风的指引，或是在这个梦境之外无法用身体去感受风向，那么，风向标可以跨越现实与梦来告诉你当今的风向。\n    以及在这里散落的一些宝藏，将可以改变风对我们的影响。\n    还有许多风的秘密……也许风会在某时某刻向我们揭晓。\nBy 琴雨梦");
        add("book.pasterdream.content.魔法使的记录 其二", "    风，云，空岛。这个世界无时无刻不在被风支配着，就连云也足以让人立足。每天朝阳升起，这里的风向将会再次发生变化……\n    在这里必须顺从风的旨意，顺风会让我们的旅途一帆风顺，逆风则让我们举步维艰。\n    为了探索这里，我制作了一个热气球，并用火焰魔法提供升力。至于动力……交给风来决定吧。\n    毕竟是长途探索，我姑且还是把生活空间搬到了热气球上，并且好好把它加固了一下。\n    不过嘛……俗话说计划赶不上变化，有一次热气球经过空中悬浮的那些圆环时被卡住了，于是我将圆环的云朵边框破坏掉，结果就是热气球突然向前猛冲，差点把我甩飞出去。\n    这么看来，这东西有能加速通过物体的作用……嗯……用鞘翅应该可以更灵活地探索。不过不是很安全就是了。\n    我把我的热气球丢弃在那里，带上鞘翅和烟花就继续了旅途。\n    至于箱子里剩下的魔法宝石什么的……真带不了了，丢了吧，反正也不是什么很贵重的东西。\nBy 绫苒");
        add("book.pasterdream.content.空岛的圣诞树", "    凭借着鞘翅和这里随处可见的破风幕帐，我到达了一座充满圣诞节气息的空岛。\n    这里的一切建立在云层之上，如同神话中的天国，连永恒的时间都未曾在这里留下它的刻度，只留下了渺渺寒冬。\n    这座岛屿也许是这个世界本身所具有的景观，也许是曾经有人为了欢度节日而建起的。\n    除了我们，还有其他不属于这个梦境的人来到这里。他们或是朝拜，或是单纯享受节日气氛。\n    在我们的文明中，圣诞树不仅象征着好运与平安，也是春天到来的先兆。\n    不知道其他世界的人们会怎么看待这棵树。或许他们也会认为很喜庆吧。\n    我绕着圣诞树环视一周，在箱子里找到了雪花状的发卡。\n    拿着它，我莫名有一种感觉，就像一个人对另一个人立下誓言，约束彼此。\n    是结盟时以誓言立志，还是情侣立下白头偕老的约定？我不得而知……\n    我不太想纠结这些小事，还是把它留下吧，说不定会有后来的寻梦者需要它。\n    ……其实单纯是因为我不习惯戴太多发卡而已，留给后来者什么的都是次要的。\nBy 绫苒");
        add("book.pasterdream.content.风铃笼", "    他们说，我得的病超级麻烦，我现在还记得被确诊为白血病的时候，爸爸妈妈脸上痛苦的表情。\n    化疗和休养反反复复交替着来，不仅头发都掉光了，身上也挺难受的。\n    不过让我开心的是，守在我床边的不仅只有我的爸爸妈妈和医生，我的同学们和老师都来看望我了，还送给我一个超级好看的风铃，说是有祈福的效果！\n    不知道为什么，我每次睡觉时都会梦见一个苍青色的，天上漂浮着云朵和气球的世界，并且我还会梦到我在里面自由自在地飞翔。\n    而且，这里不仅是有着云彩，还有我喜欢的作品角色的雕像，以及我幻想的骑士也出现在这个世界里欸！\n    正当我到处飞行着游览这个世界时，风向突然发生了变化，伴随着清脆的风铃声。顺着风铃声，我找到了一个被托举着的，奇奇怪怪的建筑。\n    要说哪里奇怪呢……它长得就像同学们送我的风铃的超级放大版，甚至都可以住人！\n    风铃的声音真好听啊~\n    之后睁开眼，病房的天花板重新映入眼帘时，已经是第二天中午了，爸爸妈妈都说我很少睡这么久欸。\n    窗外的风铃被风吹动，发出了和梦境中一模一样的声音，真安心啊。\nBy 薇薇安");
        add("book.pasterdream.content.关于风旅生物的研究笔记", "    这是个风的世界，无时无刻这里都在吹着清风。同时这个世界也有许多特别的生物，对此我对部分生物进行了研究。我会一直进行研究与总结，直至生命尽头。\n    雷云，这些敌对我的家伙们战斗力还蛮强的。普通的雷云还好，那些蓄满了电的比一般的要结实不少，攻击的力度也比普通的厉害。\n    我想办法抓来了几只进行实验，发现这些家伙是积蓄了雷电力量的乌云，如果杀死它们会让它们变回乌云。\n    骨翼，看上去像是只有骨架的幻翼……但这些家伙和幻翼完全不一样，它们的攻击方法主要是喷火？那些看上去烤的更焦，体型更大的伤害也会更高。\n    在研究中我发现这些家伙应当归属亡灵，但它们不会在白天燃烧。是因为它们本来就在燃烧吗？杀死它们会掉落火药和骨头。\n    水母，嗯……这些奇怪的小家伙们只能说空游无所依了。这些小家伙们就这样在这片云海中游荡。我想办法从它们身上取了些许样本，这些像软泥一样的物质是可以吃的，而且吃掉后能避免风带来的影响。\n    不过水母泥如果不是必要的话还是不要吃没有加工过的吧，味道不好是一方面，另一方面是没有发挥它全部的潜力。如果将水母泥配上从这个世界的植物中提取的汁液与糖和无花果，就能最大程度激发水母泥的潜力，在大概半天的时间里避免受到风向的影响。\n    如果将水母果冻与浮空岛岩层中的水晶、云层中的凝结之风混合加入糖与凤植萃取液，其性质也会发生改变。吃掉它之后如同暂时长出了翅膀，虽然是暂时的而且只能如鞘翅一般滑翔，但也已经足够为在这个世界进行探索提供助力了。\nBy 叶锦");

        add("book.pasterdream.花园解密-迷梦冶梦莲_第1页", "         花园解密\n\n西北的风吹过叮铃作响\n\n东北的云彩遮住了暖阳\n\n西南的光芒婉流明夕阳\n\n东南的亭亭小伞生其旁\n\n四周的矮草依花微风岸\n\n得以迷醉那冶梦的花莲");
        add("book.pasterdream.花园解密-凛冽雪绒花_第1页", "         花园解密\n\n北方的大树抵挡了刺骨寒风\n\n南方的花朵染上了梦的颜色\n\n西方的灯笼代替了落日暖阳\n\n东方的草从见证了时间流淌\n\n这座花园的园丁们\n是由雪组成的小人\n和会飞的蓝色精灵\n\n");
        add("book.pasterdream.花园解密-九尾狐_第1页", "         花园解密\n\n朝霞如梦似幻，熠熠生辉\n\n漂浮着的水晶花盆，高大的莲花燃烧着灵魂色的火焰\n\n浮空岛屿之上的水池中央\n一座九尾狐狸的雕像\n\n满足她的味蕾\n即可完成你许下的小小愿望\n\n发出金色光芒的甜蜜浆果\n");
        add("book.pasterdream.花园解密-九尾狐_第2页", "许愿清单：\n\n给金色的苹果注入魔力\n\n让桶里充满融梦的涌泉\n\n用一堆梦境的硬币换取宝箱\n\n给她能映射梦的水晶或金色的铃兰花\n将正在睡觉的金色狐狸的梦\n变为现实……\n她会给予你一样特殊的纪念品");
        add("book.pasterdream.染梦游记 其一_第1页", "染梦游记 其一\n\n一种粉色的晶芽生长在温暖区域的地下\n\n那些像史莱姆一样的生物天生具有保护色，或许可以通过声音找到它们\n\n在这里的海洋也潜藏者秘宝\n\n部分宝箱都是藏起来的，这里可能也一样？");
        add("book.pasterdream.染梦游记 其一_第2页", "有种奇怪的花坛会将能够解开谜题之人奉献独特的鲜花\n\n运气是在这里找到宝物的关键\n\n地下的洞穴里可能藏着能增加自身生命力的水晶\n\n在这里有种特殊的泉水\n\n世界树的内部也藏着宝藏……以及……");
        add("book.pasterdream.染梦游记 其一_第3页", "我见到的这一切，都有种似曾相识的感觉……就像经历过……  这一切的存在\n\nBy 琴雨梦");
        add("book.pasterdream.染梦游记 其二_第1页", "染梦游记 其二\n\n这里的地下浅层会有一种可以食用的矿石，还是甜味的\n\n也能发现稀有的钛金属，不过因为颜色和环境相近，我们不太容易发现它\n\n染梦的树叶上生长着一种果实，把这种果实做成蛋糕\n\n一些本土的作物催熟需要特定的软泥肥料");
        add("book.pasterdream.染梦游记 其二_第2页", "把染梦粉尘与骨粉一同研磨可以制作出一种特殊的染料\n\n地下生长的粉色石英矿物是一种不错的建筑材料！\n\n某个地下研究所里有一台可以积蓄染梦粉尘的仪器\n\nBy 琴雨梦");
        add("book.pasterdream.染梦游记 其三_第1页", "染梦游记 其三\n\n在这里探险让我感觉很轻松，即使什么都不做，也可以让我的心情好一些\n\n经过这么久的探险，被我发现的群系总共是四个，两个温带两个寒带\n\n冰冷的海洋下竟然会生长出珊瑚\n\n");
        add("book.pasterdream.染梦游记 其三_第2页", "这里好像会时不时有列车经过，不清楚是否是自己的幻觉\n\n我还在一些遗迹的箱子里翻到了几张好听的唱片\n\n我发现融梦水晶箱的振动次数越多，里面的宝藏也相对越好\n\n有些的教堂显得与众不同，建筑的一半像是被什么侵入了一样");
        add("book.pasterdream.染梦教堂 其一_第1页", "染梦教堂 其一\n记录给自己与后来者\n\n我在这个所谓的“世界”里，竟然找到一座悬浮在天上的巨大建筑。 我确定我没有看错！如果未来的你也能看到这本书的话……\n\n我潜意识的认为我正处于一场梦境之中，但这观感的一切却又如此真实。\n\n当我爬上这座大建筑时，这");
        add("book.pasterdream.染梦教堂 其一_第2页", "看起来应该是一座教堂？ 但里面却空无一人（不过也不会有人住在天上吧）\n\n蜡烛还在燃烧，仿佛永不熄灭。 阳光透过教堂正对门的玻璃，充盈教堂内的一切。\n\n在教堂的祭祀台之上有一块正在浮动着的美丽水晶，它在向四周发出光芒……（当时我盯了它很久）");
        add("book.pasterdream.染梦教堂 其一_第3页", "我用手靠近这块水晶，它突然好像感应到了我的存在，水晶紧贴闭合落到了地上。（这种好东西我当然是要拿走了，但也许你来的时候可能会再生？也许吧……）\n\n我把这块水晶捧在手心里，它好像在对我说话……是别的灵魂发自内心的祈愿。\n\n我面向教堂背后的大窗，闭眼许下了自己的愿望……");
        add("book.pasterdream.染梦教堂 其一_第4页", "偶对了还要再写一句，我要把这本书留在这个地方！\n\n至于为什么嘛……想让自己的故事永远留在这个世界上而已啦~\n\nBy：琴雨梦");
        add("book.pasterdream.染梦教堂 其二_第1页", "就在前天，琴雨梦突然告诉了我一个秘密，她说她进到了一个类似梦境的地方，还反复强调这是真实存在的？\n\n我起初并不相信她的话，但是她一直坚持要我跟随她去那个神奇的地方冒险，一起去那个什么所谓的教堂许愿。\n我拒绝了她好几次，但最终还是决定跟随她一起去看看她口中的世界和那座神奇的教堂到底是什么样的。");
        add("book.pasterdream.染梦教堂 其二_第2页", "当我穿过了那个令人震惊的裂隙，看到了眼前的景色后，我还掐了下我的胳膊……这一切好像还真是真的？\n\n我跟随着她来到那座教堂，蓝色的灵魂灯笼和高耸的塔楼，尖刺风格的西式建筑，很难想象这个地方为什么会有人的痕迹。\n\n我决定登上承载这座教堂的浮空岛屿去一探究竟。");
        add("book.pasterdream.染梦教堂 其二_第3页", "这座教堂里面漂浮着点燃着的蜡烛，座椅旁摆放着闪着光的灯笼，这使得这座教堂更加充满了神秘感与不真实感，我不确定这些是否有意义，但我决定将它们记录下来。\n\n我在教堂里漫步了许久，感受着这里的氛围。这里充满了神秘感和奇妙的气息。我无法解释为什么会有这种感觉，但我知道这里有着某种神奇的力量。");
        add("book.pasterdream.染梦教堂 其二_第4页", "我牵着她的手探索教堂的各个角落，突然她“哎呦”一声，“你牵着我撞墙干嘛！”，然后她突然停下来，诧异的看着我。\n\n“你……你为什么在这个墙里面？ 你还好吗？”，这里哪有什么墙？我一时没有理解她所说的什么。\n\n");
        add("book.pasterdream.染梦教堂 其二_第5页", "她突然开始拽着我沿着墙转圈，突然我也不知道撞到了什么东西，这次……是她站在墙里……\n\n她突然非常细致的向我描述这个教堂的模样，她所说的讲堂没有什么灯笼，也不是巨大的落地窗。\n\n我们互相讨论了许久，“难道我们看到的它是不一样的？而且不仅仅是视觉上？”她这么和我说。");
        add("book.pasterdream.染梦教堂 其二_第6页", "而当我看向教堂巨大落地窗下祷告桌上悬浮的那一颗神秘水晶，不知道为什么，我感觉是起因与它。\n\n琴雨梦非常熟练地轻抚水晶，然后这颗水晶就自然的跟随着她的手心漂浮。\n\n“琴雨梦……”，“嗯？什么事？”，“啊没什么……”。");
        add("book.pasterdream.染梦教堂 其二_第7页", "我决定把我在这里的所有经历写成一本书，留在教堂里供以后来到这个地方的人。\n\n这样，当我的书被发现时，也许……\n\nBy 夜岚");
        add("book.pasterdream.染梦教堂 其三_第1页", "“这里……是否有点太过于美好了? 伊诺”\n\n自从进入这里不久后，我突然萌生出这样的想法，伊诺说我想太多了，确实，这里没有怪物，处处充满了生机和活力。\n\n但我尝试了一下占卜，三次的结果各不相同，也就是说我所看到的景象并非是真正的景象。");
        add("book.pasterdream.染梦教堂 其三_第2页", "“有光的地方就会有黑暗，光越强，黑暗便越浓厚”\n\n我在梦境不停的探索了半年之后，直到我发现了这个……半边染黑的教堂。\n\n这突兀的黑色，出现在了这完全不应该出现的地方，我努力抑制住颤抖的身体，跨进了这座教堂。\n\nBy 卡莱");
        add("book.pasterdream.染梦水晶球_第1页", "在我小时候也曾幻想过……住在一个属于自己的小天地玻璃球里！\n\n有一个属于自己的小生态超酷的哎，再被包裹起来的话那就再好不过了~\n\n反而我自己缺不怎么喜欢那些特别大的空旷房子，比较喜欢一份属于自己的小世界。");
        add("book.pasterdream.染梦水晶球_第2页", "就这样躺在这里面，被云朵衬托着，透过粉红色的玻璃看向透过云彩的太阳。\n\n嗯……嗯~ 就这样……睡一觉吧……\n\n祝你好梦\n\nBy 琴雨梦");
        add("book.pasterdream.祈愿树_第1页", "这是一棵祈愿树！\n\n嘛……至于为什么我说它是祈愿树……其实我也不清楚。\n\n就像来到这个地方，我好像本就知道该如何称呼这里的一草一木一样。\n\n我能叫出它们的名字，只需要遵从我的内心，即使这本就没有任何的正确答案。");
        add("book.pasterdream.祈愿树_第2页", "现在，除了以往生日时我会许下的愿望……我现在还想知道关于这个梦境的真相。\n\n但好像维独这一点，这棵树没有回应，我也感觉不到。\n\n如果后来的你有答案的话……请续写这份笔记。\n\nBy 琴雨梦");
        add("book.pasterdream.温暖的“寒风”_第1页", "冰冷还是温暖？\n这个漂亮的小亭子的作用似乎并不是为了避暑。\n\n在这里的气温一直很舒适，就算在冻洋也只是周围的冰川看起来觉得“冷”而已。\n\n因为那些冰川下面竟然生长着热带的珊瑚，还会有可爱的海豚。\n\n嗯……这也许无法用物理解释？\n还是某种地理奇观？");
        add("book.pasterdream.温暖的“寒风”_第2页", "这些亭子的颜色也有区别，在温带的棚顶会是粉色，寒带的则是蓝色。\n（蛮合乎地域风情~）\n\n温带的地下和寒带的也有所不同，还会生成不同的水晶构造，或许这些水晶会对我们有用……\n\nby 琴雨梦");
        add("book.pasterdream.粉顶蘑菇屋_第1页", "这是我第二次来到这个地方，距离上一次来到这个梦境已经过去十几天的时间。\n\n在我回到清醒的世界的时候，我把这离奇的经过告诉了她。不过很显然她不可能相信，甚至以为我吃错药了？\n\n然后我就拽着她的胳膊强行把她拽到了这里，刚开始她也是一脸惊讶……不过她的适应速度还是一如既往的快。");
        add("book.pasterdream.粉顶蘑菇屋_第2页", "这次我们走了许久，发现了一个生态群系截然不同的地方。\n\n蘑菇 蘑菇 还是蘑菇，粉色的蘑菇。\n\n“这么巨大的蘑菇甚至可以当一座房子！”\n\n然后……我们的面前就真的出现了一座巨大的蘑菇房……");
        add("book.pasterdream.粉顶蘑菇屋_第3页", "这很不可思议，我们站在那个精致的蘑菇房子面前呆住了好几分钟。\n\n卧室 厨房 办公桌 储物箱等等一应俱全，这绝对不可能是大自然的鬼斧神工。\n\n最为奇怪的是这栋房子还是凭空出现？\n\n");
        add("book.pasterdream.粉顶蘑菇屋_第4页", "“因为是做梦嘛，这些都属于正常现象？的啦 哈……哈哈……” 我这样调侃着。\n\n我也感觉自己竟然会这样奇怪的接受这个事实……大脑过载了也就干脆不去想好了！\n\n之后就是探寻这附近的生态环境，然后在这个蘑菇屋里过了一夜。\n\n还是一样，我会把这本书留在这里。");
        add("book.pasterdream.粉顶蘑菇屋_第5页", "如果后来的你发现了，请不要把这个蘑菇房子吃了！我以后还会回来玩呢，也许？\n\nBy: 琴雨梦");
        add("book.pasterdream.融梦涌泉井_第1页", "这都被你看到啦？那就先从头说起吧。\n\n在我第一次散步来到这里的时候，这里的植被生长状况与其他地方留有不同。\n\n在比较小的一块地方有许多种不同的植被，而且植被的密度也是相当的高。\n\n和其他地方相对比的话确实比较可疑，我便低下头来研究这边的土质。");
        add("book.pasterdream.融梦涌泉井_第2页", "从表层看起来并无什么差别，但越向下挖会发现，捧一捧土在手里，会有些许发光的细小星星点从指缝里流下去。\n\n然后就当然是去摇人来了，我回家叫上了夜岚，带了两把趁手的铲子和她珍藏的钛金镐。\n\n随着我们向下挖掘，逐渐能在土壤里发现许多细小的光点。");
        add("book.pasterdream.融梦涌泉井_第3页", "我们搭好梯子爬下来，有一股发光的泉水在喷涌，在一个植被茂盛的洞穴里，也许这个发光的泉水就是这些地下植被的太阳。\n\n不过按照科学来讲不可能存在无限能源的东西，我们用手头的材料修了这口“井”，我带了一瓶泉水回到了家，希望我的研究能够顺利。\n\n");
        add("book.pasterdream.融梦涌泉井_第4页", "至于剩下的这些，就交给后来的你了吧。\n\n（取水不忘挖井人，记得感谢我~哎嘿嘿）\n\nBy 琴雨梦");
        add("book.pasterdream.浮空岛日记_第1页", "你说，这些浮在天空上的建筑和岛屿 是怎么产生的呢？\n\n是大自然的鬼斧神工？还是有比我们更先来到这里的人呢……\n\n那这些石头泥土也不应该飞起来啊，自然怎么能创造出人为的痕迹，而人类又怎么能脱离现实的构造这一切。\n\n");
        add("book.pasterdream.浮空岛日记_第2页", "哎呀，一去认真想这些就会让我长这么大构建的世界观全部崩塌。\n\n不过也没必要去纠结这些就是啦，也许和我的直觉想的一样？这一切只是一场梦而已。\n\n想象可是无边无际的，让这座岛屿开口说话都可以！你说对吧~");
        add("book.pasterdream.浮空岛日记_第3页", "但总会有一天，我要彻底了解这一切……\n\n让这趟旅程成为我此生无法忘却的回忆。\n\nBy 琴雨梦");
        add("book.pasterdream.落叶归根 裂荚归冠_第1页", "蓬勃生长的大树，枝叶作为你的孩子，在凋零时会落在你的根旁\n\n其他植物在诞生之初便会抛弃自己的种荚，抛弃它们母亲留给他们最后的躯壳\n\n而你，用自己最顶端的枝叶把种荚顶上高空\n\n用根系和枝叶给予它营养，让它享受最顶端的光芒，笼罩这个世界最顶端的光芒");
        add("book.pasterdream.落叶归根 裂荚归冠_第2页", "即使种荚早已完成它的使命，但却将这些养分用于构建自己的梦想\n\n我也将自己的祈愿给予你  作为初次的见面礼\n\n\nBy 琴雨梦");
        add("book.pasterdream.梦境漂泊_第1页", "梦境漂泊\n\n在梦境的海洋，我漂泊无依\n\n像是孤独的旅人，寻觅着未知的奇迹。\n\n星空作伴，大地为席\n\n在这安眠之境，我与梦共舞\n\n脚下是迷雾，前方是未知\n\n");
        add("book.pasterdream.梦境漂泊_第2页", "我用心感受，每一段旅程的韵律。\n\n风中有歌声，雨中有故事\n\n每一个瞬间，都是梦境的奇迹。\n\n我是漂泊的旅人，无畏也无惧\n\n在梦境的深处，找寻生命的真谛。");
        add("book.pasterdream.梦境漂泊_第3页", "只为\n\n在这无尽的旅途，将我成为自己的传奇。\n\n\nBy 琴雨梦");
        add("book.pasterdream.气泡生态球_第1页", "正当我划着木舟横渡海洋，寻找漂浮在空中的那些遗迹时，休息的空当间我四下张望，偶然发现了这个神奇的球体。\n这个球体漂浮在冰冷的海水中，透明的薄膜后依稀可见游鱼的身影。我潜入水中，小心翼翼地伸出手，试图触摸这层薄膜，却在感受到微弱的阻力后直接穿了过去。\n令人难以置信的是，这个球体内十分温暖，与刚刚把我浸了个透心凉的冻洋海水形");
        add("book.pasterdream.气泡生态球_第2页", "成了鲜明的对比。蹲下伸手穿过厚厚的云块摸索，果然底下的海水也很暖和。这里的热带鱼不是什么标本，刚刚在船上见到的鲜艳颜色也并非是我被冻得神智不清产生的错觉。\n仔细确认一下这里的内部环境，我不由得回忆起了曾经见过的生态球。这个奇妙的气泡球到底是由超越人智的存在所建造，还是这个不可思议的世界自然形成的？\n我不得而知。");
        add("book.pasterdream.气泡生态球_第3页", "但至少这里缓慢游动的小鱼和这个世界的其他生物一样对我没有什么敌意，我可以在游回我的船上之前再坐在这里休息片刻。\n这么想着的我随意地拿木棍轻轻戳了戳边上的气泡壁，气泡壁表面却泛起了剧烈的波浪，险些崩裂，让我心悸了好一阵。果然下次还是小心为妙，这种脆弱的泡泡大概只能在平静的冻洋里存在，稍受戳刺就会整个消失。\n我在笔记空出的标题上写下");
        add("book.pasterdream.气泡生态球_第4页", "“气泡生态球”的名字。毕竟它就像小型的生态球一样美丽且易碎，还是少惊扰为好。");
        add("book.pasterdream.染梦实验室_第1页", "一栋残破的建筑，在这梦境之中发现了前人留下的痕迹。\n\n不止我一人发现了这个奇怪又充满粉色的地方，我大声呼喊却没人回应，这里已经人走楼空。\n\n昏暗的灯光笼罩着遗迹内部的空间，这里的中间摆放了一台梯形的未知仪器。");
        add("book.pasterdream.染梦实验室_第2页", "我确信这个地方是一位更早到这里的前辈的实验室，而这中心摆放的是他最终的心血。\n\n令人遗憾的是我没能发现前辈匆忙离开这里的原因。\n\n现在,我应该延续他的研究，带着这个损坏的仪器。\n\nBy: 彗星");
        add("book.pasterdream.来往于梦_第1页", "致后来者：\n\n这份文字记录了我在这里的所见所闻和一些推测，我不知道这个世界究竟是怎样的。\n但（被划去的文字）“奇迹”，我只能用这样一个词语来形容眼前的世界。\n\n无处不在的粉色，永明的天空，黑暗中也不会滋生令人厌恶的邪恶，如梦境一般，不，或许它就是梦境");
        add("book.pasterdream.来往于梦_第2页", "虽说在唯物主义教育下长大，可面对这幅完全无法以现有知识解释的景象，我不由自主地发出了疑问：\n\n这世界上，会不会真的有什么神明一类的存在。（这样的神明又是唯心的“神”，还是更高级的“存在”）\n\n不过，这里也存在不少疑点，任何事物都具有相对性。");
        add("book.pasterdream.来往于梦_第3页", "既然有如此美好的世界，那有没有一个与之截然相反的地方；而且，这个世界无处不有着一种古怪的虚幻感，明明一切都那么真实却处处有种疏离感（大概类似于清明梦？）\n\n这一奇迹究竟由谁创造，又由谁维持（监管？）\n\n§m>大片被划去的文字<");
        add("book.pasterdream.来往于梦_第4页", "或许有人曾在此停留（定居？），毕竟有烟熏炉、花盆、书架这些有着生活气息的物件出现。\n\n不过屋主大概已经离开很久了（奇怪的是物品大多崭新如初，窗台上的花甚至还活着）\n\n至于这方世界，暂且称其为“梦境”");
        add("book.pasterdream.来往于梦_第5页", "更多结论仍需进一步的探索才能验明，或许我需要一种更稳定的方式来往于现实和“梦境”间。\n\nBy 流华");
        add("book.pasterdream.染梦世界树_第1页", "偶然远眺风景时，我在视野的尽头发现了这棵参天巨树。走到树底仰望，树干高耸入云，甚至难以望见枝叶。\n\n挖掘根部周围的泥土，可以发现其根茎延伸不算很长，似乎难以解释其异常的高度\n\n蜿蜒的树干形成了一条天然的阶梯，但有些地方仍要自行攀爬才能登上。爬到枝干的顶端后，能看到其内部存在一个小空洞。");
        add("book.pasterdream.染梦世界树_第2页", "闪烁着光芒的白色涌泉从侧面的树干中流出，无论哪里都显得尤为反常——虽然比起这个世界本身，这点景象已经不足以使我感到惊奇。\n\n回到树下后，我开始思考这棵树得以形成和正常生长的原因。对此，我做出了某种猜想：\n\n这个世界属于某种梦境，而其大气中存在的梦境能量的分布是不均匀的。");
        add("book.pasterdream.染梦世界树_第3页", "就像大气现象导致天候变化一样，这种融于梦境大气中的能量——融梦能量的分布应该也是不均匀的。\n\n融梦能量沉积较多的区域，能量沉积下来化作了实体，形成了大陆、空岛、树木等这个世界的一切。而那些融梦能量小范围大量聚集的结果，就是融梦水晶箱——这也解释了为什么打开箱子时会有融梦能量逸散而出。\n");
        add("book.pasterdream.染梦世界树_第4页", "照这个理论进行推论，在这个梦境世界的中心——融梦能量最为富集的地方，理应会形成一种体积巨大的结构；而丰富的融梦能量会化为大量的融梦水晶箱积蓄其中。\n\n想到这里，我回头看向了参天巨木所在的方向。它有可能正是这个梦境世界的世界树，融梦能量的富集场所，有着大量融梦水晶箱的梦幻之地。");
        add("book.pasterdream.染梦世界树_第5页", "我理应再次登上这棵树，对其内部结构一探究竟。之前的一无所获一定是我遗漏了什么……\n\n\nBy 极星");
        add("book.pasterdream.代达罗斯之翼与浮空岛_第1页", "代达罗斯之翼与浮空岛\n\n在我从那颗参天大树中悻然离开后不久，千夜追上了我，打断了我重新探索的计划\n\n“看到那些悬浮在半空的岛了吗？我想上去看看那里有没有什么宝藏。”我向千夜提议\n\n没想到千夜直接给我泼了桶冷水，“我看你是失了智。我们又不会飞，怎么上去呢？”");
        add("book.pasterdream.代达罗斯之翼与浮空岛_第2页", "“关于这点，我有个大胆的想法……”\n\n在千夜难以置信的目光中，我拿出了之前路上捡到的那些粉红色的鸡掉落的羽毛。之后，我把之前捡到的蜡烛重新熔成蜡，用这些蜡把羽毛粘在了一起，费了不少力做出了两对羽翼。”\n\n“所以你是想当伊卡洛斯。”");
        add("book.pasterdream.代达罗斯之翼与浮空岛_第3页", "“不，我觉得我会是代达罗斯。毕竟这里的太阳可不会融化这些蜡。而且不试试怎么知道呢？毕竟……”\n\n事情超乎寻常的顺利——虽然按照常理来说，人是没法用这种羽翼飞翔的；但不知为何，这里的风像是托着羽翼般，使我们能毫不费力地飞行。我们很轻松地就飞到了我之前只能抬头仰望的浮空岛上。");
        add("book.pasterdream.代达罗斯之翼与浮空岛_第4页", "抵达岛上后，千夜直接冲进了那间小屋中。我也紧随其后，在这里找了个地儿坐下来，和她交谈起来。\n\n“话说回来，这个世界也太超乎常理了吧”千夜把那对羽翼卸了下来，开始观察它有没有散架。\n\n“所以我说了，这个世界应该是属于某种梦境或者幻境吧");
        add("book.pasterdream.代达罗斯之翼与浮空岛_第5页", "毕竟我完全搞不懂这种岛屿是怎么安然无恙地悬浮在空中，在我们踩上去后又能纹丝不动的。”\n\n“这个房子也是，虽然一看就像是人为制造的，但根本没有人类生活过的迹象。另外，我还是无法理解这玩意凭什么能运作。”千夜抖了抖手上的羽翼说。\n\n“别较真了，梦里啥都有可能嘛。”");
        add("book.pasterdream.代达罗斯之翼与浮空岛_第6页", "By 极星");
        add("book.pasterdream.探求秘辛_第1页", "为了收集一些必要的资源，我在长途跋涉后找到了一片沙漠。\n鉴于我要寻找的资源相当罕见，可能不得不在此停留一段时间，我设法找到了位于沙漠边缘的一座村庄，并建造了这座供我居住的小屋。\n每天日出时出门探索，日落前回到这座临时居所中；晚上或是刮起沙暴无法出门的时候，则和村中的村民攀谈以打发时间——这就是我在这片沙漠的日常。");
        add("book.pasterdream.探求秘辛_第2页", "转眼间半年过去了，白天的探索没有任何进展，但我和村民间的关系却日渐熟络起来。\n大人们对我在夜晚保护他们不受怪物侵扰的行动感激不尽，孩童们则醉心于我分享的游历各方时的冒险故事——渐渐的，村民们开始向我透露一下从未给其他旅者讲述过的“秘辛”：\n“我们村的铁匠几乎从不出门，所以你应该也没怎么见过他。据说他曾是某个国家的");
        add("book.pasterdream.探求秘辛_第3页", "御用工匠，他的家族专门为王室锻造各式各样的精兵利器；但在王国毁灭后，他的家族就此没落，最后流浪到我们这里定居了。他好像还不太能接受自己的处境，把工坊造的离我们村子有点远，我们平时也跟他交往不深，只有工作层面的交流……但如果是你的话，应该能和他打好关系吧……”\n村民们似乎想让我去开导孤僻的没落锻造贵族（虽然我觉得他们只是指望在跟那位");
        add("book.pasterdream.探求秘辛_第4页", "打好关系后能用更便宜的价格修理工具罢了）。我带着我珍藏多年的陈酿，造访了铁匠的工坊。\n……\n虽然经历了许多波折，但我们最终成为了挚友。在一次对饮中，我向年事已高的他表示，希望他家族的精湛锻造技术能流传下去；虽然我已经在与他的相处中对他的锻造技法有所了解，但我无论如何也无法像他那样锻造出能力优越的装备。");
        add("book.pasterdream.探求秘辛_第5页", "他在长时间的沉思后，掏出纸笔，为我绘制了一张设计图，并告诉我：只有严格按照他的工坊的布局，才能最大程度地将大气中的某种……物质？引导并汇聚起来，从而锻造出超凡而新颖的工具。折服于他的慷慨与信任，我将我携带的几乎所有值钱的物件全部留下作为谢礼，并带着这份设计图离开了此处。\n不知不觉，好像已经在这片沙漠停留太久了啊……");
        add("book.pasterdream.探求秘辛_第6页", "是时候踏上新的旅途了——等我下一次停留时，就试着按照这份设计图来建造一座工坊吧。");
        add("book.pasterdream.研究笔记-黑金属_第1页", "要这段研究的起因，得归溯于是我在这片漆黑的梦境发现的一些古怪的金属。\n就在那些倒挂的灯笼，遗迹，或者是一些陶罐宝盒里。\n\n质地看起来就像铁一样，不过锈迹却不是那种褐色的层皮，而是很多黑色的小洞。\n但是用一般的熔炉去熔炼它不会有任何的反应，我索性把它丢进了岩浆，当然是不出意外的直接汽化了。\n\n");
        add("book.pasterdream.研究笔记-黑金属_第2页", "我和夜岚为了研究这个金属，就在这附近去找了一个破旧的梯形房子。\n\n但当一次偶然间的巧合，二楼渗下低落的流体阴影滴进了装有这些金属的罐子，然后这些阴影好像有意识一样填补进了这些锈蚀的洞里。\n\n“这些还不够”，“看来这些金属可能只是一种载体，真正缺少的是哪些影子”");
        add("book.pasterdream.研究笔记-黑金属_第3页", "随着不断地研究，“高温，流动的阴影，以及那种影子怪物的身体”。\n\n我们从这里醒来，带着一些材料设备再一次躺在了影灯之下的床上……\n\n随着机器的轰鸣声，融合，熔化，凝结……最终一块黑色的金属应声落在了地上……");
        add("book.pasterdream.灯影游记 其二_第1页", "我很好奇这些真菌是怎么长在这个地方的？\n\n这里的天空没有光，没有熟悉的太阳，没有一种可靠的能量来源。\n\n但这些真菌缺能把根扎进这些黑色的石头里，长成比人还大的蘑菇树，甚至还有可以发光的果实。\n\n\n\n");
        add("book.pasterdream.灯影游记 其二_第2页", "同时还孕育了一些可能是本地的小动物？这些甲虫以这里的菌索为食，成群结队的在这个地方生活。\n\n面对黑暗的它们，长出了白色的眼睛，也许这是能让它们看清黑暗的原因。\n\n这些生命组合起来所谓的“生态系统”……只能说完全不能用现代科学去解释。");
        add("book.pasterdream.灯影游记 其二_第3页", "不过好像从那个染上粉色的世界到这个漆黑且遍地都是怪物的地方早就不是所谓科学能解释的了，完全就是主观构想出来的虚幻产物。\n\n害，我也不是做科研的人。不过嘛，这些蘑菇……会不会好吃？\n\n我觉得我应该去研究一些食谱（还有去找一个试验品！）");
        add("book.pasterdream.黑暗之地_第1页", "不不不，这里……  我很难看清这里的一切，我感觉黑色的迷雾就在我的眼睛上！\n\n“夜岚！你在哪,听得见吗？”\n\n这要说到前几天，她在那个粉红色的梦境里收集草药，看到了一个被黑色侵染了一半的教堂……\n相信在看这本书的你们也经历过了，她也领着我到了这里。");
        add("book.pasterdream.黑暗之地_第2页", "“我先带上装备去看看那个鬼影灯，你在这等我一会，如果那边没问题我在叫你过来” “嗯”\n\n然后就在她触摸影灯的瞬间，感觉有超多黑色的迷雾漫了过来，然后我什么都看不到了……\n\n直到迷雾散去……她以不在灯的附近。");
        add("book.pasterdream.黑暗之地_第3页", "所以我肯定是跑过去摸影灯了啊，然后就成了现在这个鬼样子。\n\n“喂！能听到我说话吗！你……在……啊啊啊啊……这什……唔唔！（放开我！）” “嘘！别说话！”\n\n“是我（很小声）” “你干什么！很痛的，我感觉我从地上摔下来了！”");
        add("book.pasterdream.黑暗之地_第4页", "“你没看见外面那堆鬼东西吗？ 想活命就小心点” “我寻思我也看不见啊（小声嘀咕）”\n\n“这里是我盖的庇护所，害 其实是借别人的坟用用” “什?!……” “嘘！” “唔……”\n\n“话说你竟然会跟过来，我也没给你发信号” “这不担心嘛，就接着跟过来了”");
        add("book.pasterdream.黑暗之地_第5页", "“接着？已经过去3天了差不多”“啊？”\n\n然后……她向我讲述了在这里的故事……包括这个“坟头”\n\n“这样啊……” 不过想了想……最后决定先不记录这些。\n\n很多模糊的东西……我需要去认真的求证一下。");
        add("book.pasterdream.黑暗之地_第6页", "（因为……在蜡烛的照射下……我看不到她的影子……）\n\nBy 琴雨梦");
        add("book.pasterdream.阴影小木屋_第1页", "经过长时间的探索和比对，我对这个黑暗的世界的各环境做了大致的记录。\n\n这个世界的绝大多数地域都十分危险。\n\n被浓厚阴影覆盖的山地，流淌与凝结的阴影不断催生着可怖的、仅仅望见就会失神的怪物；\n\n");
        add("book.pasterdream.阴影小木屋_第2页", "堆满遗骨和断壁残垣的平原，无尽的怨魂发出凄厉的嚎叫，完全无法久留；\n\n唯独这里，这片长满了真菌“树”的“森林”是相当安全的。\n\n真菌的“树叶”上生长着数个发光体，在这个漆黑的世界里，这样的光芒似乎能驱散暗影，抑制阴影生物的产生。");
        add("book.pasterdream.阴影小木屋_第3页", "这里的原住民是一种温顺的甲虫，只要不向其发起攻击，就能相安无事。\n\n在这片森林中漫步时，我偶然发现了一座房子。\n\n有趣的是，这间小屋的墙壁似乎是由真菌树的菌柄做成的。\n\n");
        add("book.pasterdream.阴影小木屋_第4页", "我试着将菌柄表面附着的一层阴影剥离开后，发现其外表与房屋的墙壁别无二致——是一种类似于……去皮原木的材质？\n\n这间房屋似乎已经被废置很久了，人的生活痕迹只剩下了寥寥数片地毯，连原住民的甲虫都在这间小屋里安家了，我不得不赶走它们才能细致观察房屋内部。");
        add("book.pasterdream.阴影小木屋_第5页", "就在我检查房屋的地板时，我发现了数片附着在地板上的不自然的阴影。\n\n我站在远处，用一只脚轻踩这片阴影。\n\n阴影底下赫然伸出一只由阴影构成的手，抓住了我的脚，试图把我拉进地下。我拼命挣扎，终于把脚从暗影之手中拔了出来。");
        add("book.pasterdream.阴影小木屋_第6页", "在我试图清扫掉另一片阴影时，它在消尽前改变了形状，变成了我在阴影覆盖的山地见到的那种手型怪物，我费了一番功夫才将其斩碎。\n\n我有预感，我会在其他地方再次见到这种“陷阱”……\n\n\n\nBy: 极星");
        add("book.pasterdream.阴影地下工作室_第1页", "虽然这片森林相对安全，但为了完全杜绝阴影生物的打扰，我决定在地下修建一个工作场所。\n得益于从主世界带来的部分物资，我至少能在卧室里建造一个能冲澡的小房间——毕竟在大片的阴影中游过泳后总会想冲个身子。\n我把这个世界各处能找的植物中的大部分栽进了花坛里。虽然多少有点怪异，但观赏这些植物总能略微放松一下身心。\n");
        add("book.pasterdream.阴影地下工作室_第2页", "在这些灰黑色的植物中，一种被我称作“阴影蘑菇”的植物尤为特殊——与其他植物不同，这种蘑菇似乎有着和树苗类似的性质：只要有充足的生长空间，它就能长成森林中随处可见的那种菌木。看来这片森林的形成就与这种蘑菇息息相关了。\n不过神奇的是，这种蘑菇的生长必须要有充足的空间。\n之前我把它种在花坛里的时候，它突然疯长起来，把我的花坛弄得一塌糊涂。\n");
        add("book.pasterdream.阴影地下工作室_第3页", "为了防止这种情况再次发生，我将其移出了花坛，并限制了它的生长空间。（旁边那棵已经长好的菌木则被我留了下来，供我继续研究）\n在不断的捣鼓这个世界的某些材料后，我总算是复现了我来到这个世界所用的那张黑色的长床。看样子，只要在上面躺下就能让我回到原来的世界吧。\n但这个世界中仍有许多未知等着我去探索；在将这一切究明之前，我不打算轻易回\n");
        add("book.pasterdream.阴影地下工作室_第4页", "到主世界。\n啊，好像有一只甲虫爬进来了。虽然这种甲虫并没有什么攻击性，但我还是不太喜欢有生物打扰，该去赶走它了。");
        add("book.pasterdream.>被阴影浸染的字迹潦草的笔记<_第1页", "难以置信，我竟然能从那种恐怖的生物的手中逃出来。\n那是一对掌心长者一只白色眼睛的黑色大手；仅仅是与其对视，就让我浑身战栗，根本无法涌起与其战斗的欲望。\n即便如此，我也强行鼓起勇气与其对峙，却发现它可怕的力量远超我的想象。\n仅仅是对其做出最轻微的攻击，都会引起其强烈的反击。\n");
        add("book.pasterdream.>被阴影浸染的字迹潦草的笔记<_第2页", "由于战斗时实在过于慌张，我甚至没有分清楚我究竟攻击的是哪只手。\n然而，我清楚地记得，攻击其中一只手会让其长出一根尖刺，并使其疯狂的挥动那根尖刺；\n而攻击另一只手会让其释放出一座看起来蕴含了极大能量的尖塔。\n在见到这种可怕的反击后，我立即仓皇逃窜，逃到最后连我也忘记了自己是如何逃离的。\n");
        add("book.pasterdream.>被阴影浸染的字迹潦草的笔记<_第3页", "后来者啊，希望我这丢人的经历能为你的探索做出一些贡献。\n除非你有能足以踏遍这个阴森可怕的世界而不受任何威胁的力量，否则请你千万别前往那“眼睛”的所在之处。");
        add("book.pasterdream.关于黑暗之手的随笔_第1页", "在对这个世界所有群系的探索大致结束后，我对这个世界的几乎所有结构都有了相当程度上的了解……\n……除了那被四根“手指”包裹的“眼睛”。\n那中心发光的传送门似乎通向一个结构简单、但并不安全的空间。\n出于保险起见，我设法将一个装有图像传输装置的坚固机器送进了这个传送门，让它代替我进行勘察。\n");
        add("book.pasterdream.关于黑暗之手的随笔_第2页", "穿过传送门后，它缓缓落在了一个“竞技场”的中心。\n图像开始变得模糊不清起来；地面大幅震动，随即两只黑色的巨手从空气中浮现。\n那两只手在发现我投入传送门的这个“异物”后，立即一前一后地向它发起了猛攻。\n视野中，一只手突然冲撞了过来，将机器掀了个底朝天；随机在一阵黑暗与爆风中，机器的视野彻底暗转并失去了与我的联系。\n");
        add("book.pasterdream.关于黑暗之手的随笔_第3页", "不行，这样的话变数还是太大了——仅凭这点信息的话没有任何胜算。\n虽然如此，我还是姑且留下这份笔记。虽然几乎没有什么有价值的信息，但应该还是能对给后来者起到一些作用的。\n");
        add("book.pasterdream.与黑色双手的决战和败北_第1页", "我写下这张笔记，以警示那些试图挑战它的旅者：「它」远比想象中的更为强大。\n关于那个闪光的传送门彼端的世界究竟为何，探索灯影的其他寻梦者们和我的好友留下的笔记给了我答案：门后是一个闭锁的小型世界，里面有形似一双手的恐怖阴影生物。\n为了战胜它，我用粉红梦境中能获得的最强韧的金属制作了盔甲和武器，并做好了一切我认为能做的准备后，");
        add("book.pasterdream.与黑色双手的决战和败北_第2页", "跳入了传送门。\n然而，即使我认为我已经做好了充足的准备，这场战斗任仍然艰苦至极。\n无穷无尽的不知从何处涌出的暗影怪物、黑色双手的猛烈进攻无时无刻不在摧残着我的精神、意志和体力。\n即便如此，我也尽我所能地试图对他发动攻击，而换来的则是更为强烈的反击——不管怎么说，我还是认为我重创了它。\n");
        add("book.pasterdream.与黑色双手的决战和败北_第3页", "就在我认为这样下去说不定有胜算的时候，可怕的事情发生了。\n一瞬间我的视野陷入了黑暗，一片漆黑之中好似无穷无尽的阴影生物蠕动而出，而我的攻击甚至无法穿透围绕那双手的厚厚一层阴影。\n被怪物包围，药水用尽、身受重创的我，在脑海中强烈祈求着这只是一场梦，拿起苍白骨针猛的往自己手臂上扎去。\n");
        add("book.pasterdream.与黑色双手的决战和败北_第4页", "一阵刺痛之后，我的视野被强光夺去。眨眼间，我已身处熟悉的床边；但满身的冷汗、布满裂纹的盔甲和空空如也的药水瓶告诉我，刚才的经历并不是简单的一场梦。\n果然，要想击败这恐怖的生物，需要能够抑制阴影，或是能融入阴影、从内部破坏它的武器。\n果然是我还遗漏了什么吗……或许，等待其他援助者前来\n，和他们一同面对它才是更");
        add("book.pasterdream.与黑色双手的决战和败北_第5页", "好的选择。\n在那之前，我得先找到更为强大的武器……");
        add("book.pasterdream.破风的骑士_第1页", "古希腊风格建筑的残垣断壁，围绕成一个圆环的神庙，在这中心供奉着一个并不起眼的祭坛。\n\n是用来求雨？还是期望能顺应风的方向？还是供奉自己的守护神？\n\n我靠近处于中心的那个半砖状祭坛蹲下，发现在祭坛中间留有一个黑色的洞，里面竖放着一张圈起的纸条。");
        add("book.pasterdream.破风的骑士_第2页", "上面画着一些潦草的图案，还有数字标号的顺序。一块蓝色的水晶，还有3个类似金属制成的盔甲。\n\n以及这张纸最下面的一行写着\n\n“破风的骑士”将驱逐其守护之物以外的一切……\n\n\nBy 琴雨梦");
        add("book.pasterdream.清晨的新风_第1页", "这是新的一天的开始，也是新的风向的到来。\n\n伴随着风铃的声音，飘落的羽毛，以及从东方升起的阳光。\n\n风是属于这里的恩赐，顺应风的方向将是我们探索的助力，而逆风将可能使我们寸步难行。\n\n风不仅指引我们旅途的方向，也是一种特殊的钥匙。");
        add("book.pasterdream.清晨的新风_第2页", "风只会在新的方向到来的时候吹拂，无法通过任何方式预言。\n\n如果错过了清晨风的指引，或是在这个梦境之外无法用身体去感受，风向标可以跨越现实与梦来告诉你当今的风向。\n\n以及在这里散落的一些宝藏，将可以改变风对我们的影响。");
        add("book.pasterdream.清晨的新风_第3页", "还有许多风的秘密…… 也许风会在某时某刻向我们揭晓。\n\n\nBy 琴雨梦");

        // 露滴 Tooltip
        add("tooltip.pasterdream.drink_effect", "§7饮用后获得效果:");
        add("tooltip.pasterdream.red_dew.effect", "§7▪ §9瞬间治疗I");
        add("tooltip.pasterdream.blue_dew.effect", "§7▪ §9水下呼吸I （1:00）");

        add("tooltip.pasterdream.melt_dream_coin", "§7右键使用10个以上可合成为融梦星币堆");
        add("tooltip.pasterdream.melt_dream_coin_pile", "§7右键使用可分解为10个融梦星币");
        add("tooltip.pasterdream.melt_dream_coin.value", "§7▪ §6价值面额 : ");

        add("tooltip.pasterdream.pliers.1", "§7▪ §9可以收获作物和植物");
        add("tooltip.pasterdream.pliers.2", "§7▪ §9潜行右键可直接采集帕斯特的植物");
        add("tooltip.pasterdream.pliers.3", "§7▪ §9潜行右键对树叶使用时，大幅提高树苗和果实的掉率");

        // 笔记残页
        add(ModItems.LAMP_SHADOW_BROKEN_NOTE.get(), "灯影之下笔记碎片");
        add(ModItems.LAMP_SHADOW_UNKNOWN_NOTE.get(), "灯影之下未解析的笔记");
        add(ModItems.DYEDREAM_BROKEN_NOTE.get(), "染梦世界笔记碎片");
        add(ModItems.DYEDREAM_UNKNOWN_NOTE.get(), "染梦世界未解析的笔记");
        add(ModItems.PALE_BONENEEDLE.get(), "苍白骨针");
        add(ModItems.ROOTS_PALE_BONENEEDLE.get(), "溯源苍白骨针");
        add("tooltip.pasterdream.broken_note", "§7我们还需要了解更多……");
        add("tooltip.pasterdream.unknown_note.1", "未知内容");
        add("tooltip.pasterdream.unknown_note.2", "§7需要使用§e研究台§7解析笔记");

        // 苍白骨针
        add("tooltip.pasterdream.pale_boneneedle", "§7让你从梦中清醒……");
        add("tooltip.pasterdream.pale_boneneedle.use", "§7左键对其他玩家使用 | 右键对自己使用");
        add("tooltip.pasterdream.roots_pale_boneneedle.1", "§7让你从梦中清醒……并回到标记的位置");
        add("tooltip.pasterdream.roots_pale_boneneedle.2", "§7潜行右键以设置标记点");
        add("tooltip.pasterdream.roots_pale_boneneedle.3", "§7如未设置标记将默认返回重生点");
        add("tooltip.pasterdream.roots_pale_boneneedle.4", "§7左键对其他玩家使用 | 右键对自己使用");
        add("tooltip.pasterdream.roots_pale_boneneedle.5", "§7仅可在主世界记录坐标点");
        add("tooltip.pasterdream.roots_pale_boneneedle.6", "§7单独放入合成栏可清除已记录坐标");
        add("message.pasterdream.roots_pale_boneneedle.waypoint_set", "已记录坐标点");
        add("message.pasterdream.roots_pale_boneneedle.overworld_only", "只能在主世界记录坐标点");

        // 其他道具
        add(ModItems.SAND_OF_TIME.get(), "时之沙");
        add("message.pasterdream.sand_of_time.cooldown", "这个时之沙辛苦工作了一天之后，正在休息，还需要%s秒才能恢复");
        add("tooltip.pasterdream.sand_of_time.1", "§7右键使用以跳跃世界时间更替昼夜");
        add("tooltip.pasterdream.sand_of_time.2", "§7该物品在使用后，会进入%s§7秒的冷却");
        add("tooltip.pasterdream.sand_of_time.3", "§7§o--沙漏将会记得 我们所遗忘的时光");
        add("tooltip.pasterdream.sand_of_time.4", "还剩%s秒冷却");
        add("tooltip.pasterdream.sand_of_time.5", "§a力量已恢复，可以切换昼夜");
        add("tooltip.pasterdream.sand_of_time.6", "§7若融梦水晶箱重置冷却中，使用时会直接跳过该冷却");
        add("message.pasterdream.sand_of_time.reset_cooldown_skipped", "时之沙的力量直接跳过了融梦水晶箱的重置冷却");
        add(ModItems.STORAGE_BAG.get(), "便携储物袋");
        add(ModItems.LARGE_STORAGE_BAG.get(), "大型便携储物袋");
        add(ModItems.DREAM_HARP_OF_WANDERER.get(), "漂泊旅者的染梦竖琴");
        add("message.pasterdream.dream_harp_of_wanderer.no_energy", "融梦能量不足");
        add("tooltip.pasterdream.dream_harp_of_wanderer.line1", "§7演奏后为直径10格内的玩家提供效果（1:00）：");
        add("tooltip.pasterdream.dream_harp_of_wanderer.line2", "§7▪ §9最大生命值+4 且恢复4点生命 移动速度+10%");
        add("tooltip.pasterdream.dream_harp_of_wanderer.line3", "§7▪ §9+4.8 理智光环，并立即恢复5点精神值");
        add("tooltip.pasterdream.dream_harp_of_wanderer.line4", "§7▪ §9冷却时间：30秒");
        add("tooltip.pasterdream.dream_harp_of_wanderer.line5", "§7▪ §4融梦能量消耗：3");
        add("tooltip.pasterdream.storage_bag.tooltip", "§7一个普普通通的袋子，拥有9格储物栏");
        add("tooltip.pasterdream.large_storage_bag.tooltip1", "§7使用末影力量以拓展袋子的储量，拥有25格储物栏");
        add("tooltip.pasterdream.large_storage_bag.tooltip2", "§7shift+右键以捕获部分生物，再次shift+右键以取出（该功能：%s）");
        add("tooltip.pasterdream.large_storage_bag.catch_enabled", "§a启用");
        add("tooltip.pasterdream.large_storage_bag.catch_disabled", "§c禁用");
        add("tooltip.pasterdream.large_storage_bag.tooltip3", "§7内含生物：%s");

        // 自定义稀有度
        add("rarity.pasterdream.common", "普通");
        add("rarity.pasterdream.excellent", "优秀");
        add("rarity.pasterdream.superior", "精良");
        add("rarity.pasterdream.master", "大师");
        add("rarity.pasterdream.ancient", "上古");
        add("rarity.pasterdream.epic", "史诗");
        add("rarity.pasterdream.legendary", "传说");
        add("rarity.pasterdream.miracle", "神迹");
        add("tooltip.pasterdream.quality", "品质: %s %s");

        // 护符
        add(ModItems.EMBRYO_CHARM.get(), "护身符原胚");
        add(ModItems.GOLD_CHARM.get(), "纯金护身符");
        add("tooltip.pasterdream.gold_charm.piglin", "§7▪ §9使猪灵保持中立");
        add(ModItems.ENDEYE_CHARM.get(), "邪眼护身符");
        add("tooltip.pasterdream.endeye_charm.enderman", "§7▪ §9使末影人保持中立");
        add(ModItems.SEA_CHARM.get(), "海波护身符");
        add(ModItems.CARAPAX_CHARM.get(), "龟壳护身符");
        add(ModItems.WORLDTREE_SEEDPOD.get(), "世界树种荚");
        add(ModItems.GARLAND.get(), "花环");
        add(ModItems.WIND_SPIRIT.get(), "风精灵");
        add("attribute.pasterdream.arrow_velocity", "箭矢速度");
        add(ModItems.REST_ICON.get(), "休憩图标");
        add(ModItems.CHEER_UP_ICON.get(), "振奋图标");
        add(ModItems.LETHARGY_ICON.get(), "不振图标");
        add(ModItems.TRANCE_ICON.get(), "恍惚图标");
        add(ModItems.INSANE_ICON.get(), "疯狂图标");
        add(ModItems.CHAOS_ICON.get(), "混乱图标");
        add(ModItems.DREAM_WISH_ICON.get(), "美梦祈愿图标");
        add(ModItems.COOK_ICON.get(), "料理图标");
        add(ModItems.SHADOW_SILENCE_ICON.get(), "暗影沉默图标");
        add(ModItems.BIND_ICON.get(), "束缚图标");
        add(ModItems.BLESSING_OF_CECILIA.get(), "塞西莉亚的加护");
        add("tooltip.pasterdream.blessing_of_cecilia.effect0", "§7▪ §9常驻：强制20%减伤");
        add("tooltip.pasterdream.blessing_of_cecilia.effect1", "§7 受到致命伤害时：");
        add("tooltip.pasterdream.blessing_of_cecilia.effect2", "§7▪ §9获得5秒的伤害免疫");
        add("tooltip.pasterdream.blessing_of_cecilia.effect3", "§7▪ §9并在10秒内获得抗性提升V、生命恢复X、伤害吸收V与速度II");
        add("tooltip.pasterdream.blessing_of_cecilia.lore", "§7§o--我会守护你，直到永远……");
        add(ModItems.FADED_BLESSING_OF_CECILIA.get(), "失色塞西莉亚的加护");
        add("tooltip.pasterdream.faded_blessing_of_cecilia.effect0", "§7▪ §9常驻：抗性提升I");
        add("tooltip.pasterdream.faded_blessing_of_cecilia.hint", "§7或许我们应该亲手将它浸泡于融梦涌泉");
        add(ModItems.PALE_BONE_NEEDLE_TALISMAN.get(), "苍白骨针护符");
        add("tooltip.pasterdream.pale_bone_needle_talisman", "§7在梦境维度死亡时，抵消这次死亡并传送回重生点");

        add(ModItems.SNOW_VOW_HEAD.get(), "雪下的誓言");
        add("tooltip.pasterdream.snow_vow_head.effect.area", "§7▪ §9使附近直径7格内的玩家获得效果");
        add("tooltip.pasterdream.snow_vow_head.effect.bonus", "§7▪ §9+3 幸运值 免疫燃烧与冻结");
        add(ModItems.QYM_BUTTERFLY_STAR_HAIRPIN.get(), "琴雨梦的蝴蝶星发卡");
        add("tooltip.pasterdream.qym_butterfly_star_hairpin.effect", "§7▪ §9所有生物不会主动攻击你");
        add("tooltip.pasterdream.qym_butterfly_star_hairpin.lore", "§7§o如果你瞄准夜空的星星，即使迷失，也是在星辰之间。");
        add(ModItems.HIYORI_BUTTERFLY_HAIRPIN.get(), "妃爱的蝴蝶结发夹");
        add("tooltip.pasterdream.hiyori_butterfly_hairpin.lore", "§7§o--因为常轨脱离 所以creative");


        add(ModItems.BROOCH_OF_WHITE_ORCHID.get(), "白厄花胸针");
        add("tooltip.pasterdream.brooch_of_white_orchid.effect", "§7▪ §9不再会受到环境造成的降san影响");
        add("tooltip.pasterdream.brooch_of_white_orchid.effect2", "§7▪ §9白厄剑对所有生物增伤50%");
        add("tooltip.pasterdream.brooch_of_white_orchid.effect3", "§7▪ §9白厄剑雨无视受伤无敌帧");
        add("message.pasterdream.brooch_of_white_orchid.rejected", "这件饰品拒绝了你");
        add(ModItems.KAICHU_OMAMORI.get(), "怀中御守");
        add("tooltip.pasterdream.brooch_of_white_orchid.flavor", "§7§o--我消逝于无形  此刻享受你应得的荣耀");
        add("tooltip.pasterdream.kaichu_omamori.effect.foxfire", "§7▪ §9对12*12区域范围内生成狐火力场");
        add("tooltip.pasterdream.kaichu_omamori.effect.vulnerable", "§7▪ §9使除玩家外的生物受到20%的易伤和缓慢V效果");
        add("tooltip.pasterdream.kaichu_omamori.effect.regen", "§7▪ §9给予玩家生命恢复");
        add("tooltip.pasterdream.kaichu_omamori.effect.duration", "§7▪ §9持续时间 %s秒");
        add("tooltip.pasterdream.kaichu_omamori.effect.energy_cost", "§f▪ §4融梦能量 -5");
        add("tooltip.pasterdream.kaichu_omamori.effect.cooldown", "§7▪ §9冷却时间 %s 秒");
        add("tooltip.pasterdream.kaichu_omamori.equip", "§7当装备时：");
        add("tooltip.pasterdream.kaichu_omamori.luck", "§7▪ §9+5幸运");
        add("tooltip.pasterdream.kaichu_omamori.hotkey", "§7▪ §9按下 §e%s §9释放狐火力场");
        add("tooltip.pasterdream.kaichu_omamori.flavor", "§7§o--Alirea定制物品");
        add("key.pasterdream.kaichu_omamori", "激活怀中御守");
        add("key.pasterdream.cloak_activate", "启用衣装");

        add(ModItems.ALLKINDS_RING.get(), "万象神戒");
        add("tooltip.pasterdream.allkinds_ring.flavor", "§7§o聚万象之力 铸以此戒");
        add("tooltip.pasterdream.allkinds_ring.lore", "§7§o--斯卓贝莉·黛欧恩");
        add("tooltip.pasterdream.allkinds_ring.skill_cd", "§7▪ §9+5% 战技冷却缩减");
        add("tooltip.pasterdream.allkinds_ring.skill_dmg", "§7▪ §9战技伤害+5%");
        add("tooltip.pasterdream.allkinds_ring.blink_cd", "§7▪ §9+5% 瞬身术冷却缩减");
        add(ModItems.LIGHT_BUTTERFLY_CURIO.get(), "夜明蝶");
        add("tooltip.pasterdream.light_butterfly_curio.mode.auto", "夜视模式：自动");
        add("tooltip.pasterdream.light_butterfly_curio.mode.always_on", "夜视模式：常亮");
        add("tooltip.pasterdream.light_butterfly_curio.effect", "▪ 佩戴时仅在低亮度环境下获得夜视");
        add("tooltip.pasterdream.light_butterfly_curio.effect.always_on", "▪ 佩戴时持续获得夜视");
        add("tooltip.pasterdream.light_butterfly_curio.energy", "§7▪ §4融梦能量消耗：0.24/min");
        add("tooltip.pasterdream.light_butterfly_curio.switch", "手持右键切换模式");
        add(ModItems.BRIGHT_BUTTERFLY_CURIO.get(), "光明飞蝶");
        add("tooltip.pasterdream.bright_butterfly_curio.effect.gamma", "§7▪ §9获得夜视效果");
        add("tooltip.pasterdream.bright_butterfly_curio.effect.brightness", "§7▪ §9大幅提升画面亮度");
        add("tooltip.pasterdream.bright_butterfly_curio.effect.darkness_immune", "§7▪ §9免疫黑暗和失明效果");
        add(ModItems.ICE_SHADOW_CURIO.get(), "冰影水晶");
        add("tooltip.pasterdream.ice_shadow_curio.0", "§7▪ §9冰影战锤的战技将额外释放2个撼地水晶");
        add("tooltip.pasterdream.ice_shadow_curio.1", "§7▪ §9释放的撼地水晶间隔受释放距离影响");
        add(ModItems.BOBOJI_CURIO.get(), "啵啵鸡的华丽飞羽");
        add("tooltip.pasterdream.boboji_curio.stat.speed", "§7▪ §9+5% 速度");
        add("tooltip.pasterdream.boboji_curio.stat.range", "§7▪ §9+0.1 瞬身术距离");
        add("tooltip.pasterdream.boboji_curio.stat.cd", "§7▪ §9+20% 瞬身术冷却缩减");
        add("tooltip.pasterdream.boboji_curio.stat.consume", "§7▪ §9-0.4 瞬身术消耗");
        add("tooltip.pasterdream.boboji_curio.effect.elytra", "§7▪ §9装备鞘翅时不再延长瞬身术冷却时间");
        add("tooltip.pasterdream.boboji_curio.effect.evasion", "§7▪ §9使用瞬身术时可以在0.25秒内回避一次伤害");
        add("tooltip.pasterdream.boboji_curio.effect.share", "§7▪ §9如附近存在玩家则回避时间将延长一倍并分享给附近队友");
        add("tooltip.pasterdream.boboji_curio.effect.flavor", "§7▪ §e瞬身术增加音效和粒子拖尾");
        add("tooltip.pasterdream.boboji_curio.lore", "§7§o谨以此献给曾陪伴我的它");
        add("tooltip.pasterdream.boboji_curio.dedication", "§7§o--一只名为啵啵鸡的黄绿色虎皮鹦鹉");
        add(ModItems.SHADOW_BREATH.get(), "暗影之息");
        add("tooltip.pasterdream.shadow_breath.0", "§7▪ §9理智≥50%时：");
        add("tooltip.pasterdream.shadow_breath.1", "§9  每增加10%理智");
        add("tooltip.pasterdream.shadow_breath.2", "§9  攻击力+4%（最高+20%）");
        add("tooltip.pasterdream.shadow_breath.3", "§9  魔法伤害+4%（最高+20%）");
        add("tooltip.pasterdream.shadow_breath.4", "§7▪ §9理智<50%时：");
        add("tooltip.pasterdream.shadow_breath.5", "§9  （理智≤40%获得生命恢复I）");
        add("tooltip.pasterdream.shadow_breath.6", "§9  每降低10%理智");
        add("tooltip.pasterdream.shadow_breath.7", "§9  生命恢复等级+1（最高IV）");
        add("tooltip.pasterdream.shadow_breath.8", "§9  护甲值+2（最高+10）");
        add("tooltip.pasterdream.shadow_breath.hint", "§7按住[§rShift§7]键查看当前加成");
        add("tooltip.pasterdream.shadow_breath.current.header", "§7▪ §9当前加成：");
        add("tooltip.pasterdream.shadow_breath.current.attack", "§9  攻击力+%s%%、魔法伤害+%s%%");
        add("tooltip.pasterdream.shadow_breath.current.armor", "§9  护甲值+%s");
        add("tooltip.pasterdream.shadow_breath.current.regen", "§9  生命恢复%s");
        add("tooltip.pasterdream.shadow_breath.current.none", "§9  当前无加成");
        add("tooltip.pasterdream.shadow_breath.current.disabled", "§9  理智系统未启用，饰品效果无效");
        add(ModItems.MOSS_PHANTOM_MEMBRANE.get(), "光合幻翼膜");
        add("tooltip.pasterdream.moss_phantom_membrane.effect", "§7▪ §9在光亮的环境下会为正在装备的鞘翅缓慢恢复耐久");
        add(ModItems.LIGHT_MOSS_PHANTOM_MEMBRANE.get(), "萤火光合幻翼膜");
        add("tooltip.pasterdream.light_moss_phantom_membrane.effect", "§7▪ §9为正在装备的鞘翅恢复耐久");
        add("tooltip.pasterdream.light_moss_phantom_membrane.effect.dark", "§7▪ §9在黑暗的环境下耐久恢复速度减慢");
        add("effect.pasterdream.snow_vow", "雪下的誓言");
        add("effect.pasterdream.snow_vow.description", "效果期间+3幸运，免疫燃烧和冻结效果，由雪下的誓言饰品在范围内给予。");
        add(ModItems.FOURLEAF_CLOVER_CURIO.get(), "幸运四叶草");
        add("tooltip.pasterdream.fourleaf_clover_curio.flavor", "§7§o哪片叶子代表着幸运？");
        add("tooltip.pasterdream.fourleaf_clover_curio.effect.health", "§7▪ §9+1 最大生命值");
        add("tooltip.pasterdream.fourleaf_clover_curio.effect.luck", "§7▪ §9+6 幸运值");
        add("tooltip.pasterdream.worldtree_seedpod.condition", "§7▪ §9在染梦世界 露天环境 身处高度y>160 白天 脚下为染梦世界树树叶");
        add("tooltip.pasterdream.worldtree_seedpod.hunger", "§7▪ §4持续降低饱和度");
        add("tooltip.pasterdream.worldtree_seedpod.energy", "§7▪ §9融梦能量+360/h");
        add("tooltip.pasterdream.worldtree_seedpod.flavor", "§7§o--落叶归根 裂荚归冠");
        add("item.pasterdream.duke_coin_curio", "公爵赌场币");
        add("tooltip.pasterdream.duke_coin_curio.effect.luck", "§7▪ §9+7 幸运值");
        add("tooltip.pasterdream.duke_coin_curio.effect.blink_cd", "§7▪ §c瞬身术冷却时间 +700%");
        add("tooltip.pasterdream.duke_coin_curio.flavor", "§7§o--7 Days to Die");
        // 项链
        add(ModItems.EMBRYO_NECKLACE.get(), "项链原胚");
        add(ModItems.RABBIT_FOOT_NECKLACE.get(), "雪兔脚项链");
        add("tooltip.pasterdream.rabbit_foot_necklace.effect", "§7▪ §9获得跳跃提升II与+1幸运值");
        add(ModItems.FEATHER_NECKLACE.get(), "轻羽护符");
        add("tooltip.pasterdream.feather_necklace.effect1", "§7▪ §9-0.05 瞬身术消耗");
        add("tooltip.pasterdream.feather_necklace.effect2", "§7▪ §9+0.2 瞬身术距离");
        add(ModItems.HEALTH_NECKLACE.get(), "生命项链");
        add("tooltip.pasterdream.health_necklace.effect1", "§7▪ §9+2最大生命值");
        add("tooltip.pasterdream.health_necklace.effect2", "§7▪ §9获得生命恢复I");
        add(ModItems.FIRE_NECKLACE.get(), "业火项链");
        add("tooltip.pasterdream.fire_necklace.effect1", "§7▪ §9行走会留下火焰");
        add("tooltip.pasterdream.fire_necklace.effect2", "§7▪ §9处于燃烧状态下获得急迫II效果");
        add("tooltip.pasterdream.fire_necklace.effect3", "§7▪ §9获得防火效果");
        add(ModItems.CROSS_NECKLACE.get(), "十字章项链");
        add("tooltip.pasterdream.cross_necklace.effect", "§7▪ §9瞬身术的回避时间延长至0.5秒");
        // 戒指
        add(ModItems.EMBRYO_RING.get(), "戒指原胚");
        add(ModItems.RED_DEW_RING.get(), "红露滴戒指");
        add(ModItems.STRIKE_RING.get(), "强击戒指");
        add("tooltip.pasterdream.red_dew_ring.effect", "§7▪ §9+%s最大生命值");
        add("tooltip.pasterdream.strike_ring.effect", "§7▪ §9+%s攻击伤害");

        // 腰带
        add(ModItems.EMBRYO_BELT.get(), "腰带原胚");
        add(ModItems.NATURE_BELT.get(), "自然腰带");
        add(ModItems.TRAVELER_BELT.get(), "旅者腰带");
        add("tooltip.pasterdream.traveler_belt.effect", "§7▪ §9-0.5 瞬身术消耗");
        add(ModItems.DREAM_TRAVELER_BELT.get(), "迷梦旅者腰带");
        add("tooltip.pasterdream.dream_traveler_belt.effect1", "§7▪ §9+3% 移动速度");
        add("tooltip.pasterdream.dream_traveler_belt.effect2", "§7▪ §9+10% 瞬身术冷却缩减");

        //原胚
        add("tooltip.pasterdream.introduction.tooltip", "§7▪ §7简介");
        add("tooltip.pasterdream.embryo.tooltip1", "§7钛金属和灵魂精华而制作的饰品原胚");
        add("tooltip.pasterdream.embryo.tooltip2", "§7利用钛的生命亲和性和灵魂精华的精神连携作用");
        add("tooltip.pasterdream.embryo.tooltip3", "§7使得可以通过用物质实体制作成的饰品来强化自身");


        //饰品工具提示
        add("tooltip.pasterdream.lv", "§7§b等级：Lv.%s");
        add("tooltip.pasterdream.only_one.tooltip", "§7该饰品在饰品栏只能装备一个");
        add("tooltip.pasterdream.hold_shift", "§7按住[§rShift§7]键查看简介");

        // 瞬身术
        add("key.pasterdream.blink", "瞬身术");
        add("key.categories.pasterdream", "帕斯特之梦");
        add("effect.pasterdream.cheer_up", "振奋");
        add("effect.pasterdream.cheer_up.description", "san高于90%的时候获得，获得一些正面效果。");
        add("effect.pasterdream.lethargy", "不振");
        add("effect.pasterdream.lethargy.description", "san在40%和60%之间的时候获得，获得一些负面效果。");
        add("effect.pasterdream.trance", "恍惚");
        add("effect.pasterdream.trance.description", "san在20%和40%之间的时候获得，获得更严重的负面效果。");
        add("effect.pasterdream.confusion", "混乱");
        add("effect.pasterdream.confusion.description", "施加给玩家后，玩家的视角将会抖动，施加给其它生物后，会使该生物失去行动能力。");
        add("effect.pasterdream.insane", "疯狂");
        add("effect.pasterdream.insane.description", "san低于20%的时候获得，获得极为严重的负面效果，视线会被特殊的视觉效果覆盖，san在1%~10%时会获得疯狂II，循环播放音效并视角抖动，san低于1%时获得疯狂III，前面所述负面会得到加强。（视觉效果，抖动和音效可以指令或配置关闭）");
        add("effect.pasterdream.evasion", "回避");
        add("effect.pasterdream.turnback_cloak", "转身衣装");
        add("effect.pasterdream.evasion_cloak", "回避衣装");
        add("effect.pasterdream.blink_cooldown", "瞬身术冷却");
        add("effect.pasterdream.dyedream_perfume", "染梦香水");
        add("effect.pasterdream.dyedream_perfume.description", "饮用染梦香水获得，效果持续期间幻翼不会攻击你。");
        add("effect.pasterdream.goldenrod_tea", "秋麒麟茶");
        add("effect.pasterdream.goldenrod_tea.description", "效果持续期间免疫饥饿和反胃效果。");
        add("effect.pasterdream.cook", "料理");
        add("effect.pasterdream.cook.description", "拥有该效果时，满饱食度也能进食任意食物；进食时溢出的饱食度或饱和度会转化为生命值，生命值已满时转化为黄心（吸收）。每级提高黄心上限 10 点（I=20 / II=30 / III=40）。");
        add("effect.pasterdream.dream_wish", "美梦祈愿");
        add("effect.pasterdream.dream_wish.description", "饮用梦境果汁获得，拥有该效果在晚上睡觉以进入染梦世界。");
        add("effect.pasterdream.cecilia_blessing", "塞西莉亚的加护");
        add("effect.pasterdream.cecilia_blessing.description", "戴着塞西莉娅受到致命伤害后获得，效果期间获得伤害免疫。");
        add("effect.pasterdream.rest", "休憩");
        add("effect.pasterdream.rest.description", "在琴雨梦玩偶，营火附近或通过睡觉获得，效果持续期间获得理智光环。");
        add("effect.pasterdream.dream_harp_of_wanderer", "漂泊旅者的染梦竖琴");
        add("effect.pasterdream.dream_harp_of_wanderer.description", "使用漂泊旅者的染梦竖琴后获得，漂泊旅者的染梦竖琴可以从染梦列车中得到。");
        add("effect.pasterdream.guard", "守护");
        add("effect.pasterdream.guard.description", "使用守护预言卡获得，拥有该buff时，超过一定生命百分比的部分伤害将会受到减伤（可在配置里修改）");
        add("effect.pasterdream.rapid_reaction", "高速反射");
        add("effect.pasterdream.rapid_reaction.description", "使用疾行预言卡获得，拥有该buff时，增加上坡高度，降低瞬身术冷却并免疫摔落伤害。");
        add("effect.pasterdream.holy_grail", "圣杯");
        add("effect.pasterdream.holy_grail.description", "使用圣杯预言卡获得，拥有该buff时，效果持续期间+15最大生命值，并免疫一部分负面状态，获得自然生命恢复且血量越低，回血速度越快。");
        add("effect.pasterdream.flare_up", "怒气爆发");
        add("effect.pasterdream.flare_up.description", "使用执剑预言卡获得，拥有该buff时，增加攻击力和攻击速度，增加战技伤害倍率并降低技能冷却时间。");
        add("effect.pasterdream.conflict_mark", "纷争标记");
        add("effect.pasterdream.conflict_mark.description", "使用纷争预言卡标记其它实体后该实体获得，拥有该buff时，将会成为其它实体攻击目标。");
        add("attribute.pasterdream.blink_cooldown_reduction", "瞬身术冷却缩减");
        add("attribute.pasterdream.blink_consume", "瞬身术消耗");
        add("attribute.pasterdream.blink_range", "瞬身术距离");
        add("attribute.pasterdream.san_variability", "理智光环");
        add("attribute.pasterdream.skill_cooldown_reduction", "战技冷却缩减");
        add("attribute.pasterdream.skill_damage_rate", "战技伤害倍率");
        add("attribute.pasterdream.max_san_extra", "理智上限加成");
        add("attribute.pasterdream.max_melt_dream_energy_extra", "融梦能量上限加成");
        add("attribute.pasterdream.melt_dream_variability", "融梦光环");
        add("attribute.pasterdream.ranged_charge_time_reduction", "拉弓与装填时间缩减");
        add("subtitles.pasterdream.evasion", "瞬身术: 回避");
        add("subtitles.pasterdream.cloak", "衣装展开");

        add("command.pasterdream.effect.cleared", "已清除 %s 的以下无限时长保护效果：%s");
        add("command.pasterdream.effect.none", "%s 没有符合条件的无限时长保护效果");

        // 低San效果指令
        add("command.pasterdream.lowsan.overlay", "低San屏幕覆盖层");
        add("command.pasterdream.lowsan.overlay.set", "低San屏幕覆盖层已%s");
        add("command.pasterdream.lowsan.overlay.get", "%s: %s");
        add("command.pasterdream.lowsan.jitter", "低San画面抖动");
        add("command.pasterdream.lowsan.jitter.set", "低San画面抖动已%s");
        add("command.pasterdream.lowsan.jitter.get", "%s: %s");
        add("command.pasterdream.lowsan.sound", "低San疯狂音效");
        add("command.pasterdream.lowsan.sound.set", "低San疯狂音效已%s");
        add("command.pasterdream.lowsan.sound.get", "%s: %s");
        add("item.pasterdream.star_wish_rod", "占星者的祈愿");
        add("tooltip.pasterdream.star_wish_rod.desc", "§7▪ §9手持钓鱼时深海秘宝额外必出超级变体");
        add("tooltip.pasterdream.star_wish_rod", "§7§o--鱼儿如浩空繁星");
        add("command.pasterdream.lowsan.enabled", "启用");
        add("command.pasterdream.lowsan.disabled", "禁用");
        add("gamerule.category.pasterdream", "帕斯特之梦");
        add("gamerule.shadowDifficulty", "世界暗影难度");
        add("gamerule.playerShadowDifficulty", "默认玩家暗影难度");
        // Shadow difficulty command
        add("command.pasterdream.shadowDifficulty.tier.0", "Very Easy （极简单）");
        add("command.pasterdream.shadowDifficulty.tier.1", "Easy （简单）");
        add("command.pasterdream.shadowDifficulty.tier.2", "Normal （普通）");
        add("command.pasterdream.shadowDifficulty.tier.3", "Hard （困难）");
        add("command.pasterdream.shadowDifficulty.set.playerDefault", "默认玩家暗影难度已设置为 %s");
        add("command.pasterdream.shadowDifficulty.set.world", "世界暗影难度已设置为 %s");
        add("command.pasterdream.shadowDifficulty.set.forPlayer", "已将 %s 的暗影难度设置为 %s");
        add("command.pasterdream.shadowDifficulty.source.personal", "个人覆盖");
        add("command.pasterdream.shadowDifficulty.source.playerDefault", "玩家默认");
        add("command.pasterdream.shadowDifficulty.get.playerEffective", "玩家 %s: %s [%s]");
        add("command.pasterdream.shadowDifficulty.get.gameruleSummary", "shadowDifficulty （世界）: %s | playerShadowDifficulty （玩家默认）: %s");

        // 大地之刃
        add(ModItems.TERRA_BLADE.get(), "大地之刃");
        add("tooltip.pasterdream.terra_blade.skill_name", "战技：§a泰拉剑气");
        add("tooltip.pasterdream.terra_blade.desc1", "§7▪ §9shift+右键以开启关闭");
        add("tooltip.pasterdream.terra_blade.desc2", "§7▪ §9开启时每次挥剑释放一道剑气造成额外伤害");
        add("tooltip.pasterdream.terra_blade.desc3", "§7▪ §9融梦能量消耗：每道剑气§c0.5");
        add("tooltip.pasterdream.terra_blade.desc4", "§7▪ §9能量不足时自动关闭");
        add("tooltip.pasterdream.terra_blade.skill_on", "§a剑气状态：开启");
        add("tooltip.pasterdream.terra_blade.skill_off", "§7剑气状态：关闭");
        add("tooltip.pasterdream.terra_blade.no_energy", "融梦能量不足，剑气状态已关闭");
        add("entity.pasterdream.terrasword_wave", "泰拉剑气");
        add("entity.pasterdream.shaking_crystal", "撼地水晶");

        // 白厄剑
        add(ModItems.WHITE_SWORD.get(), "白厄剑");
        add("tooltip.pasterdream.white_sword.skill_name", "战技：§f白厄剑雨");
        add("tooltip.pasterdream.white_sword.desc1", "§7▪ §9向指定方向召唤剑雨，造成魔法伤害，无视护甲并束缚目标");
        add("tooltip.pasterdream.white_sword.desc2", "§7▪ §9命中暗影生物可以沉默其10秒");
        add("tooltip.pasterdream.white_sword.desc3", "§7▪ §9冷却：2秒");
        add("tooltip.pasterdream.white_sword.desc4", "§7▪ §9融梦能量消耗：§c1.5");
        add("tooltip.pasterdream.white_sword.desc5", "§7▪ §9近战攻击有50%概率发射追踪箭雨，且对暗影生物伤害更高");
        add("tooltip.pasterdream.white_sword.skill_passive_name", "被动：§6光之追逐");
        add("message.pasterdream.white_sword.no_energy", "融梦能量不足");
        add("message.pasterdream.white_sword.no_talent", "未选择<明灯> 无法使用此剑");
        add("entity.pasterdream.white_sword_rain_projectile", "白厄剑雨");

        // 影刃
        add(ModItems.SHADOW_SWORD.get(), "影刃");
        add("tooltip.pasterdream.shadow_sword.skill_name", "战技：§5夜魔斩击");
        add("tooltip.pasterdream.shadow_sword.skill_desc1", "§7▪ §9下次攻击附带额外伤害，且已损精神值越高，伤害越高");
        add("tooltip.pasterdream.shadow_sword.skill_desc2", "§7▪ §9冷却：2秒");
        add("tooltip.pasterdream.shadow_sword.skill_desc3", "§7▪ §9精神值消耗：5，不足则消耗5生命值，不致死");
        add("tooltip.pasterdream.shadow_sword.passive_name", "被动：§5影之疯狂");
        add("tooltip.pasterdream.shadow_sword.desc1", "§7▪ §9精神值越低伤害和攻速越高");
        add("tooltip.pasterdream.shadow_sword.desc2", "§7▪ §9最高+75%最终伤害和50%攻速");
        add("message.pasterdream.shadow_sword.san_disabled", "§c影刃拒绝了你");
        add("message.pasterdream.shadow_sword.no_talent", "未选择<暗影> 无法使用此剑");

        // Ice Shadow Hammer
        add("tooltip.pasterdream.ice_shadow_hammer.skill_name", "战技：§3水晶撼地");
        add("tooltip.pasterdream.ice_shadow_hammer.0", "§7▪ §9在目标地点释放撼地水晶");
        add("tooltip.pasterdream.ice_shadow_hammer.1", "§7▪ §9撼地水晶造成三段依次增高的伤害，并对周围敌人施加§4混乱与冻结");
        add("tooltip.pasterdream.ice_shadow_hammer.2", "§7▪ §9随后为释放者施加§e伤害吸收I");
        add("tooltip.pasterdream.ice_shadow_hammer.3", "§7▪ §9冷却:4秒");
        add("tooltip.pasterdream.ice_shadow_hammer.4", "§7▪ §9融梦能量消耗：§c0.5");
        add("message.pasterdream.ice_shadow_hammer.no_energy", "§c融梦能量不足");

        // 萦风合金剑
        add("tooltip.pasterdream.fluffy_wind_alloy_sword.skill_name", "战技：§b萦风引雷");
        add("tooltip.pasterdream.fluffy_wind_alloy_sword.desc1", "§7▪ §9shift+右键切换风/雷模式");
        add("tooltip.pasterdream.fluffy_wind_alloy_sword.desc_wind_header", "§b风·疾风突进：");
        add("tooltip.pasterdream.fluffy_wind_alloy_sword.desc2", "§7▪ §9朝指定方向突进并造成伤害，且移动速度越快伤害越高");
        add("tooltip.pasterdream.fluffy_wind_alloy_sword.desc3", "§7▪ §9风之冷却：2秒");
        add("tooltip.pasterdream.fluffy_wind_alloy_sword.desc_thunder_header", "§e雷·落雷天罚：");
        add("tooltip.pasterdream.fluffy_wind_alloy_sword.desc4", "§7▪ §9朝指定位置落下5道落雷并造成范围雷电伤害");
        add("tooltip.pasterdream.fluffy_wind_alloy_sword.desc5", "§7▪ §9雷之消耗：§c1.0§9融梦能量");
        add("tooltip.pasterdream.fluffy_wind_alloy_sword.desc6", "§7▪ §9雷之冷却：5秒");
        add("message.pasterdream.fluffy_wind_alloy_sword.mode_wind", "§f当前模式：疾风突进");
        add("message.pasterdream.fluffy_wind_alloy_sword.mode_thunder", "§e当前模式：落雷天罚");
        add("message.pasterdream.fluffy_wind_alloy_sword.no_energy", "§c融梦能量不足");

        // 萦风合金工具（剑/斧/镐/锹/锄共用「疾风过境」被动）
        add("tooltip.pasterdream.fluffy_wind_alloy_tool.passive_name", "被动：§b疾风过境");
        add("tooltip.pasterdream.fluffy_wind_alloy_tool.passive1", "§7▪ §9攻击附带雷电伤害");
        add("tooltip.pasterdream.fluffy_wind_alloy_tool.passive2", "§7▪ §9移动速度越快，挖掘速度越快，攻击伤害越高");
        add("tooltip.pasterdream.fluffy_wind_alloy_tool.passive3", "§7▪ §9破坏方块或击杀生物时，掉落物会被风卷至身边");
        add("tooltip.pasterdream.fluffy_wind_alloy_pickaxe.skill_name", "战技：§b风蚀共振");
        add("tooltip.pasterdream.fluffy_wind_alloy_pickaxe.desc1", "§7▪ §9潜行挖掘时，连锁破坏周围3×3×3的同类方块");
        add("tooltip.pasterdream.fluffy_wind_alloy_axe.skill_name", "战技：§b落叶秋风");
        add("tooltip.pasterdream.fluffy_wind_alloy_axe.desc1", "§7▪ §9潜行挖掘原木时，连锁破坏周围原木与树叶");
        add("tooltip.pasterdream.fluffy_wind_alloy_shovel.skill_name", "战技：§b沙尘漩涡");
        add("tooltip.pasterdream.fluffy_wind_alloy_shovel.desc1", "§7▪ §9潜行挖掘时，连锁破坏周围3×3×3的同类方块");
        add("tooltip.pasterdream.fluffy_wind_alloy_hoe.skill_name", "战技：§b春风化雨");
        add("tooltip.pasterdream.fluffy_wind_alloy_hoe.desc1", "§7▪ §9右键时，催熟3×3范围的作物");
        add("tooltip.pasterdream.fluffy_wind_alloy_hoe.desc2", "§7▪ §9冷却：3秒");
        add("tooltip.pasterdream.fluffy_wind_alloy_hoe.desc3", "§7▪ §9耐久消耗：每格作物1耐久");
        add("tooltip.pasterdream.fluffy_wind_alloy_hoe.desc4", "§7▪ §9潜行挖掘时，连锁破坏周围3×3×3的同类方块或周围5×5的作物");
        add("tooltip.pasterdreammod.fluffy_wind_alloy_armor.1", "§7▪ §9移动速度+5%，战技冷却缩减+5%");
        add("tooltip.pasterdreammod.fluffy_wind_alloy_armor.2", "§7套装效果：§b风雷之佑");
        add("tooltip.pasterdreammod.fluffy_wind_alloy_armor.3", "§7▪ §9拉弓与弩装填时间-25%");
        add("tooltip.pasterdreammod.fluffy_wind_alloy_armor.4", "§7▪ §9免疫雷电伤害");
        add("tooltip.pasterdreammod.fluffy_wind_alloy_armor.5", "§7▪ §9非晴朗天气时移动速度与战技冷却缩减增益翻倍");
        add("tooltip.pasterdreammod.fluffy_wind_alloy_armor.6", "§7▪ §9雨天受到伤害-10%，雷雨天-20%");
        add("tooltip.pasterdreammod.fluffy_wind_alloy_armor.7", "§7▪ §950%概率弹开命中你的弹射物");
        add("tooltip.pasterdreammod.fluffy_wind_alloy_armor.8", "§7▪ §9下落时按住空格可缓降（消耗饥饿度）");

        // 萦风雷矛
        add("tooltip.pasterdream.windwreathed_thunder_spear.skill_name", "战技：§b风雷齐行");
        add("tooltip.pasterdream.windwreathed_thunder_spear.desc_dash_header", "§b突进·蓄雷破风：");
        add("tooltip.pasterdream.windwreathed_thunder_spear.desc1", "§7▪ §9普通右键蓄力突进，激流附魔可增强冲量，每级增加1.0融梦能量消耗");
        add("tooltip.pasterdream.windwreathed_thunder_spear.desc_dash_energy", "§7▪ §9融梦能量消耗：§c1.0");
        add("tooltip.pasterdream.windwreathed_thunder_spear.desc_dash_cooldown", "§7▪ §9冷却：3秒");
        add("tooltip.pasterdream.windwreathed_thunder_spear.desc_throw_header", "§e投掷·萦风投雷：");
        add("tooltip.pasterdream.windwreathed_thunder_spear.desc2", "§7▪ §9shift+右键蓄力投掷虚影，命中后触发连锁闪电并自动飞回；返回前无法再次投掷");
        add("tooltip.pasterdream.windwreathed_thunder_spear.desc_throw_energy", "§7▪ §9融梦能量消耗：§c1.0");
        add("message.pasterdream.windwreathed_thunder_spear.no_energy", "§c融梦能量不足");

        // 堕落者之印
        add(ModItems.SEAL_OF_THE_CORRUPTED.get(), "堕落者之印");
        add("tooltip.pasterdream.seal_of_the_corrupted.effect1", "§7▪ §9不会受到低精神值带来的负面效果");
        add("tooltip.pasterdream.seal_of_the_corrupted.effect2", "§7▪ §9暗影生物对你保持中立");
        add("tooltip.pasterdream.seal_of_the_corrupted.effect3", "§7▪ §9因低精神值诞生的暗影生物为你而战");
        add("tooltip.pasterdream.seal_of_the_corrupted.flavor", "§7§o——我将成为你的阴影 一并体会你的痛苦");
        add("message.pasterdream.seal_of_the_corrupted.rejected", "这件饰品拒绝了你");

        // 泰拉浮岛模型
        add(ModItems.TERRA_FLOATING_ISLAND.get(), "泰拉浮岛模型");
        add("tooltip.pasterdream.terra_floating_island.desc1", "§7▪ §9泰拉剑气消耗减少至 §c0.4§9");
        add("tooltip.pasterdream.terra_floating_island.desc2", "§7▪ §9泰拉剑伤害 +30%（包含剑气）");
        add("tooltip.pasterdream.terra_floating_island.desc3", "§7▪ §9泰拉剑近战攻击与剑气无视无敌帧");
        add("tooltip.pasterdream.terra_floating_island.desc4", "§7▪ §9泰拉剑气可穿透方块");

        add("message.pasterdream.lost_sword_tomb.lack_strength", "你的力气不足以拔出这柄剑");
        add("tooltip.pasterdream.lost_sword_tomb", "§7既然拔不出来，那就带着石头用吧！");

        // 草莓甜心
        add(ModItems.STRAWBERRY_HEART.get(), "草莓甜心");
        add(ModItems.SLIVER_BELL.get(),"银色铃铛");
        add("tooltip.pasterdream.sliver_bell", "§7§o--希安喵！");
        add("tooltip.pasterdream.strawberry_heart.desc1", "§7▪ §9右键演奏 §4消耗1融梦能量");
        add("tooltip.pasterdream.strawberry_heart.desc2", "§7▪ §9为范围内玩家回复4点生命 并给予短暂生命恢复，力量和速度效果");
        add("tooltip.pasterdream.strawberry_heart.desc3", "§7▪ §7冷却: 12秒 §7| §6范围: 8格");
        add("tooltip.pasterdream.strawberry_heart.desc4", "§7▪ §d立即恢复2点理智，并给予8秒3.6理智光环，期间你免疫恍惚效果");
        add("tooltip.pasterdream.strawberry_heart.no_energy", "融梦能量不足");

        // 追忆宝石
        add(ModItems.MEMORY_GEM.get(), "追忆宝石");

        // 起源之梦辞典
        add(ModItems.ORIGIN_DREAM_DICTIONARY.get(), "\"起源之梦辞典\"");
        add("tooltip.pasterdream.origin_dream_dictionary.1", "§7▪ §9使用后幸运+10持续3分钟");
        add("tooltip.pasterdream.origin_dream_dictionary.2", "§7▪ §9即时恢复SAN+10 融梦能量+10");
        add("tooltip.pasterdream.origin_dream_dictionary.3", "§7Aerolite_Dust的专属遗物");
        add("tooltip.pasterdream.origin_dream_dictionary.4", "§6PasterDream创作者 开发者");

        // 追忆物品
        add(ModItems.EMPTY_VESSEL.get(), "空容器");
        add("tooltip.pasterdream.empty_vessel.1", "§7▪ §9使用后幸运+10持续3分钟");
        add("tooltip.pasterdream.empty_vessel.2", "§7▪ §999%+20%SAN §c1%-100%SAN");
        add("tooltip.pasterdream.empty_vessel.3", "§7GQ2529的专属遗物");
        add("tooltip.pasterdream.empty_vessel.4", "§6PasterDream开发者");
        add("tooltip.pasterdream.golden_leaf_lily_of_the_valley.1", "§7Alirea的专属遗物");
        add("tooltip.pasterdream.golden_leaf_lily_of_the_valley.2", "§e赞助支持者");

        // 重生之梦水晶
        add(ModItems.REBIRTH_DREAM_CRYSTAL.get(), "重生之梦水晶");
        add("tooltip.pasterdream.rebirth_dream_crystal.1", "§7\"旧梦已醒，我们重新入梦。\"");
        add("tooltip.pasterdream.rebirth_dream_crystal.2", "§7\"欢迎回来，寻梦者。\"");
        add("tooltip.pasterdream.rebirth_dream_crystal.+16最大生命值(完成染梦世界任务后解锁)", "§7▪ §9+16最大生命值（完成染梦世界任务后解锁）");
        add("tooltip.pasterdream.rebirth_dream_crystal.+16融梦光环(完成染梦世界任务后解锁)", "§7▪ §9+16融梦光环（完成染梦世界任务后解锁）");
        add("tooltip.pasterdream.rebirth_dream_crystal.+16%战技伤害(完成灯影之下任务后解锁)", "§7▪ §9+16%战技伤害（完成灯影之下任务后解锁）");
        add("tooltip.pasterdream.rebirth_dream_crystal.+16护甲值(完成灯影之下任务后解锁)", "§7▪ §9+16护甲值（完成灯影之下任务后解锁）");
        add("tooltip.pasterdream.rebirth_dream_crystal.+16%速度(完成风之旅途任务后解锁)", "§7▪ §9+16%速度（完成风之旅途任务后解锁）");
        add("tooltip.pasterdream.rebirth_dream_crystal.-16%战技冷却(完成风之旅途任务后解锁)", "§7▪ §9-16%战技冷却（完成风之旅途任务后解锁）");
        add("tooltip.pasterdream.rebirth_dream_crystal.5", "§7ShiLiuYinYu的专属遗物。");
        add("tooltip.pasterdream.rebirth_dream_crystal.6", "§7shift右键销毁自身并释放遗物中的灵魂。");
        add("tooltip.pasterdream.rebirth_dream_crystal.7", "§6PasterDream: Reborn 开发者");
        add("content.pasterdream.book.任务类型:", "任务类型:");
        add("content.pasterdream.book.进度:", "进度:");
        add("button.pasterdream.提交", "提交");
        add("button.pasterdream.此笔记尚未解锁", "此笔记尚未解锁");
        add("task.pasterdream.阅读30本染梦世界寻梦者笔记", "阅读30本染梦世界寻梦者笔记");
        add("task.pasterdream.阅读16本灯影之下寻梦者笔记", "阅读16本灯影之下寻梦者笔记");
        add("task.pasterdream.击杀200个暗影生物", "击杀200个暗影生物");
        add("task.pasterdream.阅读7本风之旅途寻梦者笔记", "阅读7本风之旅途寻梦者笔记");
        add("task.pasterdream.顺风飞行", "顺风飞行");
        add("task.pasterdream.逆风飞行", "逆风飞行");
        add("task.pasterdream.穿过破风帐幕次数", "穿过破风帐幕次数");
        add("task.pasterdream.完成天使的心跳挑战", "完成天使的心跳挑战");
        add("task.pasterdream.提交物品:", "提交物品:");
        add("task.pasterdream.已完成", "已完成");
        add("task_type.pasterdream.主世界任务", "主世界任务");
        add("task_type.pasterdream.染梦世界任务", "染梦世界任务");
        add("task_type.pasterdream.灯影之下任务", "灯影之下任务");
        add("task_type.pasterdream.风之旅途任务", "风之旅途任务");

        add(ModItems.SOUL_GEM_OF_AKIZUKI_AYANE.get(), "魔法使的灵魂石");
        add("tooltip.pasterdream.soul_gem_of_akizuki_ayane.1", "§7\"我将我遗留的魔法赠予你，让它替我与你同行，见证你所见的梦幻\"");
        add("tooltip.pasterdream.soul_gem_of_akizuki_ayane.2", "§7一位大魔法使为了保护自己残破的灵魂而制作的实验品，当她的灵魂重归完整后，这份物质化的灵魂也失去了意义。");
        add("tooltip.pasterdream.soul_gem_of_akizuki_ayane.3", "§7▪ §9每秒恢复 1.5 融梦能量");
        add("tooltip.pasterdream.soul_gem_of_akizuki_ayane.4", "§7▪ §9战技伤害 +40%");
        add("tooltip.pasterdream.soul_gem_of_akizuki_ayane.5", "§7▪ §9魔法伤害 +50%");
        add("tooltip.pasterdream.soul_gem_of_akizuki_ayane.6", "§7▪ §4融梦能量消耗翻倍");
        add("tooltip.pasterdream.soul_gem_of_akizuki_ayane.7", "§7▪ §4融梦能量低于 30 时，受到的伤害翻倍");
        add("tooltip.pasterdream.soul_gem_of_akizuki_ayane.8", "§7绫苒的专属遗物。");
        add("tooltip.pasterdream.soul_gem_of_akizuki_ayane.9", "§7主手shift右键恢复全部融梦能量，2 分钟内不消耗融梦能量且战技伤害与魔法伤害 +60%（冷却 4 分半钟）");
        add("tooltip.pasterdream.soul_gem_of_akizuki_ayane.10", "§6PasterDream: Reborn 文案");
        add("tooltip.pasterdream.soul_gem_of_akizuki_ayane.cooldown", "§c灵魂石的力量仍在冷却中");

        add(ModItems.MAGNIFYING_GLASS_OF_SHERRY.get(), "大侦探的放大镜");
        add("tooltip.pasterdream.magnifying_glass_of_sherry.1", "§7\"我的超级智慧告诉我该使用我的超级力量了！\"");
        add("tooltip.pasterdream.magnifying_glass_of_sherry.2", "§7其实北旭当时也不知道做什么遗物，不过他当时很喜欢橘雪莉，所以就这样了。");
        add("tooltip.pasterdream.magnifying_glass_of_sherry.3", "§7▪ §9挖掘速度 +50%");
        add("tooltip.pasterdream.magnifying_glass_of_sherry.4", "§7▪ §9近战伤害 +100%");
        add("tooltip.pasterdream.magnifying_glass_of_sherry.5", "§7▪ §9空手时伤害 +200%");
        add("tooltip.pasterdream.magnifying_glass_of_sherry.6", "§7▪ §4无法释放武器战技");
        add("tooltip.pasterdream.magnifying_glass_of_sherry.7", "§7▪ §9获得防火效果，免疫火焰伤害");
        add("message.pasterdream.skill_locked", "§c战技被锁，无法释放");
        add("tooltip.pasterdream.magnifying_glass_of_sherry.8", "§7bei_xu的专属遗物。");
        add("tooltip.pasterdream.magnifying_glass_of_sherry.9", "§6PasterDream: Reborn 文案");

        add(ModItems.DEBUG_TOOL.get(), "调试工具");
        add("tooltip.pasterdream.debug_tool.我将赐予你操控万物的能力", "§7LOGGER.info(\"我将赐予你操控万物的能力\");");
        add("tooltip.pasterdream.debug_tool.拿在手上右键点击打开屏幕", "§7System.out.println(\"拿在手上右键点击打开屏幕\");");
        add("tooltip.pasterdream.debug_tool.2884omgpy的专属遗物。", "§72884omgpy的专属遗物。");
        add("tooltip.pasterdream.debug_tool.PasterDream: Reborn 程序", "§6PasterDream: Reborn 程序");
        add("button.pasterdream.确认", "确认");
        add("button.pasterdream.取消", "取消");
        add("button.pasterdream.编辑NBT", "编辑NBT");
        add("error.pasterdream.无效的NBT", "无效的NBT");
        add("button.pasterdream.操作ItemHandler", "操作ItemHandler");
        add("button.pasterdream.操作FluidHandler", "操作FluidHandler");
        add("message.pasterdream.无ItemHandler", "无ItemHandler");
        add("message.pasterdream.无FluidHandler", "无FluidHandler");
        add("message.pasterdream.无EnergyStorage", "无EnergyStorage");
        add("message.pasterdream.可放电", "可放电");
        add("message.pasterdream.不可放电", "不可放电");
        add("message.pasterdream.可充电", "可充电");
        add("message.pasterdream.不可充电", "不可充电");
        add("button.pasterdream.充电", "充电");
        add("message.pasterdream.物品名称:", "物品名称:");
        add("message.pasterdream.物品ID:", "物品ID:");
        add("message.pasterdream.最大堆叠数量:", "最大堆叠数量:");
        add("message.pasterdream.是否防火:", "是否防火:");
        add("message.pasterdream.使用动画:", "使用动画:");
        add("message.pasterdream.最大耐久:", "最大耐久:");
        add("message.pasterdream.饱食度:", "饱食度:");
        add("message.pasterdream.饱和度:", "饱和度:");
        add("message.pasterdream.SAN值回复:", "SAN值回复:");
        add("message.pasterdream.融梦能量回复:", "融梦能量回复:");
        add("message.pasterdream.饮用后返还:", "饮用后返还:");
        add("message.pasterdream.食用时长:", "食用时长:");
        add("message.pasterdream.是否可一直食用:", "是否可一直食用:");
        add("message.pasterdream.是否为肉类:", "是否为肉类:");
        add("message.pasterdream.食用后获得效果:", "食用后获得效果:");
        add("message.pasterdream.,概率:", ",概率:");
        add("button.pasterdream.编辑BlockState", "编辑BlockState");
        add("error.pasterdream.无效的BlockState", "无效的BlockState");
        add("message.pasterdream.方块名称:", "方块名称:");
        add("message.pasterdream.方块ID:", "方块ID:");
        add("message.pasterdream.对应物品:", "对应物品:");
        add("message.pasterdream.自发光亮度:", "自发光亮度:");
        add("message.pasterdream.亮度遮挡:", "亮度遮挡:");
        add("message.pasterdream.是否遮挡天空光照:", "是否遮挡天空光照:");
        add("message.pasterdream.硬度:", "硬度:");
        add("message.pasterdream.抗爆系数:", "抗爆系数:");
        add("message.pasterdream.是否可燃:", "是否可燃:");
        add("message.pasterdream.点燃概率:", "点燃概率:");
        add("message.pasterdream.摩擦系数:", "摩擦系数:");
        add("message.pasterdream.速度系数:", "速度系数:");
        add("message.pasterdream.跳跃提升系数:", "跳跃提升系数:");
        add("message.pasterdream.是否具有随机刻:", "是否具有随机刻:");
        add("message.pasterdream.声音类型:", "声音类型:");
        add("message.pasterdream.地图颜色:", "地图颜色:");
        add("button.pasterdream.存入背包", "存入背包");
        add("button.pasterdream.取出流体", "取出流体");
        add("button.pasterdream.存入流体", "存入流体");
        add("button.pasterdream.删除实体", "删除实体");
        add("message.pasterdream.实体名称:", "实体名称:");
        add("message.pasterdream.实体ID:", "实体ID:");
        add("message.pasterdream.实体类型:", "实体类型:");
        add("message.pasterdream.实体UUID:", "实体UUID:");
        add("message.pasterdream.最大生命值:", "最大生命值:");
        add("message.pasterdream.当前生命值:", "当前生命值:");
        add("message.pasterdream.伤害吸收:", "伤害吸收:");
        add("message.pasterdream.生物效果:", "生物效果:");

        add(ModItems.IRIDESCENT_FAIRY_JADE.get(), "虹彩仙玉");
        add("tooltip.pasterdream.iridescent_fairy_jade.1", "§7\"某狐狸在一次炼金事故无意中整出来的奇异石头，拥有无穷的潜力\"");
        add("tooltip.pasterdream.iridescent_fairy_jade.2", "§7等等？怎么感觉这玩意这么像某个异世界的八尾狐的法器呢？");
        add("tooltip.pasterdream.iridescent_fairy_jade.3", "§7▪ §9提高50%远程弹幕速度，你的远程弹幕造成易伤II效果");
        add("tooltip.pasterdream.iridescent_fairy_jade.4", "§7▪ §9远程伤害无视无敌帧");
        add("tooltip.pasterdream.iridescent_fairy_jade.5", "§7▪ §9你的弓和弩在发射主弹幕的同时，发射随机射弹");
        add("tooltip.pasterdream.iridescent_fairy_jade.6", "§7Garam_1314的专属遗物。");
        add("tooltip.pasterdream.iridescent_fairy_jade.7", "§7\"让你找到了吗？好吧，算你赢了，那就送给你了，好好使用\"");
        add("tooltip.pasterdream.iridescent_fairy_jade.8", "§6PasterDream: Reborn 程序");

        // 琴雨梦装备
        add(ModItems.QYM_CAT_EARS.get(), "琴雨梦的猫耳发卡");
        add("tooltip.pasterdream.qym_cat_ears.san", "§7▪ §9精神值始终为精神值上限");
        add("tooltip.pasterdream.qym_cat_ears.set_bonus", "§7套装效果： §d沉眠长虹的少女");
        add("tooltip.pasterdream.qym_cat_ears.damage_reduce", "§f▪ §9获得80%伤害减免");
        add("tooltip.pasterdream.qym_cat_ears.magic_damage", "§f▪ §9攻击附带目标当前生命值5%的魔法伤害");
        add("tooltip.pasterdream.qym_cat_ears.dream_evasion", "§f▪ §9在梦境中时免疫一切伤害");
        add(ModItems.QYM_WIND_SHIRT.get(), "琴雨梦的凌风衬衫");
        add("tooltip.pasterdream.qym_wind_shirt.flight", "§7▪ §9获得飞行能力");
        add("tooltip.pasterdream.qym_wind_shirt.fall_immune", "§7▪ §9免疫摔落伤害");
        add(ModItems.QYM_SWAYING_SKIRT.get(), "琴雨梦的摇曳裙摆");
        add("tooltip.pasterdream.qym_swaying_skirt.energy", "§7▪ §9融梦能量始终为融梦能量上限");
        add(ModItems.QYM_CLOUD_BOOTS.get(), "琴雨梦的踏云之靴");
        add("tooltip.pasterdream.qym_cloud_boots.blink", "§7▪ §9瞬身术不再有冷却时间");
        add("tooltip.pasterdream.qym_cloud_boots.skill_cd", "§7▪ §9战技不再有冷却时间");

        // 附魔
        add("enchantment.pasterdream.swift_strike", "疾风连击");
        add("enchantment.pasterdream.shelter", "庇护");
        add("enchantment.pasterdream.gather_dream", "聚梦");
        add("enchantment.pasterdream.melt_dream_repair", "融梦修补");
        add("enchantment.pasterdream.heart_devour", "噬心诅咒");
        add("enchantment.pasterdream.heart_devour_repair", "噬心修补");
        add("enchantment.pasterdream.swift_strike.desc", "增加攻击速度。");
        add("enchantment.pasterdream.shelter.desc", "降低所受伤害。");
        add("enchantment.pasterdream.gather_dream.desc", "每级提升0.25融梦光环。");
        add("enchantment.pasterdream.melt_dream_repair.desc", "物品在背包中时消耗融梦能量修复自身耐久。");
        add("enchantment.pasterdream.heart_devour.desc", "每件附带此诅咒的护甲使你受伤时额外扣除等量理智。");
        add("enchantment.pasterdream.heart_devour_repair.desc", "物品在背包中时消耗理智修复自身耐久（0.1理智/1耐久）。");

        // 反击戒指
        add(ModItems.COUNTER_RING.get(), "反击戒指");
        add(ModItems.MELT_DREAM_ENERGY_RING.get(), "融梦光环戒指");
        add("tooltip.pasterdream.counter_ring.effect1", "§7▪ §9成功回避伤害时获得反击I （0:10）");
        add("tooltip.pasterdream.counter_ring.effect2", "§7▪ §9下一次攻击：攻击力+3 伤害+50%，命中后效果解除");
        add("tooltip.pasterdream.melt_dream_energy_ring.effect1", "§7▪ §9融梦能量+1/min");
        add("effect.pasterdream.counter_attack", "反击");
        add("effect.pasterdream.counter_attack.description", "增加战技伤害，下一次攻击后消失。");
        add("effect.pasterdream.memento", "寻梦者的祈愿");

        // 转身衣装
        add("tooltip.pasterdream.turnback_cloak.hotkey", "§7▪ §9默认按 §e%s §9启用衣装");
        add("tooltip.pasterdream.turnback_cloak.effect1", "§7▪ §9衣装启用后可以在90秒内自动回避6次伤害");
        add("tooltip.pasterdream.turnback_cloak.effect2", "§7▪ §9成功回避伤害后获得 反击I （0:10）");
        add("tooltip.pasterdream.turnback_cloak.cooldown", "§7▪ §9冷却时间：300秒");
        add("tooltip.pasterdream.turnback_cloak.energy_cost", "§7▪ §9融梦能量消耗：§c10");

        // 回避衣装
        add("tooltip.pasterdream.evasion_cloak.hotkey", "§7▪ §9默认按 §e%s §9启用衣装");
        add("tooltip.pasterdream.evasion_cloak.effect1", "§7▪ §9衣装启用后可以在90秒内将瞬身术的回避时间延长至0.6秒");
        add("tooltip.pasterdream.evasion_cloak.effect2", "§7▪ §9成功回避伤害后获得 反击I （0:10）");
        add("tooltip.pasterdream.evasion_cloak.cooldown", "§7▪ §9冷却时间：300秒");
        add("tooltip.pasterdream.evasion_cloak.energy_cost", "§7▪ §9融梦能量消耗：§c10");

        // 战争旗帜
        add(ModItems.WAR_FLAG.get(), "战争旗帜");
        add("tooltip.pasterdream.war_flag.effect1", "§7▪ §9击杀敌人获得战意效果，每击杀一个敌人增加1级，最高3级");
        add("tooltip.pasterdream.war_flag.effect2", "§7▪ §9效果持续期间增加攻击并提升回血速度");
        add("tooltip.pasterdream.war_flag.effect3", "§7▪ §9该效果可以共享给周围玩家");
        add("tooltip.pasterdream.war_flag.description", "§7§o--这面旗帜上流淌的暗影似乎在述说遥远的过往……");
        add("effect.pasterdream.war_flag", "战意");
        add("effect.pasterdream.war_flag.description", "装备战争旗帜后击杀敌人后获得，期间增加攻击力，并每击杀一个敌人增加1级。");
        add("effect.pasterdream.bind", "束缚");
        add("effect.pasterdream.bind.description", "被白厄剑的剑雨攻击后获得，获得该buff后，会无法移动。");
        add("effect.pasterdream.shadow_silence", "暗影沉默");
        add("effect.pasterdream.shadow_silence.description", "暗影生物获得该buff后，会失去释放技能的能力。");
        add("effect.pasterdream.restrainmove_block", "行动抑制");
        add("effect.pasterdream.restrainmove_block.description", "效果持续期间移除跳跃提升并强制禁用飞行。");
        add("effect.pasterdream.oppression", "压抑");
        add("effect.pasterdream.oppression.description", "效果期间降低理智光环。");
        add("effect.pasterdream.shadow_spyon", "暗影窥视");
        add("effect.pasterdream.shadow_spyon.description", "效果期间在主世界夜晚低亮度时概率触发暗影入侵事件。");
        add("message.pasterdream.shadow_intrude.start_1", "§5你感到一丝凉意，眼前被笼罩了一层黑雾");
        add("message.pasterdream.shadow_intrude.start_2", "§5附近的的影子开始蠕动");
        add("message.pasterdream.shadow_intrude.end", "§5影子归于平息……");
        add("message.pasterdream.shadow_intrude.end_1", "§7你对这些暗影生物会来到这里感到疑惑");
        add("message.pasterdream.shadow_intrude.end_2", "§7或许我们应该再去找一次无名……");

        // 灯与影选择界面
        add("gui.pasterdream.shadow_select_end.label_choose", "请根据自己的第一直觉做出选择");
        add("gui.pasterdream.shadow_select_end.label_outcome", "这会使探索在未来走向不同的结局");

        // 流体槽位操作提示
        add("gui.pasterdream.fluid_slot.hint", "用流体容器交互该槽位时，左键取液，右键注液");

        // 无名对话：第一次对话
        add("dialogue.pasterdream.nameless.first_1", "？？？：嗯……？");
        add("dialogue.pasterdream.nameless.first_2", "？？？：……你是怎么来到这里的？");
        add("dialogue.pasterdream.nameless.first_3", "？？？：已经很久没有人来到这里了……");
        add("dialogue.pasterdream.nameless.first_4", "？？？：虽然我知道你对于我的过去可能有兴趣，但是……经历了太多，我也不想回忆。");
        add("dialogue.pasterdream.nameless.first_5", "？？？：至于我的名字……时间过去太久，我也失去了曾经的\"自己\"。你就叫我\"无名\"吧。");
        add("dialogue.pasterdream.nameless.first_6", "无名：这里很危险。每次进入这个暗影地牢，它都会产生一些变化，是更多的威胁还是更多的宝藏……我也不得而知。");
        add("dialogue.pasterdream.nameless.first_7", "无名：请不要冒着生命危险探索这里，尽快离开吧。");
        add("dialogue.pasterdream.nameless.first_8", "无名：我为什么还在这里？因为我无法逃离，也不再想尝试逃离这里了。在你还可以回家的时候……尽快回头吧。");
        add("dialogue.pasterdream.nameless.first_9", "无名：……");
        add("dialogue.pasterdream.nameless.first_10", "无名：你为什么还在这里……");
        add("dialogue.pasterdream.nameless.first_11", "无名：一直待在这里只会侵蚀你的精神……我不能让你向下深入了，这种渴求未知的想法只会让阴影更容易控制你的精神……这也是为了你好。");
        add("dialogue.pasterdream.nameless.first_12", "无名：我不能让你继续留在这里了……请离开吧。");

        // 无名对话：第二次对话
        add("dialogue.pasterdream.nameless.second_1", "无名：你见到了它们出现在你的世界里？");
        add("dialogue.pasterdream.nameless.second_2", "无名：为什么它们会出现在灯影之下之外的世界……");
        add("dialogue.pasterdream.nameless.second_3", "无名：……抱歉，我走神了。问我曾阻止你的原因？");
        add("dialogue.pasterdream.nameless.second_4", "无名：就我所见而言，没多少人能在面对这些怪物之后还能生龙活虎的，看来你存在一些异于常人的地方。");
        add("dialogue.pasterdream.nameless.second_5", "无名：我能感受到你那超越常人的精神力……你应该是有自我意识地，主动地来到这片阴影中的吧？这样看来，你确实有使用那股力量的'资质'。");
        add("dialogue.pasterdream.nameless.second_6", "无名：这样看来，你确实有使用那股力量的'资质'。");
        add("dialogue.pasterdream.nameless.second_7", "无名：在这层下面，其实是一位已故之人的坟墓。我存在于此地也是为了信守那份承诺，'守护他的坟墓'的承诺。");
        add("dialogue.pasterdream.nameless.second_8", "无名：如果是你，或许能得到他的认可。");
        add("dialogue.pasterdream.nameless.second_9", "无名：如果你执意要斗争下去……那么就再次触碰下方的门扉吧，如果你确实得到了承认，门自然会打开。");
        add("dialogue.pasterdream.nameless.second_10", "无名：去抚摸暮影长床，无需考虑结果，只需做出遵从你内心的第一选择。");

        // 无名对话：选择后半（灯）
        add("dialogue.pasterdream.nameless.light_1", "无名：看起来，你已经选择了投身于光明，成为这里的一缕光芒。");
        add("dialogue.pasterdream.nameless.light_2", "无名：现在的你，身为'灯'的你，应该有实力去阻止祂，战胜祂。");
        add("dialogue.pasterdream.nameless.light_3", "无名：那么请启程去寻找吧，寻找亚伦柯斯的眼睛。");
        add("dialogue.pasterdream.nameless.light_4", "无名：祝愿你武运昌隆，在这次战斗后，依旧成为照亮黑夜的灯盏。");

        // 无名对话：选择后半（影）
        add("dialogue.pasterdream.nameless.shadow_1", "无名：看起来，你已经选择了融身于黑暗，成为这里的一丝阴影。");
        add("dialogue.pasterdream.nameless.shadow_2", "无名：现在的你，身为'影'的你，似乎有资格去接纳祂，融入祂。");
        add("dialogue.pasterdream.nameless.shadow_3", "无名：那么请启程去寻找吧，寻找亚伦柯斯的眼睛。");
        add("dialogue.pasterdream.nameless.shadow_4", "无名：祝愿你武运昌隆，在这次战斗后，依然能保持你生而为人的清醒。");

        // 无名对话：等待状态
        add("dialogue.pasterdream.nameless.wait", "无名：……");
        add("dialogue.pasterdream.nameless.busy", "无名：……（他正专注于与另一人的对话）");
        add("item.pasterdream.shadow_magicball_spawn_egg", "暗影魔法球刷怪蛋");
        add("item.pasterdream.shadow_tune_totem_spawn_egg", "暗影符文塔刷怪蛋");
        add("item.pasterdream.aaroncos_left_hand_spawn_egg", "亚伦柯斯之触-左手刷怪蛋");
        add("item.pasterdream.aaroncos_right_hand_spawn_egg", "亚伦柯斯之触-右手刷怪蛋");
        add("entity.pasterdream.aaroncos_left_hand", "亚伦柯斯之触-左手");
        add("entity.pasterdream.aaroncos_right_hand", "亚伦柯斯之触-右手");
        add("block.pasterdream.aaroncos_eye", "亚伦柯斯之眼");
        add("block.pasterdream.aaroncos_hand_chest", "亚伦柯斯之触战利品箱");
        add("block.pasterdream.aaroncos_arena_portals", "亚伦柯斯竞技场传送门");
        add("item.pasterdream.aaroncos_arena_create", "亚伦柯斯测试竞技场生成器");
        add("tooltip.pasterdream.aaroncos_arena_create", "§4创造模式物品");
        add("item.pasterdream.aaroncos_music_disc", "音乐唱片");
        add("item.pasterdream.aaroncos_music_disc.desc", "§dPasterDream§7 - 亚伦柯斯之触");
        add("item.pasterdream.pure_horror", "纯粹恐惧");
        add("tooltip.pasterdream.pure_horror", "§7它让我的脊椎发出了可怕的颤抖……");
        add("tooltip.pasterdream.dyedream_world_leapstone", "§7可搭建传送门框架；用染梦粉尘右键框架内部即可开启通往染梦世界的传送门");
        add("tooltip.pasterdream.dyedream_world_leapstone_0_2_0_test", "§c0.2.0版本独有测试");
        add("entity.pasterdream.shadow_magicball", "暗影魔法球");
        add("entity.pasterdream.shadow_tune_totem", "暗影符文塔");
        add("message.pasterdream.shadow_tune_totem.charging", "暗影符文塔正在蓄能");
        add("message.pasterdream.shadow_tune_totem.about_to_explode", "暗影符文塔即将发生爆破");
        add("block.pasterdream.shadow_vortex", "暗影漩涡");
        add("block.pasterdream.shadow_hand_trap", "暗影之手陷阱");
        add("block.pasterdream.shadow_brazier", "暗影火盆");
        add("block.pasterdream.shadow_blast_furnace_core", "暗影高炉核心");
        add("tooltip.pasterdream.shadow_hand_trap", "§7§o--你挖下来这个做什么？");
        add("message.pasterdream.shadow_brazier.need_candle", "需要用阴影蜡烛点燃火盆");
        add("message.pasterdream.shadow_brazier.lit", "火盆被点燃，但带来的并不是光明……");
        add("message.pasterdream.shadow_brazier.shadow_spread", "阴影从四周蔓延开来");
        add("message.pasterdream.shadow_brazier.extinguished", "火盆燃尽熄灭，坠落在地上破碎");
        add("message.pasterdream.shadow_brazier.key_dropped", "在火盆的夹层里掉落出一把钥匙");

        // 暗影地牢传送门消息
        add("message.pasterdream.broken_portal.too_low", "暗影地牢传送门核心Y轴过低，地牢结构无法生成");
        add("message.pasterdream.broken_portal.creative_repaired", "创造模式：核心无条件修复");
        add("message.pasterdream.broken_portal.need_materials", "双手持§e黑金属§f和§e影灯§f以修复核心");
        add("message.pasterdream.broken_portal.repaired", "核心已修复");
        add("message.pasterdream.broken_portal.lack_knowledge", "你还不知道如何修复这个核心");
        add("message.pasterdream.broken_portal.此暗影地牢中存在其他玩家", "此暗影地牢中存在其他玩家，请稍后再来或寻找并使用其他暗影地牢传送门");
        add("message.pasterdream.broken_portal.传送倒计时：", "传送倒计时：");
        add("message.pasterdream.broken_portal.已传送出暗影地牢内的掉落物", "已传送出暗影地牢内的掉落物");
        add("message.pasterdream.broken_portal.已传送出或清除暗影地牢内的其他生物", "已传送出或清除暗影地牢内的其他生物");

        //卡莱的调料瓶
        add(ModItems.CALAIS_SPICE_BOTTLE.get(), "卡莱的调料瓶");
        add("tooltip.pasterdream.calais_spice_bottle.effect1", "§7▪ §9食用速度+40%");
        add("tooltip.pasterdream.calais_spice_bottle.effect2", "§7▪ §9装备时获得卡莱料理X增益，攻击命中消耗层数，层数耗尽后需要进食补充，进食积累层数（每3饥饿度+1，上限X级）");
        add("tooltip.pasterdream.calais_spice_bottle.effect3", "§7▪ §9每消耗1层会获得随机效果");
        add("effect.pasterdream.calais_spice_bottle", "卡莱料理");
        add("effect.pasterdream.calais_spice_bottle.description", "装备卡莱调料瓶后获得，每次击中敌人后减少1层等级并获得随机效果，食用符合要求食物会恢复层数。");


        //鬼魂之面
        add(ModItems.GHOST_FACE.get(), "鬼魂之面");
        add("tooltip.pasterdream.ghost_face.effect.1", "§7▪ §9使用远程武器时，额外发射一发射弹，20%再发射一发");
        add("tooltip.pasterdream.ghost_face.effect.2", "§7▪ §9远程武器射弹无视无敌帧");
        add("tooltip.pasterdream.ghost_face.cooldown", "§7▪ §9复制弹幕效果有%s秒冷却");

        //特殊箭
        add(ModItems.TOXIC_SPORE_ARROW.get(), "毒孢箭");
        add("tooltip.pasterdream.toxic_spore_arrow.tooltip1","§9让被击中的目标染上剧毒");
        add("tooltip.pasterdream.toxic_spore_arrow.tooltip2","§7§o--比100个毒马铃薯更毒");
        add(ModItems.FRAGDREAM_ARROW.get(), "碎梦箭");
        add("tooltip.pasterdream.fragdream_arrow.tooltip1","§9击中物块或实体时造成范围伤害");
        add("tooltip.pasterdream.fragdream_arrow.tooltip2","§c无法回收");
        add(ModItems.MAGICAL_ARROW.get(), "魔法箭");
        add("tooltip.pasterdream.magical_arrow.tooltip1","§9追杀目标");
        add(ModItems.CHARGED_ARROW.get(), "充能箭");
        add("tooltip.pasterdream.charged_arrow.tooltip1","§9造成两次伤害，其中一次为魔法伤害");
        add("tooltip.pasterdream.charged_arrow.tooltip2","§7§o--1 = 2");
        add(ModItems.BLACKSTONE_ARROW.get(), "黑石箭");
        add(ModItems.CHAOTIC_ARROW.get(), "混沌箭");
        add("tooltip.pasterdream.chaotic_arrow.tooltip1","§9击中造成混乱，概率恢复理智，对暗影生物造成额外伤害");
        add("tooltip.pasterdream.chaotic_arrow.tooltip2","§9让弓获得损害精神的附魔来让它可以无限使用");
        add("tooltip.pasterdream.chaotic_arrow.tooltip3","§7§o--黑暗！服从！疯狂！");
        add(ModItems.BLAST_ARROW.get(), "爆破箭");
        add("tooltip.pasterdream.blast_arrow.tooltip1","§9击中物块或实体造成一次爆炸并破坏方块，当心炸到自己！");
        add("tooltip.pasterdream.blast_arrow.tooltip2","§c无法回收");
        add("tooltip.pasterdream.blast_arrow.tooltip3","§7§o--让我们整点“爆破性”的东西");
        add(ModItems.CONGEAL_WIND_ARROW.get(), "凝风箭");
        add("tooltip.pasterdream.congeal_wind_arrow.tooltip1","§9比一般箭速度更快，且可以更大程度击退敌人");
        add("tooltip.pasterdream.congeal_wind_arrow.tooltip2","§9箭矢可以穿透目标");
        add(ModItems.DEW_ARROW.get(), "露滴箭");
        add("tooltip.pasterdream.dew_arrow.tooltip1","§9无视水阻，如果目标在水中，造成额外伤害");
        add("tooltip.pasterdream.dew_arrow.tooltip2","§9击中目标时恢复1氧气");

        // 进度 - 故事
        add("advancements.pasterdream.story.root.title", "帕斯特之梦");
        add("advancements.pasterdream.story.root.description", "以心之祈愿为始");
        add("advancements.pasterdream.story.pure_and_flawless.title", "纯洁无瑕");
        add("advancements.pasterdream.story.pure_and_flawless.description", "获得一朵苍白雪莲");
        add("advancements.pasterdream.story.use_pale_boneneedle.title", "哦，痛！");
        add("advancements.pasterdream.story.use_pale_boneneedle.description", "使用苍白骨针在梦境中醒来");
        add("advancements.pasterdream.story.human_falls_out_of_dream.title", "人类坠出梦境");
        add("advancements.pasterdream.story.human_falls_out_of_dream.description", "你一时分不清你的痛是摔出来的还是被骨针扎出来的");
        add("advancements.pasterdream.story.dyedream_crack.title", "染梦裂隙");
        add("advancements.pasterdream.story.dyedream_crack.description", "在下一次的梦中醒来，裂隙会与你的梦境共鸣。");
        add("advancements.pasterdream.story.dyedream_world.title", "哥德堡安眠曲");
        add("advancements.pasterdream.story.dyedream_world.description", "访问染梦之境");
        add("advancements.pasterdream.story.dyedream_biomes.title", "山河入梦");
        add("advancements.pasterdream.story.dyedream_biomes.description", "踏遍染梦世界的每一处群系。");
        add("advancements.pasterdream.story.misty_dreaming_lotus.title", "冶梦花莲");
        add("advancements.pasterdream.story.misty_dreaming_lotus.description", "依照寻梦者的提示，在冶梦莲四周种下花草完成花园解密，冶梦的花莲将化作迷梦冶梦莲。");
        add("advancements.pasterdream.story.queer_soup.title", "梦随风起");
        add("advancements.pasterdream.story.queer_soup.description", "合成奇异炖菜，迷梦萦绕于心。风将带着你的梦，飞向天空的尽头。");
        add("advancements.pasterdream.story.dream_fertilizer.title", "不可食用果冻");
        add("advancements.pasterdream.story.dream_fertilizer.description", "制作并使用衍梦肥泥挥洒梦境的土地");
        add("advancements.pasterdream.story.dyedream_dust.title", "把梦捧在手心里!");
        add("advancements.pasterdream.story.dyedream_dust.description", "从这个世界探寻它的踪迹");
        add("advancements.pasterdream.story.melt_dream_crystal_fragment.title", "熔融于梦");
        add("advancements.pasterdream.story.melt_dream_crystal_fragment.description", "收集到一颗融梦水晶碎片");
        add("advancements.pasterdream.story.melt_dream_full_set.title", "织梦为铠");
        add("advancements.pasterdream.story.melt_dream_full_set.description", "穿戴全套融梦水晶装备，触发「融梦守护」");
        add("advancements.pasterdream.story.glass_jar_of_dream_juice.title", "好梦在何方");
        add("advancements.pasterdream.story.glass_jar_of_dream_juice.description", "制作并饮用梦境果汁，在睡梦中前往染梦之境");
        add("advancements.pasterdream.story.dream_accumulator.title", "尘埃落定");
        add("advancements.pasterdream.story.dream_accumulator.description", "首次打开蓄梦池");
        add("advancements.pasterdream.story.melt_dream_liquid_bucket.title", "百味杂陈");
        add("advancements.pasterdream.story.melt_dream_liquid_bucket.description", "获得一桶融梦涌泉");
        add("advancements.pasterdream.story.create_pliers.title", "太陽とレインボ一");
        add("advancements.pasterdream.story.create_pliers.description", "制作一把园艺钳");
        add("advancements.pasterdream.story.galaxy_jelly.title", "星辰凝胶");
        add("advancements.pasterdream.story.galaxy_jelly.description", "获得星河果冻，一种能在梦境中的深海秘宝和箱子中找到的果冻，它能让你飞至云霄。");
        add("advancements.pasterdream.story.eat_galaxy_jelly_on_high_height.title", "太空专业配音员");
        add("advancements.pasterdream.story.eat_galaxy_jelly_on_high_height.description", "在建筑高度上限吃下星河果冻……卡兹这下有伴了……");
        add("advancements.pasterdream.story.look_at_pink_sheep.title", "方块人会梦见粉红羊吗");
        add("advancements.pasterdream.story.look_at_pink_sheep.description", "方块人当然只会梦见方块羊");

        // 进度 - 冒险拓展
        add("advancements.pasterdream.adventure.forgotten_sword_tomb.title", "被遗忘的剑冢");
        add("advancements.pasterdream.adventure.forgotten_sword_tomb.description", "发现失落剑冢，深藏于丛林深处的剑冢");
        add("advancements.pasterdream.story.get_the_lost_sword.title", "遗忘之剑");
        add("advancements.pasterdream.story.get_the_lost_sword.description", "获得失落之剑，它与丛林的力量似乎共鸣……");
        add("advancements.pasterdream.story.lamp_shadow_root.title", "侵染教堂");
        add("advancements.pasterdream.story.lamp_shadow_root.description", "阅读寻梦者笔记\"侵染教堂-黑面\"");
        add("advancements.pasterdream.story.bastion_guard.title", "据点守卫");
        add("advancements.pasterdream.story.bastion_guard.description", "完成暮影之笼的据点守卫事件");
        add("advancements.pasterdream.story.enter_lamp_shadow_world.title", "灯影之下");
        add("advancements.pasterdream.story.enter_lamp_shadow_world.description", "深入世界中最黑暗的一面");
        add("advancements.pasterdream.story.sleep_with_shadow.title", "于影共眠");
        add("advancements.pasterdream.story.sleep_with_shadow.description", "利用自制的暮影长床前往灯影");
        add("advancements.pasterdream.story.shadow_blast_furnace_core.title", "暗炉之心");
        add("advancements.pasterdream.story.shadow_blast_furnace_core.description", "获得暗影高炉核心");
        add("advancements.pasterdream.story.chocolate_000.title", "0.0.0 巧克力");
        add("advancements.pasterdream.story.chocolate_000.description", "制作并获得黑金属粒");
        add("advancements.pasterdream.story.broken_note.title", "浸影回忆");
        add("advancements.pasterdream.story.broken_note.description", "获得一张灯影之下梦境的笔记残片");
        add("advancements.pasterdream.story.dyedream_broken_note.title", "染梦残页");
        add("advancements.pasterdream.story.dyedream_broken_note.description", "获得一张染梦世界的笔记碎片");
        add("advancements.pasterdream.story.research_table.title", "于影研读");
        add("advancements.pasterdream.story.research_table.description", "制作研究台以解析笔记");
        add("advancements.pasterdream.story.shadow_prisoner.title", "困顿囚徒");
        add("advancements.pasterdream.story.shadow_prisoner.description", "修复暗影地牢传送门并进入暗影地牢");
        add("advancements.pasterdream.story.shadow_choice.title", "灯与影");
        add("advancements.pasterdream.story.shadow_choice.description", "做出灯与影的选择");
        add("advancements.pasterdream.story.talent_light.title", "信仰光明");
        add("advancements.pasterdream.story.talent_light.description", "在灯与影的选择中选择光明");
        add("advancements.pasterdream.story.talent_shadow.title", "暗影仆从");
        add("advancements.pasterdream.story.talent_shadow.description", "在灯与影的抉择中选择暗影");
        add("advancements.pasterdream.story.defeat_aaroncos.title", "吹影镂尘");
        add("advancements.pasterdream.story.defeat_aaroncos.description", "击败亚伦柯斯之触");
        add("advancements.pasterdream.story.shadow_alloy_full_set.title", "与影同袍");
        add("advancements.pasterdream.story.shadow_alloy_full_set.description", "穿戴全套暗影合金装备，触发「黑暗守望」");
        add("advancements.pasterdream.story.tame_friendly_ghost.title", "影中知己");
        add("advancements.pasterdream.story.tame_friendly_ghost.description", "用灵魂精华驯服一只友善怨魂");
        add("advancements.pasterdream.story.mark_wailing_shadow_ghost.title", "是……我杀了我？！");
        add("advancements.pasterdream.story.mark_wailing_shadow_ghost.description", "用纷争预言卡标记悲泣尖啸怨魂。");
        add("message.pasterdream.aaroncos_arena.need_progress", "尚未完成前置进度");
        add("message.pasterdream.aaroncos_arena.battle_in_progress", "有玩家正在挑战亚伦柯斯，暂不允许进入");
        add("message.pasterdream.aaroncos_arena.exit_countdown", "离开倒计时 %s秒");
        add("advancements.pasterdream.story.shadow_intrude_complete.title", "暗影入侵");
        add("advancements.pasterdream.story.shadow_intrude_complete.description", "完成暗影入侵事件");
        add("advancements.pasterdream.story.dig_up_a_tomb.title", "邻家有女初长成，力拔山兮气盖世");
        add("advancements.pasterdream.story.dig_up_a_tomb.description", "你……你把什么东西挖下来了？？？");
        add("advancements.pasterdream.new_standard_sword_drawing.title", "新概念拔剑");
        add("advancements.pasterdream.new_standard_sword_drawing.description", "因为你拔不出这把剑，气急败坏之下，索性你把你的敌人当作了开石头的工具！");
        add("advancements.pasterdream.return_to_owner.title", "物归原主……？");
        add("advancements.pasterdream.return_to_owner.description", "你为什么要这么做？");
        add("advancements.pasterdream.craft_kusanagi.title", "丛林之力");
        add("advancements.pasterdream.craft_kusanagi.description", "做出草薙，一把蕴含了丛林力量的剑，它饥渴地寻求着亡魂……");
        add("advancements.pasterdream.get_murakumo_kusanagi.title", "刀下亡魂");
        add("advancements.pasterdream.get_murakumo_kusanagi.description", "通过杀戮，让草薙得到进一步进化");

        add("advancements.pasterdream.adventure.find_desert_fortress.title", "沙漠英灵");
        add("advancements.pasterdream.adventure.find_desert_fortress.description", "发现沙漠遗迹，里面住着一个还没完成遗愿的英灵，或许你应当考虑先杀死附近的敌人……");
        add("advancements.pasterdream.adventure.get_desert_sword.title", "英灵之剑");
        add("advancements.pasterdream.adventure.get_desert_sword.description", "从英灵的手中得到朔漠大剑，完成他的遗愿让这把武器得以进化");
        add("advancements.pasterdream.adventure.get_chenjingmen_desert_sword.title", "遗志已成");
        add("advancements.pasterdream.adventure.get_chenjingmen_desert_sword.description", "完成英灵的遗愿让朔漠大剑得以进化为『沉荆门』朔漠，看来那位曾经的英雄最终得以安息了……");

        // 进度 - 下界拓展
        add("advancements.pasterdream.get_molten_gold_ingot.title", "真金不怕火炼");
        add("advancements.pasterdream.get_molten_gold_ingot.description", "获得炙焰金锭，熔炼自下界的一种烫手的金矿石");
        add("advancements.pasterdream.craft_hellfire_sword.title", "炙热之剑");
        add("advancements.pasterdream.craft_hellfire_sword.description", "制作一把狱炎剑，它与一种极为可怕的亡灵生物掉落物有所共鸣");
        add("advancements.pasterdream.craft_inferno_sword.title", "炼狱之火");
        add("advancements.pasterdream.craft_inferno_sword.description", "为狱炎剑镶嵌一个下界之星来让它完成最终进化");

        // 进度 - 农牧业拓展
        add("advancements.pasterdream.get_deep_sea_treasure.title", "海之馈赠");
        add("advancements.pasterdream.get_deep_sea_treasure.description", "获得一份海洋的秘宝，它来自于深海和染梦冻洋");
        add("advancements.pasterdream.get_super_deep_sea_treasure.title", "To wish upon a satellite……");
        add("advancements.pasterdream.get_super_deep_sea_treasure.description", "获得更高级的海洋秘宝，你应该为此找到一个更强大的钓竿……");
        add("advancements.pasterdream.get_blue_dew.title", "海洋之泪");
        add("advancements.pasterdream.get_blue_dew.description", "获得湛蓝露滴，它来自于深海的海洋秘宝");
        add("advancements.pasterdream.get_blue_heart_of_the_sea.title", "深蓝之心");
        add("advancements.pasterdream.get_blue_heart_of_the_sea.description", "获得蔚蓝海洋之心，你会知道什么武器需要用上它的……");
        add("advancements.pasterdream.get_beihairuo_tide_sword.title", "潮汐之神");
        add("advancements.pasterdream.get_beihairuo_tide_sword.description", "获得『北海若』引潮，它掌握着潮涌和激流的力量……");

        // 进度 - 染梦珍藏
        add("advancements.pasterdream.root_dyedream_treasure.title", "染梦珍藏");
        add("advancements.pasterdream.root_dyedream_treasure.description", "在粉红的世界又会有什么宝藏。");
        add("advancements.pasterdream.get_sand_of_time.title", "你的时间非常值钱");
        add("advancements.pasterdream.get_sand_of_time.description", "获得时之沙，一个可以转换昼夜的沙漏，不过它工作完以后会休息……");
        add("advancements.pasterdream.get_broken_hero_sword.title", "日食遗物");
        add("advancements.pasterdream.get_broken_hero_sword.description", "获得断裂英雄剑。等等？这个玩意不是打一个大扑棱蛾子掉的吗？");
        add("advancements.pasterdream.get_terra_sword.title", "和乌龟赛跑");
        add("advancements.pasterdream.get_terra_sword.description", "获得大地之刃，你应该考虑会不会被从天而降的乌龟砸死。");
        add("advancements.pasterdream.get_boboji_curios.title", "啵啵鸡之梦");
        add("advancements.pasterdream.get_boboji_curios.description", "获得啵啵鸡的华丽飞羽。");
        add("advancements.pasterdream.get_allkinds_ring.title", "谁教你这么加点的？");
        add("advancements.pasterdream.get_allkinds_ring.description", "获得万象之戒，一个什么属性都加一点的戒指。");
        add("advancements.pasterdream.get_hiyori_butterfly_hairpin.title", "实妹相伴");
        add("advancements.pasterdream.get_hiyori_butterfly_hairpin.description", "获得妃爱的蝴蝶结发夹。");
        add("advancements.pasterdream.get_snow_vow_head.title", "永冻雪花");
        add("advancements.pasterdream.get_snow_vow_head.description", "获得雪下的誓言，配合博人传食用更佳。");
        add("advancements.pasterdream.get_star_wish_rod.title", "鱼儿如浩空繁星");
        add("advancements.pasterdream.get_star_wish_rod.description", "获得占星者的祈愿，去寻求海中更诱人的宝藏吧。");
        add("advancements.pasterdream.get_blessing_of_cecilia.title", "我恨你是一块木头");
        add("advancements.pasterdream.get_blessing_of_cecilia.description", "获得塞西莉亚的加护，比不死图腾更强大的保命饰品。");
        add("advancements.pasterdream.get_light_butterfly_curio.title", "黑夜蝴蝶");
        add("advancements.pasterdream.get_light_butterfly_curio.description", "获得夜明蝶，提供夜视的特殊蝴蝶，也许，你应当从最深邃的黑暗寻求升级它的东西。");
        add("advancements.pasterdream.get_qym_doll.title", "可爱即是正义");
        add("advancements.pasterdream.get_qym_doll.description", "获得娇小琴雨梦玩偶，请对她好一点。");
        add("advancements.pasterdream.get_terra_floating_island.title", "为什么不试试泰拉瑞亚呢？");
        add("advancements.pasterdream.get_terra_floating_island.description", "获得泰拉浮岛模型。请输入文本。");
        add("advancements.pasterdream.get_dream_harp_of_wanderer.title", "漂泊旅者之赠礼");
        add("advancements.pasterdream.get_dream_harp_of_wanderer.description", "获得漂泊旅者的染梦竖琴，列车漂泊旅者留下的赠礼。");
        add("advancements.pasterdream.get_worldtree_seedpod.title", "落叶归根 裂荚归冠");
        add("advancements.pasterdream.get_worldtree_seedpod.description", "获得世界树种荚。");
        add("advancements.pasterdream.get_sliver_bell.title", "希安喵！");
        add("advancements.pasterdream.get_sliver_bell.description", "获得银色铃铛，当你把从深邃黑暗找到的光明与之结合，它方能展现它的真实形态。");
        add("advancements.pasterdream.get_kaichu_omamori.title", "金狐的愿望");
        add("advancements.pasterdream.get_kaichu_omamori.description", "获得怀中御守，当你真正将正在睡觉的金色狐狸的梦变为现实，她会给予你这个特殊的纪念品。");
        add("advancements.pasterdream.story.enter_wind_journey.title", "风之旅途");
        add("advancements.pasterdream.story.enter_wind_journey.description", "进入风之旅途维度");
        add("advancements.pasterdream.story.condense_wind_dew.title", "凝风为露");
        add("advancements.pasterdream.story.condense_wind_dew.description", "合成风植萃取液");
        add("advancements.pasterdream.story.crystal_wind_runner.title", "晶凝风行");
        add("advancements.pasterdream.story.crystal_wind_runner.description", "获得风行者水晶");
        add("advancements.pasterdream.story.firefly_in_jar.title", "瓶中萤火");
        add("advancements.pasterdream.story.firefly_in_jar.description", "用生态玻璃罐右键捕获一只萤火虫");
        add("advancements.pasterdream.story.sea_bloom.title", "海的繁衍");
        add("advancements.pasterdream.story.sea_bloom.description", "用海带繁殖水母");
        add("advancements.pasterdream.story.congeal_wind.title", "风凝有形");
        add("advancements.pasterdream.story.congeal_wind.description", "获得凝结之风");
        add("advancements.pasterdream.story.congeal_wind_iron.title", "凝风锻铁");
        add("advancements.pasterdream.story.congeal_wind_iron.description", "获得凝风铁锭");
        add("advancements.pasterdream.story.lightning_in_bottle.title", "瓶中闪电");
        add("advancements.pasterdream.story.lightning_in_bottle.description", "合成雷电药剂瓶");
        add("advancements.pasterdream.story.summon_wind_knight.title", "破风的骑士");
        add("advancements.pasterdream.story.summon_wind_knight.description", "召唤破风骑士");
        add("advancements.pasterdream.story.fluffy_wind_alloy_full_set.title", "御风成甲");
        add("advancements.pasterdream.story.fluffy_wind_alloy_full_set.description", "穿戴全套萦风合金装备，触发「风雷之佑」");
        add("advancements.pasterdream.story.pulse_wind_runner_crystal.title", "风核脉动");
        add("advancements.pasterdream.story.pulse_wind_runner_crystal.description", "获得脉冲风行者水晶");
        add("advancements.pasterdream.story.wingless_bird.title", "展翅的无翼鸟");
        add("advancements.pasterdream.story.wingless_bird.description", "食用风行者果冻");
        add("advancements.pasterdream.story.break_wind_curtain.title", "乘风破幕");
        add("advancements.pasterdream.story.break_wind_curtain.description", "穿过破风幕帐");
        add("advancements.pasterdream.story.break_wind_curtain_hundred.title", "百幕穿行");
        add("advancements.pasterdream.story.break_wind_curtain_hundred.description", "累计穿过100次破风幕帐");
        add("advancements.pasterdream.story.angel_beats.title", "Angel Beats!");
        add("advancements.pasterdream.story.angel_beats.description", "完成三项飞行挑战，获得天使之翼");
        add("advancements.pasterdream.story.wind_journey_treasure.title", "云端珍藏");
        add("advancements.pasterdream.story.wind_journey_treasure.description", "打开风之旅途的融梦水晶箱");
        add("advancements.pasterdream.story.christmas_tree_island.title", "空岛的圣诞树");
        add("advancements.pasterdream.story.christmas_tree_island.description", "阅读圣诞树岛的笔记");
        add("advancements.pasterdream.story.wind_follow.title", "风伴你而行");
        add("advancements.pasterdream.story.wind_follow.description", "获得过顺风与逆风效果");
        add("advancements.pasterdream.story.wind_deadwind_flight.title", "逆风而进");
        add("advancements.pasterdream.story.wind_deadwind_flight.description", "在逆风效果下累计飞行10000格");
        add("advancements.pasterdream.story.wind_tailwind_flight.title", "御风而行");
        add("advancements.pasterdream.story.wind_tailwind_flight.description", "在顺风效果下累计飞行10000格");


        // 帕秋莉宝典
        add(ModItems.SENIORS_DREAM_BOOK.get(), "旧梦归引");
        add("pasterdream.seniors_dream", "旧梦归引");
        add("pasterdream.seniors_dream.catalyst.test", "测试");
        add("pasterdream.seniors_dream.catalyst.test.desc", "一个测试分类。");
        add("pasterdream.seniors_dream.entry.welcome", "欢迎");
        add("pasterdream.seniors_dream.entry.welcome.page0", "如果你能看到这段文字，说明宝典工作正常！");
        add("pasterdream.seniors_dream.landing_text", "欢迎来到《帕斯特之梦：重生》，此模组是《帕斯特之梦》的重制版。在保证原有内容的前提下，对游戏内容和流程进行一定优化，通过此书可以了解到缺失的引导和物品信息。那么寻梦者，愿星河入梦，枕畔有风。");

        // 分类
        add("pasterdream.seniors_dream.category.rules", "机制介绍");
        add("pasterdream.seniors_dream.category.rules.desc", "本篇介绍模组中的机制");
        add("pasterdream.seniors_dream.category.rules_shadow_difficulty", "暗影难度系统");
        add("pasterdream.seniors_dream.category.rules_shadow_difficulty.desc", "随着你在疯狂的泥潭中越陷越深，阴影中的存在也开始注意到你。它们并非幻觉——当你的精神防线足够薄弱时，暗影生物便会在你周围的黑暗中显形。你的理智越是不堪一击，它们出现得就越频繁，种类也越是可怖。$(br)--暗影侵袭");

        // 融梦能量
        add("pasterdream.seniors_dream.entry.meltdream", "融梦能量");
        add("pasterdream.seniors_dream.entry.meltdream.page0", "在屏幕的左下角，有一个能量条一般的图标，即为融梦能量。对于拥有战技的武器，右键可以消耗融梦能量来触发相应战技。");
        add("pasterdream.seniors_dream.entry.meltdream.page1", "融梦能量条界面展示。");
        add("pasterdream.seniors_dream.entry.meltdream.page2", "融梦能量的获取途径：$(br)每开启一个融梦水晶箱可以获得2点融梦能量；$(br)食用部分食物可以获得一定融梦能量；$(br)佩戴部分饰品也可以恢复融梦能量，主要为融梦光环戒指和世界树种荚。");
        add("pasterdream.seniors_dream.entry.meltdream.page3", "与融梦能量相关的部分物品展示。");

        // san值
        add("pasterdream.seniors_dream.entry.san", "san值");
        add("pasterdream.seniors_dream.entry.san.page0", "或许你也已经注意到了，在你屏幕的右下角有一个大脑一样的图标，即为san值。");
        add("pasterdream.seniors_dream.entry.san.page1", "san值界面展示。");
        add("pasterdream.seniors_dream.entry.san.page2", "随着san值产生变化，你的状态也会发生变化，当你精神抖擞时，你就会感到振奋。当你慢慢开始失去理智时，你的状态也会从“不振”一路滑向疯狂的深渊。");
        add("pasterdream.seniors_dream.entry.san.page3", "环境带来的san值变化：$(br)san值的变化受到你所处环境的影响，通常来说，你所处的生态群系和附近的光照会影响你的精神状态。");
        add("pasterdream.seniors_dream.entry.san.page4", "群系的影响主要表现为：$(br)在深暗之域和灯影之下之中，你的理智会丧失，逐步滑向疯狂的泥潭。$(br)在染梦世界之中，你会感到放松，理智也会缓慢恢复。$(br)除此之外，在其他群系不会对你的理智有什么明显影响。$(br)有的装备会带有“理智光环”的作用，它们会在环境影响之外进一步影响你的理智。");
        add("pasterdream.seniors_dream.entry.san.page5", "其他情况：$(br)阴影生物附近会有疯狂光环，导致你的理智丧失；有的装备也会吞噬你的理智；环境太过黑暗也会让你陷入疯狂。$(br)有些食物可以治愈你的精神，恢复你的san值；明亮的环境对你的精神也有好处；或者，你可以尝试直面黑暗，击杀阴影生物，说不定也能缓解你的疯狂。");
        add("pasterdream.seniors_dream.entry.san.page6", "与san值相关的部分物品展示。");

        // 瞬身术
        add("pasterdream.seniors_dream.entry.evasion", "瞬身术");
        add("pasterdream.seniors_dream.entry.evasion.page0", "默认按C键释放。使用瞬身术将会消耗2点饱食度，进行一段快速移动，且重置摔落高度。使用瞬身术会有短暂的无敌帧。默认冷却时间1秒，创造模式没有冷却时间。");
        add("pasterdream.seniors_dream.entry.evasion.page1", "在陆地上使用，会向准星所指向位置进行一段瞬时移动；$(br)在陆地潜行状态下使用，会向准星指向相反的位置进行一段瞬时移动；$(br)在水中使用，则准星在竖直方向的偏移不会有影响。");

        // 钓鱼
        add("pasterdream.seniors_dream.entry.fishing", "钓鱼");
        add("pasterdream.seniors_dream.entry.fishing.page0", "在闲暇时光，我们也许会坐在水边，拿着钓竿，接受海洋的恩赐（空军），现在在海洋附近钓鱼有可能钓出来自海洋深处的宝藏——深海秘宝，哪怕在梦境的辽阔海洋中，你也能甩出浮标，获得宝藏，你的幸运值越高，就越有可能获得深海秘宝，有的时候，你可能会获得闪耀着奇特光芒的深海秘宝……");
        add("pasterdream.seniors_dream.entry.fishing.page1", "也许，在梦境中钓出来的深海秘宝能获得一些较为独特的宝藏，比如色彩缤纷的水晶碎片，以及闪烁着光芒的一桶泉水……");

        // 暗影难度系统
        add("pasterdream.seniors_dream.entry.shadow_difficulty", "暗影难度");
        add("pasterdream.seniors_dream.entry.shadow_difficulty.page0", "暗影的难度等级由玩家和世界两部分组成。如果存在的效果与玩家的交互有关，则优先按照玩家难度决定，否则按照世界难度决定。");
        add("pasterdream.seniors_dream.entry.shadow_difficulty.page1", "暗影难度主要有四个等级：$(br)极简单：暗影侵袭几乎不会出现，即使出现也极其微弱。$(br)简单：san<20%%时出现暗影侵袭。$(br)普通：san<60%%时开始出现暗影侵袭，怪物掉落物更加丰富。$(br)困难：san<82.5%%时就会出现暗影侵袭，其生命和攻击力翻倍，战利品也会翻倍。");

        add("pasterdream.seniors_dream.entry.shadow_creature_behavior", "暗影生物特殊行为详解");
        add("pasterdream.seniors_dream.entry.shadow_creature_behavior.page0", "当暗影难度不低于“简单”这一等级时，部分暗影生物会有特殊技能：$(br)暗影傀儡将会使用冲击波，造成更高伤害。$(br)暗影之手的攻击会夺取玩家的理智。$(br)恐怖尖喙会发出吼叫，降低玩家的理智值（包括玩家现实中的理智）。$(br)悲泣尖啸鬼魂会召唤普通怨魂。");

        // 此梦先觉
        add("pasterdream.seniors_dream.category.foretold_dream", "此梦先觉");
        add("pasterdream.seniors_dream.category.foretold_dream.desc", "此类别介绍原版的维度中的新增机制和知识");
        add("pasterdream.seniors_dream.category.foretold_dream_items", "新增物品");
        add("pasterdream.seniors_dream.category.foretold_dream_items.desc", "原版维度中新增的物品。");
        add("pasterdream.seniors_dream.category.foretold_dream_structures", "新增结构");
        add("pasterdream.seniors_dream.category.foretold_dream_structures.desc", "原版维度中的新增结构。");

        // 钛金
        add("pasterdream.seniors_dream.entry.titanium", "钛金");
        add("pasterdream.seniors_dream.entry.titanium.page0", "在主世界的深层地下，有时会发现一种名为钛金的矿石，需要比铁更强大更坚硬的材料制作成的镐来采集，和大部分矿石一样，可以通过时运附魔获得更多粗矿。使用钛金制成的工具会比钻石制作而来的工具稍稍趁手一点，或许，你可以在钛金制品中引入来自梦境的力量……");
        add("pasterdream.seniors_dream.entry.titanium.page1", "——拥有极强耐腐蚀性的钛金，即使久经风霜仍熠熠生辉；就像那段未醒的梦，时隔许久再次回味也宛如昨日。");

        // 炙焰金
        add("pasterdream.seniors_dream.entry.molten_gold", "炙焰金");
        add("pasterdream.seniors_dream.entry.molten_gold.page0", "当你在下界的深层探索时，可以发现一种闪耀着奇特光芒，类似黄金的矿石，这种奇特的矿石只需要铁镐就能挖掘，也可以享受时运的加成。当你拿着炙焰金制作成的工具时，你可以右键消耗你的饱食度来获取迅捷效果。制成的剑和镐好像也有更强的升级……");
        add("pasterdream.seniors_dream.entry.molten_gold.page1", "——在烈火与热浪中锻成的一种金属，如果真的想要获取它的力量，或许需要身赴火海的决心。");

        // 灵魂粉尘
        add("pasterdream.seniors_dream.entry.soul_dust", "灵魂粉尘");
        add("pasterdream.seniors_dream.entry.soul_dust.page0", "下界的灵魂沙峡谷有时会出现夹杂着一些白色物质的奇怪的灵魂土，它们被称作灵魂矿土，把它们挖掉会获得灵魂粉尘。这些矿土可以空手挖掘，不过，用工具挖掘不仅更快，而且使用有时运附魔的工具还能获得更多灵魂粉尘。灵魂粉尘可以用来合成灵魂精华，而灵魂精华可以用来制作项链原胚、戒指原胚和腰带原胚，进而加工成各种饰品。");
        add("pasterdream.seniors_dream.entry.soul_dust.page1", "——愿在下界永无安宁的亡魂得到解脱，愿行于梦中的寻梦者给予逝者以生者的宁静。");

        // 回响升级套件
        add("pasterdream.seniors_dream.entry.sculk_upgrade", "回响升级套件");
        add("pasterdream.seniors_dream.entry.sculk_upgrade.page0", "覆灭的王朝无法重见天日，寄存的力量却源源不绝。现在，你已经击溃了这里最强的守卫，试着将它注入进下界合金防具之中，让这来自远古文明的禁忌力量为你所用吧。升级后的回响套装不仅更加坚实，还会给予你来自回响的庇护，让你不再受到幽匿的恐吓，哪怕面对更加深邃的黑暗，回响的力量也会给予你一点勇气。");
        add("pasterdream.seniors_dream.entry.sculk_upgrade.page1", "——穿上回响套装的时候，感受到的不只是力量，还有一股更为深邃更为古老的黑暗与恐惧缠绕在我的耳边，挥之不去，它就像噩梦一般，在呼唤我去拥抱它……");

        // 狱炎剑
        add("pasterdream.seniors_dream.entry.inferno_sword", "『融骸』狱炎剑");
        add("pasterdream.seniors_dream.entry.inferno_sword.page0", "利用远古残骸，配上烈焰粉和炙焰金块来强化炙焰金剑后，它会升级成狱炎剑。这把剑会给予敌人长时间的烈焰炙烤，如果敌人原本就在承受着火焰的灼烧，那么，这把剑会延长他们受到折磨的时间。");
        add("pasterdream.seniors_dream.entry.inferno_sword.page1", "你也可以用下界之星和下界砖在锻造台进一步强化这把武器。强化后，这把剑获名『融骸』，它变得更加沉重，每一次挥砍都会迸发熔岩爆炸，将周围的敌人一并卷入火海，持续灼烧他们。$(br)——浴身于战火，铸炼于战砧。");

        // 草薙
        add("pasterdream.seniors_dream.entry.kusanagi", "『天丛云』草薙");
        add("pasterdream.seniors_dream.entry.kusanagi.page0", "这把名为「草薙」的剑如同钻石所制造而成的剑一般锋利，同时，这把剑也会让它所伤害的生物染上痛苦的剧毒。而当有两百个生命成为这把剑的刀下亡魂时，它便会展现出它作为神器的完全威能——草薙不仅更加锋利，每一次挥砍都会迸发出剧毒的尖刺射弹，凡被命中的生命都将遭受更长时间的剧毒摧残。");
        add("pasterdream.seniors_dream.entry.kusanagi.page1", "——这把剑虽说叫天丛云剑，但是本模组没有八岐大蛇，这把剑也不能用来当作圣遗物召唤英灵，更不能解放宝具给敌对生物来个八岐怒涛。");

        // 引潮
        add("pasterdream.seniors_dream.entry.tide_sword", "『北海若』引潮");
        add("pasterdream.seniors_dream.entry.tide_sword.page0", "某一日，你感觉到深海秘宝中发现的蔚蓝露滴与你合成的引潮剑产生了共鸣，于是，你将蔚蓝露滴进一步打磨，配合你的海晶碎片，试着在锻造台上把它们镶嵌在引潮剑中。现在，这把剑被冠以了古代的海神之名，不仅更加锋利，持有者还可以主动释放「北海潮涌」，在水中快速冲刺。另外，如果你的敌人在水中和你战斗，那么你释放北海潮涌之后，下一次斩击将会更加致命。");
        add("pasterdream.seniors_dream.entry.tide_sword.page1", "——九河横流归海若，孤峰俯眺慑天吴。");

        // 朔漠
        add("pasterdream.seniors_dream.entry.desert_sword", "『沉荆门』朔漠");
        add("pasterdream.seniors_dream.entry.desert_sword.page0", "埋葬于荒漠的战士并未安息，现在，该你去完成他的遗志了。满足他的遗愿后，他会帮你释放朔漠大剑的全部力量，这把古老的英雄之剑也恢复了它的真名——『沉荆门』朔漠，它不仅恢复了以往的锋利，还可以赋予它的持有者「绝地反击」的能力。");
        add("pasterdream.seniors_dream.entry.desert_sword.page1", "启动绝地反击后，你会短暂获得更多的生命来忍受攻击，而你受的伤越多，你接下来的反击一刀将会越致命。$(br)——回首妖氛未扫，问人间、英雄何处？");

        // 深海秘宝
        add("pasterdream.seniors_dream.entry.deep_sea_treasure", "深海秘宝");
        add("pasterdream.seniors_dream.entry.deep_sea_treasure.page0", "当你在各个维度钓鱼时，有时会发现这种精致的小箱子，打开它会有一些小宝藏，而你的幸运程度则会影响开出的宝藏稀有度。另外，有些秘宝似乎散发着光芒，看样子里面的宝藏也不一般。除了一些常规的物品外，据说还有一把来自深海的武器，以及一些源于梦中的珍藏。");
        add("pasterdream.seniors_dream.entry.deep_sea_treasure.page1", "或许，可以试试去梦里钓一钓好运？$(br)——融梦于海，等等，什么叫开出来了一只美西螈？");

        // 热能匕首
        add("pasterdream.seniors_dream.entry.thermal_dagger", "热能匕首");
        add("pasterdream.seniors_dream.entry.thermal_dagger.page0", "当你打开深海秘宝时，有可能会获得这种奇怪的小匕首，当主手持有这把匕首时，你的游泳速度会更快。这把匕首的速度和锋利度都略胜铁剑一筹，有趣的是，你拿这把武器去攻击敌人时，会有滋滋冒油的炙烤声。");
        add("pasterdream.seniors_dream.entry.thermal_dagger.page1", "过去曾有天外来客坠落在海洋中，在迷航中寻求回家的道路，这把奇特的匕首想必就是出自于那位天外来客之手。$(br)——温馨提示：本匕首并不能拿去单挑死神利维坦，离开海洋请自查是否感染卡拉病毒。");

        // 福灵果冻
        add("pasterdream.seniors_dream.entry.fortune_jelly", "福灵果冻");
        add("pasterdream.seniors_dream.entry.fortune_jelly.page0", "在探索这个世界的过程中，你应该已经在某些宝箱中找到了这种绿色的果冻。吃下这种QQ弹弹的小东西会让幸运女神多予你一份眷顾。");
        add("pasterdream.seniors_dream.entry.fortune_jelly.page1", "虽然没能研究明白这种果冻是如何制成的，但是貌似能利用炼药的方法提取一下其中的好运。");

        // 研钵
        add("pasterdream.seniors_dream.entry.mortar", "研钵");
        add("pasterdream.seniors_dream.entry.mortar.page0", "古代的炼金术士用研钵这种工具来辅助他们炼制药剂，帮助他们追求点石成金的第五元素。当然，无需研究炼金术的你可以用这种工具制作一些存在于梦境中的染料。$(br)你可以在研钵里存入液体。在液体区域右键存入液体，左键取出液体。你需要把它放在工作台上来制作染梦染料和其他可以用研钵制作的东西。制作完成后，研钵可以回收，但是研钵里存储的液体会被消耗");
        add("pasterdream.seniors_dream.entry.mortar.page1", "——过去的人们用它来追寻太一之奇迹，而现在行于梦幻的人们用它来提纯梦境的神秘");

        // 精铸工坊
        add("pasterdream.seniors_dream.entry.weapon_workshop", "精铸工坊");
        add("pasterdream.seniors_dream.entry.weapon_workshop.page0", "随着工具的升级，你的工作台慢慢开始难以胜任工具制作的任务。于是，你将目光转向村庄中铁匠铺的设备，不过你似乎无法将其复现……$(br)或许，你需要稍稍破费一下，和村庄的工具匠多交易几次，等到他成为了大师后，应该就会愿意卖给你精铸工坊的搭建蓝图了吧。$(br)另外，通过这种工坊，似乎还可以利用你找到的强化石。");
        add("pasterdream.seniors_dream.entry.weapon_workshop.page1", "——早在中世纪就存在这种设备和技术，虽然古老，但是它们足够我用来打造更强大的工具了。");

        // 染梦空岛
        add("pasterdream.seniors_dream.entry.dyedream_sky_island", "染梦空岛");
        add("pasterdream.seniors_dream.entry.dyedream_sky_island.page0", "初来之时，你会在主世界发现这种粉红色的空岛，它的存在似乎有那么一些不合理，就像是……梦一般。登上这座岛，就能看到一道奇怪的裂隙。第一次接触没有直接反应，但会让你做一个奇怪的梦。醒来后，你发现有一份笔记神秘地出现在你的口袋里，你或许应当在阅读完这份神秘的笔记后，重新去触碰那道裂隙……$(br)——如果说这座空岛就是梦境力量的映射，那当穿过裂隙，我究竟身处的是「现实」还是「梦境」？");
        add("pasterdream.seniors_dream.entry.dyedream_sky_island.page1", "");

        // 失落剑冢
        add("pasterdream.seniors_dream.entry.the_lost_sword_tomb", "失落剑冢");
        add("pasterdream.seniors_dream.entry.the_lost_sword_tomb.page0", "失落剑冢是一个只能在丛林群系发现的结构，中间有一把插在石头里面的石中剑，需要用大力出奇迹的方法才能拔出来，除非……$(br)获取到的失落之剑可以赋予丛林的力量升级为草薙，不过这柄剑似乎有点嗜杀，试着满足它，也许可以引出它所没表现出来的更多强大力量……");
        add("pasterdream.seniors_dream.entry.the_lost_sword_tomb.page1", "");

        // 渔夫小屋
        add("pasterdream.seniors_dream.entry.fisherman_hut", "渔夫小屋");
        add("pasterdream.seniors_dream.entry.fisherman_hut.page0", "在主世界的沙滩群系，你有时会发现这种渔夫小屋，这是离开村庄，独自在海边谋生的渔夫村民的家。你可以在屋子里的宝箱找到渔夫村民在海中打捞出来的宝藏。$(br)当然，有时候里面也会有深海秘宝，或许渔夫不知道怎么打开，所以只是珍藏着，真是买椟还珠。");
        add("pasterdream.seniors_dream.entry.fisherman_hut.page1", "——我相信他们一定有着其他理由才会独自来到海边生活，或许，这片深海里还有更深的秘密。");

        // 沙漠遗迹
        add("pasterdream.seniors_dream.entry.desert_fortress", "沙漠遗迹");
        add("pasterdream.seniors_dream.entry.desert_fortress.page0", "在主世界的沙漠里，有时会发现这种奇怪的遗迹，看来似乎已经被掠夺者和尸壳占领，或许你可以在探索之余顺手处理掉这些敌人……");
        add("pasterdream.seniors_dream.entry.desert_fortress.page1", "");
        add("pasterdream.seniors_dream.entry.desert_fortress.page2", "传说中，那里埋葬着一位未完成遗志的战士，被深埋于地下，等待着能有一位迷途的旅行者前来，来完成他的遗愿，继承他的衣钵……");
        add("pasterdream.seniors_dream.entry.desert_fortress.page3", "");

        // 暮影之笼
        add("pasterdream.seniors_dream.entry.twilight_lantern", "暮影之笼");
        add("pasterdream.seniors_dream.entry.twilight_lantern.page0", "卡莱在前往灯影之下后，使用暗影的力量离开，虽然她违背了与暗影的约定，独自将前往黑暗梦境的后手封存在了下界的最顶端，并用染梦床将其镇压。但笼子终究无法完全封锁住暗影的力量。现如今暗影已经溢出，而你也在了解到足够多的隐秘后，决定前往永暗的梦境中一探究竟。");
        add("pasterdream.seniors_dream.entry.twilight_lantern.page1", "");
        add("pasterdream.seniors_dream.entry.twilight_lantern.page2", "既然你意已决，那么就去用融梦水晶碎片点燃笼子吧，这时笼子会更溢出更多暗影力量，而当你见证这场暗影怪物的狂欢之后，于暮影长床上入眠，便可进入那流淌黑暗的梦。");
        add("pasterdream.seniors_dream.entry.twilight_lantern.page3", "这将是一场无比艰险的恶战，所以，千万要做好见证最为阴暗的梦境的准备。");

        // 此梦先觉-新增buff效果
        add("pasterdream.seniors_dream.category.foretold_dream_buffs", "新增buff效果");
        add("pasterdream.seniors_dream.category.foretold_dream_buffs.desc", "模组中新增的buff效果。");

        add("pasterdream.seniors_dream.entry.rest", "休憩");
        add("pasterdream.seniors_dream.entry.rest.page0", "休憩是一种可以为玩家逐渐恢复san值的buff效果，每级增加1.2理智光环。$(br)通过在原版的床上躺下、身处娇小琴雨梦玩偶或者营火附近，玩家都可以获得该buff。");

        add("pasterdream.seniors_dream.entry.cheer_up", "振奋");
        add("pasterdream.seniors_dream.entry.cheer_up.page0", "当玩家san值>=90%%时获得的buff效果，具体效果为：$(br)瞬身术冷却时间-10%%；$(br)移动速度+0.05；$(br)攻击速度+0.05；$(br)战技冷却缩减+10%%。");

        add("pasterdream.seniors_dream.entry.lethargy", "不振");
        add("pasterdream.seniors_dream.entry.lethargy.page0", "当玩家san值<=60%%时获得的buff效果，具体效果为：$(br)瞬身术冷却时间+50%%；$(br)移动速度-10%%；$(br)攻击速度-0.1；$(br)战技冷却缩减-20%%。");

        add("pasterdream.seniors_dream.entry.trance", "恍惚");
        add("pasterdream.seniors_dream.entry.trance.page0", "当玩家san值<=40%%时获得的buff效果，具体效果为：$(br)瞬身术冷却时间+100%%；$(br)移动速度-20%%；$(br)攻击速度-0.2，攻击力-1；$(br)战技冷却缩减-50%%。");

        add("pasterdream.seniors_dream.entry.insane", "疯狂");
        add("pasterdream.seniors_dream.entry.insane.page0", "当玩家san值<=20%%时获得的buff效果，具体效果为：$(br)瞬身术冷却时间+200%%；$(br)移动速度-30%%；$(br)攻击速度-0.4，攻击力-2；$(br)攻击和触及距离-0.2。");
        add("pasterdream.seniors_dream.entry.insane.page1", "持有此状态时，视野会不受控制地抖动，随着疯狂状态等级的进一步提升，玩家画面抖动幅度会增大。");
        add("pasterdream.seniors_dream.entry.insane.page2", "当暗影难度处于“简单”及以上等级的时候，疯狂III效果会使玩家持续失去生命值。");

        add("pasterdream.seniors_dream.entry.cook", "料理");
        add("pasterdream.seniors_dream.entry.cook.page0", "有时候，一些美味的食物，比如培根煎蛋，比如甜点，都能让你开胃，让你想多吃一点食物。食用本模组的部分食物与饮品，以及蘑菇煲、甜菜根汤、兔肉煲等炖汤，都能获得“料理”效果。");
        add("pasterdream.seniors_dream.entry.cook.page1", "效果生效期间，即使饱腹也能继续进食。饱食度已满时吃下的食物，没能吃进去的饱食度与饱和度会先补足生命值，生命值已满则转为黄心（吸收），食物越能饱腹，补得越多。黄心上限随料理等级提高（I=20 / II=30 / III=40），效果结束或降级都不会清除已获得的黄心（受击时照常消耗）。此外，每级料理还会增加1.2理智光环。");

        add("pasterdream.seniors_dream.entry.chaos", "混乱");
        add("pasterdream.seniors_dream.entry.chaos.page0", "部分武器和道具对敌人施加的buff效果，具体效果为：$(br)当玩家持有混乱效果时，玩家视野会发生类似“疯狂”效果下的抖动。$(br)当其他生物获得混乱效果时，它们的朝向会发生随机性的变化，同时被按压在地上，短暂失去行动能力。");

        add("pasterdream.seniors_dream.entry.sculk_armor", "幽匿回响");
        add("pasterdream.seniors_dream.entry.sculk_armor.page0", "当玩家穿戴全套回响套装时获得此buff。具体效果为：$(br)最大生命值+4；$(br)当玩家身处Y<0的环境时，玩家周围出现绿色粒子效果，并获得抗性提升buff；");
        add("pasterdream.seniors_dream.entry.sculk_armor.page1", "免疫幽匿的黑暗恐惧；$(br)受到黑暗buff时，改为获得1分钟的速度II和抗性提升II；$(br)监守者不会攻击持有此buff的玩家。");

        add("pasterdream.seniors_dream.entry.dyedream_armor", "染梦守护");
        add("pasterdream.seniors_dream.entry.dyedream_armor.page0", "当玩家穿戴全套染梦套装时获得此buff。具体效果为：$(br)最大生命值+4；$(br)每30秒获得伤害吸收I；$(br)获得染梦工具增强效果：染梦合金工具和融梦水晶工具的伤害增加50%%。");

        add("pasterdream.seniors_dream.entry.dream_wish", "美梦祈愿");
        add("pasterdream.seniors_dream.entry.dream_wish.page0", "当玩家饮用梦境果汁后获得的buff效果。具体效果为：$(br)持有此buff睡觉时会进入染梦世界");

        add("pasterdream.seniors_dream.entry.shadow_silence", "暗影沉默");
        add("pasterdream.seniors_dream.entry.shadow_silence.page0", "一般情况是玩家赋予怪物的负面效果，可以让暗影生物的特殊技能暂时失效。在特殊情况下，某些最强大的暗影生物似乎也能被沉默？");

        add("pasterdream.seniors_dream.entry.bind", "束缚");
        add("pasterdream.seniors_dream.entry.bind.page0", "一般情况是玩家赋予怪物的负面效果。拥有此效果时，对应生物暂时无法移动。");

        // 染梦世间
        add("pasterdream.seniors_dream.category.dyedream_world", "染梦世间");
        add("pasterdream.seniors_dream.category.dyedream_world.desc", "起源之梦。当你穿过染梦裂隙时，眼前豁然开朗，映入你眼帘的是充满飞花和粉红的奇幻世界，眼前的所有景象如同一位少女最绮丽的幻想具现而成，这就是你寻梦之旅的第一站，开始你追寻梦幻的旅途吧，寻梦者。");
        add("pasterdream.seniors_dream.category.dyedream_world_items", "方块与物品");
        add("pasterdream.seniors_dream.category.dyedream_world_items.desc", "染梦维度中的物品");
        add("pasterdream.seniors_dream.category.dyedream_world_structures", "结构");
        add("pasterdream.seniors_dream.category.dyedream_world_structures.desc", "染梦维度中的结构。");

        // 染梦世间-方块与物品
        add("pasterdream.seniors_dream.entry.melt_dream_crystal_chest", "融梦水晶箱");
        add("pasterdream.seniors_dream.entry.melt_dream_crystal_chest.page0", "在你探索这个梦境的各个结构时，经常会发现这种精致的小箱子，你只需要和它互动，箱子就会自行开启。你也许会注意到，箱子震动的次数越多，开出来的战利品越好，或许你应该想办法让自己更幸运，然后来开一开箱子。$(br)据说梦中有一种特殊的工具，可以凝聚来自你身上的染梦力量，为打开的融梦水晶箱重新填满宝藏……");
        add("pasterdream.seniors_dream.entry.melt_dream_crystal_chest.page1", "——融梦水晶箱不会变成宝箱怪，也不会有传送陷阱，放心开吧。");

        add("pasterdream.seniors_dream.entry.melt_dream_crystal_fragment", "融梦水晶碎片");
        add("pasterdream.seniors_dream.entry.melt_dream_crystal_fragment.page0", "凝聚了巨大梦境力量的水晶散落于梦境各地，比如染梦世界树，逐梦列车中。当然，某些箱子里偶尔也能发现这种碎片。$(br)这种碎片不仅可以镶嵌在染梦合金的工具上，将后者强化为融梦工具，而且可以放置下来，变成一个水晶簇状的小实体。或许，你需要用它来触及梦境中无比深沉的黑暗……");
        add("pasterdream.seniors_dream.entry.melt_dream_crystal_fragment.page1", "——蕴含着巨大能量的水晶碎片，似乎可以用它来更好地利用梦境的力量，或者……");

        add("pasterdream.seniors_dream.entry.qym_doll", "娇小琴雨梦玩偶");
        add("pasterdream.seniors_dream.entry.qym_doll.page0", "有时你打开融梦水晶箱时，会发现这么一种软乎乎的玩偶，它参照着那位最早的寻梦少女形象而设计出来，极其可爱的外观让你能在这个玩偶周围感到轻松，从而有效缓解你的精神压力。$(br)当然，你也可以和玩偶互动（rua），每一次互动之后，你的精神压力都会减少一点。");
        add("pasterdream.seniors_dream.entry.qym_doll.page1", "——这是什么？可爱捏，rua一下。");

        add("pasterdream.seniors_dream.entry.galaxy_jelly", "星河果冻");
        add("pasterdream.seniors_dream.entry.galaxy_jelly.page0", "这种奇怪的小果冻会在被你食用之后让你“嗖”地一下飞起来，当然，你不用担心会摔死，它会给予你缓降效果，能保证你安全落地，总而言之，这是一个探索梦境，翻山越岭的家庭必备好帮手。$(br)注意：严禁连续食用，否则有摔死的风险。");
        add("pasterdream.seniors_dream.entry.galaxy_jelly.page1", "——仰望天空，不禁让人感叹星河广阔神秘。我虽不是嫦娥可以一步登天，但我愿意成为万户，行走在追逐星河的路上。");

        add("pasterdream.seniors_dream.entry.life_crystal", "生命水晶");
        add("pasterdream.seniors_dream.entry.life_crystal.page0", "当你进入逐梦列车和生命水晶洞窟中，也许会注意到这种心形的水晶，和它互动可以增加你的生命上限，不过可惜的是，你只能使用它一次，好消息是，这种水晶可以挖掘后带走，当你之后再发现这种水晶后或许可以考虑一下把它拿回去做装饰品。不过，生命水晶的效果似乎会随着你的死亡而流失……");
        add("pasterdream.seniors_dream.entry.life_crystal.page1", "——Heart Breaker");

        add("pasterdream.seniors_dream.entry.machine_light_wing", "机械光翼");
        add("pasterdream.seniors_dream.entry.machine_light_wing.page0", "当你好奇地装上这双从融梦水晶箱中获得的翅膀时，它会立刻吸收你的融梦能量并让你浮空，而且它会不断让你维持飞行状态。除非你的能量耗尽或者是摘下它，否则它可不会让你安稳地踩在地面上。$(br)虽说大家都想要一双飞行的翅膀，但是这对光翼的能量消耗速度实在太快，还是必要时再使用吧。");
        add("pasterdream.seniors_dream.entry.machine_light_wing.page1", "——三叶草：你双脚离地了，对吧？");

        add("pasterdream.seniors_dream.entry.qym_armor_set", "琴雨梦套装");
        add("pasterdream.seniors_dream.entry.qym_armor_set.page0", "这些是过去曾经属于那位追寻梦幻的少女的随身物品，穿戴上这些衣物时，一股梦幻般的感觉游走在你的身体内，你或许可以永远保持清醒，或许会获得无穷无尽的染梦能量，或许可以自由自在地在天空飞翔。");
        add("pasterdream.seniors_dream.entry.qym_armor_set.page1", "而你穿上全部套装后，还会在梦境中自行闪避所有针对你的攻击，不过，如果你以凡人之躯行于大地的话，是没有办法获得这位前辈寻梦者的随身物品的，你或许需要足以创造万物的神明之力……$(br)——最初的寻梦少女沉眠于长虹中，静待后来的入梦之人探寻未知。");

        add("pasterdream.seniors_dream.entry.pale_boneneedle", "苍白骨针");
        add("pasterdream.seniors_dream.entry.pale_boneneedle.page0", "你在雪山上发现了一种具有强烈香气的苍白雪莲，这种香气具有明显的提神效果。已经成为寻梦者，曾经在梦中迷失的你想到一个妙计，将苍白雪莲的花冠和骨质针具绑在一起，剧烈的疼痛和香气的刺激想必能让你迅速清醒，离开梦境。");
        add("pasterdream.seniors_dream.entry.pale_boneneedle.page1", "当然，如果你没有骨针，最终迷失在梦境中，可以在一些遗迹里搜寻一番，说不定可以找到骨针来离开梦境。$(br)——无论梦幻是洁净的染梦还是深邃的阴影，梦醒之时，我们将会重逢。");

        add("pasterdream.seniors_dream.entry.dyedream_perfume", "染梦香水");
        add("pasterdream.seniors_dream.entry.dyedream_perfume.page0", "在染梦的梦境中，地上的植物吸引了你的注意力，那香气让你有了一种新思路：或许可以把它们收集起来，用它们制作香水……$(br)当你饮用这独特的饮料后，一定时间内幻翼不会来打扰你，并且梦境的力量让你就像睡了一觉一样，接下来几天都不会有幻翼像苍蝇一样飞在你头顶了……");
        add("pasterdream.seniors_dream.entry.dyedream_perfume.page1", "——Q：为什么要喝香水？A：你都在做梦了就不要考虑这些小事了~");

        // 大地之刃
        add("pasterdream.seniors_dream.entry.terra_blade", "大地之刃");
        add("pasterdream.seniors_dream.entry.terra_blade.page0", "当你在现实与炼狱中获得了五把古代遗存之物所制造的剑后，你或许有一种其他办法来让它们发挥更大的作用……$(br)这五把剑通过精炼合而为一的神剑——大地之刃，具有极致的伤害和不菲的力量，你可以在融梦能量充足时开启剑气状态，每一次斩击都会释放出无比致命的剑气来杀死远处的敌人，当然，记得随时关注你的融梦能量……");
        add("pasterdream.seniors_dream.entry.terra_blade.page1", "——此身剑所天成，数剑合一，铸为英雄之刃。");

        // 银河果冻
        add("pasterdream.seniors_dream.entry.milky_way_jelly", "银河果冻");
        add("pasterdream.seniors_dream.entry.milky_way_jelly.page0", "或许终有一天，你需要以凡人之躯跨越某些常规办法下无法逾越的天险，登顶世界的顶层，而原本从染梦世界中获得的星河果冻性能显然不太好，这时，你将目光放到了染梦世界的云朵和现实的羽毛上……");
        add("pasterdream.seniors_dream.entry.milky_way_jelly.page1", "当你食用了这块全新的果冻后，会有一股力量将你送到世界的顶层，并赋予你缓降效果，让你慢慢落地，这样一来，某些难以跨越的屏障想必也无法阻挡你了。$(br)——当大地不再是人类的阻碍，星海便是我们的目标");

        // 衍梦肥泥
        add("pasterdream.seniors_dream.entry.dream_fertilizer", "衍梦肥泥");
        add("pasterdream.seniors_dream.entry.dream_fertilizer.page0", "你在这个梦境发现了独有的粉色史莱姆后，你应该设法从它的身上获得一种粉色的史莱姆球，并试着把粉色史莱姆球和骨粉块放在一起进行研磨，似乎可以获得一种软泥……$(br)这种软泥对于任何作物，哪怕是梦境中生长的作物，都有很强的催熟作用。它衍生于梦境，所以被命名为衍梦肥泥，希望它可以庇佑你的作物蓬勃生长。");
        add("pasterdream.seniors_dream.entry.dream_fertilizer.page1", "——至少粉色史莱姆不会保佑你……但是是从人家尸体上拿到的史莱姆球，所以也可以视为粉色史莱姆在保佑你的作物。");

        // 蓄梦池
        add("pasterdream.seniors_dream.entry.dream_accumulator", "蓄梦池");
        add("pasterdream.seniors_dream.entry.dream_accumulator.page0", "在地下实验室，你可以找到这种小巧的仪器。它缓慢地汇聚着周围的空气，让它们沉到池底，似乎需要给它一些时间。不过在前辈的实验室中，还有一种吸附剂材料。加入仪器后，仪器周围以更快的速度凝聚空气中的尘埃。这种尘埃最终会凝聚成染梦粉尘，一种重要的合成材料。$(br)把仪器带回现实世界之后，仪器的效率会大打折扣，不过，它依旧能缓慢捕捉现实世界的梦境能量，虽然缓慢，但聊胜于无吧。");

        // 寻梦者笔记
        add("pasterdream.seniors_dream.entry.dream_notes_dyedream_world", "寻梦者笔记");
        add("pasterdream.seniors_dream.entry.dream_notes_dyedream_world.page0", "你并非第一个进入梦境的寻梦者，在你之前有多位前辈曾踏入梦境之中。在梦中的各个角落，你可以找到他们留下的笔记，有些笔记是他们亲笔写就，也有一些笔记是梦境将他们的所见具现成文。有些笔记只是他们的心事或者碎碎念，有些则记载了梦境中更深层的隐秘，有些业已成文，有些已然化作碎片，散落各处。$(br)如果想要更进一步追寻梦境的秘辛的话，或许你应该搜寻一下这些笔记，并好好阅读一下？在危险的梦境中，或许可以从遗迹之中和横行的敌人身上搜刮到笔记的碎片。");

        // 染梦世界跃迁石
        add("pasterdream.seniors_dream.entry.dyedream_world_leapstone", "染梦世界跃迁石");
        add("pasterdream.seniors_dream.entry.dyedream_world_leapstone.page0", "作为寻梦者，你可能需要经常在主世界和染梦世界之间穿行，但是目前常用的办法要么比较劳神费力，要么需要各种材料，都难以作为长期稳定的梦境入口，所幸的是，寻梦的魔法使研发出一种跃迁石，可以用于搭建稳定的传送门框架，让你能建立起染梦世界和主世界的稳定通道，使用染梦粉尘就能激活传送门。$(br)在染梦世界和主世界，你可能会找到纯白的魔法使有关这次实验的痕迹，或许可以重新搭建一下框架？");
        add("pasterdream.seniors_dream.entry.dyedream_world_leapstone.page1", "值得注意的是，传送门的原理是建立人工裂隙，自然会带来一定的侵染，请谨慎选择建造传送门的位置。$(br)$(#ff0000)该方块为0.2.0独有的测试性内容，相关的结构并未实际生成在游戏内。");

        // 溯源苍白骨针
        add("pasterdream.seniors_dream.entry.roots_pale_boneneedle", "溯源苍白骨针");
        add("pasterdream.seniors_dream.entry.roots_pale_boneneedle.page0", "在日常的梦境穿梭中，骨针的利用率真是很严重的问题，况且我的住处和主世界研究所不在同一个地方，每次用苍白骨针都要跑好远的路，好麻烦好麻烦。而且每次还要上雪山寻找苍白雪莲，超级麻烦，才不是因为我非常怕冷什么的。");
        add("pasterdream.seniors_dream.entry.roots_pale_boneneedle.page1", "我突然有一个非常天才的想法，古城的幽匿回响有向监守者标记目标大致方位的功能，而末影珍珠不仅可以强化标记的精准度，还可以在把我送出梦境时携带上末影的传送功能，进而让骨针在使用后还可以再次利用，而不是直接报废，同时还能直接把我传送到标记点。如果把它们用在骨针上，应该可以在使用骨针出梦后传送到目标地点。");
        add("pasterdream.seniors_dream.entry.roots_pale_boneneedle.page2", "正好我有之前冒死搜寻剩下的回响碎片和没用完的末影珍珠各一个，和骨针放在一起合成后的产物完美符合我的预期，嗯，基于标记回溯点这个功能，就叫它溯源苍白骨针吧。$(br)嘿嘿，本小姐真是个超级天才。$(br)By 绫苒");

        // 融梦弓
        add("pasterdream.seniors_dream.entry.melt_dream_bow", "融梦弓");
        add("pasterdream.seniors_dream.entry.melt_dream_bow.page0", "在梦境的探索中，你获得了许多新装备，它们让你的战斗更加得心应手。但是你用于远程攻击的手段基本上还是古旧的弓和弩，跟不上近战武器的升级迭代。那么，是时候利用梦境的力量来迭代你的远程武器了。$(br)利用染梦合金锭和融梦水晶，你制作出了可以利用融梦能量的弓。它发射箭矢时会吸取你的融梦能量，以魔法加强这一箭的伤害。同时，你可以为它附魔抢夺来获得更多战利品。");
        add("pasterdream.seniors_dream.entry.melt_dream_bow.page1", "所有梦境弓弩的原理都是用融梦能量来加强你的箭矢，因此就算你的融梦能量枯竭，你也可以用它们射出箭矢——效果相当于普通的弓弩。$(br)——以梦凝箭，贯穿天穹。");

        // 时之沙
        add("pasterdream.seniors_dream.entry.sand_of_time", "时之沙");
        add("pasterdream.seniors_dream.entry.sand_of_time.page0", "有时候，你会在梦境之中发现这种神秘的沙漏，看样子，它有着操纵时间的伟力，或许我们不应该浪费这种力量……");
        add("pasterdream.seniors_dream.entry.sand_of_time.page1", "在日常的使用中，你可以用它来加速时间，置换昼夜。当然，你也可以利用它，让刚刚被重置过的融梦水晶箱再次获得盈满宝物的能力……$(br)不过这种物品终究存在极限，每一次使用过后，你就必须让它休息一段时间……$(br)——此世之中，永恒不灭之物唯有时间。");

        // 染梦教堂
        add("pasterdream.seniors_dream.entry.dyedream_church", "染梦教堂");
        add("pasterdream.seniors_dream.entry.dyedream_church.page1", "当你在染梦世界探索时，有可能会发现这种漂浮在天空中的神秘教堂，你可以在这个教堂内发现一个融梦水晶箱，讲经台上还有来自寻梦者前辈们的随记，或许你应该仔细检查一下教堂内部的边边角角，说不定能有意外之喜……");
        add("pasterdream.seniors_dream.entry.dyedream_church.page2", "——这些教堂出自何人之手，他们信奉何种宗教，有待后来的寻梦者找到答案……");

        // 逐梦列车
        add("pasterdream.seniors_dream.entry.dream_train", "逐梦列车");
        add("pasterdream.seniors_dream.entry.dream_train.page1", "在梦境中，有时你会听到列车的呼啸声，那便是逐梦列车，当你听见列车的声音时，脑海中会自然而然地闪过列车的大概方位，你可以登上这列梦幻的列车，探索它隐藏的奥秘……$(br)如果条件允许的话，或许应该从头到尾完全探索一下列车？");
        add("pasterdream.seniors_dream.entry.dream_train.page2", "——追逐着梦幻的列车汽笛响彻地平，我们的旅途也将继续。");

        // 染梦世界树
        add("pasterdream.seniors_dream.entry.dyedream_worldtree", "染梦世界树");
        add("pasterdream.seniors_dream.entry.dyedream_worldtree.page1", "在染梦世界的平原，长着这样一种参天大树，这里是融梦能量最为密集的区域，可以见到大量的融梦水晶箱，传说世界树的种荚有着奇妙的效果，你或许应该大胆地探索，无需拘泥于小节，这样说不定可以探索到更多的隐秘……$(br)传说在最初曾有一真一假两种世界树，不过现在仅仅剩下真世界树了，当你找不到世界树时，或许可以想一想最初的那位创造梦境之人……");
        add("pasterdream.seniors_dream.entry.dyedream_worldtree.page2", "——连通天地的世界树，支撑着整个梦境的美好。");

        // 花园解密-迷梦冶梦莲
        add("pasterdream.seniors_dream.entry.garden_decryption_misty_dreaming_lotus", "花园解密-迷梦冶梦莲");
        add("pasterdream.seniors_dream.entry.garden_decryption_misty_dreaming_lotus.page1", "你可以在染梦平原发现这种奇怪的遗迹，顶上种有一种名为「冶梦莲」的美丽花朵，在花朵下方有着来自最早的寻梦者的提示，你或许应该根据她的提示来寻找对应的植物……");
        add("pasterdream.seniors_dream.entry.garden_decryption_misty_dreaming_lotus.page2", "或许应该从琴雨梦的提示中的铃、云、流明和小伞来寻找答案？");
        add("pasterdream.seniors_dream.entry.garden_decryption_misty_dreaming_lotus.page3", "解开谜题后获得的花朵似乎可以用于前往风的梦境，也可以去寻找传说中的神狐……");

        // 花园解密-凛冽雪绒花
        add("pasterdream.seniors_dream.entry.garden_decryption_nippy_edelweiss", "花园解密-凛冽雪绒花");
        add("pasterdream.seniors_dream.entry.garden_decryption_nippy_edelweiss.page1", "在染梦世界的雪原，你可能会发现这种奇特的结构，在下方的书桌上，你会找到来自最初那位寻梦者的笔记，你需要根据她的提示来找到对应的植物和生物。");
        add("pasterdream.seniors_dream.entry.garden_decryption_nippy_edelweiss.page2", "似乎需要从梦染、灯、奇异几个字入手，去找找看吧。");
        add("pasterdream.seniors_dream.entry.garden_decryption_nippy_edelweiss.page3", "解开谜题后获得的花朵似乎有着奇特的低温触感……");

        // 花园解密-九尾狐
        add("pasterdream.seniors_dream.entry.garden_decryption_nine_tailed_fox", "花园解密-九尾狐");
        add("pasterdream.seniors_dream.entry.garden_decryption_nine_tailed_fox.page1", "在梦境中，有时你会看见这种有着狐狸样子的雕像的遗迹，上方的寻梦者永恒书卷中有着琴雨梦给予的提示，或许需要一种奇特的莲花，也许你应该先去看看其他的花园解密……");
        add("pasterdream.seniors_dream.entry.garden_decryption_nine_tailed_fox.page2", "当你唤醒九尾狐后，她会满足你一个愿望，至于满足愿望的方法，那位少女也在书中一并告诉你了……");
        add("pasterdream.seniors_dream.entry.garden_decryption_nine_tailed_fox.page3", "——那奇妙的神狐，她将满足你的愿望，或是给予你御邪的护符。");

        // 染梦实验室
        add("pasterdream.seniors_dream.entry.dyedream_laboratory", "染梦实验室");
        add("pasterdream.seniors_dream.entry.dyedream_laboratory.page1", "在染梦的平原，你会发现这种前辈的遗迹，外观上看并不起眼，可是内部别有洞天……");
        add("pasterdream.seniors_dream.entry.dyedream_laboratory.page3", "看起来，这似乎是前辈寻梦者进行某种实验所做出的尝试，那名为蓄梦池的装置似乎是前辈们尝试的最终结果，至于他们为什么离开，就不得而知了……");
        add("pasterdream.seniors_dream.entry.dyedream_laboratory.page4", "——这里是寻梦者们驾驭梦境力量的尝试，是探寻梦境真实的一大步……");

        // 融梦涌泉井
        add("pasterdream.seniors_dream.entry.melt_dream_liquid_well", "融梦涌泉井");
        add("pasterdream.seniors_dream.entry.melt_dream_liquid_well.page1", "在染梦世界的平原，有时会分布着这样一种水井，或许你应该纵身一跃，亲自到井底一探究竟……");
        add("pasterdream.seniors_dream.entry.melt_dream_liquid_well.page3", "在这种奇妙的水井中，流淌的并非一般的清水，而是一种一直在变幻色彩的神秘液体，这种液体充斥着融梦能量，你可以尝试着效仿前辈寻梦者，找到一种可以利用它的办法……");
        add("pasterdream.seniors_dream.entry.melt_dream_liquid_well.page4", "井内的一些小角落还有可能会有一些箱子，积极地寻找一下吧。");
        add("pasterdream.seniors_dream.entry.melt_dream_liquid_well.page5", "——井下静静地闪耀着流光，照耀着地下的生灵。");

        // 染梦小客栈
        add("pasterdream.seniors_dream.entry.dyedream_tavern", "染梦小客栈");
        add("pasterdream.seniors_dream.entry.dyedream_tavern.page1", "染梦世界存在着这种小客栈，它不知出自何人之手，却能为疲惫的梦境旅行者们提供歇脚的地方。");
        add("pasterdream.seniors_dream.entry.dyedream_tavern.page2", "上层的箱子里似乎还有前辈们留下来的物品，你当然可以拿它们为你的探索做些补给。下层不仅有丰富的矿石，那书卷中还记载着两位前辈寻梦者那比肩神话的尝试……");

        // 染梦穿云塔
        add("pasterdream.seniors_dream.entry.dyedream_tower", "染梦穿云塔");
        add("pasterdream.seniors_dream.entry.dyedream_tower.page1", "在染梦的梦境中，这种高耸入云的尖塔很容易引起你的注意力。它有两种不同的建筑样式，每座塔的底部房间里都能找到先来者的游记……$(br)说到塔，爬到顶端似乎是必备的环节，塔顶应该会有一些战利品，也许你应该仔细在塔顶寻找一下？不过，塔的样式不同，战利品的位置似乎也会有所差异……");
        add("pasterdream.seniors_dream.entry.dyedream_tower.page2", "——爬到塔顶→鸟瞰点同步→信仰之跃→bang！同步失败~");

        // 浮空神庙
        add("pasterdream.seniors_dream.entry.dyedream_floating_temple", "浮空神庙");
        add("pasterdream.seniors_dream.entry.dyedream_floating_temple.page1", "在染梦世界的天空中，会有这样的建筑被云朵衬托着，浮在天上。这座古典时代的神庙让所有进入这座建筑被它的神圣肃穆所打动。你会在神庙里发现一个融梦水晶箱，以及一份前辈们的书卷……");
        add("pasterdream.seniors_dream.entry.dyedream_floating_temple.page2", "——当神庙飘浮于染梦的苍穹，万神也将流连于迷梦之中");

        // 侵染教堂
        add("pasterdream.seniors_dream.entry.invaded_church", "侵染教堂");
        add("pasterdream.seniors_dream.entry.invaded_church.page1", "");
        add("pasterdream.seniors_dream.entry.invaded_church.page2", "在染梦世界中探索时，偶尔会在天空中发现这种一半被来自另一个梦境的阴影与黑暗侵蚀染黑的教堂。在这座暗影侵染的教堂中可能发现融梦水晶箱，如果在这座教堂的角落里仔细寻找，也许能够发现遗落的宝箱。");
        add("pasterdream.seniors_dream.entry.invaded_church.page3", "除此之外，在这里存在着寻梦者前辈留下的笔记。根据笔记的指引前往下界，想办法穿越基岩层，或许能够找到黑暗的来源……$(br)——为暗影所侵蚀的教堂，在其背后隐藏着不祥与疯狂。");

        // 萦风教堂
        add("pasterdream.seniors_dream.entry.fluffy_wind_church", "萦风教堂");
        add("pasterdream.seniors_dream.entry.fluffy_wind_church.page1", "在染梦世界中探索时，偶尔会在天空中发现这样一种一半被来自另一个梦境的青苔与微风所侵染为翠绿色的教堂。在这座微风萦绕的教堂中能够发现融梦水晶箱。仔细寻找的话，在角落里也能够发现一些遗落的宝箱。");
        add("pasterdream.seniors_dream.entry.fluffy_wind_church.page2", "在教堂正中的讲台之上有一件寻梦者的永恒书卷，可以从中获取来自最初寻梦者的笔记。或许按照笔记吃下奇异炖菜飞向高空就能到达将教堂侵染为翠绿的另一场梦境？$(br)——萦绕着翠绿与微风的教堂，蕴藏着渴望飞翔的梦。");

        // 月亮小屋
        add("pasterdream.seniors_dream.entry.moon_house", "月亮小屋");
        add("pasterdream.seniors_dream.entry.moon_house.page1", "研究梦境的纯白魔法使在经历了长期冒险后，决定在粉红的梦境中长期安居。她仿照在旅途中见到的月亮型小屋，把它建在了染梦世界飘落着白雪的天空中。");
        add("pasterdream.seniors_dream.entry.moon_house.page2", "现如今，这里已经人去楼空，但是她在这里留下了很多给予后人的礼物。除此之外，她还收藏了一块强大的宝石，当然，她可不会把这块宝石放在很明显的地方，要小心不要被她留下的赝品戏耍了……$(br)——据说绫苒的伙伴看了素晴Story的建筑教程，于是教着她建起了这个房子，在此也谢谢素晴Story大佬的帮助和支持啦～");

        // 灯影之下
        add("pasterdream.seniors_dream.category.lamp_shadow_world", "灯影之下");
        add("pasterdream.seniors_dream.category.lamp_shadow_world.desc", "阳光越是强烈的地方阴影就越是深邃。这里是另外一个世界，堕落，疯癫，同化，皆是寻梦者的归属。但废墟中的残留的文字似乎隐藏更多的未知。当你站在那片黑暗之前，你会如何抉择？");
        add("pasterdream.seniors_dream.category.lamp_shadow_world_items", "方块与物品");
        add("pasterdream.seniors_dream.category.lamp_shadow_world_items.desc", "本篇介绍灯影之下的一些方块与物品");
        add("pasterdream.seniors_dream.category.lamp_shadow_world_structures", "结构");
        add("pasterdream.seniors_dream.category.lamp_shadow_world_structures.desc", "灯影之下的结构。");

        add("pasterdream.seniors_dream.entry.brooch_of_white_orchid", "白厄花胸针");
        add("pasterdream.seniors_dream.entry.brooch_of_white_orchid.page0", "当你在至暗的梦境中选择了光明，击败了盘踞于深邃阴影中的大手后，你能获得这么一枚奇妙的胸针。它所蕴藏的光明力量可以让你在容易致人疯狂的环境中保持清醒。如果你戴着它拿起一把光明之剑，似乎可以让那把剑更加致命……");
        add("pasterdream.seniors_dream.entry.brooch_of_white_orchid.page1", "——行于黑暗，侍奉光明。");

        add("pasterdream.seniors_dream.entry.white_sword", "白厄剑");
        add("pasterdream.seniors_dream.entry.white_sword.page0", "当你宣誓效忠于光明时，会有一块散发着光芒的水晶出现在你的口袋，利用它可以锻造出蕴含着光明力量的白厄剑。这把剑有着不菲的伤害，另外，它的光明特性让它可以特攻暗影生物，并对它们施加\"沉默\"效果。");
        add("pasterdream.seniors_dream.entry.white_sword.page1", "除此之外，你拿着这把剑时可以使用战技，释放\"白厄剑雨\"，它不仅能为敌人带来极致的毁伤，还能短暂束缚住受害者。如果你离敌人足够近并且目视敌人的话，白厄剑雨还能追踪敌人，平常的斩击也有可能释放出追踪剑雨……");
        add("pasterdream.seniors_dream.entry.white_sword.page2", "——我不仇视浸染在黑暗中的可怜虫，只是必须尽早代行光明的正义来将其抹杀，尽早才行。");

        add("pasterdream.seniors_dream.entry.seal_of_the_corrupted", "堕落者之印");
        add("pasterdream.seniors_dream.entry.seal_of_the_corrupted.page0", "当你在无尽的黑暗中选择投身于暗影，并弑杀了潜藏在阴影中的大手后，这枚印迹便归你所有。戴上它后，你的疯狂将不会带来负面影响，阴影中的怪物将会视你为同类从而对你保持中立。当你完全陷入疯狂后，产生的黑暗怪物也不会攻击你，相反，它们将会把仇恨宣泄到你的敌人身上。");
        add("pasterdream.seniors_dream.entry.seal_of_the_corrupted.page1", "——众物终将陷入深邃的疯狂，而我必须化身为阴影的使者。");

        add("pasterdream.seniors_dream.entry.shadow_sword", "影刃");
        add("pasterdream.seniors_dream.entry.shadow_sword.page0", "在决定堕落于黑暗之中后，你会获得一柄残破的剑柄，利用它可以锻造出至深至暗的影刃。这把剑会不断侵蚀你的理智。当你在疯狂的泥潭里陷得越深，它就越致命，而等到你最后的一丝理性也被蚕食，你就需要用你的生命值来哺育它了……");
        add("pasterdream.seniors_dream.entry.shadow_sword.page1", "你拿着这把剑时可以献祭理智来让这把剑的下一击变成\"夜魔斩击\"，这样，它的下一击会更加致命，它的伤害取决于你的理性。");
        add("pasterdream.seniors_dream.entry.shadow_sword.page2", "这把剑并不会效忠通过神的力量来让自己永不疯狂的（用指令关掉san值系统）背叛暗影之人，这一点还请注意。");
        add("pasterdream.seniors_dream.entry.shadow_sword.page3", "——所谓理智只是凡人的谎言，我将用疯狂来为众生带来平等的终夜。");

        // 暗影高炉
        add("pasterdream.seniors_dream.entry.shadow_blast_furnace", "暗影高炉");
        add("pasterdream.seniors_dream.entry.shadow_blast_furnace.page1", "在阴影的梦境中，你找到了琴雨梦和夜岚的实验遗存，在遗迹里留有这项装置的残骸和一份蓝图，对照着蓝图，似乎可以复现这台机器。$(br)这台机器以梦境中的熔融阴影和噩梦为燃料，可以转化一些物品，使它们浸染上阴影。除此之外，它似乎还可以用来修复锈蚀金属……");
        add("pasterdream.seniors_dream.entry.shadow_blast_furnace.page2", "——熔炼黑暗的机器，要令万物都染上黑暗。");

        // 笔记残页
        add("pasterdream.seniors_dream.entry.broken_note", "笔记残页");
        add("pasterdream.seniors_dream.entry.broken_note.page0", "造访这片梦境的外来者不在少数，但是他们的笔记遗存更多的被撕碎，散落在梦境的各个角落。为了拼凑和解读这些笔记，我们需要一个专门的设施。$(br)通过还原这些笔记，你能知晓更多隐秘，或许能知晓某些设施的修复办法。");
        add("pasterdream.seniors_dream.entry.broken_note.page1", "——知识就是力量，在如此危险的梦境中更是如此。");

        // 黑金属
        add("pasterdream.seniors_dream.entry.black_metal_ingot", "黑金属");
        add("pasterdream.seniors_dream.entry.black_metal_ingot.page0", "琴雨梦和夜岚对于有关灯影之下中随处可见的锈蚀金属的重新利用早就有所研究，你在阅读完她留下的笔记后，有了一种复现这项技术的想法……$(br)依据她笔记中记载的“以阴影填补孔隙”的想法，借助暗影高炉，你成功制作出了黑金属粒。这种金属可以用于锻造影蚀工具。只是一点金属粒明显不够，你必须想办法得到可以用于锻造的金属锭……");
        add("pasterdream.seniors_dream.entry.black_metal_ingot.page1", "——流淌着阴影的金属，是寻梦者驾驭黑暗力量的一小步。");

        // 卡莱的调味瓶
        add("pasterdream.seniors_dream.entry.calais_spice_bottle", "卡莱的调味瓶");
        add("pasterdream.seniors_dream.entry.calais_spice_bottle.page0", "在灯影之下，你能找到这样一个前辈留下的调料瓶。当你佩戴它时，你吃东西的速度会变得更快，并且，它会给予你“卡莱料理”的效果，之后每次攻击都会消耗一层“卡莱料理”并随机给予一个效果。如果“卡莱料理”的效果消失了，就需要通过吃饭回复饱食度来获得“卡莱料理”了。");

        // 光明飞蝶
        add("pasterdream.seniors_dream.entry.bright_butterfly_curio", "光明飞蝶");
        add("pasterdream.seniors_dream.entry.bright_butterfly_curio.page0", "在过去，第一位进入灯影的寻梦者借助光明飞蝶掌控暗影的力量，最终成功离开了灯影之下。在掌控了光明的力量后，你或许可以尝试用白厄水晶改造一下夜明蝶……$(br)利用白厄水晶复现了光明飞蝶，并将其佩戴后，你的眼中常驻光明，眼前的黑暗消散殆尽。任何尝试夺走你眼前光明的手段都将失效。");
        add("pasterdream.seniors_dream.entry.bright_butterfly_curio.page1", "——眼中所见皆为光明之时，黑暗自然无处遁形。");

        // 暗影合金弩
        add("pasterdream.seniors_dream.entry.shadow_alloy_crossbow", "暗影合金弩");
        add("pasterdream.seniors_dream.entry.shadow_alloy_crossbow.page0", "利用击败那双黑暗之手后获得的阴影，你似乎可以将黑金属进一步熔炼成一种适合用于制作战斗装备的合金……$(br)利用这种合金在工作台上强化弩，似乎可以制作出一种利用这片黑暗梦境力量的武器。它本身就携带着能强化射矢威力的魔法，当然，你可以在此基础上进一步叠加力量附魔。这把弩会为自己的受害者附加随机一种负面效果，另外还会让受害者们短时间内更容易被伤害。");
        add("pasterdream.seniors_dream.entry.shadow_alloy_crossbow.page1", "——通过我的飞矢，黑暗弱化了敌人，如同之前暗影的受害者那样。");

        // 灯影之下-结构
        add("pasterdream.seniors_dream.entry.shadow_foundry", "阴影铸造厂");
        add("pasterdream.seniors_dream.entry.shadow_foundry.page0", "过去的寻梦者在这片黑暗之地摸爬滚打，留下了许多遗存，其中，这座废墟是琴雨梦和夜岚的有关锈蚀金属的研究所遗留下来的。$(br)在这里，你能找到一份暗影高炉的蓝图以及它的残骸。你或许可以尝试一下在其他地方重新搭建这台机器，并用它尝试复现琴雨梦的研究成果……");
        add("pasterdream.seniors_dream.entry.shadow_foundry.page1", "——人类从不会停止追寻未知的脚步，哪怕在永暗的梦境之中亦是如此，这座遗迹便是最好的证明……");

        add("pasterdream.seniors_dream.entry.shadow_dungeon_structure", "暗影地牢");
        add("pasterdream.seniors_dream.entry.shadow_dungeon_structure.page0", "在你通过搜集笔记碎片拼凑笔记，了解到足够的隐秘后，你终于知晓了修复暗影地牢核心的方法。在地牢内部，有五层的考验等待着你，你需要在寻得钥匙，打开大门，前往下一层，值得注意的是，每次造访地牢，这里都会有所变化。");
        add("pasterdream.seniors_dream.entry.shadow_dungeon_structure.page1", "第一层是无穷无尽的迷宫，千万要小心脚下的暗影之手，它们会将你的理智拖入深渊……第二层是前辈整理留下的图书馆，书本里的文字漆黑难辨，无法解读，但是在书架中留有你需要的东西。第三层被无穷的凝固暗影掩埋，你或许可以用镐子和炸弹破开前路，但是小心石头里蛰伏的虫子……");
        add("pasterdream.seniors_dream.entry.shadow_dungeon_structure.page2", "第四层则会产生明显的变化，要么是厚翅甲虫的母巢，要么是供奉着阴影火盆的房间，无论如何，你都将面对一场恶战。而第五层的居民，见证过这里的一段往事……");

        add("pasterdream.seniors_dream.entry.aaroncos_arena_portal", "怪异手状结构");
        add("pasterdream.seniors_dream.entry.aaroncos_arena_portal.page0", "当你在灯影之下探索时，有时会发现这种手状结构，它的掌心有着传送门状的白色裂隙。$(br)可是，当你尝试站在它手心的裂隙中时，却什么都没有发生。$(br)或许现在不是时候，让我们继续在梦中的旅途，总有一天，这里会向你展示它全部的秘密。");

        add("pasterdream.seniors_dream.entry.aaroncos_arena", "亚伦柯斯竞技场");
        add("pasterdream.seniors_dream.entry.aaroncos_arena.page0", "当你在灯与影之中做出了你的选择后，你终于获得了资格穿过传送门，前来见证无比恐怖的暗影之手。这里会侵蚀你的理智，让你在之后的战斗中慢慢落入劣势。$(br)无论你是选择化身为灯来消灭它，战胜它，还是选择融入阴影来接纳它，取代它，这一次战斗都是前所未有的恶战。请确保做好了万全准备再来向它发起挑战。");

        // 暗影地牢:宝库层
        add("pasterdream.seniors_dream.entry.shadow_dungeon_repository", "暗影地牢:宝库层");
        add("pasterdream.seniors_dream.entry.shadow_dungeon_repository.page0", "在击败了那双漆黑的恐怖之手后，你或许会再次重返地牢，但是这一次，你却没有被送到无名的身边，而是重新站在了地牢的第一层，就像你初次踏足一样……");
        add("pasterdream.seniors_dream.entry.shadow_dungeon_repository.page1", "或许，当你重新踏足地牢的底层时，会有数不尽的宝藏等待着你……$(br)——财富为敢于再次踏入深渊者准备。");

        // 风之旅途
        add("pasterdream.seniors_dream.category.wind_journey", "风之旅途");
        add("pasterdream.seniors_dream.category.wind_journey.desc", "天空的尽头，是浩瀚的云海与萦风的群岛。不管是云层中形态各异的热气球与玩偶，还是群岛上高耸的风泊树或浮岛，他们都在告诉你，放慢脚步，随风而行。");
        add("pasterdream.seniors_dream.category.wind_journey_items", "物品");
        add("pasterdream.seniors_dream.category.wind_journey_items.desc", "本篇介绍风之旅途的部分物品。");
        add("pasterdream.seniors_dream.category.wind_journey_structures", "结构");
        add("pasterdream.seniors_dream.category.wind_journey_structures.desc", "本篇介绍风之旅途的部分结构。");

        add("pasterdream.seniors_dream.entry.wind_direction", "风向");
        add("pasterdream.seniors_dream.entry.wind_direction.page0", "在这个被风托举起来的世界，强烈的气流会给你的探索造成极大影响。在每天清晨，风都可能会改变自己的方向，并持续这个方向直到第二个清晨。$(br)当伴风前进时，不管是跑跳还是使用瞬身术，都会变得更快更远，但逆风而行，则会被极大地掣肘。");
        add("pasterdream.seniors_dream.entry.wind_direction.page1", "因此在这里探索，顺着风的方向前进似乎是一种明智之举。你也可以制作一个风向标，它能帮助你看清风向和自己现在的所处位置。");

        add("pasterdream.seniors_dream.entry.wind_runner_jelly", "风行者果冻");
        add("pasterdream.seniors_dream.entry.wind_runner_jelly.page0", "一种独属于风之旅途的果冻，而且它居然可以合成制作出来？！$(br)如果给水母果冻添加一点甜味，加上岛屿凝结的水晶和风，再配合一点植物的提取物一起研磨的话……");
        add("pasterdream.seniors_dream.entry.wind_runner_jelly.page1", "风行者果冻可以让你在即使不装备鞘翅类装备的情况下仍然启用鞘翅飞行，不过有些翅膀的加速功能和创造飞行功能还是做不到的啦。$(br)——等等，不能飞，那你是怎么到这个梦境来的？");

        add("pasterdream.seniors_dream.entry.windwreathed_thunder_spear", "萦风雷矛");
        add("pasterdream.seniors_dream.entry.windwreathed_thunder_spear.page0", "它是由来自风的世界的五把萦绕着风的工具所精铸而成的，驾驭着狂风惊雷的大杀器。虽然你可能对它最开始的表现不是很满意，但是如果愿意为它提供强力的附魔，它将会向你展示无与伦比的威力。$(br)它有两种战技，站立时，它会带着你冲破云霄，向敌人突进，附上激流附魔后，它可以突进更远，造成更高的伤害，但是激流附魔越高级，你消耗的融梦能量就越多。蹲下时，你可以将它投掷出去，贯穿敌人，它会向周围的敌人释放出连锁雷电来让它们灰飞烟灭。");
        add("pasterdream.seniors_dream.entry.windwreathed_thunder_spear.page1", "——AAA风旅烤串批发商");

        add("pasterdream.seniors_dream.entry.fluffy_wind_bow", "萦风弓");
        add("pasterdream.seniors_dream.entry.fluffy_wind_bow.page0", "萦风弓是一种利用梦境力量的弓箭变种，它需要你用萦风合金和从破风骑士手中获得的脉冲风行者水晶制作。$(br)这把弓借由风之梦境的力量，让狂风托举着你的箭，让它永不下坠，因此，这把弓非常适合远程狙杀目标。它还会让受害者短暂漂浮，方便你进行第二次狙击。它可以附魔引雷，用雷电惩戒它的箭矢所命中的目标。");
        add("pasterdream.seniors_dream.entry.fluffy_wind_bow.page1", "——我是那即将迫近的风暴！");

        add("pasterdream.seniors_dream.entry.break_wind_curtain", "破风幕帐");
        add("pasterdream.seniors_dream.entry.break_wind_curtain.page0", "在云层飞行的时候，你会发现这种青绿色的一层“膜”。不用担心，撞上它也不会受到什么伤害，不过确实可以“感受到动能”。破风幕帐会多给予你一份飞行的能量，给予短暂的加速效果，如果能多穿过几个，飞跃云层并不是什么难事。$(br)当然，这种好东西可以用吸收了梦境力量和风的力量的一些物品来制作。");
        add("pasterdream.seniors_dream.entry.break_wind_curtain.page1", "——什么叫你撞到破风幕帐的边框上了?");

        add("pasterdream.seniors_dream.entry.christmas_tree_island", "圣诞树岛");
        add("pasterdream.seniors_dream.entry.christmas_tree_island.page0", "这是一座似乎不属于这里的岛屿，这里常年积雪，四季如冬，闪烁的彩灯、喧嚣的动物更为这里添加一份生机。$(br)环顾一圈岛屿，相信你会不由得感叹：这地方简直富得流油！圣诞树上居然会用钻石块点缀！$(br)岛屿的正中间，最大的树下有许多箱子，里面藏着一个雪白的发卡。这个发卡凝结了寒冬气息，带上它，冰雪也会庇佑你，让你免受火焰灼伤和极寒冻结之痛。");
        add("pasterdream.seniors_dream.entry.christmas_tree_island.page1", "——那些骑飞天扫帚的女巫要是能飞到这里拿到发卡，应该就不用怕烧死了。");

        add("pasterdream.seniors_dream.entry.break_wind_knight_altar", "破风骑士祭坛");
        add("pasterdream.seniors_dream.entry.break_wind_knight_altar.page0", "在风泊群岛的上方，还有一座面积不小的岛屿，也就是破风骑士祭坛。如今，斗兽场只剩遗迹，象征守护的骑士也逐渐沉睡。$(br)想要唤醒破风骑士，需要一点闪电的力量。即使沉睡许久，再度醒来它也会仍然执行守护她的使命，只是……$(br)或许是梦境之力的强化，如果是用空岛的金属和宝石组装成骑士的样子，此时再用闪电充能，它也会苏醒。");
        add("pasterdream.seniors_dream.entry.break_wind_knight_altar.page1", "——搞半天搞要自己拼啊。");
        add("pasterdream.seniors_dream.entry.windbell_cage", "风铃笼");
        add("pasterdream.seniors_dream.entry.windbell_cage.page0", "这是一个悬浮在迷梦云层的巨大结构，上方是巨大的鸟笼，下面悬挂着巨大的……花？$(br)笼子里有一些基础的物资，还有些融梦水晶箱，记得不要错过哦。不过悬挂花里没什么东西，也不必大费周章再下去了。$(br)既然都叫风铃笼了，整个结构里没有一点和声音/音乐有关的东西，似乎不太合理吧。于是，你抬头看向笼顶，那里似乎有一束光源，说不定藏着什么东西。");
        add("pasterdream.seniors_dream.entry.windbell_cage.page1", "——据说筑梦者刷到了wen的建筑教学，所以有了这个，在此也感谢wen的帮助。");

        // 生物
        add("pasterdream.seniors_dream.category.creatures", "生物");
        add("pasterdream.seniors_dream.category.creatures.desc", "本类别介绍模组中的生物。");
        add("pasterdream.seniors_dream.category.creatures_friendly", "友善与中立生物");
        add("pasterdream.seniors_dream.category.creatures_friendly.desc", "本类别介绍模组中的友善与中立生物。");
        add("pasterdream.seniors_dream.category.creatures_hostile", "敌对生物");
        add("pasterdream.seniors_dream.category.creatures_hostile.desc", "本类别介绍模组中的敌对生物。");

        add("pasterdream.seniors_dream.entry.pink_chicken", "粉红鸡");
        add("pasterdream.seniors_dream.entry.pink_chicken.page0", "你有时会在染梦世界的探索中发现这种鸡。这种染梦世界独有的鸡和你在主世界随处可见，每天拿来做晚餐的鸡并不一样，主世界的鸡没有可以飞翔的，而粉红鸡可以像鱼在水里游一样在空中遨游，而它们的翅膀……非常……呃，神奇。");
        add("pasterdream.seniors_dream.entry.pink_chicken.page2", "当然，你如果有兴趣让它们繁殖，可以尝试喂给它们染梦果。");

        add("pasterdream.seniors_dream.entry.pink_slime", "粉红史莱姆");
        add("pasterdream.seniors_dream.entry.pink_slime.page0", "这种可爱的粉色小玩意会在染梦世界出现，不过由于它们自身颜色和环境过于相近，你大概也已经和它们擦肩而过好多次了。当然它虽然叫史莱姆，但是我们在主世界见到的那种绿色史莱姆差异巨大。");
        add("pasterdream.seniors_dream.entry.pink_slime.page2", "一方面它们不会仇视玩家，而且好像没有那些更加庞大的个体（看样子是染梦世界让它们有点营养不良），所以击败它们也不会分裂。另一方面，它产生的粉史莱姆球堆集成块时，性质似乎也不太一样。$(br)粉史莱姆块确实像粘液块一样能防止摔落受伤。但是它更像是蜂蜜块，黏糊糊的根本跳不起来，而且这玩意……这么黏还是重力方块？！");

        add("pasterdream.seniors_dream.entry.friendly_shadow_ghost", "友善怨魂");
        add("pasterdream.seniors_dream.entry.friendly_shadow_ghost.page0", "在灯影之下这种极端恶劣的环境下，阴影森林是相对安全的地方，虽然这里会出现尖啸怨魂，但是不需要害怕，它们对你是中立的，你可以尝试用灵魂精华去驯服它们，它们就会成为你忠心的卫士。");
        add("pasterdream.seniors_dream.entry.friendly_shadow_ghost.page2", "但是有一点请注意，虽然它们叫友善怨魂，但是请不要攻击无主的友善怨魂和其他人驯服的友善怨魂，它们暴躁的脾气会让它们攻击每一个伤害它们的生物，哪怕是共同效忠一主的友善怨魂。");

        add("pasterdream.seniors_dream.entry.jellyfish", "水母");
        add("pasterdream.seniors_dream.entry.jellyfish.page0", "这种友善的小生物会在风之旅途梦境的风波群岛出现，而且似乎被玩家伤害了也不会反击。它们漂浮在天上（遨游云海，很合理），而且似乎对海带情有独钟。");
        add("pasterdream.seniors_dream.entry.jellyfish.page2", "你可能会好奇这个梦境根本没有海带，他们为什么会喜欢这种食物，而且为什么新诞生的小水母体积和成年水母一样。这些问题嘛……毕竟这里是梦境，梦里什么都有。$(br)如果击杀它们，会掉落凝结之风，和一种叫水母泥的物质，这是一种可以用来制作果冻的优秀原料，而且就算不经过加工，它们本身也可以直接吃，虽然不太建议生吃就是了……");

        add("pasterdream.seniors_dream.entry.aaroncos_left_hand", "亚伦柯斯之触—左手");
        add("pasterdream.seniors_dream.entry.aaroncos_left_hand.page0", "当你前往亚伦柯斯竞技场，并右键正中间的诡异眼睛，你就会召唤亚伦柯斯之触，这是一名暗影受害者的残余躯体——一双巨大的手。因为暗影的影响，现在这双手已经变得无比巨大。");
        add("pasterdream.seniors_dream.entry.aaroncos_left_hand.page2", "亚伦柯斯残留的左手，它拥有着更加坚硬的护甲。这一只手是所向披靡的格斗者。除了普通的攻击以外，左手还有两个伤害极高的技能：有时它的掌心会伸出一把暗影凝聚而成的巨剑进行360°挥砍，有时是握成拳开始锤击地面。$(br)左手的伤害均为物理伤害，并且会对任何胆敢挑战它的人带来毁灭性的打击。如果想要挑战这双手，请做好充足的应对左手格斗攻击的准备。");

        add("pasterdream.seniors_dream.entry.aaroncos_right_hand", "亚伦柯斯之触—右手");
        add("pasterdream.seniors_dream.entry.aaroncos_right_hand.page0", "当你前往亚伦柯斯竞技场，并右键正中间的诡异眼睛，你就会召唤亚伦柯斯之触，这是一名暗影受害者的残余躯体——一双巨大的手。因为暗影的影响，现在这双手已经变得无比巨大。");
        add("pasterdream.seniors_dream.entry.aaroncos_right_hand.page2", "亚伦柯斯残留的右手，它是强大难缠的法术师，除了普通的发射追踪法球外，它还会施展两种非常强大的法术：召唤暗影漩涡和暗影符文塔。$(br)暗影漩涡是一种吸引力极强的黑洞漩涡，一旦生物被困在里面，几乎无法逃出，从而被暗影席卷至死；而暗影符文塔是一种延迟爆破法术载体，充能完毕后就会自爆，造成巨大的法术伤害，如果有机会，一定要尽早摧毁暗影符文塔，避免破坏性巨大的爆炸毁灭你的所有努力。");

        add("pasterdream.seniors_dream.entry.wind_knight", "破风骑士");
        add("pasterdream.seniors_dream.entry.wind_knight.page0", "患上白血病，被困在病房的少女在梦境中幻想了一名骑士，而她的幻想也具象在她的梦境之中，静候在天空的祭坛中，等待雷鸣的唤醒。");
        add("pasterdream.seniors_dream.entry.wind_knight.page2", "破风骑士的招式分为突刺和回旋斩，前者攻击速度较快，是破风骑士的主要招式，而后者的范围和伤害都较为恐怖，在回旋斩前，破风骑士会有明显的前兆动作。$(br)实际上，如果装备良好，与破风骑士本身的战斗实在不算是困难。但在你与破风骑士的战斗进行到一半时，破风骑士会召唤四个雷云，在你头上劈下落雷。这是与破风骑士战斗的最具有威胁的因素。请在战斗前确保自己有足够的反杂兵能力和防空能力。");

        // 挑战
        add("pasterdream.seniors_dream.category.challenge", "挑战");
        add("pasterdream.seniors_dream.category.challenge.desc", "本类别介绍模组中的挑战进度。");

        add("pasterdream.seniors_dream.entry.angel_beats", "Angel Beats！");
        add("pasterdream.seniors_dream.entry.angel_beats.page0", "在到达风旅后，你可以尝试一下长途飞行探索风旅。比如分别在顺风和逆风的情况下飞行一万格，穿越一百次破风幕帐，感受一下风的触感和心脏的跳动。或许这样能获得如同“天使”般的飞行能力。");
        add("pasterdream.seniors_dream.entry.angel_beats.page1", "也许，自由翱翔也是某人的心愿，也是某人的遗憾。$(br2)——音无结弦之时，悦动天使之心，独立浮华之世，奏响天籁之音。愿你有一天能与重要之人重逢。");

        // 实体
        add(ModEntities.PINK_CHICKEN.get(), "粉红鸡");
        add(ModItems.PINK_CHICKEN_SPAWN_EGG.get(), "粉红鸡刷怪蛋");
        add(ModEntities.PINK_SLIME.get(), "粉红史莱姆");
        add(ModItems.PINK_SLIME_SPAWN_EGG.get(), "粉红史莱姆刷怪蛋");
        add(ModEntities.GOLDEN_FOX.get(), "金狐狸");
        add(ModItems.GOLDEN_FOX_SPAWN_EGG.get(), "金狐狸刷怪蛋");
        add(ModEntities.NAMELESS.get(), "无名");
        add(ModItems.NAMELESS_SPAWN_EGG.get(), "无名刷怪蛋");
        add(ModEntities.FIREFLY.get(), "萤火虫");
        add(ModItems.FIREFLY_SPAWN_EGG.get(), "萤火虫刷怪蛋");
        add(ModEntities.WIND_KNIGHT.get(), "破风骑士");
        add(ModItems.WIND_KNIGHT_SPAWN_EGG.get(), "破风骑士刷怪蛋");
        add(ModEntities.THUNDERCLOUD.get(), "雷云");
        add(ModItems.THUNDERCLOUD_SPAWN_EGG.get(), "雷云刷怪蛋");
        add(ModEntities.HIGHVOLTAGE_THUNDERCLOUD.get(), "高压雷云");
        add(ModItems.HIGHVOLTAGE_THUNDERCLOUD_SPAWN_EGG.get(), "高压雷云刷怪蛋");
        add(ModEntities.BONE_WING.get(), "骨翼");
        add(ModItems.BONE_WING_SPAWN_EGG.get(), "骨翼刷怪蛋");
        add(ModEntities.ASH_BONE_WING.get(), "余烬骨翼");
        add(ModItems.ASH_BONE_WING_SPAWN_EGG.get(), "余烬骨翼刷怪蛋");
        add(ModEntities.JELLYFISH.get(), "水母");
        add(ModItems.JELLYFISH_SPAWN_EGG.get(), "水母刷怪蛋");
        add(ModEntities.SMALL_STONE_SPIRIT.get(), "小石精");
        add(ModItems.SMALL_STONE_SPIRIT_SPAWN_EGG.get(), "小石精刷怪蛋");
        add(ModEntities.LIGHTNING_PROJECTILE.get(), "雷电箭");
        add(ModEntities.MELT_DREAM_CRYSTAL_ENTITY.get(), "融梦水晶");
        add(ModEntities.FOX_FIRE.get(), "狐火");
        add(ModEntities.SHADOW_GOLEM.get(), "阴影傀儡");
        add(ModItems.SHADOW_GOLEM_SPAWN_EGG.get(), "阴影傀儡刷怪蛋");
        add(ModEntities.TERRORBEAK.get(), "恐怖尖喙");
        add(ModItems.TERRORBEAK_SPAWN_EGG.get(), "恐怖尖喙刷怪蛋");
        add(ModEntities.CRAZY_TERRORBEAK.get(), "疯狂恐怖尖喙");
        add(ModItems.CRAZY_TERRORBEAK_SPAWN_EGG.get(), "疯狂恐怖尖喙刷怪蛋");
        add(ModEntities.WEAKNESS_TERRORBEAK.get(), "虚弱恐怖尖喙");
        add(ModItems.WEAKNESS_TERRORBEAK_SPAWN_EGG.get(), "虚弱恐怖尖喙刷怪蛋");
        add(ModEntities.SHADOW_HAND.get(), "暗影之手");
        add(ModItems.SHADOW_HAND_SPAWN_EGG.get(), "暗影之手刷怪蛋");
        add(ModEntities.SHADOW_GHOST.get(), "怨魂");
        add(ModItems.SHADOW_GHOST_SPAWN_EGG.get(), "怨魂刷怪蛋");
        add(ModEntities.SHADOW_SQUEAL_GHOST.get(), "尖啸怨魂");
        add(ModItems.SHADOW_SQUEAL_GHOST_SPAWN_EGG.get(), "尖啸怨魂刷怪蛋");
        add(ModEntities.WAILING_SHADOW_GHOST.get(), "悲泣尖啸怨魂");
        add(ModItems.WAILING_SHADOW_GHOST_SPAWN_EGG.get(), "悲泣尖啸怨魂刷怪蛋");
        add(ModEntities.FRIENDLY_SHADOW_GHOST.get(), "友善怨魂");
        add(ModItems.FRIENDLY_SHADOW_GHOST_SPAWN_EGG.get(), "友善怨魂刷怪蛋");
        add(ModEntities.BLACK_BEETLE.get(), "厚翅甲虫");
        add(ModItems.BLACK_BEETLE_SPAWN_EGG.get(), "厚翅甲虫刷怪蛋");
        add(ModEntities.BLACK_BEETLE_MOTHER.get(), "厚翅甲虫之母");
        add(ModItems.BLACK_BEETLE_MOTHER_SPAWN_EGG.get(), "厚翅甲虫之母刷怪蛋");
        add(ModEntities.THROWN_PINK_EGG.get(), "投掷的粉红蛋");
        add(ModEntities.THROWN_POTION_BOTTLE.get(), "投掷的药水瓶");
        add(ModEntities.REJUVENATION_BOTTLE_ENTITY.get(), "复苏药水瓶");
        add(ModEntities.POTION_BOTTLE_EFFECT_ENTITY.get(), "药水效果");
        add(ModEntities.PEBBLE_PROJECTILE.get(), "石子");
        add(ModEntities.GOLDEN_FOX_FIREBALL.get(), "金狐火球");
        add(ModEntities.BONE_WING_FIRE_BALL_PROJECTILE.get(), "骨翼火球");
        add(ModEntities.SQUEAL_WAVE_PROJECTILE.get(), "尖啸音波");
        add(ModEntities.WIND_ALLOY_LIGHTNING.get(), "萦风合金闪电");
        add(ModEntities.WIND_THUNDER_SPEAR.get(), "萦风雷矛");
        add(ModEntities.TIDE_SWORD_PROJECTILE.get(), "引潮剑");
        add(ModEntities.KUSANAGI_VENOM_STINGER.get(), "草薙毒刺");
        add(ModEntities.MELT_DREAM_ARROW.get(), "融梦箭");
        add(ModEntities.SHADOW_ALLOY_ARROW.get(), "暗影合金箭");
        add(ModEntities.FLUFFY_WIND_ARROW.get(), "萦风箭");
        add(ModEntities.TOXIC_SPORE_ARROW.get(), "毒孢箭");
        add(ModEntities.FRAGDREAM_ARROW.get(), "碎梦箭");
        add(ModEntities.MAGICAL_ARROW.get(), "魔法箭");
        add(ModEntities.CHARGED_ARROW.get(), "充能箭");
        add(ModEntities.BLACKSTONE_ARROW.get(), "黑石箭");
        add(ModEntities.CHAOTIC_ARROW.get(), "混沌箭");
        add(ModEntities.BLAST_ARROW.get(), "爆破箭");
        add(ModEntities.CONGEAL_WIND_ARROW.get(), "凝风箭");
        add(ModEntities.DEW_ARROW.get(), "露滴箭");
        add(ModItems.BLACK_BEETLE_CARAPACE.get(), "厚翅甲壳");
        add(ModItems.BLACK_BEETLE_VOCALCORD.get(), "振音声膜");
        add("tooltip.pasterdream.black_beetle_vocalcord", "§7还能隐约感觉到它的震动");
        add("message.pasterdream.black_beetle.easter_egg_1", "来,小亮给大家整个活！");
        add("message.pasterdream.black_beetle.easter_egg_2", "草,走,忽略!ጿ ኈ ቼ ዽ ጿ");
        add("entity.pasterdream.golden_fox.vanish", "金色狐狸在完成了你许下的愿望之后变回了雕像……");
        add("entity.pasterdream.golden_fox_pet", "金狐狸");
        add("entity.pasterdream.golden_fox.tamed", "金色狐狸成为了你的伙伴！");
        add("message.pasterdream.golden_fox_pet.sit", "金狐狸进入待命状态");
        add("message.pasterdream.golden_fox_pet.follow", "金狐狸开始跟随你");
        add("message.pasterdream.friendly_shadow_ghost.sit", "友善怨魂进入待命状态");
        add("message.pasterdream.friendly_shadow_ghost.follow", "友善怨魂开始跟随你");

        // 染梦裂隙消息
        add("message.pasterdream.dyedream_crack.first_contact.1", "§5身体从这个奇怪的洞穴中穿过，但并没有什么反应。");
        add("message.pasterdream.dyedream_crack.first_contact.2", "§5你能感觉到这个类似裂隙一样的东西在与这个世界和另外一处地方交互，附近不同的环境可能正是因为此而诞生。");
        add("message.pasterdream.dyedream_crack.first_contact.3", "§5现在可能还不是时候，让我们交给在日夜轮转之间的时光中给予答案。");
        add("message.pasterdream.dyedream_crack.first_contact.4", "§5也许你该翻翻那本旧梦归引……或许其中有关于这类裂隙的记载。");
        add("message.pasterdream.sleep.dream_of_crack.1", "§5你在睡梦中惊醒，背后冒出了些许冷汗，你回忆起自己梦见了往日探索中遇见的奇怪裂隙，在慢慢靠近并凝视着你。");
        add("message.pasterdream.sleep.dream_of_crack.2", "§5那裂隙很可能有古怪，或许应该返回那里去调查一下。");
        add("message.pasterdream.sleep.dream_of_crack.3", "§5我必须知道发生了什么……");
        add("message.pasterdream.sleep.dream_of_crack.4", "一本寻梦者笔记出现在了你的口袋里");
        add("message.pasterdream.dyedream_world.found_note", "你发现了一本寻梦者笔记，并收进了你的背包");
        add("message.pasterdream.story.pure_and_flawless.found_note", "你发现了一本寻梦者笔记，并收进了你的背包");
        add("message.pasterdream.story.dream_fertilizer.found_note", "你发现了一本寻梦者笔记，并收进了你的背包");
        add("message.pasterdream.dream_accumulator.found_note", "你发现了一本寻梦者笔记，并收进了你的背包");
        add("message.pasterdream.story_guide.not_entered_lamp_shadow", "你尚未踏足灯影之下");
        add("message.pasterdream.story_guide.all_done", "灯影之下的所有笔记都已解析完毕");
        add("message.pasterdream.story_guide.not_entered_dyedream", "你尚未踏足染梦世界");
        add("message.pasterdream.story_guide.all_done_dyedream", "染梦世界的所有笔记都已解析完毕");

        add("message.pasterdream.dream_train.train_pass", "一辆逐梦列车呼啸而过……");
        add("message.pasterdream.dream_train.location_info", "列车向我们暴露了一个位置信息…… §aX：%s §aZ：%s");
        add("message.pasterdream.dream_train_ticket.already_used", "这个维度的逐梦列车已经呼啸而过了……");
        add("message.pasterdream.dream_train_ticket.dimension_used", "这个维度的逐梦列车已经被召唤过了……");
        add("message.pasterdream.dream_train_ticket.no_station", "逐梦列车并没有在这里设立站点，无法停靠");

        // 沙漠英雄墓 - 任务对话
        add("message.pasterdream.desert_hero_tomb.line1", "不意今日，遇着一位能听俺言语的好汉……");
        add("message.pasterdream.desert_hero_tomb.line2", "俺不曾有甚么歹念，却有一桩杂事，要烦劳好汉相助。");
        add("message.pasterdream.desert_hero_tomb.line3", "这周遭的贼寇妖魔着实搅扰得人不得安枕。");
        add("message.pasterdream.desert_hero_tomb.line4", "这口剑且借与好汉，替俺将四下的恶贼妖魔都除了，如何？");
        add("message.pasterdream.desert_hero_tomb.line5", "好汉身手果然了得！俺这口宝剑赠与了好汉也不算埋没了它。");
        add("message.pasterdream.desert_hero_tomb.line6", "如今俺还有三桩心愿未了，若好汉肯一一成就，俺便为好汉解开这口宝剑的本来真力。");
        add("message.pasterdream.desert_hero_tomb.line7", "此剑真名唤作：§e『沉荆门』朔漠。");
        add("message.pasterdream.desert_hero_tomb.task_clear_threats", "[清理掉附近的掠夺者和尸壳]");
        add("message.pasterdream.desert_hero_tomb.threats_remaining", "四下的草寇妖邪尚未肃清，某便不与好汉多言。");
        add("message.pasterdream.desert_hero_tomb.quest1", "第一桩：说来惭愧，俺对那年糕着实馋得紧，有劳好汉替俺寻来十块年糕。");
        add("message.pasterdream.desert_hero_tomb.quest2", "第二桩：俺在这坟里头，着实闷得慌，好生思念横刀跃马的日子，劳烦好汉为俺寻得一匹好马。");
        add("message.pasterdream.desert_hero_tomb.quest3", "第三桩：俺这剑的真本事不认歹人，须得好汉让这村中老幼都称一声'英雄'，俺才肯为你解开真力。");
        add("message.pasterdream.desert_hero_tomb.task1_complete", "任务1完成");
        add("message.pasterdream.desert_hero_tomb.task2_complete", "任务2完成");
        add("message.pasterdream.desert_hero_tomb.task3_complete", "任务3完成");
        add("message.pasterdream.desert_hero_tomb.all_tasks_done", "俺的心愿已了，好汉但须携俺那口朔漠大剑来见俺。");
        add("message.pasterdream.desert_hero_tomb.receive_sword", "好汉收了罢，这口剑的真本事如今已尽数为你解开了：§e『沉荆门』朔漠。\n§r俺已再没甚别物送与好汉了。");
        add("message.pasterdream.desert_hero_tomb.bring_sword", "俺的心愿已了，好汉但须携俺那口朔漠大剑来见俺。");
        add("message.pasterdream.desert_hero_tomb.already_completed", "俺已再没甚别物送与好汉了");

        // 预言卡
        add(ModItems.EMPTY_PROPHECY_CARD.get(), "空白预言卡");
        add("item.pasterdream.prophecy_card", "预言卡");
        add("item.pasterdream.prophecy_card.balance", "预言卡-平衡");
        add("item.pasterdream.prophecy_card.chaos", "预言卡-混乱");
        add("item.pasterdream.prophecy_card.conflict", "预言卡-纷争");
        add("item.pasterdream.prophecy_card.graveyard", "预言卡-墓园");
        add("item.pasterdream.prophecy_card.guard", "预言卡-守护");
        add("item.pasterdream.prophecy_card.holy_grail", "预言卡-圣杯");
        add("item.pasterdream.prophecy_card.sin", "预言卡-罪恶");
        add("item.pasterdream.prophecy_card.sprint", "预言卡-疾行");
        add("item.pasterdream.prophecy_card.wielding_sword", "预言卡-持剑");
        add("item.pasterdream.prophecy_card.unknown", "错误的预言卡（%s）");
        add("tooltip.pasterdream.prophecy_card.empty", "§7一张空白的预言卡，似乎还未被赋予种类");
        add("tooltip.pasterdream.prophecy_card.type.balance", "§b种类：平衡");
        add("tooltip.pasterdream.prophecy_card.type.chaos", "§b种类：混乱");
        add("tooltip.pasterdream.prophecy_card.type.conflict", "§b种类：纷争");
        add("tooltip.pasterdream.prophecy_card.type.graveyard", "§b种类：墓园");
        add("tooltip.pasterdream.prophecy_card.type.guard", "§b种类：守护");
        add("tooltip.pasterdream.prophecy_card.type.holy_grail", "§b种类：圣杯");
        add("tooltip.pasterdream.prophecy_card.type.sin", "§b种类：罪恶");
        add("tooltip.pasterdream.prophecy_card.type.sprint", "§b种类：疾行");
        add("tooltip.pasterdream.prophecy_card.type.wielding_sword", "§b种类：持剑");
        add("tooltip.pasterdream.prophecy_card.unknown", "§c种类：错误！（%s）");


        add("tooltip.pasterdream.prophecy_card.balance.description", "§9使用卡牌时，当前自身拥有的部分药水效果的等级翻倍，但持续时间缩短至一半。");
        add("tooltip.pasterdream.prophecy_card.conflict.description.1", "§9使用卡牌时，将光标对应的实体标记，被标记的实体将会被成为其它实体的攻击对象，持续120秒");
        add("tooltip.pasterdream.prophecy_card.conflict.description.2", "§7§o--至少你用完这张卡不用担心被一位白衣少女捅成玻璃碴子");
        add("message.pasterdream.prophecy_card.conflict.marked", "让现场腥风血雨起来吧！");
        add("message.pasterdream.prophecy_card.conflict.no_target", "没有选中目标。");
        add("tooltip.pasterdream.prophecy_card.graveyard.description", "§9使用卡牌时，对以自身为中心，7*7范围内的所有敌人造成%.1f点伤害，该伤害不被减伤所降低。（此效果不对玩家生效）");
        add("tooltip.pasterdream.prophecy_card.sprint.description", "§9使用卡牌时，获得速度III、跳跃提升II、高速反射效果，持续120秒。效果持续期间增加上坡高度，-30%瞬身术冷却并免疫摔落伤害。");
        add("tooltip.pasterdream.prophecy_card.guard.description.1", "§9使用卡牌时，获得120秒伤害吸收III和60秒守护效果。");
        add("tooltip.pasterdream.prophecy_card.guard.description.2", "§9玩家若受到的任何超过其最大生命值%.1f%%的伤害，超出的部分都会减少%.1f%%。这种减伤是在护甲的减伤作用之前应用的。");
        add("tooltip.pasterdream.prophecy_card.holy_grail.description", "§9使用卡牌时，获得圣杯效果，持续120秒。效果持续期间+15最大生命值，并免疫一部分负面状态，获得自然生命恢复且血量越低，回血速度越快，低于33%的时候达到最快。");
        add("tooltip.pasterdream.prophecy_card.chaos.description.1", "§9使用卡牌时，对以自身为中心，7*7范围内的所有敌人陷入混乱并失去行动能力，持续10秒。（此效果不对玩家生效）");
        add("tooltip.pasterdream.prophecy_card.chaos.description.2", "§7§o--THE TRUE AND NEO CHAOS");
        add("tooltip.pasterdream.prophecy_card.sin.description.1", "§9使用卡牌时，对以自身为中心，引燃19*19范围内的所有亡灵生物和灾厄村民15秒并造成25点伤害。");
        add("tooltip.pasterdream.prophecy_card.sin.description.2", "§9如果此实体为僵尸村民，则不会受到伤害且转化为村民。");
        add("tooltip.pasterdream.prophecy_card.sin.description.3", "§9对于那些极为烦人的生物，则直接抹杀，至于什么是极为烦人的生物，相信预言卡的判断。");
        add("tooltip.pasterdream.prophecy_card.sin.description.4", "§7§o--直面汝罪");
        add("tooltip.pasterdream.prophecy_card.wielding_sword.description", "§9使用卡牌时，获得怒气爆发效果，持续120秒。效果期间，攻击力+3，攻击速度+0.2，战技伤害倍率+30%，技能冷却-20%。");


        add("tooltip.pasterdream.prophecy_card.unknown.description.1", "§9你是怎么获得这张卡的？");
        add("tooltip.pasterdream.prophecy_card.unknown.description.2", "§9请把你做了什么发送到github或者mcmod方便我们定位问题，而不是只发送这张错误的截图");
        add("message.pasterdream.prophecy_card.invalid", "§c预言卡数据异常（%s），右键无效！");

        // 药剂瓶
        add(PotionBottleRegistry.POTION_BOTTLE.get(), "药剂瓶");
        add("item.pasterdream.potion_bottle.berserk", "狂暴药剂瓶");
        add("item.pasterdream.potion_bottle.frozen", "冰冻药剂瓶");
        add("item.pasterdream.potion_bottle.highly_toxic", "剧毒药剂瓶");
        add("item.pasterdream.potion_bottle.lightning", "雷电药剂瓶");
        add("item.pasterdream.potion_bottle.rejuvenation", "回春药剂瓶");
        add("item.pasterdream.potion_bottle.inferno", "狱火药剂瓶");
        add("item.pasterdream.potion_bottle.cyclone", "飓风药剂瓶");
        add("tooltip.pasterdream.potion_bottle.highly_toxic.description","§9砸碎后释放剧毒云，对6*6区域范围内的生物施加剧毒、缓慢和虚弱");
        add("tooltip.pasterdream.potion_bottle.lightning.description.1","§9砸碎后在落地地点释放乌云，并在短时间后对5*5区域范围内生成4次随机落雷");
        add("tooltip.pasterdream.potion_bottle.lightning.description.2","§7§o--瓶装闪电");
        add("tooltip.pasterdream.potion_bottle.rejuvenation.description","§9砸碎后释放5*5区域的治疗雾气，持续20秒，为在雾气内的玩家或和平生物恢复最大生命值的5%的血量");
        add("tooltip.pasterdream.potion_bottle.frozen.description.1","§9砸碎后在落地地点释放7*7的冷冻雾气，在其中的实体将无法移动并失去战斗能力");
        add("tooltip.pasterdream.potion_bottle.frozen.description.2","§7§o--谁将召唤那位施雪的女孩？");
        add("tooltip.pasterdream.potion_bottle.berserk.description.1","§9砸碎后在落地地点释放8*8的狂暴雾气");
        add("tooltip.pasterdream.potion_bottle.berserk.description.2","§9在其中的玩家攻击力+20%，移动速度+10%，攻击速度+50%，战技冷却-30%，瞬身术冷却-30%，战技伤害+30%");
        add("tooltip.pasterdream.potion_bottle.inferno.description.1","§9在6x6范围制造烈火，对范围内所有敌人周期造成魔法伤害并点燃敌人");
        add("tooltip.pasterdream.potion_bottle.inferno.description.2","§9波及的敌人会被赋予易伤buff，最高3级");
        add("tooltip.pasterdream.potion_bottle.cyclone.description.1","§9砸碎后将落地地点8*8范围内除玩家以外所有实体抛飞");
        add("tooltip.pasterdream.potion_bottle.cyclone.description.2","§9波及的实体每拥有20最大生命值，增加1级折翼buff，最高5级，拥有该buff将增加实体的摔落伤害");
        add("tooltip.pasterdream.potion_bottle.cyclone.description.3","§7§o--粉骨砕身カジノゥ");
        add("effect.pasterdream.highly_toxic", "剧毒");
        add("effect.pasterdream.highly_toxic.description", "一种特殊的毒，可以作用于亡灵生物，并无视无敌帧造成伤害。");
        add("effect.pasterdream.berserk", "狂暴");
        add("effect.pasterdream.berserk.description", "增加攻击伤害，移动速度，攻击速度，战技伤害倍率并降低战技和瞬身术冷却时间。");
        add("effect.pasterdream.frozen", "急冻");
        add("effect.pasterdream.frozen.description", "使目标完全无法移动或攻击。");
        add("effect.pasterdream.vulnerability", "易伤");
        add("effect.pasterdream.vulnerability.description", "每级增加10%所受伤害。");
        add("effect.pasterdream.broken_wing", "折翼");
        add("effect.pasterdream.broken_wing.description", "每级增加50%所受摔落伤害。");

        // 暗影提灯
        add(ModItems.SHADOW_HAND_LANTERN.get(), "暗影提灯");
        add("tooltip.pasterdream.shadow_hand_lantern.description.1", "§7▪ §9手持提灯时理智光环+1.2san/分钟");
        add("tooltip.pasterdream.shadow_hand_lantern.description.2", "§7右键使用");
        add("tooltip.pasterdream.shadow_hand_lantern.description.3", "§7▪ §9直径15格范围内的暗影生物受到20%的易伤效果持续15秒");
        add("tooltip.pasterdream.shadow_hand_lantern.description.4", "§7▪ §9冷却时间：8秒");
        add("tooltip.pasterdream.shadow_hand_lantern.description.5", "§7▪ §4精神值消耗：1");

        // 结构翻译键
        add("structure.pasterdream.oak_fisherman_hut", "橡木渔夫小屋");
        add("structure.pasterdream.spruce_fisherman_hut", "云杉渔夫小屋");
        add("structure.pasterdream.dyedream_crack", "染梦裂隙");
        add("structure.pasterdream.campsite_overworld", "主世界营地");
        add("structure.pasterdream.the_lost_sword_tomb", "失落剑冢");
        add("structure.pasterdream.desert_cottage", "沙漠小屋");
        add("structure.pasterdream.dyedream_church_1", "染梦教堂");
        add("structure.pasterdream.dyedream_church_2", "染梦教堂");
        add("structure.pasterdream.dyedream_crystal_ball", "染梦水晶球");
        add("structure.pasterdream.garden_decryption_misty_dreaming_lotus", "花园解密·迷梦冶梦莲");
        add("structure.pasterdream.garden_decryption_nippy_edelweiss", "花园解密·凌冽雪绒花");
        add("structure.pasterdream.garden_decryption_nine_tailed_fox", "花园解密·九尾狐");
        add("structure.pasterdream.traveler_house", "旅者小屋");
        add("structure.pasterdream.dyedream_pavilion_plain", "染梦凉亭");
        add("structure.pasterdream.dyedream_pavilion_snowy_plain", "雪原染梦凉亭");
        add("structure.pasterdream.dyedream_worldtree", "染梦世界树");
        add("structure.pasterdream.moon_house", "月亮小屋");
        add("structure.pasterdream.dyedream_wishing_tree", "染梦祈愿树");
        add("structure.pasterdream.dyedream_floating_temple", "浮空神庙");
        add("structure.pasterdream.dyedream_tavern", "染梦客栈");
        add("structure.pasterdream.dyedream_campsite", "染梦营地");
        add("structure.pasterdream.dyedream_ecosystem_bubble", "染梦气泡生态球");
        add("structure.pasterdream.ecosystem_bubble", "气泡生态球");
        add("structure.pasterdream.pinkagaric_house", "粉顶蘑菇屋");
        add("structure.pasterdream.dyedream_tower_0", "染梦穿云塔");
        add("structure.pasterdream.dyedream_tower_1", "染梦穿云塔");
        add("structure.pasterdream.big_bubbles_0", "大气泡");
        add("structure.pasterdream.big_bubbles_1", "大气泡");
        add("structure.pasterdream.big_bubbles_2", "大气泡");
        add("structure.pasterdream.desert_fortress", "沙漠遗迹");
        add("structure.pasterdream.dream_train", "逐梦列车");
        add("structure.pasterdream.dyedream_laboratory", "染梦实验室");
        add("structure.pasterdream.lifecrystal_cave", "生命水晶洞穴");
        add("structure.pasterdream.melt_dream_liquid_well", "融梦涌泉井");
        add("structure.pasterdream.dyedream_sky_island", "染梦空岛");
        add("structure.pasterdream.shadownote_ruin_0", "阴影笔记废墟");
        add("structure.pasterdream.shadownote_ruin_1", "阴影笔记废墟");
        add("structure.pasterdream.shadownote_ruin_2", "阴影笔记废墟");
        add("structure.pasterdream.shadow_shelter", "阴影庇护所");
        add("structure.pasterdream.shadow_nest", "阴影巢穴");
        add("structure.pasterdream.shadow_fungus_house", "阴影小木屋");
        add("structure.pasterdream.shadow_foundry", "阴影铸造厂");
        add("structure.pasterdream.invaded_church", "侵染教堂");
        add("structure.pasterdream.twilight_lantern", "暮影之笼");
        add("structure.pasterdream.wind_island", "风之岛");
        add("structure.pasterdream.windmill_lodge", "风车小屋");
        add("structure.pasterdream.break_wind_knight_altar", "破风骑士祭坛");
        add("structure.pasterdream.windmoor_tree", "风泊树");
        add("structure.pasterdream.wind_infested_stone_0", "风侵石");
        add("structure.pasterdream.wind_infested_stone_1", "风侵石");
        add("structure.pasterdream.wind_pond", "风池");
        add("structure.pasterdream.big_bubbles_6", "大气泡");
        add("structure.pasterdream.big_bubbles_7", "大气泡");
        add("structure.pasterdream.bocchi_0", "波奇");
        add("structure.pasterdream.bocchi_1", "波奇");
        add("structure.pasterdream.break_wind_curtain", "破风幕帐");
        add("structure.pasterdream.hakurei_reimu", "博丽灵梦");
        add("structure.pasterdream.hot_air_balloon_0", "热气球");
        add("structure.pasterdream.hot_air_balloon_1", "热气球");
        add("structure.pasterdream.hot_air_balloon_2", "热气球");
        add("structure.pasterdream.hot_air_balloon_3", "热气球");
        add("structure.pasterdream.hot_air_balloon_4", "热气球");
        add("structure.pasterdream.hot_air_balloon_5", "热气球");
        add("structure.pasterdream.hot_air_balloon_6", "热气球");
        add("structure.pasterdream.hot_air_balloon_7", "热气球");
        add("structure.pasterdream.small_ballon_0", "小气球");
        add("structure.pasterdream.small_ballon_1", "小气球");
        add("structure.pasterdream.small_ballon_2", "小气球");
        add("structure.pasterdream.small_ballon_3", "小气球");
        add("structure.pasterdream.small_ballon_4", "小气球");
        add("structure.pasterdream.small_ballon_5", "小气球");
        add("structure.pasterdream.small_ballon_6", "小气球");
        add("structure.pasterdream.small_ballon_7", "小气球");
        add("structure.pasterdream.small_ballon_8", "小气球");
        add("structure.pasterdream.small_ballon_9", "小气球");
        add("structure.pasterdream.small_ballon_10", "小气球");
        add("structure.pasterdream.christmas_tree_island", "圣诞树岛");
        add("structure.pasterdream.windbell_cage", "风铃笼");
        add("structure.pasterdream.fluffy_wind_church", "萦风教堂");
        add("structure.pasterdream.aaroncos_arena_portal", "亚伦柯斯竞技场传送门");
        add("structure.pasterdream.shadow_underground_workroom", "阴影地下工作室");
        add("structure.pasterdream.shadow_dungeon", "暗影地牢");

        add("message.pasterdream.twilight_lantern.activate_fail_no_knowledge", "你尚未知晓如何激活影灯");
        add("message.pasterdream.twilight_lantern.activate_fail_no_crystal", "需要用融梦水晶碎片点燃影灯");
        add("message.pasterdream.twilight_lantern.event_start", "§8诡异的灯笼突然剧烈抖动，黑色的阴影从灯芯里流出");
        add("message.pasterdream.twilight_lantern.event_mid", "§8阴影化为实物，四周传来空洞的回响，随后便是足以撕裂耳膜的嘶吼");
        add("message.pasterdream.twilight_lantern.event_voice", "§8你似乎从听到了怪异的声音");
        add("message.pasterdream.twilight_lantern.event_end", "§8阴影不再从四周向外涌出，暮影之笼也逐渐归为平静，上空逐渐出现一道裂缝");
        add("message.pasterdream.twilight_lantern.event_end_3", "§5不要抗拒，顺从内心，一同永生");
        add("message.pasterdream.twilight_lantern.event_end_4", "§5顺从！顺从！！顺从！！！");
        add("message.pasterdream.twilight_lantern.event_end_5", "§5来吧，来吧~ 来吧！……与我们拥抱，与我们共眠，与我们融为一体，这里是你唯一的归属");
        add("message.pasterdream.twilight_lantern.event_end_2", "§8声音逐渐清晰，不断重复的语言让你似乎有一些烦躁");
        add("message.pasterdream.twilight_lantern.event_ready", "§5可以与暮影之笼发生共鸣，与暗影长床互动");
        add("message.pasterdream.twilight_lantern.data_reset", "方块数据已重置");
        add("message.pasterdream.twilight_lantern_location", "笔记末尾记载着炼狱上层的坐标：§aX：%s §aZ：%s");
        // ===== 风之旅途：风向机制 =====
        add(ModItems.WIND_VANE.get(), "风向标");
        add(ModItems.WIND_KNIGHT_FLAG.get(), "风骑士旗帜");
        add(ModItems.FRACTURED_ANGEL_STATUE.get(), "折翼天使雕像");
        add(ModItems.PAPER_PLANE.get(), "纸飞机");
        add("effect.pasterdream.tailwind", "顺风");
        add("effect.pasterdream.tailwind.description", "在风之旅途顺风时获得，增加瞬身术移动距离和移动速度，并减少瞬身术冷却时间。");
        add("effect.pasterdream.deadwind", "逆风");
        add("effect.pasterdream.deadwind.description", "在风之旅途逆风时获得，降低瞬身术移动距离和移动速度，并增加瞬身术冷却时间。");
        add("effect.pasterdream.windproof", "防风");
        add("effect.pasterdream.windproof.description", "效果期间免疫顺风和逆风效果。");
        add("stat.pasterdream.wind_flight_tailwind", "顺风飞行距离");
        add("stat.pasterdream.wind_flight_deadwind", "逆风飞行距离");
        add("stat.pasterdream.break_wind_curtain_passes", "穿过破风幕帐次数");
        add("effect.pasterdream.wind_runner", "风行者");
        add("effect.pasterdream.wind_runner.description", "食用风行者果冻获得，效果持续期间无需鞘翅即可进行鞘翅飞行，携带该效果入睡即可进入风之旅途世界。");
        add("effect.pasterdream.misty_dream", "迷梦");
        add("effect.pasterdream.misty_dream.description", "食用奇异炖菜获得，携带该效果在主世界Y>310时可以将玩家传送至风之旅途世界。");
        add("effect.pasterdream.cloud_mist", "云雾");
        add("tooltip.pasterdream.wind_vane.desc", "§7检测当前的风向与玩家的角度");
        add("message.pasterdream.wind_vane.angle", "角度：%s 方向：%s");
        add("tooltip.pasterdream.wind_knight_flag.effect1", "§7▪ §9可以将逆风视为顺风");
        add("tooltip.pasterdream.wind_spirit.effect1", "§7▪ §9增加50%箭矢速度");
        add("tooltip.pasterdream.wind_spirit.effect2", "§7▪ §9拉弓与装填时间缩减25%");
        add("tooltip.pasterdream.wind_spirit.lore", "§7§o--风给予你祝福");
        add("tooltip.pasterdream.fractured_angel_statue.effect1", "§7▪ §9受到伤害时有%s%%的概率获得%s秒无敌");
        add("tooltip.pasterdream.fractured_angel_statue.effect3", "§7▪ §9免疫摔落伤害");
        add("tooltip.pasterdream.fractured_angel_statue.effect4", "§7▪ §9使用瞬身术时若主手为弩，则立即为其装填弹射物");
        add("tooltip.pasterdream.fractured_angel_statue.lore", "§7§o--无骨的天使西丽亚");
        add("tooltip.pasterdream.paper_plane.effect1", "§7▪ §9增大风向对自身的影响");
        add("tooltip.pasterdream.paper_plane.description", "§7§o--我们所逝去的童年时光");
        add("message.pasterdream.wind_vane.direction.0", "当前风向：§a北风");
        add("message.pasterdream.wind_vane.direction.1", "当前风向：§a东北风");
        add("message.pasterdream.wind_vane.direction.2", "当前风向：§a东风");
        add("message.pasterdream.wind_vane.direction.3", "当前风向：§a东南风");
        add("message.pasterdream.wind_vane.direction.4", "当前风向：§a南风");
        add("message.pasterdream.wind_vane.direction.5", "当前风向：§a西南风");
        add("message.pasterdream.wind_vane.direction.6", "当前风向：§a西风");
        add("message.pasterdream.wind_vane.direction.7", "当前风向：§a西北风");
        add("message.pasterdream.wind_direction.announce.0", "§7§o朝阳升起……呼啸的风正吹往 §a南方");
        add("message.pasterdream.wind_direction.announce.1", "§7§o朝阳升起……呼啸的风正吹往 §a西南方");
        add("message.pasterdream.wind_direction.announce.2", "§7§o朝阳升起……呼啸的风正吹往 §a西方");
        add("message.pasterdream.wind_direction.announce.3", "§7§o朝阳升起……呼啸的风正吹往 §a西北方");
        add("message.pasterdream.wind_direction.announce.4", "§7§o朝阳升起……呼啸的风正吹往 §a北方");
        add("message.pasterdream.wind_direction.announce.5", "§7§o朝阳升起……呼啸的风正吹往 §a东北方");
        add("message.pasterdream.wind_direction.announce.6", "§7§o朝阳升起……呼啸的风正吹往 §a东方");
        add("message.pasterdream.wind_direction.announce.7", "§7§o朝阳升起……呼啸的风正吹往 §a东南方");

        // 画作
        add("painting.pasterdream.pasterdream_title.title", "帕斯特之梦");
        add("painting.pasterdream.pasterdream_title.author", "阿墨");
        add("painting.pasterdream.pasterdream_start.title", "帕斯特之梦 启动！");
        add("painting.pasterdream.pasterdream_start.author", "【pl】莫");
        add("painting.pasterdream.pasterdream_aerolite_dust.title", "琴雨梦");
        add("painting.pasterdream.pasterdream_aerolite_dust.author", "异星之尘");
        add("painting.pasterdream.pasterdream_portal.title", "传送门");
        add("painting.pasterdream.pasterdream_portal.author", "煮饭婆");
        add("painting.pasterdream.pasterdream_telescope.title", "望远镜");
        add("painting.pasterdream.pasterdream_telescope.author", "煮饭婆");
        add("painting.pasterdream.pasterdream_dyedream_flower.title", "染梦花");
        add("painting.pasterdream.pasterdream_dyedream_flower.author", "煮饭婆");
        add("painting.pasterdream.pasterdream_dyedream_station.title", "染梦车站");
        add("painting.pasterdream.pasterdream_dyedream_station.author", "煮饭婆");
        add("painting.pasterdream.pasterdream_pink_yellow_house.title", "粉房子，黄房子");
        add("painting.pasterdream.pasterdream_pink_yellow_house.author", "煮饭婆");
        add("painting.pasterdream.sleeping_fox_in_the_dyedream_world.title", "染梦睡狐");
        add("painting.pasterdream.sleeping_fox_in_the_dyedream_world.author", "Garam");

        // 药水箭

        // 法术工厂（融梦釜）药水模块
        add("pasterdream.cauldron.brew", "§d酿造完成！得到 %s ml 药水");
        add("pasterdream.cauldron.fuse", "§d效果融合成功！得到 %s ml 药水");
        add("pasterdream.cauldron.blend", "§d勾兑成功！得到 %s ml 药水");
        add("pasterdream.cauldron.bottle", "§d装瓶成功！得到灵药瓶（消耗 %s ml）");
        add("pasterdream.cauldron.error.blend_mismatch", "§c效果不一致，无法勾兑");
        add("pasterdream.cauldron.error.blend_right_invalid", "§c右槽必须为融梦泉涌或同效果药水才能勾兑");
        add("pasterdream.cauldron.error.brew_left_not_empty", "§c左槽必须为空才能酿造");
        add("pasterdream.cauldron.error.enhance_conflict", "§c增强剂冲突，请二选一");
        add("pasterdream.cauldron.error.invalid_catalyst", "§c无效催化剂，请检查原版酿造配方");
        add("pasterdream.cauldron.error.enhance_unsupported", "§c该催化剂不支持此增强剂");
        add("pasterdream.cauldron.error.fuse_left_too_little", "§c基底药水不足250ml，无法融合");
        add("pasterdream.cauldron.error.fuse_need_spring", "§c融合需要融梦泉涌");
        add("pasterdream.cauldron.error.over_capacity", "§c容量上限1000ml");
        add("pasterdream.cauldron.error.output_not_empty", "§c输出槽不为空，请先装瓶或清空");
        add("pasterdream.cauldron.error.bottle_empty", "§c输出槽没有成品药水，无法装瓶");

        // 灵药瓶提示框（成品药水容量行）
        add("pasterdream.tooltip.elixir_capacity", "瓶内流体量: ");

        // 旅人标题兼容
        add("travelerstitles.pasterdream.dyedream_world", "染梦世界");
        add("travelerstitles.pasterdream.dyedream_world.color", "ff9ec4");
        add("travelerstitles.pasterdream.lamp_shadow_world", "灯影之下");
        add("travelerstitles.pasterdream.lamp_shadow_world.color", "bdbdbd");
        add("travelerstitles.pasterdream.wind_journey_world", "风之旅途");
        add("travelerstitles.pasterdream.wind_journey_world.color", "7ce8ab");
        add("travelerstitles.pasterdream.aaroncos_arena_world", "亚伦柯斯竞技场");
        add("travelerstitles.pasterdream.aaroncos_arena_world.color", "900a0a");

        // 加载界面提示
        add("tip.pasterdream.title", "PasterDream Tip:");
        add("tip.pasterdream.blink_key", "默认按[C]键使用瞬身术！");
        add("tip.pasterdream.blink_dodge", "瞬身术有一段极短的回避无敌帧，利用好它！");
        add("tip.pasterdream.hud_positions", "融梦能量条和精神值条的位置可以在配置文件调整！");
        add("tip.pasterdream.beetle_backflip", "厚翅甲虫会后空翻，前提是你得给它取个特别的名字！");
        add("tip.pasterdream.luck", "幸运值是真实有用的！");
        add("tip.pasterdream.fisherman_huts", "海岸会刷新一些渔民小屋");
        add("tip.pasterdream.ocean_fishing", "在特定的群系和环境下，可以在海洋里钓出来一些深海的宝藏！");
        add("tip.pasterdream.ruin_chests", "遗迹可不会把箱子摆到特别明显的位置……你应该仔细寻找！");
        add("tip.pasterdream.mcmod_wiki", "有什么不懂的就去查MC百科吧！");
        add("tip.pasterdream.keep_updating", "我会一直更新这个模组！直到……");
        add("tip.pasterdream.bug_reports", "反馈模组bug请给开发者看崩溃/游戏日志！");
        add("tip.pasterdream.cheer_up", "拜托朋友，开心起来  你真的很棒！");
        add("tip.pasterdream.cherish_loved_ones", "珍惜那些爱你的人！");
        add("tip.pasterdream.try_manametal", "去试试魔法金属吧！");
        add("tip.pasterdream.try_aurorian", "去试试极光幽境吧！");
        add("tip.pasterdream.baa_wolf_tail", "咩咩狼的尾巴有多长？");
        add("tip.pasterdream.join_development", "想来一起开发帕斯特之梦吗？");
        add("tip.pasterdream.build_a_ruin", "想不想在帕斯特里留下自己的遗迹建筑呢？来试试看吧！");
        add("tip.pasterdream.qinyumeng_daughter", "琴雨梦是我的赛博亲女儿！");
        add("tip.pasterdream.qinyumeng_cute", "琴雨梦敲可爱！");
        add("tip.pasterdream.youyouzi_cute", "幼幼紫也敲可爱！");
        add("tip.pasterdream.birthday", "生日是2002/11/28！");

        // Reborn
        // 梦境探索
        add("tip.pasterdream.dyedream_safety", "染梦世界是没有危险的……除非你非得去作死。");
        add("tip.pasterdream.entering_dreams", "不同的梦境有不同进入的方法，前辈的笔记会帮到你！");
        add("tip.pasterdream.dream_traits", "了解不同梦境独特的特性对你探索是有所帮助的。");
        add("tip.pasterdream.seniors_dream", "旧梦归引会给你很大的帮助！");

        // 精神值与理智
        add("tip.pasterdream.darkness_sanity", "不要在黑暗的地方待得太久，过于黑暗的环境会导致掉san！");
        add("tip.pasterdream.campfire_sanity", "你知道站在营火边可以让你恢复san吗？");
        add("tip.pasterdream.food_sanity", "部分食物会给予恢复san的增益。");
        add("tip.pasterdream.face_the_dark", "当你决心面对那深邃的黑暗，请一定要记得保持自己的理智，祝你好运……");

        // 战斗、装备与瞬身术
        add("tip.pasterdream.sheathed_sword", "你知道你其实是可以不拔剑的吗？");
        add("tip.pasterdream.weapon_skills", "有的武器有它独特的战技！");
        add("tip.pasterdream.armor_sets", "有的盔甲是有它独特的套装效果的。");
        add("tip.pasterdream.blink_reach", "瞬身术会帮助你到达一些原本到达不了的地方");
        add("tip.pasterdream.blink_directions", "不同情况下，瞬身术有不同的效果，正常是向前冲刺，潜行向后撤步，游泳状态则是向指针冲刺。");

        // 道具与资源
        add("tip.pasterdream.pliers_saplings", "想要更多树苗却无从获取更多？园艺钳可以帮到你！");
        add("tip.pasterdream.pliers_crops", "园艺钳可以修剪一部分作物来获得一些材料。");
        add("tip.pasterdream.too_much_galaxy_jelly", "请不要吃过多星河果冻，除非你想被摔成粉末。");
        add("tip.pasterdream.crystal_chest_energy", "啊……你个只会吃白融梦能量的融梦水晶箱！");

        // 角色与生物彩蛋
        add("tip.pasterdream.qinyumeng_doll", "请对琴雨梦玩偶好一点。");
        add("tip.pasterdream.sherry_post", "北旭今天发橘雪莉了吗？");
        add("tip.pasterdream.bat_command", "/kill @e[type=minecraft:bat]");
        add("tip.pasterdream.white_fox_pesticide", "白狐牌杀虫剂，专业消杀小精灵，海鸥和各种出生1000年！");
        add("tip.pasterdream.pink_slime", "你看这个粉红史莱姆……欸你有看见它吗？我看不见。");
        add("tip.pasterdream.pink_sheep", "方块人会梦见粉红羊吗？");

        // 梦境短句
        add("tip.pasterdream.fall_into_dreams", "人类坠入梦境。");
        add("tip.pasterdream.reversed_name", "梦之特斯帕");
        add("tip.pasterdream.shock_to_the_heart", "Give me this shock to the heart.");
        add("tip.pasterdream.believe_in_my_dream", "I believe in my dream!");
        add("tip.pasterdream.approaching_dream", "I am the dream that is approaching!");
        add("tip.pasterdream.guiding_star", "My guiding star.");

        // 项目与社区
        add("tip.pasterdream.repository_birthday", "你知道吗？帕斯特重生于2026/6/13正式建立仓库。");
        add("tip.pasterdream.artists_wanted", "AAA急需美工");
        add("tip.pasterdream.aurorian_2", "极光幽境2：孩子们问了吗？");
        add("tip.pasterdream.white_fox_code", "本模组部分代码是某个白狐狸拿扬声器吼出来的。");
        add("tip.pasterdream.legacy_code", "本重制版已击毙盲肠人逆天代码。");

        // 代码与界面梗
        add("tip.pasterdream.pink_chicken_overflow", "你看这个粉红鸡，它已经吃了2147483647个染梦果了……欸怎么变成-1个了？");
        add("tip.pasterdream.floating_grass", "本模组不包含任何bug，例如浮空草一类的均为游戏特性（）");
        add("tip.pasterdream.flower_and_grass_ids", "不……不要flower_x，grass_x也不行……");
        add("tip.pasterdream.null_tip", "java.lang.NullPointerException:Tooltip for the mod is Null");
        add("tip.pasterdream.repeated_title", "PasterDream Tip: PasterDream Tip: PasterDream Tip: PasterDream Tip:");
        add("tip.pasterdream.click_to_enter_text", "点击输入文本");
        add("tip.pasterdream.f3_c_crash", "长按 F3 + C 会导致游戏崩溃。（这不是BUG）");
        add("tip.pasterdream.alt_f4_close", "Alt + F4 会关闭选中的窗口，别被人骗着按了。");

        // 人生哲理
        add("tip.pasterdream.place_to_return", "有的事物依然不变，也有的却已经改变。即便如此——也有想要回到的地方。");
        add("tip.pasterdream.keep_hope", "如果有人说抱有希望是错误的，那么就会有人无数次地反驳：不是这样的。");
        add("tip.pasterdream.trust_yourself", "你们的故事绝不会以绝望作结，所以直到最后一刻也请相信自己。");
        add("tip.pasterdream.world_changes_color", "把平静无趣的生活归咎于他人，其实并不是这样，只要有那份心意，世界的色彩将瞬间变换！");
        add("tip.pasterdream.rain_of_petals", "花瓣之雨后，虹桥架于空。");
        add("tip.pasterdream.teary_sky", "难过的时候，去哪里天空都挂着泪水。后来发现，因为这样，所以天空格外明亮。明亮到可以看见自己。");
        add("tip.pasterdream.overcoming_obstacles", "人最能感到幸福的，是将要跨越障碍的那个瞬间。");
        add("tip.pasterdream.camera_story", "相机喜欢镜头里的故事，而我喜欢镜头里的你。");
        add("tip.pasterdream.your_own_light", "不要在意他人对你说什么，你独一无二，你是你自己的光。");
        add("tip.pasterdream.love", "比希望更炽热，比绝望更深沉的，是爱啊。");
        add("tip.pasterdream.one_of_a_kind_life", "就算有来世转生，属于你的人生依旧是独一无二的。");
        add("tip.pasterdream.happiness_will_come", "在这世上虽然有着各种各样的不幸，但一定会有迎来幸福的时刻。");
        add("tip.pasterdream.glad_you_are_here", "你能来到这个世界，真是太好了。");
        add("tip.pasterdream.frog_in_the_well", "井底之蛙不知大海之宽广，却知晓天空之蓝。");
        add("tip.pasterdream.quiet_beauty", "不是所有美好的事物，都需要发生什么。");
    }
}
