---
name: port-content
description: 将原版 PasterDream 已实装的方块、物品、装备、饰品、实体、维度或进度迁入重置版时，核对旧实现、ID 映射和资源依赖。全新设计、原作废案和单纯查阅旧代码不走搬运流程。
---

# 搬运流程

先核对 `document/design/策划文档.md` §六。按搬运对象选择下列步骤，保留 ID 登记、适用的资源检查与验证。仅做搬运评估时，列出依赖与差异即可。

- 物品与玩法按需查 [curio](../curio/SKILL.md)、[recipe-container](../recipe-container/SKILL.md)、[capability](../capability/SKILL.md)、[skill-system](../skill-system/SKILL.md)。
- 生物与维度按需查 [entity](../entity/SKILL.md)、[shadow-difficulty](../shadow-difficulty/SKILL.md)、[worldgen](../worldgen/SKILL.md)。
- 涉及进度时，在运行数据生成前完成步骤 15，参见 [advancement-notes](../advancement-notes/SKILL.md)。
- 资源和生成器分别查 [client-rendering](../client-rendering/SKILL.md) 与 [datagen](../datagen/SKILL.md)。需要评估注入时查 [mixin](../mixin/SKILL.md)。

---

## 步骤 1：明确搬运目标

- 确认用户要搬运的具体方块/物品/实体清单
- 在 `NOT_MODIFY/reference/` 和 `NOT_MODIFY/reference-resources/` 中定位旧版源码与资源（**只读，严禁修改**）

---

## 步骤 2：规范性分析

对每个要搬运的方块/物品，检查并记录：

- **ID 规范**：旧 ID 是否符合 snake_case 语义化命名？是否需要重命名？
- **客制化类**：旧类是否真的必要？

| 情况 | 处理 |
|------|------|
| 方块仅设置属性（硬度/抗性/音效） | 不需要客制化类，直接 `new Block(Properties...)`，含 `FallingBlock`/`RotatedPillarBlock` 等原版子类 |
| 物品无特殊逻辑 | 不需要客制化类，直接 `new Item(Properties...)` |
| 有覆写方法（交互/GUI/食物效果/tick 等） | 创建客制化类 |

- **方块类型判断**：对照旧类确定应使用的原版类（`AmethystClusterBlock`/`FlowerBlock`/`StairBlock` 等）
- **材质/配方**：在 `NOT_MODIFY/old-recipes/` 中按产物名查找旧配方
- 旧 ID 中的 `armor` 字段应删除（`copper_armor_helmet` → `copper_helmet`）
- 工具/护甲的材料 ID 保持一致性（如 `molten_gold_sword` / `molten_gold_helmet`）
- 旧 MCreator ID 中的 word glueing（如 `moltengold`）应加下划线（→ `molten_gold`）
- 对照当前版本的基类源码判断覆写是否必要，可用时借助 minecraft-dev-mcp 查询。

---

## 步骤 3：登记 ID 映射

- 写入 `document/design/ID映射表.md`
- 在 `tools/` 下运行 `python generate_id_mapping.py` 刷新 `mapping.json`
- 多个旧 ID 合并为同一物品时，核对[物品栈 NBT 迁移](../../../document/rule/program/易犯错误记录.md#多个旧物品合并到带-nbt-的同一物品)与 `LegacyRegistryCompat`。
- **完全新设计 / 原作废案**（非搬运）**不**登记映射表，改登记 `document/design/新内容列表.md`

---

## 步骤 4：代码注册

### 方块

- 在 `init/ModBlocks.java` 中注册，**必须**设置 `.mapColor()`
- 有特殊机制 → 创建客制化类放在 `world/block/` 包下
- 在 `init/ModItems.java` 中注册对应 `BlockItem`

### 物品

- 在 `init/ModItems.java` 中注册
- 有特殊机制 → 创建客制化类放在 `world/item/` 包下

### 工具

- 先在 `world/item/ModToolTiers.java` 中定义 `Tier` 枚举值
- 创建 `world/item/<material>tool/` 包，放客制化工具类
- 共享逻辑提取到 `*ToolHelper` 包级工具类
- `SwordItem(Tier, int damage, float speed, Properties)`
- `PickaxeItem(Tier, int damage, float speed, Properties)`
- `AxeItem(Tier, float damage, float speed, Properties)`
- `ShovelItem(Tier, float damage, float speed, Properties)`
- `HoeItem(Tier, int damage, float speed, Properties)`

### 护甲

- 先在 `world/item/ModArmorMaterials.java` 中定义 `ArmorMaterial` 枚举值
- 套装效果：创建 `world/item/armoritem/` 下的客制化头盔类，`inventoryTick` 检测全套施加 buff
- 其余三件用原版 `ArmorItem`（仅头盔需要客制化类）
- 纹理：物品图标 `textures/item/<id>.png`，穿戴模型 `textures/models/armor/<material>_layer_1/2.png`

### 饰品（Curios）

- 客制化类放在 `world/item/curio/` 包下，实现 `ICurioItem`
- 品质使用 `ModRarities`（COMMON/EXCELLENT/SUPERIOR 等），**不要**使用原版 `Rarity`
- 品质 tooltip 用 `ModRarities.qualityTooltip(ModRarities.XXX)`，放在 `appendHoverText` 首位
- 增加幸运值请使用MC原版LUCK

**饰品效果实现方式：**

| 方式 | 适用场景 | 注意 |
|------|---------|------|
| `getAttributeModifiers()` | 静态属性加成（生命值、传送距离等） | 会自动生成 tooltip，**不要**再手动添加效果描述 |
| `curioTick()` | 每 tick 持续效果（药水、放置方块等） | 检查 `!level.isClientSide()` |
| `onEquip()` / `onUnequip()` | 装备/卸下时的一次性属性变更 | 配合 `AttributeInstance.addPermanentModifier/removeModifier` |
| `makesPiglinsNeutral()` | 猪灵中立 | 仅需覆写此方法，无需额外 tooltip |
| `canEquip()` | 禁止重复装备同类饰品 | 用 `CuriosApi.getCuriosInventory().findFirstCurio()` 检测 |
| 事件驱动（外部 handler） | 饰品效果依赖特定游戏事件触发（闪避、受击、攻击等） | 在 `PlayerEvents` 或 `CurioPassiveHandler` 中订阅对应 Forge 事件，用 `CuriosApi.getCuriosInventory()` 检测饰品，见下方说明 |

**饰品标签（Curio 槽位）：**
- **手动维护** `src/main/resources/data/curios/tags/items/<slot>.json`，**不走 datagen**
- 槽位类型：`charm`（护符）、`necklace`（项链）、`ring`（戒指）、`belt`（腰带）、`head`（头部）、`back`（背部）、`body`（身体）
- 每个 slot JSON 中加上 `"minecraft:air"` 条目允许空槽

**饰品被动效果：**
- 全局 tick 处理放在 `CurioPassiveHandler.java`，通过 `@EventBusSubscriber` 订阅 `LivingTickEvent`
- 事件驱动型效果（如闪避后触发、攻击后取消）在 `event/PlayerEvents.java` 中注册 handler，通过 `CuriosApi.getCuriosInventory()` 检测饰品是否装备后施加逻辑
- 需要临时属性修改时，创建自定义 `MobEffect`（放 `world/effect/`），在构造中 `addAttributeModifier()`，注册到 `init/ModEffects.java`，效果图标放 `textures/mob_effect/`

**饰品配方：**
- 统一写入 `curioRecipes()` 方法（独立于 `othersRecipes`）
- 胚胎原胚配方（钛金粒 + 灵魂精华），升级配方（原胚 + 特定材料）

### 实体

- 实体类放在 `world/entity/` 包下
- 在 `init/ModEntities.java` 中注册 `EntityType`（`DeferredRegister<EntityType<?>>`）
- **实体渲染器**统一在 `init/ModEntityRenderer.java` 中注册（参照 `ModBlockEntityRenderer` 模式），不要在 `PasterDreamMod.java` 主类中零散注册
- GeckoLib 动画实体：模型放 `client/model/`，渲染器放 `client/renderer/`
- 非 GeckoLib 实体：在 `client/renderer/` 中创建标准渲染器（可直接复用原版模型，如 `ChickenModel`）
- 实体属性在 `ModEntities.registerAttributes()` 中注册
- 实体 `init()` 方法中注册 `SpawnPlacements`
- 音效优先复用原版 `SoundEvents`，无需自定义

### 刷怪蛋

- 在 `init/ModItems.java` 中注册 `ForgeSpawnEggItem`（需要 `import net.minecraftforge.common.ForgeSpawnEggItem`）
- 刷怪蛋物品模型用 `spawnEggItem()` 辅助方法（父模型 `minecraft:item/template_spawn_egg`），在 `ModItemModelsProvider` 中调用
- 刷怪蛋放入 `PASTERDREAM_DREAM_DEBUG_TAB`（调试物品栏），不放其他物品栏
- 颜色：第一个参数底色，第二个参数斑点色；尽量选原作中的颜色

### 实体战利品表

- 新建 `datagen/common/ModEntityLootTablesProvider.java`，实现 `LootTableSubProvider`
- 在 `ModDataGenerator` 的 `LootTableProvider` 中添加 `SubProviderEntry(ModEntityLootTablesProvider::new, LootContextParamSets.ENTITY)`
- 实体战利品表**不要**使用 `ApplyBonusCount` / 时运函数——`ENTITY` 上下文验证时缺少 `tool` 参数会导致 datagen 失败

### 实体生成（群系修饰符）

- 在 `worldgen/biome/ModBiomeModifierProvider.java` 中使用 `addSpawns()` 方法（与 `addPatch`/`addFeature` 并列）
- 标签为 `forge:add_spawns`，指定生物群系、实体类型、权重和数量
- **必须**确保实体的生成条件方块在 `BlockTags.ANIMALS_SPAWNABLE_ON` 标签中（`ModBlockTagsProvider` 维护）

### 技能

- 已有瞬身术（Blink）作为参考架构：
  - 按键绑定 → `init/ModKeyMappings.java`
  - 自定义属性 → `init/ModAttributes.java`
  - 网络数据包 → `network/skill/`
  - 技能核心逻辑 → `world/skill/`
  - 效果标记 → `world/effect/`
- 按键技能沿用上述链路。武器战技先定位物品交互、命中或挥砍入口，检查锁定和共享冷却。

---

## 步骤 5：渲染层

- 如需 cutout / translucent 渲染，在 `client/ClientSetRenderLayer.java` 中注册
- 不需要在 BlockStateProvider 中手动设置 `renderType`

---

## 步骤 6：数据生成器注册

所有 Provider 位于 `datagen/common/`：

| Provider | 职责 |
|----------|------|
| `ModBlockStateProvider.java` | 方块状态与模型 |
| `ModBlockLootTablesProvider.java` | 方块战利品表 |
| `ModEntityLootTablesProvider.java` | 实体战利品表（`LootTableSubProvider`，上下文 `ENTITY`） |
| `ModBlockTagsProvider.java` | **必须**补全标签（挖掘工具 + 材质类型 + 功能标签 + `ANIMALS_SPAWNABLE_ON`） |
| `ModItemModelsProvider.java` | 物品模型（工具用 `handheldItem()`，普通物品用 `basicItem()`，刷怪蛋用 `spawnEggItem()`） |
| `ModItemTagsProvider.java` | 物品标签（用 `copy()` 从方块标签同步，工具标签 `ItemTags.SWORDS` 等） |
| `ModEntityTypeTagsProvider.java` | 实体类型标签（如 `shadow_mob`），走 datagen，**不要**手动写 JSON |
| `ModBiomeTagsProvider.java` | 群系标签（如 `dyedream_world_biome`、`shadow_mob_spawn_biome`） |
| `ModFluidTagsProvider.java` | 流体标签 |

---

## 步骤 7：粒子

- `init/ModParticleTypes.java` 注册 `SimpleParticleType`
- `client/particle/` 下创建粒子行为类（继承 `TextureSheetParticle`）+ Provider
- `init/ModParticles.java` 中注册 `RegisterParticleProvidersEvent`
- 纹理 JSON 手动维护在 `assets/pasterdream/particles/`（**不走 datagen**）

---

## 步骤 8：音效

- `init/ModSounds.java` 注册 `SoundEvent`
- `src/main/resources/assets/pasterdream/sounds.json` 手动维护
- `src/main/resources/assets/pasterdream/sounds/<name>.ogg` 手动放置
- 在物品类 `use()` / `hurtEnemy()` 中调用 `level.playSound()`

---

## 步骤 9：语言文件

- `datagen/lang/ModEnUsLangProvider.java` / `ModZhCnLangProvider.java`
- 对于物品名称，用 `Rarity.UNCOMMON` / `.rarity()` 控制稀有度颜色，不要在翻译值中使用格式化代码直接设置颜色来替代 `.rarity()`

---

## 步骤 10：材质

- 源材质中文拼音 → 重命名为注册 ID 对应英文名
- 复制到 `assets/pasterdream/textures/block/` 或 `textures/item/`
- 实体纹理放在 `textures/entities/`，核对模型或渲染器返回的资源路径（含 GeckoLib）
- 如为动画纹理，同步复制同名 `.mcmeta` 文件
- **新增或重绘**的纹理同步登记 `src/main/resources/ASSETS_MANIFEST.md`（纯重命名/直接搬运的原模组纹理不登记）

---

## 步骤 11：创造模式物品栏

- 在 `init/ModCreativeModeTabs.java` 中添加
- 工具/护甲/武器 → `PASTERDREAM_GEAR_TAB`（装备）
- 方块 → `PASTERDREAM_BLOCKS_TAB`
- 材料 → `PASTERDREAM_ITEMS_TAB`
- 食物 → `PASTERDREAM_FOOD_TAB`
- 刷怪蛋 → `PASTERDREAM_DREAM_DEBUG_TAB`（调试物品栏）

---

## 步骤 12：配方

### 工作台配方

- 在 `NOT_MODIFY/old-recipes/` 中按旧 ID 搜索
- 写入 `datagen/common/ModRecipesProvider.java`
- 可复用 `datagen/util/RecipeHelpers.java`：
  - `plankFamilyRecipes` — 原木→木板+全套建材
  - `storageCompress` — 9×材料→1×方块
  - `storageDecompress` — 1×方块→9×材料

### 锻造台 / 升级配方保留附魔

- 锻造台配方天然保留 NBT，无需特殊处理
- 工作台升级配方（如钻石→钛金）用 `saveNbtPreserving()` / `saveNbtPreservingShaped()` 包装，保留附魔
- 序列化器在 `ModRecipes.java` 中注册，recipe 类在 `recipe/` 包下

### JEI 配方兼容

- JEI 兼容代码放 `compat/jei/`，新建对应配方目录
- 在 `ModJEIPlugin.java` 中注册配方类别

---

## 步骤 13：数据生成运行

- `runData` 生成所有数据文件
- 检查 `src/generated/` 下的 JSON

---

## 步骤 14：客户端测试（交给用户）

- **Agent 不得运行 `runClient`**，也不得用 computer-use / 桌面自动化进游戏（见 `程序规范文档.md` §AI 规范）
- 交付一份验证清单给用户：模型、纹理、动画、发光、中英文名、配方、战利品
- 用户反馈日志（`run/logs/latest.log`、`crash-reports/`）或截图后，再定位修复

---

## 重要原则

- 能用原版类的不要写客制化类（含 `FallingBlock`、`RotatedPillarBlock`、`AmethystClusterBlock` 等）
- 客制化方块放 `world/block/`，客制化物品放 `world/item/`
- 实体类放 `world/entity/`，模型和渲染器放 `client/model/` + `client/renderer/`
- 渲染层统一在 `ClientSetRenderLayer` 中管理
- 标签（挖掘工具、材质、功能）必须补全
- 配方检查 old-recipes 目录
- ID、材质语义化命名，禁止中文拼音
- 不确定的重命名先问用户
- 翻译值不用格式化代码，用 Rarity 控制颜色
- 按键技能遵循：按键绑定 → 网络包 → 技能核心 → 特效处理 → 效果标记 的链路

---

## 相关文件路径速查

| 用途 | 路径 |
|------|------|
| 源模组源码 | `NOT_MODIFY/reference/net/pasterdream/`（只读） |
| 源模组资源 | `NOT_MODIFY/reference-resources/assets/pasterdream/`（只读） |
| 旧配方 | `NOT_MODIFY/old-recipes/` |
| ID 映射 | `document/design/ID映射表.md` |
| 方块注册 | `init/ModBlocks.java` |
| 物品注册 | `init/ModItems.java` |
| 实体注册 | `init/ModEntities.java` |
| 工具等级 | `world/item/ModToolTiers.java` |
| 护甲材料 | `world/item/ModArmorMaterials.java` |
| 创造模式标签 | `init/ModCreativeModeTabs.java` |
| 客制化方块 | `world/block/` |
| 客制化物品 | `world/item/` |
| 客制化饰品 | `world/item/curio/` |
| 饰品被动处理 | `world/item/curio/CurioPassiveHandler.java` |
| 效果注册 | `init/ModEffects.java` |
| 效果实现 | `world/effect/` |
| 效果纹理 | `src/main/resources/assets/pasterdream/textures/mob_effect/` |
| 玩家事件 | `event/PlayerEvents.java` |
| 饰品槽位标签 | `src/main/resources/data/curios/tags/items/`（手动维护） |
| 品质系统 | `world/item/ModRarities.java` |
| 实体实现 | `world/entity/` |
| 实体模型 | `client/model/`（GeckoLib `GeoModel`） |
| 实体渲染器 | `client/renderer/`（GeckoLib `GeoEntityRenderer` 或标准渲染器） |
| 实体渲染器注册 | `init/ModEntityRenderer.java` |
| 实体战利品表 | `datagen/common/ModEntityLootTablesProvider.java` |
| 实体生成修饰符 | `worldgen/biome/ModBiomeModifierProvider.java`（`addSpawns` 方法） |
| 技能系统 | `world/skill/` |
| 技能网络包 | `network/skill/` |
| 按键绑定 | `init/ModKeyMappings.java` |
| 自定义属性 | `init/ModAttributes.java` |
| 能力系统 | `capability/`（MeltDreamEnergy + SAN） |
| 数据生成器 | `datagen/common/` |
| 实体标签 | `datagen/common/ModEntityTypeTagsProvider.java`（走 datagen，不手动 JSON） |
| 语言文件 | `datagen/lang/` |
| 配方工具 | `datagen/util/RecipeHelpers.java` |
| 战利品表工具 | `datagen/util/LootHelpers.java` |
| 渲染层 | `client/ClientSetRenderLayer.java` |
| 材质目录 | `src/main/resources/assets/pasterdream/textures/` |
| 美术资产清单 | `src/main/resources/ASSETS_MANIFEST.md`（重绘/新增纹理登记） |
| 新内容列表 | `document/design/新内容列表.md`（非搬运内容登记） |
| Geo 模型 | `src/main/resources/assets/pasterdream/geo/`（.geo.json） |
| 动画文件 | `src/main/resources/assets/pasterdream/animations/`（.animation.json） |
| 自定义模型 | `src/main/resources/assets/pasterdream/models/custom/` |
| 显示设置 | `src/main/resources/assets/pasterdream/models/displaysettings/` |
| 粒子注册 | `init/ModParticleTypes.java` + `client/particle/` |
| 粒子纹理 | `src/main/resources/assets/pasterdream/particles/`（手动维护） |
| 音效注册 | `init/ModSounds.java` |
| 音效定义 | `src/main/resources/assets/pasterdream/sounds.json`（手动维护） |
| 音效文件 | `src/main/resources/assets/pasterdream/sounds/`（.ogg） |
| Mixin 注入 | `mixin/` |
| Mixin 配置 | `src/main/resources/pasterdream.mixins.json` |
| JEI 兼容 | `compat/jei/` |
| 模组配置 | `Config.java` |

---

## 步骤 15：进度搬运

### 15.1 定位源进度

- 在 `NOT_MODIFY/reference-resources/data/pasterdream/advancements/` 中查找进度 JSON
- 在 `NOT_MODIFY/reference-resources/assets/pasterdream/lang/` 中查找标题/描述翻译 key
- 原作进度分为两类：**隐藏进度**（`achievement_hide_X`，发笔记用，无 display）和**可见进度**（`achievement_a/b/c/d_X`，有 display、frame、parent 树）

### 15.2 进度定义

所有进度统一在 `datagen/common/ModAdvancementProvider.java` 中定义。

**Frame 对照：**
| 原作 frame | `FrameType` |
|-----------|-------------|
| `task` | `FrameType.TASK` |
| `goal` | `FrameType.GOAL` |
| `challenge` | `FrameType.CHALLENGE` |

**Criterion 选择：**

| 触发条件 | 使用 |
|---------|------|
| 获得物品 | `InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.XXX.get())` |
| 饮用/食用物品 | `ConsumeItemTrigger.TriggerInstance.usedItem(ItemPredicate.Builder.item().of(...).build())` |
| 读取笔记 | `ReadDreamNoteTrigger.TriggerInstance.forContent("noteContentKey")` |
| 自定义事件 | 见 `advancement/critereon/` 下的自定义 Trigger |

### 15.3 核对奖励与笔记

对照 [advancement-notes](../advancement-notes/SKILL.md) 区分物品获取、食用、读取笔记与事件直接授予。逐项核对旧进度的奖励、触发时机与前置条件，尤其是隐藏进度和睡眠发书流程。

有展示文本时，在 `datagen/lang/` 的中英文 Provider 中补齐 `advancements.pasterdream.<category>.<name>.title` 和 `.description`，消息键与实际发放代码一致。
