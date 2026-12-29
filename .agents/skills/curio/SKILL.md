---
name: curio
description: 新增或排查 Curios 饰品、ICurioItem、槽位标签、重复佩戴限制、属性加成与被动效果，包括重进存档后饰品掉回背包。仅修改饰品配方用 recipe-container。
---

# 饰品系统（Curios）

核心规范，详细设计见 `document/rule/program/架构规范.md`「Curios 集成规范」段。

---

## 关键约束

- 饰品类放 `world/item/curio/`，实现 `ICurioItem`
- 品质用 `ModRarities`（COMMON/EXCELLENT/SUPERIOR 等），**不用**原版 `Rarity`
- 品质 tooltip 用 `ModRarities.qualityTooltip(ModRarities.XXX)`，放 `appendHoverText` 首位
- 增加幸运值用 MC 原版 `LUCK` 属性
- 插槽标签 JSON **手动维护** `data/curios/tags/items/<slot>.json`，不走 datagen，每个 slot 加 `"minecraft:air"` 允许空槽
- 插槽注册在 `init/ModCuriosSlots.java`（`InterModEnqueueEvent` + `InterModComms.sendTo`）

---

## 效果实现方式选择

| 方式 | 适用场景 | 注意 |
|------|---------|------|
| `getAttributeModifiers()` | 静态属性加成 | 自动生成 tooltip，**不要**再手动加描述 |
| `curioTick()` | 每 tick 持续效果 | 检查 `!level.isClientSide()`；生命恢复等周期效果有最短生效时长，续期写法见[易犯错误记录](../../../document/rule/program/易犯错误记录.md)「生命恢复等周期效果存在『最短生效时长』」 |
| `onEquip()` / `onUnequip()` | 装备/卸下一次属性变更 | `AttributeInstance.addPermanentModifier/removeModifier` |
| `makesPiglinsNeutral()` | 猪灵中立 | 仅覆写，无额外 tooltip |
| `canEquip()` | 禁止重复装备同类饰品 | 直接 `return CurioEquipHelper.allowsSingleCopy(slotContext, stack);`（**不要**自己写 `findFirstCurio().isEmpty()`，见下方警告） |
| 事件驱动（外部 handler） | 依赖游戏事件（闪避/受击/攻击） | 在 `event/PlayerEvents.java` 或 `CurioPassiveHandler` 订阅 Forge 事件 |

> **`canEquip()` 陷阱（会导致重进存档时饰品掉回物品栏）**：Curios 在 `CurioInventoryCapability.readTag` 里逐槽调用 `isItemValid → canEquip` 重新校验存档里的物品，此时**已装备的那一件自己也会被问一次**。若判重逻辑写成「槽里已有同类 → 拒绝」，就会把它自己判成重复件并 `loseInvalidStack` 弹回背包。统一用 `CurioEquipHelper#allowsSingleCopy`：命中项就是本次校验的槽位（同 identifier + index，或同一个 `ItemStack` 实例）时放行，只拦第二件。

---

## 被动效果

- 全局 tick 处理放 `world/item/curio/CurioPassiveHandler.java`（`@EventBusSubscriber` + `LivingTickEvent`）
- 事件驱动型在 `event/PlayerEvents.java` 注册 handler，用 `CuriosApi.getCuriosInventory()` 检测是否装备
- 需临时属性修改时，创建自定义 `MobEffect`（`world/effect/`），构造中 `addAttributeModifier()`，注册到 `init/ModEffects.java`

---

## 配方

涉及合成返还、保留 NBT 或 JEI 展示时，参见 [recipe-container](../recipe-container/SKILL.md)。

- 统一写入 `curioRecipes()` 方法（独立于 `othersRecipes`）
- 胚胎原胚配方（钛金粒 + 灵魂精华）、升级配方（原胚 + 特定材料）

---

## 文件速查

| 用途 | 路径 |
|------|------|
| 饰品实现 | `world/item/curio/` |
| 夜明蝶手持切换模式与佩戴夜视 | `world/item/curio/LightButterflyCurioItem.java`（`use`、`curioTick`） |
| 被动处理器 | `world/item/curio/CurioPassiveHandler.java` |
| 回避扣层与加护状态读取 | `ProtectedEffects.consumeEvasion`、`ProtectedEffects.get`，见[受保护状态效果](../../../document/rule/program/架构规范.md#受保护状态效果) |
| 加护与折翼天使雕像共用的无敌、生命快照与生命代价免除 | `CeciliaBlessingEffect.grant`、`FracturedAngelStatueHandler.afterDamage`、`helper/CeciliaHealthSnapshot.java`，见[塞西莉亚的加护](../../../document/rule/program/架构规范.md#塞西莉亚的加护) |
| 免死饰品判定 | `CurioPassiveHandler#onLivingDamage`，见[Curios 集成规范](../../../document/rule/program/架构规范.md#curios-集成规范) |
| 品质系统 | `world/item/ModRarities.java` |
| 插槽注册 | `init/ModCuriosSlots.java` |
| 插槽标签 | `src/main/resources/data/curios/tags/items/`（手动维护） |
| 玩家事件 | `event/PlayerEvents.java` |
| 饰品网络包 | `network/curio/` |

槽位类型：`charm` / `necklace` / `ring` / `belt` / `head` / `back` / `body`

---

## 引用文档

- `document/rule/program/架构规范.md` — Curios 集成规范
- [port-content](../port-content/SKILL.md) — 搬运流程中的饰品章节
