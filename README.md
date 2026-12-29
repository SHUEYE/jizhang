# 记账（Ledger）· 本地化高自由度开源记账

[![Android CI](../../actions/workflows/android-ci.yml/badge.svg)](../../actions/workflows/android-ci.yml)
![Version](https://img.shields.io/badge/version-1.0.0-blue)
![Android](https://img.shields.io/badge/Android-6.0%2B%20(API%2023--35)-3DDC84)
![License](https://img.shields.io/badge/license-MIT-green)

一款**主打纯本地化隐私与高度可自定义主题**的 Android 开源个人记账应用。无需登录账号、所有账务数据完全保存在本机；同时内置可视化主题工坊，让你像搭积木一样自由定制首页、账户、统计与导航样式。

![记账 · 原生 UI 实际截屏（留白 / 方格 / 序列）](docs/ui-design/screenshots-preview.jpg)

> **版本与协议说明**：当前版本 **`1.0.0`**（`versionCode = 4125`，应用 ID `com.amouter.ledger`）。原创部分采用 MIT 协议，第三方组件核查状态见 [发布状态](docs/RELEASE_READINESS.md) 与 [第三方声明](THIRD_PARTY_NOTICES.md)。

---

## 核心特性

### 1. 纯本地化，数据完全归你所有
- **离线即用**：无需注册账号、无需联网即可完整使用，所有账务数据默认仅存于本机数据库。
- **自主备份与迁移**：支持本机 `.lch` 完整备份、坚果云及通用 WebDAV 同步，以及 `.xls` / `.csv` 账单导入导出。

### 2. 高度可自定义主题与模块化界面（Theme Studio 0.3）
- **三套原生风格一键切换**：内置 **留白**、**方格**、**序列** 三套精致主题，支持 `.jztheme` 主题包导入、预览、收藏与管理。
- **模块自由编排**：首页与账户模块独立可配（标题、字段与顺序、布局、底色、字号、圆角、边框与间距），统计提供七类可配置组件并可自由放入首页。
- **导航样式随心选**：支持半透明悬浮胶囊底栏、常规底栏与顶部导航栏自由切换。
- **配套主题制作工具**：随仓库附带纯本地可视化工具与 CLI（[tools/theme-studio](tools/theme-studio/README.md)），零门槛创作并分享自己的 `.jztheme` 主题。

### 3. 完整记账与本地自动识别
- **全场景账务**：多账本、多币种、支出 / 收入 / 转账 / 借贷 / 报销、预算执行、周期记账与多维统计图表。
- **本地自动记账**：支持无障碍识别、短信识别与 Android 11+ 离线截屏 OCR，顶部/底部各提供两种识别卡片样式；也支持按需接入你自己的大模型 API 辅助解析。

详细版本变更见 [CHANGELOG.md](CHANGELOG.md) 与 [README_UI.md](README_UI.md)。

---

## 🎨 自定义 UI 主题制作教程

仓库内已自带完整的 **记账主题工坊 0.3**（[`tools/theme-studio/`](tools/theme-studio/)），不需要写代码也能快速做出自己的专属 UI：

1. **打开工具**：下载仓库（或从右侧 Releases 下载 `theme tool.zip`），直接用浏览器双击打开 [`tools/theme-studio/主题制作工具.html`](tools/theme-studio/%E4%B8%BB%E9%A2%98%E5%88%B6%E4%BD%9C%E5%B7%A5%E5%85%B7.html)。
2. **可视化编辑**：选择「留白 / 方格 / 序列」任意底板，调整配色、底栏样式，直接点击预览图编排首页与账户模块（支持增删字段、切换列表/卡片/表格、调整圆角与字号）。
3. **导出并导入 App**：导出 `.jztheme` 文件传到手机，在 App「主题管理」顶部点击导入，即可预览并一键切换使用。

👉 完整图文与进阶 CLI 教程请查看 **[《自定义 UI 主题制作教程》](docs/THEME_GUIDE.md)**。

---

## 开发环境与快速构建

- **工具链**：Android Gradle Plugin `8.8.2` · Gradle `8.10.2` · JDK `17` · Android SDK Platform `35`
- **系统兼容**：最低 `minSdk 23`（Android 6.0），目标 `targetSdk 35`（Android 15），原生库架构 `arm64-v8a`（截屏 OCR 需 Android 11+）

### 1. 配置本机环境

在 Android Studio 中打开根目录，或复制 `local.properties.example` 为 `local.properties` 并填写 Android SDK 路径（已加入 `.gitignore`，不会入库）。

### 2. 运行测试与编译 Debug 包

```bash
# Linux / macOS（若从 ZIP 解压，先执行 chmod +x gradlew）
./gradlew :app:testAstestDebugUnitTest :app:assembleAstestDebug

# Windows PowerShell
.\gradlew.bat :app:testAstestDebugUnitTest :app:assembleAstestDebug
```

> **Windows 中文路径提示**：若所在目录包含中文且测试进程加载编译类异常，可附加 `-PjizhangBuildRoot=D:/AndroidBuild/jizhang` 将构建产物定向到纯 ASCII 路径。

### 3. 正式版签名配置

复制 `private.properties.example` 为 `private.properties`（不入库），填写四个 `release.*` 字段后即可构建正式签名包：

```bash
./gradlew :app:assembleOrigRelease
```

未配置签名时，Release 产物将保持未签名状态。**切勿将 keystore 文件、签名口令或 API Key 提交到仓库。**

### 4. 发布前静态扫描与成品检查

```bash
node --test tools/scan-publication.test.mjs
node tools/scan-publication.mjs
node tools/check-free-apk.mjs <PATH_TO_APK>
```

---

## 变体与旧数据迁移

- `orig` 变体：正式包名 `com.amouter.ledger`
- `astest` 变体：测试包名 `com.amouter.ledger.astest`（可与正式版共存）
- **从旧包名 `com.cxincx.jz` 迁移**：在旧应用中导出完整 `.lch` 备份，再于本应用「数据备份与恢复 → 恢复数据 → 从本地恢复」导入即可（恢复会替换当前数据，核对无误后再处理旧应用）。

---

## 目录结构

| 路径 | 说明 |
|---|---|
| `app/src/main/java/com/cxincx/jz/main` | 首页、导航与预算 |
| `app/src/main/java/com/cxincx/jz/detail` | 收支明细、日历与搜索 |
| `app/src/main/java/com/cxincx/jz/account` | 账户与资产管理 |
| `app/src/main/java/com/cxincx/jz/book` | 多账本管理 |
| `app/src/main/java/com/cxincx/jz/chart` | 统计与多维图表 |
| `app/src/main/java/com/cxincx/jz/core/db` | ObjectBox 数据库初始化与查询辅助（原 `c3`） |
| `app/src/main/java/com/cxincx/jz/core/state` | 全局配置与账本状态（原 `x9`） |
| `app/src/main/java/com/cxincx/jz/core/event` | EventBus 事件定义（原 `p4`） |
| `app/src/main/java/com/cxincx/jz/core/util` | 主题色与通用工具（原 `q2`） |
| `app/src/main/java/com/cxincx/jz/setting/auto` | 自动记账、无障碍（`accessibility`）与账单解析（`billparser` / `parser`） |
| `app/src/main/java/com/cxincx/jz/setting/backup` | 本地、坚果云与 WebDAV 备份后端（`backend`） |
| `app/src/main/java/com/cxincx/jz/setting/export` | 账单导入导出 |
| `tools/theme-studio` | 主题工坊 0.3（可视化编辑器、CLI、Schema 与测试） |
| `docs/` | 架构说明、来源审计、验证记录与发布清单 |
| `.github/workflows/` | GitHub Actions 自动测试与 Tag 自动发版流水线 |

更多技术文档见 [架构说明](docs/ARCHITECTURE.md)、[来源与整理](docs/PROVENANCE.md)、[免费版清理范围](docs/FREE_EDITION.md) 与 [验证记录](docs/VALIDATION.md)。

---

## 数据与隐私说明

- 账务数据默认仅存储于本机，不强制联网或注册账号。
- 云盘恢复遵循“整体替换当前数据”语义，不适合多人并发写入同一账本。
- 自动记账涉及无障碍、短信、悬浮窗等可选权限；开启自定义 AI 解析时，应用仅会向你自行配置的接口发送待识别文本及必要分类/账户上下文。

---

## 参与贡献与许可证

- 贡献流程与代码规范见 [CONTRIBUTING.md](CONTRIBUTING.md)
- 安全漏洞上报见 [SECURITY.md](SECURITY.md)
- 原创内容使用 [MIT License](LICENSE)，第三方代码与依赖保留各自原有条款，详见 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)。
