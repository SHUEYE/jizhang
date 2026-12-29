# 工程结构

界面采用 Android 原生 XML、Activity、Fragment、ViewModel、LiveData 和 ViewBinding；数据库采用 ObjectBox。工程没有整体改写，保留了原有包结构，以减少未经验证的行为变化。

一笔账单以 `DetailEntity` 为中心，关联账本、分类、账户、商家、标签、角色、图片及位置。转账涉及两个账户，退款、报销、币种折算具有额外状态，不能只改单个金额字段。

自动记账路径为：无障碍支付页或短信 → 本地解析/映射 → 结果校验与去重 → 草稿、弹窗或后续录入。OCR 使用无障碍截图与 ML Kit 中文识别，并提供本地优先、AI 优先等分支。

发布版默认没有旧规则服务配置。短信解析器在该配置缺失时跳过旧规则加载，继续使用工程已有的本地银行交易兜底解析；没有解密、恢复或重新分发额外规则内容。

Manifest 注册的 `com.google.android.accessibility.selecttospeak.SelectToSpeakService` 关联本工程的自动服务实现。这个历史命名需要单独核对来源，不能仅凭包名判断它来自 Google 官方。

`c3`、`x9`、`j8`、`da` 等短包名仍有跨模块逻辑。`com` 目录也混合了业务、SDK、控件和还原适配类；不要在没有引用和行为验证时批量改名或删除。
