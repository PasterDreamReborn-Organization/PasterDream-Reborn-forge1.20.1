package com.pasterdream.pasterdreammod;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * 加载界面 TIPS 数据管理器（双端通用）。
 * <p>
 * 默认 TIPS 存储翻译键。自定义 TIPS 可通过 {@link #addTip(String)} 添加翻译键或纯文本。
 * KubeJS 兼容层通过 {@code PasterDreamTips} 绑定暴露此 API。
 */
public class PasterDreamTipsManager {

    public static final PasterDreamTipsManager INSTANCE = new PasterDreamTipsManager();

    private static final List<String> DEFAULT_TIPS = List.of(
            "tip.pasterdream.blink_key",
            "tip.pasterdream.blink_dodge",
            "tip.pasterdream.hud_positions",
            "tip.pasterdream.beetle_backflip",
            "tip.pasterdream.luck",
            "tip.pasterdream.fisherman_huts",
            "tip.pasterdream.ocean_fishing",
            "tip.pasterdream.ruin_chests",
            "tip.pasterdream.mcmod_wiki",
            "tip.pasterdream.keep_updating",
            "tip.pasterdream.bug_reports",
            "tip.pasterdream.cheer_up",
            "tip.pasterdream.cherish_loved_ones",
            "tip.pasterdream.try_manametal",
            "tip.pasterdream.try_aurorian",
            "tip.pasterdream.baa_wolf_tail",
            "tip.pasterdream.join_development",
            "tip.pasterdream.build_a_ruin",
            "tip.pasterdream.qinyumeng_daughter",
            "tip.pasterdream.qinyumeng_cute",
            "tip.pasterdream.youyouzi_cute",
            "tip.pasterdream.birthday",

            // Reborn
            // 梦境探索
            "tip.pasterdream.dyedream_safety",
            "tip.pasterdream.entering_dreams",
            "tip.pasterdream.dream_traits",
            "tip.pasterdream.seniors_dream",

            // 精神值与理智
            "tip.pasterdream.darkness_sanity",
            "tip.pasterdream.campfire_sanity",
            "tip.pasterdream.food_sanity",
            "tip.pasterdream.face_the_dark",

            // 战斗、装备与瞬身术
            "tip.pasterdream.sheathed_sword",
            "tip.pasterdream.weapon_skills",
            "tip.pasterdream.armor_sets",
            "tip.pasterdream.blink_reach",
            "tip.pasterdream.blink_directions",

            // 道具与资源
            "tip.pasterdream.pliers_saplings",
            "tip.pasterdream.pliers_crops",
            "tip.pasterdream.too_much_galaxy_jelly",
            "tip.pasterdream.crystal_chest_energy",

            // 角色与生物彩蛋
            "tip.pasterdream.qinyumeng_doll",
            "tip.pasterdream.sherry_post",
            "tip.pasterdream.bat_command",
            "tip.pasterdream.white_fox_pesticide",
            "tip.pasterdream.pink_slime",
            "tip.pasterdream.pink_sheep",

            // 梦境短句
            "tip.pasterdream.fall_into_dreams",
            "tip.pasterdream.reversed_name",
            "tip.pasterdream.shock_to_the_heart",
            "tip.pasterdream.believe_in_my_dream",
            "tip.pasterdream.approaching_dream",
            "tip.pasterdream.guiding_star",

            // 项目与社区
            "tip.pasterdream.repository_birthday",
            "tip.pasterdream.artists_wanted",
            "tip.pasterdream.aurorian_2",
            "tip.pasterdream.white_fox_code",
            "tip.pasterdream.legacy_code",

            // 代码与界面梗
            "tip.pasterdream.pink_chicken_overflow",
            "tip.pasterdream.floating_grass",
            "tip.pasterdream.flower_and_grass_ids",
            "tip.pasterdream.null_tip",
            "tip.pasterdream.repeated_title",
            "tip.pasterdream.click_to_enter_text",
            "tip.pasterdream.f3_c_crash",
            "tip.pasterdream.alt_f4_close",

            // 人生哲理
            "tip.pasterdream.place_to_return",
            "tip.pasterdream.keep_hope",
            "tip.pasterdream.trust_yourself",
            "tip.pasterdream.world_changes_color",
            "tip.pasterdream.rain_of_petals",
            "tip.pasterdream.teary_sky",
            "tip.pasterdream.overcoming_obstacles",
            "tip.pasterdream.camera_story",
            "tip.pasterdream.your_own_light",
            "tip.pasterdream.love",
            "tip.pasterdream.one_of_a_kind_life",
            "tip.pasterdream.happiness_will_come",
            "tip.pasterdream.glad_you_are_here",
            "tip.pasterdream.frog_in_the_well",
            "tip.pasterdream.quiet_beauty"
    );

    private final List<String> customTips = new ArrayList<>();

    private PasterDreamTipsManager() {}

    /**
     * 返回当前有效的 TIPS 列表。
     * 如果有自定义 TIPS（通过 KubeJS 等途径添加），返回自定义列表；
     * 否则返回默认列表。
     */
    public List<String> getActiveTips() {
        return customTips.isEmpty() ? DEFAULT_TIPS : Collections.unmodifiableList(customTips);
    }

    /** 返回默认 TIPS 的翻译键（不可修改）。 */
    public List<String> getDefaultTips() {
        return DEFAULT_TIPS;
    }

    /** 返回自定义 TIPS 的可变列表（供外部直接操作）。 */
    public List<String> getCustomTips() {
        return customTips;
    }

    /** 添加一条自定义 TIP（翻译键或纯文本）。 */
    public void addTip(String tip) {
        customTips.add(tip);
    }

    /** 通过索引移除自定义 TIP。 */
    public void removeTip(int index) {
        if (index >= 0 && index < customTips.size()) {
            customTips.remove(index);
        }
    }

    /** 清空所有自定义 TIPS（之后将回退到默认 TIPS）。 */
    public void clearCustomTips() {
        customTips.clear();
    }

    /** 等同 {@link #clearCustomTips()}，语义上表示"恢复默认"。 */
    public void resetToDefaults() {
        customTips.clear();
    }

    /** 从当前有效列表中随机选取一条 TIP。 */
    public String getRandomTip(Random random) {
        List<String> tips = getActiveTips();
        return tips.get(random.nextInt(tips.size()));
    }
}
