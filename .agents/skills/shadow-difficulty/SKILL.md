---
name: shadow-difficulty
description: 调整或排查暗影难度分级、玩家覆盖、gamerule、暗影生物属性倍率与特殊行为、低 SAN 刷怪及击杀回理智。普通生物 AI 或 SAN 数值同步由对应系统处理。
---

# 暗影难度系统

控制暗影生物的数值强度、特殊行为和低理智生成（灵感来自《饥荒》理智-暗影机制）。完整设计见 `document/rule/program/暗影难度系统.md`。

---

先区分触发来源。自然生成和通用 AI 见 [entity](../entity/SKILL.md)，低理智额外刷怪从 `LowSanSpawnHandler` 查起。

## 难度查询链

玩家有效难度优先级（高→低）：

1. **个人覆盖**：`Entity.getPersistentData()` 的 `"pasterdream.shadowDifficulty"`（int 0-3）
2. **默认玩家难度**：`playerShadowDifficulty` gamerule
3. **世界难度**：`shadowDifficulty` gamerule（仅实体无玩家上下文时回退）

实体上下文（无明确玩家）按：`ShadowSourcePlayer` UUID tag → `getTarget()` → 最近玩家（64 格）→ 世界 gamerule。

难度等级：0 极简单 / 1 简单 / 2 普通 / 3 困难。

---

## 三个作用层级

| 层级 | 触发点 | 说明 |
|------|--------|------|
| 实体属性缩放 | `event/ModMobSpawnEvents.java` | `#pasterdream:shadow_mob` 实体 `EntityJoinLevel` 时按倍率改 HP/攻击/移速，仅对新生成实体 |
| 特殊行为控制 | 各实体类 | AoE/SAN 抽取/召唤/吼叫/极低理智扣血，按 `getDifficultyContext()` 门控 |
| 低理智刷怪 | `event/LowSanSpawnHandler.java` | 独立于状态效果，按 SAN 比率 + 玩家难度刷怪，写入 `ShadowSourcePlayer` tag |

---

## 关键约束

- 难度查询统一走 `helper/ShadowDifficultyHelper.java`，**不要**在实体里手写查询逻辑
- 玩家个人覆盖用 `persistentData`（仅一个 int、仅服务端、无需同步），**不用** Capability
- 配置项全部在 `Config.java`，倍率/阈值用 4 值数组对应 4 个难度
- 击杀回理智在 `TerrorbeakEntity.die()`，击杀者为玩家且 SAN≤20 时触发
- 低 SAN 视觉开关（overlay/jitter/sound）存于 `Config.java` 静态字段（配置持久化），经 `LowSanConfigSyncPacket` 同步到客户端

---

## 文件速查

| 用途 | 路径 |
|------|------|
| 难度查询核心 | `helper/ShadowDifficultyHelper.java` |
| 配置项 | `Config.java` |
| gamerule 注册 | `init/ModGameRules.java` |
| 属性缩放 | `event/ModMobSpawnEvents.java` |
| 战利品加成 | `event/ModMobDrops.java` |
| BOSS 奖励箱掉落加成 | `world/block/aaroncoshandchest/AaroncosHandChestTileEntity.java` |
| BOSS 单次限伤 | `ShadowDifficultyHelper.getBossDamageCapMultiplier()`，见[独立倍率与档位](../../../document/rule/program/暗影难度系统.md#boss-限伤倍率) |
| 低理智刷怪 | `event/LowSanSpawnHandler.java` |
| 难度命令 | `command/san/ShadowDifficulty.java` |
| 低 SAN 视觉命令 | `command/san/LowSanEffect.java` |
| 视觉开关持久化 | `Config.java`（静态字段，配置持久化） |
| 视觉同步 | `network/san/LowSanConfigSyncPacket.java` |
| 暗影生物标签 | `tag/ModEntityTypeTags.java`（`SHADOW_MOB`） |

---

## 引用文档

- SAN 效果关闭后的刷怪分界见 `document/rule/program/暗影难度系统.md` 的区间说明。

- `document/rule/program/暗影难度系统.md` — 完整设计、倍率表、区间边界、刷怪配置
- [capability](../capability/SKILL.md) — SAN 能力系统（难度刷怪依赖 SAN 比率）
