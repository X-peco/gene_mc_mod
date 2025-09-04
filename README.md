# 基因和作物改造技术文档

## 简介

本文档提供了《我的世界》基因和作物改造模组的技术概述，旨在帮助希望理解、扩展或为此模组做出贡献的开发者。

## 核心机制

该模组引入了一套基因工程系统，允许玩家提取基因、培育特种作物和制造强力物品。

### 基因提取

- **基因提取器 (`GeneExtractorItem`):** 该工具用于通过攻击特定生物来提取基因，每次尝试有80%的成功率。

| 生物 | 基因 | 基因名称 |
|---|---|---|
| 鱿鱼 | `AQP4_GENE` | AQP-4 基因 |
| 蝙蝠 | `RHO7_GENE` | RHO-7 基因 |
| 僵尸 | `NEC1_GENE` | NEC-1 基因 |
| 铁傀儡 | `TITAN2_GENE` | TITAN-2 基因 |
| 烈焰人 | `PYR9_GENE` | PYR-9 基因 |
| 蜘蛛 | `LTX4_GENE` | LTX-4 基因 |

### 生物离心机

- **生物离心机 (`BioCentrifugeBlock`):** 该机器将生物材料加工成营养物质和其他物品。

| 输入 | 输出 |
|---|---|
| `AQP4_GENE` | `AQP4_NUTRIENT` |
| `RHO7_GENE` | `RHO7_NUTRIENT` |
| `NEC1_GENE` | `NEC1_NUTRIENT` |
| `TITAN2_GENE` | `TITAN2_NUTRIENT` |
| `PYR9_GENE` | `PYR9_NUTRIENT` |
| `LTX4_GENE` | `LTX4_NUTRIENT` |
| 苹果、胡萝卜、西瓜片、甜菜根、马铃薯 | `HIGH_FOLATE` |

### 基因编辑台

- **基因编辑台 (`GeneEditingBenchBlock`):** 该工作站允许玩家组合基因和其他物品，以制造新的种子和食物。

| 输入 | 输出 |
|---|---|
| `TITAN2_GENE` + `NEC1_GENE` + 马铃薯 | `ARMORED_TUBER_FOOD` |
| `AQP4_GENE` + `RHO7_GENE` + 胡萝卜 | `ABYSSAL_ALGAE_FOOD` |
| `PYR9_GENE` + `TITAN2_GENE` + 甜菜根 | `MAGMA_BEET_FOOD` |
| `NEC1_GENE` + 小麦种子 | `NEC1_SEEDS` |
| `AQP4_GENE` + 小麦种子 | `AQP4_SEEDS` |
| `RHO7_GENE` + 小麦种子 | `RHO7_SEEDS` |
| `TITAN2_GENE` + 小麦种子 | `TITAN2_SEEDS` |
| `PYR9_GENE` + 小麦种子 | `PYR9_SEEDS` |
| `LTX4_GENE` + 小麦种子 | `LTX4_SEEDS` |

### 注射器和效果

- **注射器 (`SyringeItem`):** 可装填各种物质的空注射器。
- **加载注射器 (`LoadedSyringeItem`):** 使用后可赋予特定状态效果的已装填注射器。

| 注射器 | 效果 | 持续时间 | 效果强度 |
|---|---|---|---|
| `LOADED_SYRINGE_AQP4` | 水下呼吸 | 2:00 | II |
| `LOADED_SYRINGE_RHO7` | 夜视 | 2:00 | I |
| `LOADED_SYRINGE_NEC1` | 生命恢复 | 0:30 | I |
| `LOADED_SYRINGE_TITAN2` | 抗性提升 | 1:00 | I |
| `LOADED_SYRINGE_PYR9` | 防火 | 3:00 | I |
| `LOADED_SYRINGE_FOLATE` | 随机效果 (幸运、速度、生命恢复、力量或饱和) | 1:00 | I |

## 技术实现

本模组的实现利用了Fabric API的几个关键部分：

- **自定义方块和物品:** 通过在`ModBlocks`和`ModItems`类中注册新的方块和物品实例来实现。每个方块和物品都有其独特的属性和行为。
- **方块实体:** `BioCentrifugeBlockEntity`和`GeneEditingBenchBlockEntity`类继承自`BlockEntity`，用于存储自定义方块的数据（如物品栏）和处理每个tick的逻辑。
- **屏幕和屏幕处理器:** `BioCentrifugeScreen`、`BioCentrifugeScreenHandler`、`GeneEditingBenchScreen`和`GeneEditingBenchScreenHandler`类用于创建自定义的GUI，使玩家能够与新的工作站进行交互。
- **Mixin:** `LoadedSyringeItemMixin`类使用了Mixin技术，在不直接修改Minecraft源代码的情况下，向`LoadedSyringeItem`的`finishUsing`方法注入了新的逻辑，以实现`LOADED_SYRINGE_FOLATE`的随机效果。
- **配方:** 配方是通过在`GeneEditingBenchBlockEntity`和`BioCentrifugeBlockEntity`中硬编码的映射来实现的。这使得添加新配方变得简单，但未来可能会考虑使用数据驱动的配方系统。

## 基因的现实意义

本模组中引入的基因都基于现实世界中的生物分子，并与其功能相关联：

- **AQP4 (水通道蛋白-4):** 一种在脑部和其他组织中发现的水通道蛋白。它参与水平衡，并与视神经脊髓炎等疾病有关。在模组中，它赋予了水下呼吸的能力。
- **RHO7 (视紫红质-7):** 一种光敏受体蛋白。视紫红质对于在弱光下看清物体至关重要。在模组中，它赋予了夜视的能力。
- **NEC1 (坏死性凋亡-1):** 坏死性凋亡是一种程序性细胞死亡。在某些疾病中，抑制它可以产生治疗效果。在模组中，它赋予了再生的能力。
- **TITAN2 (肌联蛋白-2):** 肌联蛋白是一种巨大的蛋白质，为肌肉细胞提供结构、柔韧性和稳定性。在模组中，它赋予了抗性提升的能力。
- **PYR9 (可能指嗜热菌的酶):** 推测与耐热性有关。在模组中，它赋予了防火的能力。
- **LTX4 (可能指黑寡妇毒素):** 黑寡妇毒素是黑寡妇蜘蛛毒液中的一种神经毒素，能导致神经递质的大量释放。在模组中，它赋予了急迫的能力。

## 方块

### 工作站

- **生物离心机 (`BIO_CENTRIFUGE`):** 用于处理生物材料的方块。
- **基因编辑台 (`GENE_EDITING_BENCH`):** 用于操作基因的方块。

### 作物

- **自定义作物 (`CustomCropBlock`):** 用于创建各种自定义作物的灵活作物方块。
- **大豆作物 (`SoybeanCropBlock`):** 用于大豆的专用作物方块。

## 物品

### 食物

| 食物 | 饥饿值 | 饱和度 | 效果 |
|---|---|---|---|
| `ARMORED_TUBER_FOOD` | 6 | 0.6 | 抗性提升 II (1:00) |
| `ABYSSAL_ALGAE_FOOD` | 4 | 0.4 | 水下呼吸 (3:00), 夜视 (3:00) |
| `MAGMA_BEET_FOOD` | 5 | 0.5 | 防火 (3:00), 抗性提升 II (1:00) |
| `REGENERATIVE_WHEAT` | 3 | 0.3 | 生命恢复 I (0:30) |
| `NEC1_WHEAT` | 4 | 0.4 | 生命恢复 I (0:30) |
| `AQP4_FOOD` | 4 | 0.4 | 水下呼吸 (1:00) |
| `RHO7_FOOD` | 4 | 0.4 | 夜视 (1:00) |
| `TITAN2_FOOD` | 4 | 0.4 | 抗性提升 I (1:00) |
| `PYR9_FOOD` | 4 | 0.4 | 防火 (1:00) |
| `LTX4_FOOD` | 4 | 0.4 | 急迫 I (1:00) |
| `SOYBEAN` | 2 | 0.3 | 生命恢复 I (0:05) |

## 屏幕处理器

- **`BioCentrifugeScreenHandler`:** 管理生物离心机的用户界面和逻辑。
- **`GeneEditingBenchScreenHandler`:** 管理基因编辑台的用户界面和逻辑。

## 未来开发

此部分可扩展未来功能计划，例如：
- 更复杂的基因工程机制。
- 其他基因类型和作物品种。
- 与其他模组的集成。