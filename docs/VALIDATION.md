# 免费版验证记录

日期：2026-12-24。环境：Windows、JDK 17、Gradle 8.10.2、Android Gradle Plugin 8.8.2、SDK 35。

| 检查 | 最终结果 |
|---|---|
| `:app:testAstestDebugUnitTest` | 15 项通过：原有 10 项、免费版新增 5 项；0 失败、0 跳过 |
| `:app:assembleAstestDebug` | `4.0.8-free-astest` 测试 APK 构建成功 |
| 发布扫描工具测试 | 3 项通过 |
| APK 定义类检查 | 18 个 DEX、19,209 个类；未发现旧购买页面及微信/支付宝支付 SDK 类 |
| APK 收费帮助检查 | 0 项旧收费帮助资源 |
| 原组件清单对照 | 121 个非收费 Activity 全部保留；仅删除 12 个收费 Activity 和 1 个支付注册 Receiver，新增免费版说明页 |
| 凭证与源码发布扫描 | 见 `PUBLICATION_SCAN.json` |
| Wrapper | 与官方 8.10.2 校验值一致 |

构建复用了 D 盘既有 SDK、JDK、Gradle 及开发缓存。源码保留在 D 盘任务目录，Java 编译输出通过 `jizhangBuildRoot` 定向到 D 盘 ASCII 路径，避免 Windows 测试进程的中文类路径问题。

```sh
gradle --offline --no-daemon --max-workers 4 \
  -PjizhangBuildRoot=LOCAL_ASCII_BUILD_DIRECTORY \
  :app:testAstestDebugUnitTest :app:assembleAstestDebug
node --test tools/scan-publication.test.mjs
node tools/check-free-apk.mjs PATH_TO_APK
```

新增测试覆盖：免费版说明页在无购买配置下启动、购买/SDK/旧 H5 适配类不存在、微信/支付宝识别配置保留、备份数据库复制字节一致、核心业务页面仍在清单中注册。既有测试继续覆盖布局、短信、OCR、事件分发和自动识别等行为。

最终组件按明确名单删除，组件对照见 `COMPONENT_AUDIT.json`；成品检查见 `FREE_APK_AUDIT.json`。

没有安装到真实设备，没有验证全部账务、备份恢复、语音、云盘或 AI 服务，也没有构建正式签名发行版。测试 APK 不包含在源码包内。发布前仍需完成第三方来源和授权复核。

测试 APK SHA-256：`45f86f400499d60c902f0b58b04b12acfb31806d0a07badffc0cda0a806ec2e5`。源码打包阶段只恢复未改文件的原始换行格式并添加修改说明注释，不改变已验证的程序行为。