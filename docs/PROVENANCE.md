# 来源与本次整理

基线为用户提供的 `记账_AndroidStudio源码工程_v4.0.8-release-v15.zip`。原作者已确认业务代码、名称、图标及帮助文档的原创或公开发布授权，并选择 MIT。源码带有大量 JADX 标记，不能假定是未经修改的历史原始仓库；修改历史和还原前工程没有随包提供。

本次保留已有来源和还原标记，移除随包签名、本机 SDK 配置及明文签名口令；将识别出的旧集成参数改为本地属性，并提供空白示例。旧业务服务地址改为不可解析的示例域名默认值。免费版进一步移除了购买、订单、支付回调和支付 SDK，并把混在收费目录中的备份任务单独提取，详见 FREE_EDITION.md。

另新增 README、MIT 许可证、忽略规则、格式配置、贡献说明、安全说明、发布扫描工具与测试、第三方清单和构建说明。源码修改清单见 `PUBLICATION_CHANGES.json`，不包含原参数值。

原工程没有提供完整第三方 NOTICE 和许可证文本。Maven 依赖元数据、可辨认的第三方源码、短包名来源和原生库是不同证据层级：声明了某个 Maven 依赖，不能证明同包名还原源码与该版本完全一致，也不能自动给它授予 MIT 许可。

MIT 标准条款来源：[Open Source Initiative](https://opensource.org/license/mit)。第三方 Apache 代码的再分发要求参见 [Apache License 2.0 第 4 条](https://www.apache.org/licenses/LICENSE-2.0)。

Gradle Wrapper JAR 已与 [Gradle 官方校验表](https://gradle.org/release-checksums/) 中 8.10.2 的 SHA-256 核对一致；发行包也固定该表提供的校验值。Android 中硬编码密钥的风险说明参见 [Android Developers](https://developer.android.com/privacy-and-security/risks/hardcoded-cryptographic-secrets)。
