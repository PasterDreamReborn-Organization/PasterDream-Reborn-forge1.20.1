# BOSS 软限伤与最终扣血结算

2026-12-25 · 亚伦柯斯左右手、破风骑士

## 改动原因

旧实现先把输入伤害截断并计入额度，再执行增伤、护甲和吸收。大额攻击的提升被抹平，攻击被减免后仍可能耗尽额度。按 `hurt` 的布尔返回值回滚也无法覆盖事件取消和套装追加伤害。

## 接入与行为

- `IBossDamageLimited` 提供实体级限伤器和有效受击回调。`AbstractAaroncosEntity` 统一左右手的受击流程，子类保留各自技能。`WindKnightEntity` 保留原有免疫和仇恨规则，被动无敌仅在实际掉血后判定。
- `BossDamageEvents` 连接实体受击与 Forge 的两次伤害事件。`BossLimitValues` 负责软限伤和距离计算，`BossDamageLimiter` 跟踪爆发额度及嵌套命中。额度耗尽时没有保底伤害。
- 单次硬上限仍约束本模组的最终增伤。同优先级的外部监听器若在本模组之后再次提高伤害，或直接调用 `setHealth`，不在这条链路的保证范围内。
- `Config` 在加载和重载时解析档位。`ShadowDifficultyHelper` 使用独立的单次上限倍率。参数表及扩展步骤见[架构规范](../../document/rule/program/架构规范.md#boss-限伤)和[暗影难度系统](../../document/rule/program/暗影难度系统.md#boss-限伤倍率)。

## 升级已有配置

保留原 TOML 键和自定义数值。Forge 会补充新增的 `SoftCap`、`BurstCapacity`、`RangeEnd` 和 `bossDamageCapMultipliers`。原有的 `DamageCap` 只表示硬上限，`DpsCap` 仍表示每秒恢复量。旧配置若只关闭了单次上限，要完全关闭额度限制还需关闭对应的 `DpsCapEnabled`。旧版破风骑士可能仍在使用全局档位。

想采用新默认值时，仅对照参数表调整限伤键即可。无需迁移存档，不涉及注册 ID、语言键或数据生成。

## 验证与扩展

- `.\gradlew check` 包含 `checkBossDamage`。后者使用 `src/test/java` 下的 `BossDamageLimiterTest`，无需客户端。
- 用刷怪蛋生成左右手，等入场抗性结束后，分别测试高额单击和同一 tick 的多段伤害。两只手互不消耗对方额度。破风骑士测试时避开技能无敌和被动无敌。
- 新增 BOSS 时添加 `BossLimitProfile` 和配置快照映射，实现接口并通过共用入口委托父类。追加伤害仍走 `hurt`，不手动记账。
