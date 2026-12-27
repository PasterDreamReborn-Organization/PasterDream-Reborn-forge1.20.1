---
name: capability
description: 实现或排查玩家 Forge Capability，处理 SAN（理智）和融梦能量的增减、上限、持久化、同步及命令。仅改 HUD 布局用 client-rendering，低理智刷怪用 shadow-difficulty。
---

# 能力系统（Capability）

覆盖融梦能量（`capability/meltdreamenergy/`）与 SAN 值（`capability/san/`）两套能力，均采用 Forge Capability「接口 + 实现 + Provider」模式。

---

## 关键约束

- 能力类型声明在 `capability/ModCapabilities.java`，事件注册在 `capability/EventRegister.java`
- 每个能力子包含：接口、实现、Provider、Helper（如 `SanHelper`）
- 网络同步走 `network/meltdreamenergy/` 与 `network/san/`（每包一功能，含 Sync/Max/Enable 等）
- HUD 渲染在 `client/`（`MeltDreamEnergyTank.java`、`SanTank.java`、`LoseMind.java`）
- 命令在 `command/`（`MeltDreamEnergy`、`San` 子命令）
- 仅一个 int 且无需同步/生命周期的状态，优先用 `Entity.getPersistentData()` 而非 Capability（见暗影难度系统的选择）

---

## 新增玩家能力

排查 HUD 数值错误时，依次对比服务端值、同步包和客户端缓存。数值正确而绘制异常时查 [client-rendering](../client-rendering/SKILL.md)。

1. 定义接口 + 默认实现 + `ICapabilityProvider`
2. 在 `ModCapabilities.java` 声明 `Capability`，在 `EventRegister.java` 注册 attach 事件
3. Helper 封装读写（服务端读、客户端用同步值）
4. 网络包同步变更（`SimpleChannel` 注册在 `init/ModNetwork.java`）
5. HUD 在 `client/` 渲染，必要时加配置开关
6. 命令暴露调试入口

---

## 文件速查

| 用途 | 路径 |
|------|------|
| 能力类型声明 | `capability/ModCapabilities.java` |
| 能力事件注册 | `capability/EventRegister.java` |
| 融梦能量 | `capability/meltdreamenergy/` |
| SAN 值 | `capability/san/` |
| 融梦能量网络 | `network/meltdreamenergy/` |
| SAN 网络 | `network/san/` |
| 融梦能量 HUD | `client/MeltDreamEnergyTank.java` |
| SAN HUD | `client/SanTank.java` |
| 低 SAN 失智视觉 | `client/LoseMind.java` |
| 命令 | `command/meltdreamenergy/MeltDreamEnergy.java`、`command/san/San.java` |
| 关闭 SAN 时的修补代价与加护免扣 | `capability/san/SanDisabledHealthCost.java` → `helper/PlayerHealthCost.java`，见[塞西莉亚的加护](../../../document/rule/program/架构规范.md#塞西莉亚的加护) |
| SAN 群系倍率 | `helper/sanbiomeratemanager/` |

---

## 引用文档

- SAN 阈值效果与 -1 关闭选项见 `Config.java`、`capability/san/SanAuraHandler.java`。

- `document/rule/program/架构规范.md` — capability 模块职责、客户端分离
- [shadow-difficulty](../shadow-difficulty/SKILL.md) — 依赖 SAN 的暗影难度系统
