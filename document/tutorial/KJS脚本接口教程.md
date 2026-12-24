# KubeJS 脚本接口教程：用五个全局对象扩展 PasterDream: Reborn

> 适用版本：PasterDream: Reborn（Forge 1.20.1）+ KubeJS Forge 2001.6.5 及以上
> 难度：入门～进阶，会一点 JavaScript 就能看懂；每个示例都可以直接复制使用。
> 本文介绍本模组面向 KubeJS 暴露的 5 个全局对象，全部来自模组自带的 KubeJS 插件，不需要第三方前置，也不需要改动模组源码。

PasterDream: Reborn 内置了一个 KubeJS 插件，在游戏启动时把 5 个全局对象注册进脚本环境：

| 全局对象 | 用途 | 建议放在 |
| --- | --- | --- |
| `PasterDreamFoods` | 给任意物品登记 SAN 值 / 融梦能量加成，进食后自动生效并追加 Tooltip | `startup_scripts` |
| `PasterDreamRarities` | 读取本模组的 8 档品质，给物品设置品质、生成品质 Tooltip 行 | 改物品品质放 `startup_scripts`；写 Tooltip 放 `client_scripts` |
| `PasterDreamSkills` | 施加「战技共享冷却」，读取玩家的战技冷却缩减与战技伤害倍率 | `server_scripts` |
| `PasterDreamDimensions` | 把其他模组或数据包的维度登记为「梦境维度」 | `startup_scripts` |
| `PasterDreamTips` | 增加、删除加载界面上的提示语 | `client_scripts` |

这 5 个对象在三种脚本里都能访问，但**只有在合适的脚本类型里才有意义**：例如 Tooltip 与加载界面只在客户端出现，而进食结算与物品冷却只在服务端执行。`startup_scripts` 会在客户端和服务端各执行一次，适合登记「两端都需要知道」的数据。

## 一、开始之前

### 1. 环境要求

KubeJS 对本模组是**可选依赖**：不安装 KubeJS，模组照常运行，只是上述全局对象不存在。

| 项目 | 要求 |
| --- | --- |
| Minecraft | 1.20.1（Forge） |
| KubeJS | KubeJS Forge 2001.6.5 或更高版本（开发环境使用 2001.6.5-build.16 编译） |
| 脚本位置 | 游戏实例根目录下的 `kubejs/` |

如果你使用的是低于 2001.6.5 的 KubeJS，可能看不到这些接口。脚本也可以写成整合包的一部分随包分发。

### 2. 三种脚本与目录

```text
kubejs/
├── startup_scripts/   ← 游戏启动时加载，客户端、服务端各执行一次
├── client_scripts/    ← 客户端逻辑：Tooltip、加载界面等
└── server_scripts/    ← 进入存档/服务器后加载：交互、冷却、数据修改等
```

KubeJS 6（Forge 1.20.1）提供按类型重载脚本的命令：

```text
/kubejs reload startup_scripts
/kubejs reload client_scripts
/kubejs reload server_scripts
```

具体可用命令以你安装的 KubeJS 版本为准；如果重载后没有变化，直接重启游戏最稳妥。脚本报错通常会出现在游戏日志以及 `logs/kubejs/` 目录下。

### 3. 先自检一下

新建 `kubejs/client_scripts/pasterdream_api_check.js`：

```js
console.log('[PasterDream] 接口自检：' + [
    typeof PasterDreamFoods,
    typeof PasterDreamRarities,
    typeof PasterDreamSkills,
    typeof PasterDreamDimensions,
    typeof PasterDreamTips
].join(', '))
```

进入游戏后如果看到五个 `object`，说明接口可用；全部是 `undefined` 时，先检查 KubeJS 是否安装、版本是否过低、脚本有没有加载报错。

### 4. 这五个接口做什么、不做什么

| 接口 | 能做 | 不能做 |
| --- | --- | --- |
| `PasterDreamFoods` | 给物品追加 SAN / 融梦能量加成和 Tooltip 行 | 修改饱食度、饱和度、食用时间；让不可食用物品变得可食用 |
| `PasterDreamRarities` | 提供品质名称、等级、颜色和品质 Tooltip 组件 | 自动给物品设置品质；修改物品的战斗属性 |
| `PasterDreamSkills` | 给玩家及其武器施加共享冷却；读取两项战技属性 | 新增技能、绑定按键；它不是一套独立的技能系统 |
| `PasterDreamDimensions` | 修改「哪些维度算梦境维度」的判断 | 创建维度；维度本身仍需由模组、数据包或 KubeJS 提供 |
| `PasterDreamTips` | 增加、删除、清空加载界面的提示语 | 修改加载界面的标题、布局或其他 UI |

## 二、PasterDreamFoods：把其他模组的食物接入 SAN 与融梦能量

想让整合包里的普通食物也能提供（或扣除）SAN 和融梦能量，用它最方便。登记后，玩家吃完该物品会自动结算，物品 Tooltip 也会自动多出对应数值。

```js
// kubejs/startup_scripts/pasterdream_foods.js

// 位置参数：物品 ID、SAN 变化量、融梦能量变化量
PasterDreamFoods.register('minecraft:apple', 1, 0.5)

// 对象写法：san / sanAdd，meltDreamEnergy / meltDreamEnergyAdd 任选其一
PasterDreamFoods.register('minecraft:golden_apple', { san: 2, meltDreamEnergy: 1.5 })

// 支持负数：食用后扣除
PasterDreamFoods.register('minecraft:rotten_flesh', { sanAdd: -0.5, meltDreamEnergyAdd: -0.2 })

console.log('[PasterDream] 苹果已登记 = ' + PasterDreamFoods.isRegistered('minecraft:apple'))
console.log('[PasterDream] 苹果 SAN 加成 = ' + PasterDreamFoods.getSan('minecraft:apple'))
console.log('[PasterDream] 苹果 融梦能量加成 = ' + PasterDreamFoods.getMeltDreamEnergy('minecraft:apple'))
```

### 方法一览

| 方法 | 返回值 | 说明 |
| --- | --- | --- |
| `register(itemId, sanAdd, meltDreamEnergyAdd)` | `boolean` | 登记或覆盖一项食物属性；物品 ID 能解析时返回 `true` |
| `register(itemId, options)` | `boolean` | 对象写法，键为 `san` / `sanAdd` 与 `meltDreamEnergy` / `meltDreamEnergyAdd`；缺失或非数字按 `0` 处理 |
| `unregister(itemId)` | `boolean` | 移除一项登记；原本不存在时返回 `false` |
| `clear()` | 无 | 清空所有外部食物登记 |
| `isRegistered(itemId)` | `boolean` | 是否已登记 |
| `getSan(itemId)` | `number` | 读取 SAN 加成；未登记返回 `0` |
| `getMeltDreamEnergy(itemId)` | `number` | 读取融梦能量加成；未登记返回 `0` |
| `get(itemId)` | 对象或 `null` | 未登记返回 `null`；否则可用 `getSanAdd()`、`getMeltDreamEnergyAdd()` 读取 |
| `getAll()` | `Map` | 返回只读视图，键是 `ResourceLocation`，值是登记的数据 |

> 对象写法里同时写 `san` 和 `sanAdd` 时，以 `san` 为准；`meltDreamEnergy` 与 `meltDreamEnergyAdd` 同理。

### 生效规则

- **只在吃完 / 喝完时结算**：服务端检测到玩家完成进食、物品可食用且不是本模组自带的食物或饮品后，才按登记值增减 SAN 与融梦能量，并同步给客户端。饱和度和自然回血等原版效果不受影响。
- **只对已登记的物品生效**：登记 `minecraft:apple` 不会影响其他物品。
- **本模组自带食物无需重复登记**：自带食物和饮品由模组自己的逻辑结算；即使登记也会被跳过，以免数值重复叠加。
- **非食物不会生效**：登记不可食用物品不会报错，Tooltip 也会显示对应行，但因为无法触发「吃完」，所以没有实际效果。
- **数值边界**：SAN 的增减受 SAN 系统上限（以及下限 0）约束；融梦能量为正时不会超过当前有效上限，为负时按融梦能量的消耗规则扣除（可能受「需消耗」及翻倍消耗状态影响），最低为 0。相关系统关闭时，对应数值不会变化。
- **Tooltip 自动生成**：正数用蓝色显示，负数用红色显示，数值为 0 时不显示该行；整数按 `+1` 形式、小数按 `+0.5` 形式显示。自动显示的两行分别是「SAN值:」和「融梦能量:」。

> 【图片位 1：苹果的 Tooltip 上新增的「SAN值」「融梦能量」两行，以及食用前后的 HUD 数值 —— 在百科编辑器内直接上传图片】

### 如何移除与查询

```js
// 移除单项
PasterDreamFoods.unregister('minecraft:rotten_flesh')

// 查询示例（先判断，避免对 null 调用方法）
if (PasterDreamFoods.isRegistered('minecraft:apple')) {
    const info = PasterDreamFoods.get('minecraft:apple')
    console.log('SAN=' + info.getSanAdd() + '，融梦能量=' + info.getMeltDreamEnergyAdd())
}

// 清空全部外部食物登记（会移除所有通过脚本登记的内容）
// PasterDreamFoods.clear()
```

### 物品 ID 的小陷阱

`register` 只校验字符串能否组成合法的资源 ID，**不会校验这个物品是否真的存在**：

- 不写命名空间会按 `minecraft:` 处理，例如 `'apple'` 等同于 `'minecraft:apple'`。
- 写错路径，例如 `'minecraft:appl'`，依然能登记成功并返回 `true`，但游戏里不会有对应物品，自然也没效果。
- 包含非法字符（例如大写字母、空格）时解析失败，返回 `false`。

所以，登记前确认物品 ID 拼写正确，是排查「登记了但没反应」的第一步。

## 三、PasterDreamRarities：品质名称、等级与 Tooltip

本模组使用 8 档品质。物品一旦使用了这些品质，名称颜色会随之变化，并自动显示一行品质 Tooltip。这个接口让你读取品质表、给物品设置品质，或在需要时手动生成品质行。

| 名称参数 | 显示名 | 等级（tier） | 颜色 |
| --- | --- | --- | --- |
| `common` | 普通 | 1 | 白色 |
| `excellent` | 优秀 | 2 | 绿色 |
| `superior` | 精良 | 3 | 青色 |
| `master` | 大师 | 4 | 蓝色 |
| `ancient` | 上古 | 5 | 深紫色 |
| `epic` | 史诗 | 6 | 粉紫色 |
| `legendary` | 传说 | 7 | 红色 |
| `miracle` | 神迹 | 8 | 金色 |

### 方法一览

| 方法 | 返回值 | 说明 |
| --- | --- | --- |
| `getNames()` | `List<String>` | 按等级从低到高返回 8 个名称，例如 `common, excellent, …, miracle` |
| `getTier(name)` | `int` | 返回 1～8；名称无效时返回 `0` |
| `getRarity(name)` | `Rarity` 或 `null` | 取得原版的品质对象；名称无效时返回 `null` |
| `getQualityTooltip(name)` | `Component` | 生成「品质: 传说 ★★★★★★★」这样的品质行，颜色跟随品质；名称无效时为空文本 |
| `getQualityTooltipString(name)` | `String` | 同上，但不带颜色，适合输出到日志或聊天栏 |

名称不区分大小写，也可以带本模组的前缀：`legendary`、`LEGENDARY`、`pasterdream_legendary` 都能识别。

### 给物品设置品质（startup_scripts）

```js
// kubejs/startup_scripts/pasterdream_rarity.js

ItemEvents.modification(event => {
    event.modify('minecraft:diamond_sword', item => {
        const rarity = PasterDreamRarities.getRarity('legendary')
        if (rarity != null) {
            item.rarity = rarity
        }
    })
})
```

这会修改物品本身的品质，从而影响物品名称颜色；同时，本模组会在物品 Tooltip 中自动插入一行对应的品质行，**不需要再手动追加**。它是**按物品种类**生效的：同一种物品的所有堆叠都相同，不区分 NBT；如果只想在特定物品堆上显示提示，应该用下面的 Tooltip 事件。

### 手动追加品质行（client_scripts）

如果物品没有使用本模组的品质（例如原版稀有度的下界合金剑），可以用 Tooltip 事件手动补上一行：

```js
// kubejs/client_scripts/pasterdream_rarity_tooltip.js

ItemEvents.tooltip(event => {
    // 方式 A：静态追加一行「品质: 传说 ★★★★★★★」
    event.add('minecraft:netherite_sword', PasterDreamRarities.getQualityTooltip('legendary'))

    // 方式 B：动态追加，回调参数为 (物品堆, 标记, 提示行列表)
    // 与方式 A 对同一物品只选一种，否则会出现两行
    event.addAdvanced('minecraft:bow', (stack, advanced, text) => {
        text.push(PasterDreamRarities.getQualityTooltip('legendary'))
    })
})
```

> 已经用 `item.rarity` 设为模组品质的物品会自动带品质行，不要再用上面的方式重复添加，否则同一个 Tooltip 里会出现两行品质。

> 【图片位 2：物品名称按品质变色，Tooltip 底部显示「品质: 传说 ★★★★★★★」—— 在百科编辑器内直接上传图片】

### 说明

- **设置与显示是联动的，但不是一回事**：物品一旦使用本模组的 8 档品质（例如 `item.rarity = PasterDreamRarities.getRarity('legendary')`），名称颜色与品质 Tooltip 行会自动出现，不需要再手动追加。`getQualityTooltip` 适合给没有使用模组品质的物品手动生成品质行，或者在日志、聊天栏等地方拼接文本。
- 名称无效时不会报错，而是返回空结果：`getTier` 返回 `0`、`getRarity` 返回 `null`、`getQualityTooltip` 返回空文本。不确定名称时，可以先打印 `PasterDreamRarities.getNames()`。
- 星级数量等于等级，例如 `legendary` 是 7 颗星，`miracle` 是 8 颗星。

## 四、PasterDreamSkills：共享战技冷却与战技属性

本模组的战技（武器技能等）共用一套物品冷却。脚本可以让一把自定义武器「加入」这套冷却，也可以读取玩家的冷却缩减与伤害倍率。

### 玩家属性

| 属性 ID | 含义 | 默认值 | 范围 |
| --- | --- | --- | --- |
| `pasterdream:skill_cooldown_reduction` | 战技冷却缩减。`0.2` 表示缩减 20%，`1.0` 表示缩减 100% | `0.0` | -10.0～1.0 |
| `pasterdream:skill_damage_rate` | 战技伤害倍率。`1.0` 表示 100%，`2.0` 表示 200% | `1.0` | 0.0～100.0 |

这两个属性可以用属性系统（装备、饰品、命令、其他模组的属性修改）进行调整，脚本读取到的就是当前生效的值。

### 方法一览

| 方法 | 返回值 | 说明 |
| --- | --- | --- |
| `startSharedCooldown(player, baseTicks)` | 无 | 对玩家施加一次共享战技冷却，基础时长为 `baseTicks` tick（20 tick = 1 秒） |
| `getSkillCooldownReduction(player)` | `number` | 读取玩家的战技冷却缩减**原始值**，默认 `0.0`，`0.2` 表示 20% 缩减 |
| `getSkillDamageRate(player)` | `number` | 读取玩家的战技伤害**倍率**，默认 `1.0` |

`startSharedCooldown` 的细节：

- 实际冷却时间按 `round(baseTicks × clamp(1 − 冷却缩减, 0, 10))` 计算。缩减 100% 时冷却归零；缩减为负则会延长，最长按 10 倍计算（对应缩减属性下限 -10）。
- 结算结果小于等于 0 时不施加冷却。
- 冷却写在玩家的原版物品冷却上，并会作用到所有带 `pasterdream:skill_cooldown` 物品标签的物品（包括本模组自己的战技武器）。因此一次调用会让这些物品**一起**进入冷却——这就是「共享」的含义。
- 想让自己的武器也吃这套冷却，把它加进标签即可（可用数据包，也可用 KubeJS）：

```js
// kubejs/server_scripts/pasterdream_skill_tag.js
ServerEvents.tags('item', event => {
    event.add('pasterdream:skill_cooldown', 'minecraft:diamond_sword')
})
```

### 示例：自定义武器触发共享冷却

```js
// kubejs/server_scripts/pasterdream_skill_cd.js

ItemEvents.rightClicked('minecraft:diamond_sword', event => {
    const player = event.player

    // 施加 100 tick（5 秒）的共享战技冷却，会自动按玩家的冷却缩减缩短
    PasterDreamSkills.startSharedCooldown(player, 100)

    console.log(
        '战技冷却缩减 = ' + PasterDreamSkills.getSkillCooldownReduction(player) +
        '，战技伤害倍率 = ' + PasterDreamSkills.getSkillDamageRate(player)
    )
})
```

> 示例只是演示接口调用；实际做技能时请自行补上触发条件、冷却判断、消耗等逻辑。配合上面的标签脚本，右键钻石剑时，本模组的战技武器也会一起进入冷却。

### 注意

- `getSkillCooldownReduction` 返回的是**缩减值**而不是最终倍率：它返回 `0.2`，表示冷却乘以 `0.8`；想得到倍率请自己计算 `1 - 缩减`（并注意上下限）。
- 缩减值最高为 `1.0`（冷却归零），低于 `0` 会延长冷却；倍率最低为 `0.0`（归零），最高按 10 倍封顶。
- 接口没有提供「清空冷却」「查询是否在冷却」的绑定方法；需要的话按 KubeJS 的常规方式操作玩家的原版物品冷却即可。

## 五、PasterDreamDimensions：登记自定义梦境维度

本模组默认有四个梦境维度：

- `pasterdream:dyedream_world`
- `pasterdream:lamp_shadow_world`
- `pasterdream:wind_journey_world`
- `pasterdream:aaroncos_arena_world`

把其他模组或数据包的维度登记进来后，本模组所有「是否处于梦境维度」的判断都会把它算进去。

### 方法一览

| 方法 | 返回值 | 说明 |
| --- | --- | --- |
| `register(dimensionId)` | `boolean` | 把维度加入梦境维度集合；只校验 ID 格式，重复登记也会返回 `true` |
| `unregister(dimensionId)` | `boolean` | 从集合中移除；维度不在集合中或 ID 格式非法时返回 `false` |

```js
// kubejs/startup_scripts/pasterdream_dimensions.js

// 将暮色森林维度登记为梦境维度（示例：前提是对应的维度真实存在）
PasterDreamDimensions.register('twilightforest:twilight_forest')

// 其他模组 / 数据包维度同理
PasterDreamDimensions.register('my_pack:dream_realm')

// 取消登记默认梦境维度（谨慎操作；默认的四个也可以这样移除）
// PasterDreamDimensions.unregister('pasterdream:lamp_shadow_world')

// ID 格式非法时返回 false
console.log('[PasterDream] 非法 ID 登记结果 = ' + PasterDreamDimensions.register('bad id'))
```

### 登记为梦境维度后会发生什么

以下是本模组当前使用该判断的逻辑（脚本登记后同样适用）：

- **苍白骨针 / 溯源苍白骨针**：在梦境维度里右键使用会受伤并传送回主世界（主世界的重生点或主世界出生点，取决于玩家是否在主世界设置了重生点）；用它左键攻击玩家，会把目标传送回主世界。溯源苍白骨针还可以先记录一个路标点，回到主世界后直接传送到路标。对这些用法，梦境外不触发传送。
- **琴雨梦的猫耳发卡**：戴在头上时，每 tick 把玩家的 SAN 补到上限；当四件防具均为琴雨梦材质且处于梦境维度时，持续刷新「塞西莉亚的加护」。
- **苍白骨针护符**：在梦境维度中受到致命伤害时，若佩戴着护符，会抵消这次死亡：保留 1 点生命、消耗护符，并获得短暂的「塞西莉亚的加护」与一次治疗。
- **客户端加载界面**：从梦境维度返回主世界时，客户端的维度加载界面会切换为「REALITY」主题。

### 注意

- **它不创建维度**。登记一个并不存在的 ID，接口照样可能返回 `true`，但游戏里无法进入，也不会有任何效果。维度要由模组、数据包（维度与维度类型 JSON）或 KubeJS 本身提供。
- **请写在 `startup_scripts`**：`startup_scripts` 会在客户端和服务端各执行一次，保证两端的判断一致。只写在 `server_scripts` 里，服务端的传送逻辑可能生效，但客户端侧的 REALITY 加载界面看不到这条登记。
- 接口只有 `register` / `unregister`，没有暴露查询或列表方法；想确认结果，只能看登记调用是否返回 `true`（注意它不校验维度是否存在）。

## 六、PasterDreamTips：自定义加载界面提示

游戏加载时（进入世界、切换维度、连接服务器等）会从提示池里随机抽取一条「小贴士」。这个接口可以管理这个提示池。

### 方法一览

| 方法 | 返回值 | 说明 |
| --- | --- | --- |
| `getTips()` | `List<String>` | 获取当前生效的提示列表：有自定义提示时返回自定义列表，否则返回默认列表 |
| `getCustomTips()` | `List<String>` | 获取自定义提示列表（可修改） |
| `getDefaultTips()` | `List<String>` | 获取默认提示列表（只读） |
| `add(tip)` | 无 | 向自定义列表追加一条提示 |
| `remove(index)` | 无 | 按下标移除自定义列表中的一条；越界时不做任何事 |
| `clear()` | 无 | 清空自定义列表，回退到默认提示 |
| `reset()` | 无 | 与 `clear()` 相同：清空自定义列表，恢复默认提示 |

### 提示内容怎么写

每条提示是一个字符串，加载界面会先把它当作翻译键在当前语言文件中查找：

- 找到同名翻译键时，显示翻译后的文本。可以写你自己整合包资源包或自定义模组里提供的翻译键。
- 找不到时，按原样显示这段文字。因此最稳妥的写法是直接写要显示的中文句子。

> **最新发布版注意**：本模组默认提示使用的 `tip.pasterdream.*` 翻译键在当前源码中已有翻译，但最新发布版尚未包含。写进脚本前请确认你使用的游戏版本是否已有对应翻译，否则加载界面只会原样显示键名。**推荐直接写纯文本**，不要依赖内置的 `tip.pasterdream.*` 键。

### 示例一：完全替换默认提示

```js
// kubejs/client_scripts/pasterdream_tips.js

// 先清空，保证重载脚本时不会重复追加
PasterDreamTips.clear()

// 直接写文字：最新发布版最稳妥的写法
PasterDreamTips.add('欢迎来到 PasterDream: Reborn！')

// 如果要使用翻译键，请改用你自己资源包 / 模组里确实存在的键
// PasterDreamTips.add('mypack.tip.welcome')
```

> 【图片位 3：加载界面显示自定义提示语 —— 在百科编辑器内直接上传图片】

### 示例二：保留默认提示，再追加自己的

注意：只要自定义列表里有任意一条，默认提示就会被整体替换掉。所以想「在默认基础上增加」时，要先把默认列表复制进自定义列表：

```js
// kubejs/client_scripts/pasterdream_tips.js

PasterDreamTips.clear()

const defaults = PasterDreamTips.getDefaultTips()
for (let i = 0; i < defaults.size(); i++) {
    PasterDreamTips.add(defaults.get(i))
}

PasterDreamTips.add('整合包提示：按 J 打开任务书')
```

两种写法二选一即可，不要同时出现在同一份脚本里，否则示例二会在默认提示后面再加一次示例一的内容。

### 删除与查看

```js
// 查看当前生效的提示（会输出 Java 列表）
console.log('当前提示 = ' + PasterDreamTips.getTips())

// 移除自定义列表里的第 1 条（下标从 0 开始）
// PasterDreamTips.remove(0)

// 恢复默认提示
// PasterDreamTips.clear()
```

### 注意

- **只在客户端显示**：加载界面属于客户端，请把脚本放在 `client_scripts`。写在 `server_scripts` 里的修改不能同步到玩家的客户端。
- **每次加载界面随机抽一条**：但提示池本身在内存中；游戏重启后由脚本重新填充。
- **重载会重复追加**：自定义列表是普通的追加列表，脚本重载时不会自动清理旧内容。所以脚本开头先 `clear()` 是推荐写法。如果多个脚本文件都往提示池里加内容，只在一个文件里统一管理，避免某个文件的 `clear()` 把别的脚本添加的提示清掉。
- **优先写纯文本**：本模组的 `tip.pasterdream.*` 翻译键并非所有发布版本都已实装。脚本里直接写要显示的句子最稳妥；要使用翻译键时，请用你自己资源包或模组提供的键。
- 删除只能操作自定义列表。想让默认列表少几条时，需要先清空、再把想保留的默认项逐条加回去，最后补上自己的提示。

## 七、常见问题

| 现象 | 可能原因 | 处理方式 |
| --- | --- | --- |
| 脚本提示 `PasterDreamFoods is not defined` 或 `typeof` 为 `undefined` | 没装 KubeJS、KubeJS 版本太低，或脚本本身加载失败 | 确认 KubeJS 版本；查看游戏日志与 `logs/kubejs/` |
| `PasterDreamFoods.register` 返回 `true`，游戏里却没效果 | 物品 ID 的路径拼写错误、物品不可食用，或者登记的是本模组自带食物 | 核对物品 ID；只对可食用物品生效；自带食物无需重复登记 |
| 删掉脚本里的 `register` 后条目还在 | 登记表保存在内存中，重载脚本不会清理旧条目 | 使用 `unregister` / `clear`，或重启游戏 |
| 同一个物品的 Tooltip 出现两行品质 | 物品已用模组品质、会自动显示一行，脚本又手动追加了一次；或 `event.add` 与 `event.addAdvanced` 对同一物品都写了一次 | 已使用模组品质的物品不要手动追加；手动示例用在未使用模组品质的物品上；`add` 与 `addAdvanced` 二选一 |
| 品质 Tooltip 是空的 | 传入的品质名称无法识别 | 用 `PasterDreamRarities.getNames()` 核对名称 |
| 冷却缩减和预期对不上 | 把 `getSkillCooldownReduction` 的返回值当成了倍率，或缩减属性超范围 | 返回的是缩减值（`0.2` = 缩减 20%）；倍率为 `1 - 缩减`；缩减范围 -10～1，倍率按 10 倍封顶 |
| 重载脚本后提示语重复出现 | 每次重载都会向自定义列表追加，且默认提示被替换 | 在脚本开头 `clear()`，再重新添加 |
| 写了提示语但加载界面看不到 | 脚本放在 `server_scripts`、清空后没有重新添加任何提示，或没有触发加载界面 | 移到 `client_scripts`；确认自定义列表非空；重新进入世界/服务器观察 |
| 登记了维度却没有梦境效果 | 维度不存在、脚本不在 `startup_scripts`，或写法有误 | 确认维度真实存在；放入 `startup_scripts`；检查 `register` 是否返回 `true` |
| 旧脚本里的 `getSkillCooldownRate` 找不到 | 该名称已更名为 `getSkillCooldownReduction`，且含义是原始缩减值而非倍率 | 改用 `PasterDreamSkills.getSkillCooldownReduction(player)` |

## 八、接口速查

| 全局对象 | 方法 |
| --- | --- |
| `PasterDreamFoods` | `register(itemId, sanAdd, meltDreamEnergyAdd)`、`register(itemId, options)`、`unregister(itemId)`、`clear()`、`isRegistered(itemId)`、`getSan(itemId)`、`getMeltDreamEnergy(itemId)`、`get(itemId)`、`getAll()` |
| `PasterDreamRarities` | `getNames()`、`getTier(name)`、`getRarity(name)`、`getQualityTooltip(name)`、`getQualityTooltipString(name)` |
| `PasterDreamSkills` | `startSharedCooldown(player, baseTicks)`、`getSkillCooldownReduction(player)`、`getSkillDamageRate(player)` |
| `PasterDreamDimensions` | `register(dimensionId)`、`unregister(dimensionId)` |
| `PasterDreamTips` | `getTips()`、`getCustomTips()`、`getDefaultTips()`、`add(tip)`、`remove(index)`、`clear()`、`reset()` |

> 本文内容基于当前版本的 PasterDream: Reborn 源码整理；如果后续版本调整了接口，请以游戏内实际行为为准。
