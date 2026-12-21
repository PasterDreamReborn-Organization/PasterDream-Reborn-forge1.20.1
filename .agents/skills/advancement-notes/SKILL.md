---
name: advancement-notes
description: 新增或排查 Minecraft 进度（advancement）、自定义触发器、进度奖励、剧情解锁、梦笔记发放与阅读条件。查询开发进度或仅修改笔记文案时无需使用。
---

# 进度与梦笔记系统

先在 `datagen/common/ModAdvancementProvider.java` 确认进度 ID、判据和奖励，再查服务端实际触发或直接授予的位置。修改生成内容时配合 [datagen](../datagen/SKILL.md)。

## 按触发方式定位

| 场景 | 检查位置 |
|------|----------|
| 获得物品 | `InventoryChangeTrigger` 判据与 Provider 中的奖励定义 |
| 进度完成后发物品或检查后续进度 | `PlayerEvents.onAdvancementEarned` 中对应的进度 ID 分支 |
| 阅读笔记书 | `DreamNotesBookItem` 传入的内容名与 `ReadDreamNoteTrigger.TriggerInstance.forContent(...)` 是否一致 |
| 交互或睡眠直接授予 | 查对应事件的前置条件、发书和 `grantAdvancement` 调用，检查是否会重复发放 |
| 饮用或食用 | 自定义 `finishUsingItem` 若绕过原版消费逻辑，补齐 `CriteriaTriggers.CONSUME_ITEM.trigger` 和 `awardStat` |

---

## 关键约束

- 睡眠笔记（`dyedream_crack`）有门禁：玩家须先身体接触染梦裂隙方块（`entityInside()` → `first_contact_dyedream_crack`），睡眠计时结束后由 `tickNoteDelay` 发书并直接授予进度
- Frame 对照：task→`TASK`、goal→`GOAL`、challenge→`CHALLENGE`
- 自定义触发器放 `advancement/critereon/`，注册在 `init/ModCriteriaTriggers.java`
- 已弃用的寻梦者笔记不再承担进度触发；灯影剧情进度由 `StoryProgressItem` 的解析/打开新笔记书流程授予，蓄梦池进度由首次打开方块界面授予
- 进度奖励物品（如 `story/angel_beats` → 天使之翼）在 `event/PlayerEvents.java` 的 `onAdvancementEarned` 按进度 ID 发放（背包满则掉落），不走 loot table
- 累计次数类触发器参考 `BreakWindCurtainTrigger`：JSON 用 `count` 下限，玩家计数存持久化数据（`pasterdream:break_wind_curtain_passes`），进入幕帐时仅在"上一 tick 不在幕帐内"累加，避免停留重复计数
- **别用 `inventory_changed` + `.requirements(AND)` 判「集齐/穿齐一套」**：该判据逐条 latch 并持久化，AND 只表示「各件在任意时刻各拿到过」，不要求同时持有。要「此刻正穿着」语义就得自定义触发器，参考 `WearingArmorSetTrigger`（`pasterdream:wearing_armor_set`，JSON 用 `set` 字段选套装）+ `ArmorSetAdvancementHandler` 在换装/登录/重生时触发（登录/重生覆盖「上线即穿齐」）

---

## 文件速查

| 用途 | 路径 |
|------|------|
| 进度定义 | `datagen/common/ModAdvancementProvider.java` |
| 睡眠发书 | `event/PlayerEvents.java` → `onPlayerSleepInBed` / `tickNoteDelay` |
| 进度联动 | `event/PlayerEvents.java` → `onAdvancementEarned()` |
| 自定义触发器 | `advancement/critereon/` |
| 触发器注册 | `init/ModCriteriaTriggers.java` |
| 触发器事件入口 | `advancement/ArmorSetAdvancementHandler.java` |
| 语言文件 | `datagen/lang/ModZhCnLangProvider.java` / `ModEnUsLangProvider.java` |
| 笔记书与剧情 | `world/item/dreamnotesbook/DreamNotesBookItem.java` / `world/item/StoryProgressItem.java` |

---

## 引用文档

- [port-content](../port-content/SKILL.md) — 步骤 15 定位源进度与翻译
