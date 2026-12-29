# 更新日志（Changelog）

本文件记录项目的重要版本变更，版本号遵循语义化版本规范（`主版本.次版本.修订号`），Android `versionCode` 独立递增。

## [1.0.0] - 2026-12-29 (`versionCode: 4125`)

### 新增
- 启用独立正式应用 ID `com.amouter.ledger`，展示版本从 `1.0.0` 起步。
- 新增 **主题工坊 0.3**（`tools/theme-studio`）：支持首页与账户模块独立编辑（标题、字段与顺序、开关排序、布局、底色、字号、圆角、边框和间距），统计新增七类可配置组件并可放入首页。
- 内置 **留白 / 方格 / 序列** 三套主题及 `.jztheme` 主题文件导入，卡片统一提供收藏、使用、删除操作并保留预览。
- 底部导航新增 **半透明悬浮胶囊** 样式（圆角选中态与中间记账按钮），常规底栏与顶部导航继续保留可选。
- 自动记账弹窗新增顶部和底部各两种具名样式，可独立选择。
- 新增 GitHub Actions CI（自动扫描、单测与 Debug 构建）与 Tag 自动发布流水线。

### 变更与移除
- 移除应用内购买、订单、支付回调、支付 SDK 及收费页面，成为纯粹的免费开源版。
- 移除阿里云盘备份，保留本地 `.lch`、坚果云与通用 WebDAV 备份。
- 移除闭源商业原生库 `libBugly_Native.so` 与 `libumeng-spy.so`，并断开 Bugly/友盟运行时初始化与遥测上报（网络与设备辅助改由纯 Android 原生 `DeviceUtil` 实现）。
- 完成首批 7 个核心高频短包语义化重构（`c3`→`core.db`、`x9`→`core.state`、`p4`→`core.event`、`q2`→`core.util`、`g4`→`setting.backup.backend`、`a4`→`setting.auto.billparser`、`b4`→`setting.auto.accessibility`），并将代码命名空间与标识由 `xxjz` 统一清理为 `jz`。
- 关于页精简为仅展示本地更新说明。
