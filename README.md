# YunbeiUC: Ocelot Sign

> 云北城建（YunbeiUC）生态系统的道路指引扩展，为你的 Minecraft 城市带来中国内地标准的道路交通标志、公共场所标识、可自由编辑的自定义标志牌与配套支撑立柱。

![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-brightgreen)
![Forge](https://img.shields.io/badge/Forge-47.4.10-orange)
![Fabric](https://img.shields.io/badge/Fabric-0.92.11-blue)
![License](https://img.shields.io/badge/License-LGPL--3.0-lightgrey)

---

## 简介

**Ocelot Sign** 是云北城建生态系统的重大扩展模组，专注于道路交通指引。它收录了中国内地标准道路交通标志、公共场所信息符号、可自由定制的自定义标志方块，以及与之配套的支撑立柱，帮助你在游戏内搭建真实、美观的城市道路指路系统。

## 功能特性

- **多平台支持**：基于 Architectury API，同一套代码同时支持 Fabric 与 Forge。
- **中国内地标准道路交通标志**：蓝、绿、黄、白、棕、橙六种底色，每种底色提供「九宫格 + 横排 + 竖排 + 小型」等十余种分区，可自由拼装成大型指路牌。
- **墙面道路标志**：禁令、警告、限速、限高、限宽、限重、让行、停车、道路编号（高速/国道/省道/县道）、里程桩号、景区标志等单块墙面标志。
- **微型墙面标志**：六色各 19 种微型标志，适用于小型场景。
- **支撑立柱**：四侧、三侧、横向、直立四类共 20 余种立柱形态，与标志牌配套使用。
- **自定义标志编辑器**：继承 YunbeiUC 的自定义标志方块，提供「图案与字体」图形化编辑器，支持：
  - 道路交通标志图案分类（警告、指示、方向、禁令、指路、旅游区等，按颜色分组）；
  - 公共场所标识分类（交通枢纽、票务安检、行李服务、公共设施、餐饮购物、无障碍通达等，黑/白/黄三色）；
  - 内置六套交通专用字体（交通标志字体 A/B/C、黑体、宋体、MiSans SemiBold）；
  - 调色板、颜色选择器、网格渲染等编辑辅助。
- **资源包深度自定义**：通过 `custom_patterns.json`、`custom_fonts.json` 与 `ui_definitions/*.json` 可向编辑器追加自定义图案、字体乃至整个 UI 分类。
- **三个创意标签**：「道路标志（带立柱）」「墙面标志」「立柱及配件」。

## 依赖要求

| 依赖 | 说明 |
| --- | --- |
| Minecraft | **1.20.1**（Java 17+） |
| Architectury API | **>= 9.2.14**（Fabric 端声明 >= 9.1.10） |
| YunbeiUC | 本模组的前置模组，提供自定义标志方块与编辑器的基础能力，必须一并安装 |
| Fabric 专属 | Fabric Loader >= 0.19.3、Fabric API 0.92.11+ |
| Forge 专属 | Forge 1.20.1-47.4.10（47.x） |

## 安装方法

1. 安装对应的加载器（Fabric / Forge）与 Minecraft 1.20.1；
2. 将 **Architectury API** 与 **YunbeiUC 前置模组** 放入 `mods` 文件夹；
3. 将本模组的构建产物（Fabric 或 Forge 版本 jar）放入 `mods` 文件夹；
4. 启动游戏，在创造模式物品栏中即可找到三个新的物品标签。

> 注意：Fabric 版与 Forge 版 jar 不能混用，请按实际加载器选用对应构建产物。

## 构建

本项目使用 Gradle（Loom 1.11-SNAPSHOT）构建，需要 JDK 17。

```bash
# 构建全部平台产物
./gradlew build

# 仅构建某平台
./gradlew :fabric:build
./gradlew :forge:build
```

构建产物位于各模块的 `build/libs` 目录下：

- `fabric/build/libs/ocelotsignyunbei-fabric-*.jar`
- `forge/build/libs/ocelotsignyunbei-forge-*.jar`

> 说明：编译依赖 `libs/yunbeiuc-common-*.jar` 为本地前置 jar，请确认其存在后再执行构建。

## 开发环境

```
.
├── common/   # 共享代码：方块、物品、方块实体、渲染、编辑器 UI、注册
├── fabric/   # Fabric 平台入口与客户端初始化
└── forge/    # Forge 平台入口与客户端初始化
```

- 映射方式：Yarn mappings `1.20.1+build.1`
- 共享核心入口：`com.beigu.ocelotsignyunbei.OcelotSignYunbei`
- 相关 API：`dev.architectury.registry.registries.DeferredRegister`

## 许可证

本项目以 [LGPL-3.0](LICENSE) 许可证发布。

内置字体与纹理分别遵循其各自的授权（详见 `assets/ocelotsignyunbei/font/` 下的许可证文件）。

## 作者与致谢

- **Beigu**、**Yomi_307**、**Ocelot Creeper Cola**

本模组基于云北城建（YunbeiUC）生态系统构建，感谢 YunbeiUC 提供的自定义标志基础框架。

## 链接

- 主页：<https://bgsdt.github.io/>
- 源代码：<https://github.com/BGSDT/ocelotsignyunbei>
- 问题反馈：<https://github.com/BGSDT/ocelotsignyunbei/issues>
