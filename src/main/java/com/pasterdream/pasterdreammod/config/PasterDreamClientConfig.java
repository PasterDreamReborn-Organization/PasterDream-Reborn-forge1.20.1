package com.pasterdream.pasterdreammod.config;

import com.pasterdream.pasterdreammod.Config;
import com.pasterdream.pasterdreammod.PasterDreamMod;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

@Mod.EventBusSubscriber(modid = PasterDreamMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class PasterDreamClientConfig {

    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.BooleanValue CUSTOM_ARROW_TRAILS = BUILDER
            .comment("显示自定义箭矢的拖尾，默认开启。关闭后仍保留箭矢自身的粒子效果。")
            .define("custom_arrow_trails", true);

    public static final ForgeConfigSpec.ConfigValue<Boolean> LOADING_GUI_TIPS = BUILDER
            .comment("在普通加载页面的角落显示提示，默认开启。")
            .define("loading_gui_tips", true);

    public enum LoadingTipPosition {
        TOP_LEFT, TOP_RIGHT, BOTTOM_LEFT, BOTTOM_RIGHT;

        public boolean isRight() {
            return this == TOP_RIGHT || this == BOTTOM_RIGHT;
        }

        public boolean isBottom() {
            return this == BOTTOM_LEFT || this == BOTTOM_RIGHT;
        }
    }

    private static final ForgeConfigSpec.EnumValue<LoadingTipPosition> LOADING_GUI_TIPS_POSITION = BUILDER
            .comment("普通加载提示位置：TOP_LEFT 左上角，TOP_RIGHT 右上角，BOTTOM_LEFT 左下角（默认），BOTTOM_RIGHT 右下角。专属页面提示固定居中。")
            .defineEnum("loading_gui_tips_position", LoadingTipPosition.BOTTOM_LEFT);

    public enum LoadingBarStyle {
        D, E, F
    }

    public static final ForgeConfigSpec.BooleanValue DIMENSION_LOADING_SCREEN = BUILDER
            .comment("进入帕斯特之梦的四个维度，或从梦境返回主世界时使用专属加载页面。关闭后恢复原版页面。")
            .define("dimension_loading_screen", true);
    public static final ForgeConfigSpec.BooleanValue DIMENSION_LOADING_SCREEN_ON_WORLD_LOAD = BUILDER
            .comment("打开上次在梦境中退出的单人存档时使用专属加载页面，默认开启。需开启 dimension_loading_screen，关闭此项不影响游戏内跨维度传送。")
            .define("dimension_loading_screen_on_world_load", true);
    public static final ForgeConfigSpec.BooleanValue DIMENSION_LOADING_TIPS = BUILDER
            .comment("在专属加载页面的标题下方居中显示提示，默认开启。关闭提示不影响背景和标题动画。")
            .define("dimension_loading_tips", true);
    public static final ForgeConfigSpec.EnumValue<LoadingBarStyle> DIMENSION_LOADING_BAR_STYLE = BUILDER
            .comment("专属加载页面的进度条端饰。D 单颗菱晶（默认），E 四芒星，F 弯月。所有维度和梦境回程共用此设置。")
            .defineEnum("dimension_loading_bar_style", LoadingBarStyle.D);
    public static final ForgeConfigSpec.IntValue DIMENSION_TITLE_DELAY = BUILDER
            .comment("专属页面显示 PASTER DREAM 的时间（毫秒）。加载完成会立即进入世界。")
            .defineInRange("dimension_title_delay_ms", 700, 0, 30000);
    public static final ForgeConfigSpec.IntValue DIMENSION_TITLE_FADE = BUILDER
            .comment("模组标题渐变为英文维度名的时间（毫秒），0 为直接切换。")
            .defineInRange("dimension_title_fade_ms", 650, 0, 30000);
    public static final ForgeConfigSpec.ConfigValue<String> DYEDREAM_BACKGROUND =
            loadingBackground("dyedream_world", "染梦世界（雕纹染梦砂岩侧面）", "chiseled_dyedream_sandstone");
    public static final ForgeConfigSpec.ConfigValue<String> LAMP_SHADOW_BACKGROUND =
            loadingBackground("lamp_shadow_world", "灯影之下（阴影菌核）", "shadow_stem");
    public static final ForgeConfigSpec.ConfigValue<String> AARONCOS_ARENA_BACKGROUND =
            loadingBackground("aaroncos_arena_world", "亚伦柯斯竞技场（雕纹暗影地牢石砖侧面）", "chiseled_shadow_dungeon_bricks_side");
    public static final ForgeConfigSpec.ConfigValue<String> WIND_JOURNEY_BACKGROUND =
            loadingBackground("wind_journey_world", "风之旅途（雕纹白砂岩侧面）", "chiseled_white_sandstone");
    public static final ForgeConfigSpec.ConfigValue<String> REALITY_BACKGROUND = BUILDER
            .comment("从梦境返回主世界时的 REALITY 背景。填写方块图集纹理 ID，找不到时使用原版泥土。")
            .define("reality_background", "minecraft:block/dirt");

    private static ForgeConfigSpec.ConfigValue<String> loadingBackground(String dimension, String description, String texture) {
        return BUILDER.comment(description + "加载背景。填写方块图集纹理，如 minecraft:block/dirt，不含 textures/ 和 .png。找不到时使用默认纹理。")
                .define(dimension + "_background", PasterDreamMod.MOD_ID + ":block/" + texture);
    }

    // === 融梦能量条 HUD 位置（预设1：左下角） ===
    private static final ForgeConfigSpec.IntValue MELT_DREAM_ENERGY_BAR_X = BUILDER
            .comment("融梦能量条距屏幕左侧的距离（像素），预设1：9")
            .defineInRange("meltDreamEnergyBarX", 9, 0, 3840);

    private static final ForgeConfigSpec.IntValue MELT_DREAM_ENERGY_BAR_Y_FROM_BOTTOM = BUILDER
            .comment("融梦能量条距屏幕底部的距离（像素），预设1：17")
            .defineInRange("meltDreamEnergyBarYFromBottom", 17, 0, 2160);

    // === 融梦能量条显示配置 ===
    private static final ForgeConfigSpec.IntValue MELT_DREAM_ENERGY_BAR_DECIMAL_PLACES = BUILDER
            .comment("融梦能量条数值小数位数（0~4），默认 1")
            .defineInRange("meltDreamEnergyBarDecimalPlaces", 1, 0, 4);

    private static final ForgeConfigSpec.BooleanValue MELT_DREAM_ENERGY_BAR_TEXT_CENTERED = BUILDER
            .comment("融梦能量条数值是否居中在bar正中央，默认 false（在bar上方）")
            .define("meltDreamEnergyBarTextCentered", false);

    private static final ForgeConfigSpec.BooleanValue MELT_DREAM_ENERGY_BAR_SHOW_IN_SPECTATOR = BUILDER
            .comment("旁观模式下是否允许显示融梦能量条，默认 false。开启后沿用下方显示规则。")
            .define("meltDreamEnergyBarShowInSpectator", false);

    private static final ForgeConfigSpec.BooleanValue MELT_DREAM_ENERGY_BAR_ALWAYS_SHOW = BUILDER
            .comment("融梦能量条是否常态显示，默认 false 以下两项生效")
            .define("meltDreamEnergyBarAlwaysShow", false);

    private static final ForgeConfigSpec.BooleanValue MELT_DREAM_ENERGY_BAR_SHOW_ON_CHANGE = BUILDER
            .comment("融梦能量条：数值变化时显示（仅 alwaysShow=false 时生效），默认 true")
            .define("meltDreamEnergyBarShowOnChange", true);

    private static final ForgeConfigSpec.IntValue MELT_DREAM_ENERGY_BAR_CHANGE_DISPLAY_TICKS = BUILDER
            .comment("融梦能量条数值变化后的显示时长（tick），默认 100（5 秒），再次变化时重新计时")
            .defineInRange("meltDreamEnergyBarChangeDisplayTicks", 100, 1, Integer.MAX_VALUE);

    private static final ForgeConfigSpec.BooleanValue MELT_DREAM_ENERGY_BAR_SHOW_ON_SNEAK = BUILDER
            .comment("融梦能量条：蹲下时显示（仅 alwaysShow=false 时生效），默认 true")
            .define("meltDreamEnergyBarShowOnSneak", true);

    // === 精神值条 HUD 位置（预设1：右下角） ===
    private static final ForgeConfigSpec.IntValue SAN_BAR_X_FROM_RIGHT = BUILDER
            .comment("精神值条距屏幕右侧的距离（像素），预设1：34")
            .defineInRange("sanBarXFromRight", 34, 0, 3840);

    private static final ForgeConfigSpec.IntValue SAN_BAR_Y_FROM_BOTTOM = BUILDER
            .comment("精神值条距屏幕底部的距离（像素），预设1：30")
            .defineInRange("sanBarYFromBottom", 30, 0, 2160);

    // === 精神值条预设 ===
    private static final ForgeConfigSpec.IntValue SAN_BAR_PRESET = BUILDER
            .comment("""
                    精神值条显示预设：\

                    1=默认（右下角，显示小数），\

                    2=紧凑（居中于血量与饥饿值之间，缩小，仅显示整数）""")
            .defineInRange("sanBarPreset", 1, 1, 2);

    private static final ForgeConfigSpec.BooleanValue SAN_BAR_PRESET1_SNEAK_PRECISE = BUILDER
            .comment("精神值条预设1：是否仅在下蹲时显示数值，默认 false（始终显示）")
            .define("sanBarPreset1SneakPrecise", false);

    private static final ForgeConfigSpec.BooleanValue SAN_BAR_PRESET1_SNEAK_SHOW_BAR = BUILDER
            .comment("精神值条预设1：下蹲时显示，默认 true。下蹲显示和变化显示均关闭时常驻。")
            .define("sanBarPreset1SneakShowBar", true);

    private static final ForgeConfigSpec.BooleanValue SAN_BAR_PRESET1_SHOW_ON_CHANGE = BUILDER
            .comment("精神值条预设1：累计变化量达到阈值时自动显示，无需下蹲，默认 true。")
            .define("sanBarPreset1ShowOnChange", true);

    private static final ForgeConfigSpec.IntValue SAN_BAR_PRESET1_CHANGE_DISPLAY_TICKS = BUILDER
            .comment("精神值条预设1：开启变化显示时，每次达到阈值后显示的 tick 数，默认 100（5 秒）。再次达到阈值会重新计时。")
            .defineInRange("sanBarPreset1ChangeDisplayTicks", 100, 1, Integer.MAX_VALUE);

    private static final ForgeConfigSpec.DoubleValue SAN_BAR_PRESET1_CHANGE_THRESHOLD = BUILDER
            .comment("精神值条预设1：开启变化显示时，触发一次显示所需的累计精神值变化量，默认 1.5。增加和减少均按绝对值累计。")
            .defineInRange("sanBarPreset1ChangeThreshold", 1.5, 0.0001, Double.MAX_VALUE);

    private static final ForgeConfigSpec.IntValue SAN_BAR_PRESET1_DECIMAL_PLACES = BUILDER
            .comment("精神值条预设1：数值小数位数（0~4），默认 4")
            .defineInRange("sanBarPreset1DecimalPlaces", 4, 0, 4);

    private static final ForgeConfigSpec.BooleanValue SAN_BAR_PRESET1_SHOW_CHANGE_ARROW = BUILDER
            .comment("精神值条预设1：是否显示SAN变化箭头（↑ 上升 / ↓ 下降），默认 true")
            .define("sanBarPreset1ShowChangeArrow", true);

    private static final ForgeConfigSpec.DoubleValue SAN_BAR_PRESET2_SCALE = BUILDER
            .comment("精神值条预设2的缩放比例，默认 0.5（28×26 缩小为 14×13）")
            .defineInRange("sanBarPreset2Scale", 0.5, 0.1, 1.5);

    private static final ForgeConfigSpec.DoubleValue SAN_BAR_PRESET2_LOW_THRESHOLD = BUILDER
            .comment("精神值条预设2的低SAN警告阈值（ratio = 当前SAN / 最大SAN），低于该值时数字变红、bar抖动，默认 0.2（20%）")
            .defineInRange("sanBarPreset2LowThreshold", 0.2, 0.0, 1.0);

    private static final ForgeConfigSpec.BooleanValue SAN_BAR_PRESET2_SNEAK_SHOW_IN_CREATIVE = BUILDER
            .comment("精神值条预设2：创造模式下是否仅在下蹲时显示，默认 true")
            .define("sanBarPreset2SneakShowInCreative", true);

    private static final ForgeConfigSpec.BooleanValue SAN_BAR_PRESET2_TEXT_SHAKE = BUILDER
            .comment("精神值条预设2：低SAN预警时数值是否随bar一起抖动，默认 true（设为 false 时只有bar抖动，数值固定）")
            .define("sanBarPreset2TextShake", true);

    // === 玩家血条 HUD ===
    private static final ForgeConfigSpec.BooleanValue PASTER_HEALTH_HUD = BUILDER
            .comment("启用帕斯特之梦主题玩家血条（替换原版生命值行），默认 false（需手动开启）")
            .define("pasterHealthHud", false);

    private static final ForgeConfigSpec.IntValue PASTER_HEALTH_HUD_DECIMAL_PLACES = BUILDER
            .comment("玩家血条数值小数位数（0~2），默认 0；设为 0 时只显示整数，避免过长小数")
            .defineInRange("pasterHealthHudDecimalPlaces", 0, 0, 2);

    // === 疯狂状态效果的屏幕效果设置 ===
    private static final ForgeConfigSpec.BooleanValue LOW_SAN_OVERLAY = BUILDER
            .comment("疯狂状态效果的全屏画面叠加效果，默认 true。"
                    + "\n指令 /pasterdreamdebug lowsan overlay 可运行时临时切换，重进存档后按此配置恢复")
            .define("lowSanOverlay", true);

    private static final ForgeConfigSpec.BooleanValue LOW_SAN_JITTER = BUILDER
            .comment("疯狂状态效果的视角抖动，默认 true。"
                    + "\n指令 /pasterdreamdebug lowsan jitter 可运行时临时切换，重进存档后按此配置恢复")
            .define("lowSanJitter", true);

    private static final ForgeConfigSpec.BooleanValue LOW_SAN_SOUND = BUILDER
            .comment("疯狂状态效果的循环音效，默认 true。"
                    + "\n指令 /pasterdreamdebug lowsan sound 可运行时临时切换，重进存档后按此配置恢复")
            .define("lowSanSound", true);

    // === 光影兼容 ===
    public static final ForgeConfigSpec.BooleanValue SHADER_BLOCK_INJECTION = BUILDER
            .comment("检测到光影生效时，把本模组的植物/树叶注入到光影的方块 ID 映射中，让它们跟随光影飘动。"
                    + "\n此操作直接修改 Oculus/Iris 内部状态（非官方 API），默认 true。")
            .define("shaderBlockInjection", true);

    // === JEI 兼容 ===
    public static final ForgeConfigSpec.BooleanValue SHOW_FLUIDS_IN_JEI = BUILDER
            .comment("是否在 JEI 的原料列表（右侧物品/流体栏）中显示本模组的流体。"
                    + "\n默认 false：流体不出现在原料列表中，但仍会正常显示在配方里。"
                    + "\n修改后需重启游戏生效。")
            .define("showFluidsInJei", false);

    public static final ForgeConfigSpec.BooleanValue SHOW_POTION_ELIXIR_BOTTLES_IN_JEI = BUILDER
            .comment("是否在 JEI 的原料列表（右侧物品栏）中显示装满药水的灵药瓶（按药水效果展开的条目）。"
                    + "\n默认 false：药水灵药瓶不出现在原料列表中，但仍会正常显示在配方里，空灵药瓶不受影响。"
                    + "\n修改后需重启游戏生效。")
            .define("showPotionElixirBottlesInJei", false);

    public static final ForgeConfigSpec SPEC = BUILDER.build();

    public static boolean loadingGuiTips;
    public static LoadingTipPosition loadingGuiTipsPosition;

    // === 融梦能量条 & 精神值条 HUD ===
    public static int meltDreamEnergyBarX;
    public static int meltDreamEnergyBarYFromBottom;
    public static int meltDreamEnergyBarDecimalPlaces;
    public static boolean meltDreamEnergyBarTextCentered;
    public static boolean meltDreamEnergyBarShowInSpectator;
    public static boolean meltDreamEnergyBarAlwaysShow;
    public static boolean meltDreamEnergyBarShowOnChange;
    public static int meltDreamEnergyBarChangeDisplayTicks;
    public static boolean meltDreamEnergyBarShowOnSneak;
    public static int sanBarXFromRight;
    public static int sanBarYFromBottom;
    public static int sanBarPreset;
    public static boolean sanBarPreset1SneakPrecise;
    public static boolean sanBarPreset1SneakShowBar;
    public static boolean sanBarPreset1ShowOnChange;
    public static int sanBarPreset1ChangeDisplayTicks;
    public static double sanBarPreset1ChangeThreshold;
    public static int sanBarPreset1DecimalPlaces;
    public static boolean sanBarPreset1ShowChangeArrow;
    public static double sanBarPreset2Scale;
    public static double sanBarPreset2LowThreshold;
    public static boolean sanBarPreset2SneakShowInCreative;
    public static boolean sanBarPreset2TextShake;

    // === 玩家血条 HUD ===
    public static boolean pasterHealthHud;
    public static int pasterHealthHudDecimalPlaces;

    // === 疯狂状态效果的屏幕效果设置 ===
    public static boolean lowSanOverlay;
    public static boolean lowSanJitter;
    public static boolean lowSanSound;

    // === 光影兼容 ===
    public static boolean shaderBlockInjection;

    // === JEI 兼容 ===
    public static boolean showFluidsInJei;
    public static boolean showPotionElixirBottlesInJei;

    @SubscribeEvent
    public static void onLoad(final ModConfigEvent event) {
        if (event.getConfig().getSpec() != SPEC) return;

        loadingGuiTips = LOADING_GUI_TIPS.get();
        loadingGuiTipsPosition = LOADING_GUI_TIPS_POSITION.get();
        meltDreamEnergyBarX = MELT_DREAM_ENERGY_BAR_X.get();
        meltDreamEnergyBarYFromBottom = MELT_DREAM_ENERGY_BAR_Y_FROM_BOTTOM.get();
        meltDreamEnergyBarDecimalPlaces = MELT_DREAM_ENERGY_BAR_DECIMAL_PLACES.get();
        meltDreamEnergyBarTextCentered = MELT_DREAM_ENERGY_BAR_TEXT_CENTERED.get();
        meltDreamEnergyBarShowInSpectator = MELT_DREAM_ENERGY_BAR_SHOW_IN_SPECTATOR.get();
        meltDreamEnergyBarAlwaysShow = MELT_DREAM_ENERGY_BAR_ALWAYS_SHOW.get();
        meltDreamEnergyBarShowOnChange = MELT_DREAM_ENERGY_BAR_SHOW_ON_CHANGE.get();
        meltDreamEnergyBarChangeDisplayTicks = MELT_DREAM_ENERGY_BAR_CHANGE_DISPLAY_TICKS.get();
        meltDreamEnergyBarShowOnSneak = MELT_DREAM_ENERGY_BAR_SHOW_ON_SNEAK.get();
        sanBarXFromRight = SAN_BAR_X_FROM_RIGHT.get();
        sanBarYFromBottom = SAN_BAR_Y_FROM_BOTTOM.get();
        sanBarPreset = SAN_BAR_PRESET.get();
        sanBarPreset1SneakPrecise = SAN_BAR_PRESET1_SNEAK_PRECISE.get();
        sanBarPreset1SneakShowBar = SAN_BAR_PRESET1_SNEAK_SHOW_BAR.get();
        sanBarPreset1ShowOnChange = SAN_BAR_PRESET1_SHOW_ON_CHANGE.get();
        sanBarPreset1ChangeDisplayTicks = SAN_BAR_PRESET1_CHANGE_DISPLAY_TICKS.get();
        sanBarPreset1ChangeThreshold = SAN_BAR_PRESET1_CHANGE_THRESHOLD.get();
        sanBarPreset1DecimalPlaces = SAN_BAR_PRESET1_DECIMAL_PLACES.get();
        sanBarPreset1ShowChangeArrow = SAN_BAR_PRESET1_SHOW_CHANGE_ARROW.get();
        sanBarPreset2Scale = SAN_BAR_PRESET2_SCALE.get();
        sanBarPreset2LowThreshold = SAN_BAR_PRESET2_LOW_THRESHOLD.get();
        sanBarPreset2SneakShowInCreative = SAN_BAR_PRESET2_SNEAK_SHOW_IN_CREATIVE.get();
        sanBarPreset2TextShake = SAN_BAR_PRESET2_TEXT_SHAKE.get();
        pasterHealthHud = PASTER_HEALTH_HUD.get();
        pasterHealthHudDecimalPlaces = PASTER_HEALTH_HUD_DECIMAL_PLACES.get();
        lowSanOverlay = LOW_SAN_OVERLAY.get();
        lowSanJitter = LOW_SAN_JITTER.get();
        lowSanSound = LOW_SAN_SOUND.get();

        shaderBlockInjection = SHADER_BLOCK_INJECTION.get();

        showFluidsInJei = SHOW_FLUIDS_IN_JEI.get();
        showPotionElixirBottlesInJei = SHOW_POTION_ELIXIR_BOTTLES_IN_JEI.get();

        // 将客户端配置作为低 San 效果运行时值的初始来源（/pasterdreamdebug lowsan 指令可在运行时覆盖）
        Config.lowSanOverlay = lowSanOverlay;
        Config.lowSanJitter = lowSanJitter;
        Config.lowSanSound = lowSanSound;
    }
}
