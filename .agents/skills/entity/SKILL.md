---
name: entity
description: 新增或排查生物、弹射物、自定义箭矢等实体，处理 EntityType 注册、AI、属性、命中、掉落、刷怪蛋和自然生成。纯模型或动画问题用 client-rendering，方块实体 BlockEntity 不属此范围。
---

# 实体系统

核心规范见 `document/rule/program/架构规范.md` 与 `document/rule/program/目录结构组织.md`。

---

## 关键约束

- 实体类放 `world/entity/`，模型放 `client/model/`，渲染器放 `client/renderer/`
- 实体类型在 `init/ModEntities.java` 注册（`DeferredRegister<EntityType<?>>`）
- **渲染器统一在 `init/ModEntityRenderer.java` 注册**（参照 `ModBlockEntityRenderer` 模式），不要在主类零散注册
- 实体属性在 `ModEntities.registerAttributes()` 注册
- GeckoLib 实体：模型 `GeoModel`、渲染器 `GeoEntityRenderer`；非 GeckoLib 可用原版模型（如 `ChickenModel`）
- 实体纹理放在 `textures/entities/`，核对模型或渲染器返回的资源路径（含 GeckoLib）
- `init()` 方法中注册 `SpawnPlacements`

---

## 刷怪蛋

- `init/ModItems.java` 注册 `ForgeSpawnEggItem`
- 模型用 `spawnEggItem()` 辅助方法（父模型 `minecraft:item/template_spawn_egg`），在 `ModItemModelsProvider` 调用
- 放入 `PASTERDREAM_DREAM_DEBUG_TAB`（调试物品栏）
- 颜色：第一参底色，第二参斑点色

---

## 战利品表

- `datagen/common/ModEntityLootTablesProvider.java`（`LootTableSubProvider`，上下文 `ENTITY`）
- 在 `ModDataGenerator` 的 `LootTableProvider` 加 `SubProviderEntry`
- **不要**用 `ApplyBonusCount` / 时运函数——`ENTITY` 上下文缺 `tool` 参数会导致 datagen 失败

---

## 自然生成（群系修饰符）

- `worldgen/biome/ModBiomeModifierProvider.java` 用 `addSpawns()`，标签 `forge:add_spawns`
- 生成条件方块**必须**在 `BlockTags.ANIMALS_SPAWNABLE_ON` 标签（`ModBlockTagsProvider` 维护）
- 原版 `customSpawners`（流浪商人、幻翼、巡逻队、猫、村庄袭击）只在主世界注入；其他维度要复用这些生成器，可在 `TickEvent.LevelTickEvent` 里手动 `tick`，参考 `event/DyedreamWanderingTraderSpawner.java`

---

## 暗影生物

- 实现 `IShadowMob` 标记接口
- 加入 `#pasterdream:shadow_mob` 实体标签（`ModEntityTypeTags`）
- 难度相关逻辑见 [shadow-difficulty](../shadow-difficulty/SKILL.md)
- 远离营火：`TerrorbeakEntity` / `ShadowHandEntity` 复用 `world/entity/goal/AvoidLitCampfireGoal`（节流方块扫描 + `MoveControl` 直线逃离，不触发寻路）

---

## 自定义箭矢

- 箭矢物品实现 `ArrowBehaviorProvider`，返回 `world/entity/arrows/behavior/ArrowBehaviors` 中的行为实例
- 箭矢特性（伤害倍率、命中效果、飞行粒子、追踪）写在 `ArrowBehavior` 钩子里，箭实体自身与其被强化到武器拖尾箭时共用
- 武器强化拖尾箭（`TrailArrowEntity` 子类）通过同步的弹药 `ItemStack` 解析行为；新建强化箭必须 `setAmmoItem(ammo)` 并 `ArrowBehaviors.applyBaseStats(...)`
- 光灵箭也应在能量充足时使用强化拖尾箭；`TrailArrowEntity` 保留命中发光与拾取物，`TrailArrowRenderer` 保留光灵箭贴图
- 强化拖尾箭的箭体贴图由 `client/renderer/ArrowProjectileTextures.java` 按弹药映射，新增自制箭矢需在此登记贴图
- 新箭矢同时加入 `minecraft:arrows` 物品标签，否则弓 / 弩无法装填
- 需要「无限」生效的箭矢覆写 `ArrowItem#isInfinite`

---

## 文件速查

| 用途 | 路径 |
|------|------|
| 亚伦柯斯黑雨 | `world/entity/aaroncos/AbstractAaroncosEntity.java` 的低血量判定与 `world/dimension/AaroncosArenaWorldDimension.java` 的双手同步 |
| 实体实现 | `world/entity/` |
| BOSS 受击 | `world/entity/IBossDamageLimited.java`、`event/BossDamageEvents.java`，见[限伤顺序与接入](../../../document/rule/program/架构规范.md#boss-限伤) |
| 父子类共享同步字段 | `world/entity/aaroncos/AbstractAaroncosEntity.java`，见[同名静态字段问题](../../../document/rule/program/易犯错误记录.md#实体父类与子类的同名静态同步字段) |
| 箭矢行为 | `world/entity/arrows/behavior/` |
| 实体类型注册 | `init/ModEntities.java` |
| 渲染器注册 | `init/ModEntityRenderer.java` |
| 模型 | `client/model/` |
| 渲染器 | `client/renderer/` |
| 实体战利品表 | `datagen/common/ModEntityLootTablesProvider.java` |
| 实体标签 | `datagen/common/ModEntityTypeTagsProvider.java` |
| 生成修饰符 | `worldgen/biome/ModBiomeModifierProvider.java` |
| 生成事件 | `event/ModMobSpawnEvents.java` |
| 掉落修改 | `event/ModMobDrops.java` |

---

## 引用文档

- 船与运输船参考 `world/entity/DyedreamBoat.java`、`DyedreamChestBoat.java` 和 `world/item/DyedreamBoatItem.java`，见 [染梦木制品](../../../document/rule/program/架构规范.md#染梦木制品)。

- `document/rule/program/架构规范.md` — entity 模块职责
- [易犯错误记录](../../../document/rule/program/易犯错误记录.md) — 高速定向弹射物的命中判定与客户端插值
- [client-rendering](../client-rendering/SKILL.md) — 渲染器与模型细节
- [shadow-difficulty](../shadow-difficulty/SKILL.md) — 暗影生物难度
