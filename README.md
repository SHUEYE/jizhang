# 记账（Ledger）· 开源免费版

[![Android CI](../../actions/workflows/android-ci.yml/badge.svg)](../../actions/workflows/android-ci.yml)
![Version](https://img.shields.io/badge/version-1.0.0-blue)
![Android](https://img.shields.io/badge/Android-6.0%2B%20(API%2023--35)-3DDC84)
![License](https://img.shields.io/badge/license-MIT-green)

一款专注本地数据隐私与高自由度自定义的 Android 个人记账应用：支持多账本、账户资产、收支明细、预算统计、周期记账、自动记账（无障碍 / 短信 / 截屏 OCR / 可选 AI 解析）、主题工坊以及本地 / 坚果云 / WebDAV 备份与账单导入导出。

> **开源状态说明**：本仓库当前版本为 **`1.0.0`**（`versionCode = 4125`，应用 ID `com.amouter.ledger`），已完整移除应用内购买、订单、支付回调、支付 SDK 及付费页面，软件不售卖会员、不提供充值或订阅入口。
> 源码基线来自一份经还原与持续重构的工程，仍保留部分历史短包名代码；原创部分采用 MIT 协议，第三方组件与原生库核查状态见 [发布状态](docs/RELEASE_READINESS.md) 与 [第三方声明](THIRD_PARTY_NOTICES.md)。

---

## 核心特性

- **多账本与完整记账**：支出、收入、转账、借贷、报销、多币种、预算与周期记账。
- **主题与模块化首页（Theme Studio 0.3）**：
  - 内置 **留白 / 方格 / 序列** 三套主题，支持 `.jztheme` 主题文件导入与预览。
  - 首页与账户模块独立可配（标题、字段、布局、圆角、间距、统计组件等）；支持半透明悬浮胶囊底栏、常规底栏与顶部导航自由切换。
  - 随仓库附带可视化与 CLI 制作工具：[tools/theme-studio](tools/theme-studio/README.md)。
- **自动记账与智能识别**：
  - 支持无障碍识别、短信识别、Android 11+ 截屏 OCR 及可选自定义大模型 API 解析。
  - 识别弹窗提供顶部与底部各两种样式，保留完整保存、草稿与核对流程。
- **本地优先与自由备份**：
  - 账务数据全部保存在本机；支持本地 `.lch` 备份、坚果云及通用 WebDAV，以及 `.xls` 账单导入导出。

详细版本变更见 [CHANGELOG.md](CHANGELOG.md) 与 [README_UI.md](README_UI.md)。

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
