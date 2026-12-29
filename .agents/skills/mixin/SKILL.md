---
name: mixin
description: 评估或修改针对原版或其他模组的 Mixin 注入，排查 mixins.json、@Inject、@Redirect、@Overwrite、InvalidInjectionException 或 InvalidAccessorException。普通 Forge 事件与子类覆写无需触发。
---

# Mixin 注入

包路径 `com.pasterdream.pasterdreammod.mixin`，配置 `src/main/resources/pasterdream.mixins.json`。规范见 `document/rule/program/架构规范.md`「Mixin 注入」段。

---

## 关键约束

- **Mixin 是最后手段**：能通过 Forge 事件、`Entity.getPersistentData()`、原版子类覆写、数据驱动（标签/配方/战利品表）实现的，绝不写 Mixin。
- **绝不优先使用 `@Overwrite` 覆写方法实现功能**。`@Overwrite` 会整体替换原方法体，破坏其他模组对同一方法 `@Inject` 的注入（本项目已因此踩坑）。**优先**用 `@Inject`（`HEAD`/`RETURN`/`TAIL`，必要时 `cancellable = true` 短路）、`@Redirect`、`@ModifyArg`、`@ModifyVariable`、`@ModifyConstant`、`@ModifyExpressionValue` 等注入方式。
- **同一调用点可能被多个模组注入时用 MixinExtras**：`@WrapOperation`（替代 `@Redirect`）、`@ModifyExpressionValue`（含常量/字段/比较）、`@WrapWithCondition`（替代空实现 `@Redirect` 取消调用）、`@ModifyReturnValue`。它们支持嵌套与冲突合并，比 `@Redirect` 更兼容；常量改写用 `@ModifyExpressionValue` + `@At("CONSTANT")` 代替 `@ModifyConstant`。
- 仅在**注入方式确实无法实现**时才考虑 `@Overwrite`，并在类注释中写明原因与影响范围。
- 读取原版私有字段/方法用 `@Accessor` / `@Invoker`，不要为取值整段覆写。
- 客户端专属行为（渲染、HUD、音乐、光照）必须放 `"client"` 段；核心行为放 `"mixins"` 段。类文件命名遵循 `XxxMixin`。

---

- 暮影之笼的定位命令见 `LocateCommandMixin.java`，坐标来源见 [worldgen](../worldgen/SKILL.md) 的 `TwilightLanternPlacedData`。

## 实现步骤

1. 从项目对应版本的源码或依赖字节码核对目标方法签名、调用链与可注入点。若有 minecraft-dev-mcp，可用 `analyze_mixin` / `search_minecraft_code` 辅助定位。
2. 建 `XxxMixin` 类，选最小侵入的注入注解，`@Inject` 优先。
3. 将注入类登记到 `pasterdream.mixins.json` 的对应段（`mixins` / `client` / `server`）。
4. 需要跨模组兼容时，检查同一调用点的注入顺序、取消行为和其他模组的修改。
5. 注入是否生效由用户在 `runClient` 中验证——**Agent 不得自行启动客户端**（见 `程序规范文档.md` §AI 规范）；报 `InvalidInjectionException` / `InvalidAccessorException` 时优先检查方法签名与 refmap。

---

## 文件速查

| 用途 | 路径 |
|------|------|
| Mixin 注入类 | `src/main/java/com/pasterdream/pasterdreammod/mixin/` |
| 受保护效果的施加与清除 | `ProtectedEffectRemovalMixin`、`world/effect/ProtectedEffects.java`，调试清理隐藏层用 `MobEffectInstanceAccessorMixin`，见[受保护状态效果](../../../document/rule/program/架构规范.md#受保护状态效果) |
| 折翼天使雕像受击结算后触发加护 | `CeciliaPlayerMixin`（`actuallyHurt` 末尾）、`ProtectedEffectRemovalMixin`（遍历期间延后写入），见[塞西莉亚的加护](../../../document/rule/program/架构规范.md#塞西莉亚的加护) |
| 加护的无敌判定、禁止扣血与死亡保护 | `CeciliaLivingEntityMixin`、`CeciliaPlayerMixin`、`CeciliaServerPlayerMixin`、`CeciliaSynchedEntityDataMixin` 和客户端 `CeciliaLocalPlayerMixin`，见[塞西莉亚的加护](../../../document/rule/program/架构规范.md#塞西莉亚的加护) |
| 旧灵药瓶读档 | `ItemStackLegacyElixirBottleMixin` → [饮品与灵药瓶](../../../document/rule/program/架构规范.md#饮品与灵药瓶) |
| Mixin 配置 | `src/main/resources/pasterdream.mixins.json` |
| 亚伦柯斯竞技场天空与云 | `LevelRendererMixin`，雾色和黑雨见 [客户端渲染](../client-rendering/SKILL.md#文件速查) |
| 单人读档首屏 | `WorldListEntryMixin` → [客户端加载提示](../client-rendering/SKILL.md#加载界面提示) |
| MixinExtras 依赖/打包 | `build.gradle`（`jarJar`，0.5.5；发布默认 jar 即含 `META-INF/jarjar/mixinextras-forge-0.5.5.jar`，纯包为 `-slim`） |
| 规范文档 | `document/rule/program/架构规范.md` |
| 易犯错误 | [官方映射下前置模组 Mixin 兼容问题](../../../document/rule/program/易犯错误记录.md#官方映射下前置模组-mixin-兼容问题) |

---

## 正反例

- 可选 Lootr 箱子材质参考 `LootrChestRendererMixin`，在 Forge 材质钩子返回后处理。见 [染梦木制品](../../../document/rule/program/架构规范.md#染梦木制品)。

- 正例：`BlockElementMixin` 用 `@Inject(at = HEAD, cancellable)` 短路，保留原方法体与其他模组注入；注释明确说明「避免 @Overwrite 冲突」。
- 正例：`ItemElytraMixin` 不使用 `@Overwrite`，避免与其它模组对 `IForgeItem` 默认方法的注入冲突。
- 反例：为改一个判断就整段 `@Overwrite` 原方法体，导致机械动力等模组的 `@Inject` 失效。
