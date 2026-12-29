# AGENTS.md

> PasterDream: Reborn — Forge 1.20.1 模组项目（源模组 PasterDream 的重置版）。
> 本文件是 AI 助手的顶层入口，只放**索引 + 硬性约束 + 收尾检查**。领域细节一律去对应 skill 或规范文档，**不在本文件复制**。

---

## 一、文档与 Skill 的分工（单一事实来源）

| 层级 | 位置 | 定位 |
|------|------|------|
| 权威规范 | `document/rule/program/` | 架构、目录结构、程序规范、配方平衡、暗影难度。**冲突时以此为准** |
| 策划/设计 | `document/design/` | 机制设计、ID 映射表、命名规范、搬运方案书 |
| 参考 | `document/reference/` | 源项目结构分析、原模组资料 |
| 重构说明 | `changelog/refactor/` | 大型重构的决策、行为变更与增量指南（命名 `YYYY-MM-DD-<主题>.md`，模板与索引见其 `README.md`） |
| Skill | `.agents/skills/<name>/SKILL.md` | AI 可执行的任务流程与领域速查，**只做索引/速查/引用**，不复制大段规范 |

**规矩**：规范变更先改 `document/rule/program/`，skill 只保留「引用文档」链接与必要速查表。禁止让 skill 成为规范的第二份副本。

---

## 二、Skill 索引

项目技能统一放在 `.agents/skills/<name>/SKILL.md`。按任务目标和各技能的 `description` 选择，工具未自动发现时直接打开下表链接。跨系统任务按需补读相关技能，仅提及某个关键词无需加载整个流程。

| Skill | 何时用 |
|-------|--------|
| [design-grill](.agents/skills/design-grill/SKILL.md) | 澄清模糊设计、权衡方案 |
| [port-content](.agents/skills/port-content/SKILL.md) | 搬运源模组已实装内容，核对旧 ID 与资源 |
| [datagen](.agents/skills/datagen/SKILL.md) | 运行或排查 runData，维护生成器、标签、模型和翻译 |
| [entity](.agents/skills/entity/SKILL.md) | 生物、弹射物、AI、掉落和自然生成 |
| [worldgen](.agents/skills/worldgen/SKILL.md) | 维度、群系、结构、地物和跨维度传送 |
| [minecraft-art](.agents/skills/minecraft-art/SKILL.md) | 原版风格建模与像素美术，物品、方块和实体纹理的绘制与评审 |
| [client-rendering](.agents/skills/client-rendering/SKILL.md) | 渲染层、GeckoLib、HUD、粒子、音效和加载提示 |
| [recipe-container](.agents/skills/recipe-container/SKILL.md) | 配方、容器返还与平衡、NBT 保留、工艺方块和 JEI |
| [curio](.agents/skills/curio/SKILL.md) | Curios 饰品、插槽、装备限制和被动效果 |
| [capability](.agents/skills/capability/SKILL.md) | 玩家能力、SAN 和融梦能量的存储、同步与命令 |
| [skill-system](.agents/skills/skill-system/SKILL.md) | 游戏内主动技能、武器战技、共享冷却和锁定 |
| [shadow-difficulty](.agents/skills/shadow-difficulty/SKILL.md) | 暗影难度、低 SAN 刷怪、难度倍率与击杀回理智 |
| [advancement-notes](.agents/skills/advancement-notes/SKILL.md) | 游戏进度、判据、奖励和梦笔记发放与阅读 |
| [mixin](.agents/skills/mixin/SKILL.md) | Mixin 注入方案、注册、兼容和注入异常 |

---

## 三、常用命令

| 目的 | 命令 |
|------|------|
| 编译检查 | `.\gradlew compileJava` |
| 数据生成 | `.\gradlew runData` |
| 客户端测试 | `.\gradlew runClient`（**仅用户执行，Agent 禁止**） |
| 构建 | `.\gradlew build` |
| 语言文件校验 | `python tools/check_lang.py`（`.\gradlew check` 也会跑） |
| 配方物品 ID 校验 | `python tools/check_item_ids.py`（`.\gradlew check` 也会跑） |
| 刷新 ID 映射 JSON | `cd tools; python generate_id_mapping.py` |

> 数据生成产物在 `src/generated/`，**不可手动编辑**，必须改 datagen Provider 后重跑 `runData`。

---

## 四、硬性约束

- `NOT_MODIFY/`（含 `reference/`、`reference-resources/`、`old-recipes/`）**只读，严禁修改**，只读取信息。
- 文件编码 **UTF-8 无 BOM**，行尾 **CRLF**。
- 命名遵循 Java 规范：类 PascalCase、方法 camelCase、常量 UPPER_SNAKE、包全小写（详见 `document/rule/program/程序规范文档.md`）。
- 注册方块**必须**设 `.mapColor()` 并补全标签（挖掘工具/材质/功能）。
- 搬运旧内容必须先登记 `document/design/ID映射表.md`（完全新设计/废案不登记）。
- 提交信息格式 `[type](scope): message`（type 见 `程序规范文档.md`）。**未经用户明确要求不得提交**。
- **Agent 禁止**运行 `runClient`/`runServer`，也禁止用 computer-use、截图点按、键鼠自动化做游戏内测试；客户端验证一律交给用户，Agent 只交付「可复现验证清单」（见 `程序规范文档.md` §AI 规范）。
- 排查常见问题时先查[易犯错误记录](document/rule/program/易犯错误记录.md)。

---

## 五、收尾检查（Definition of Done）

每完成一个任务，**按触发条件**更新对应目标。不满足任何触发条件时，不要为「更新文档」而更新文档。

| 触发条件 | 更新目标 |
|----------|----------|
| 新增/变更架构层（新包、新注册体系、新链路） | `document/rule/program/架构规范.md` + `目录结构组织.md` |
| 某个 skill 覆盖的机制被改动 | 对应的 `.agents/skills/*/SKILL.md` |
| 踩到新坑 / 易犯错误 | [易犯错误记录](document/rule/program/易犯错误记录.md) |
| 出现新的搬运类型或流程变化 | `document/design/策划文档.md` §六 + `port-content` skill |
| 新增/改动配方平衡相关数值 | `document/rule/program/容器配方平衡系统.md` |
| 新增/改动暗影难度相关逻辑 | `document/rule/program/暗影难度系统.md` |
| 新增/改动料理（cook）溢出机制相关逻辑 | `document/rule/program/料理状态效果.md` |
| 新增/重命名 ID | `document/design/ID映射表.md`，并刷新 `mapping.json` |
| 新增**非搬运**内容（全新设计 / 原作废案） | `document/design/新内容列表.md` |
| 新增或重绘**纹理** | `src/main/resources/ASSETS_MANIFEST.md`（纯重命名/直接搬运的原模组纹理不登记） |
| 完成一次**大型重构** | `changelog/refactor/YYYY-MM-DD-<主题>.md`，并更新该目录 `README.md` 索引 |

> 判断准则：**规范是权威、skill 是索引**。机制变了改规范，skill 只需保持「能指向正确规范 + 速查路径正确」。
