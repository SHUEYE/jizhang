# 参与贡献

欢迎提交 Issue、主题作品与 Pull Request！提交前请先阅读 [README.md](README.md) 与 [发布状态](docs/RELEASE_READINESS.md)。

## 分支与提交规范

- **`main`**：保持随时可编译、可发布的稳定分支（建议在 GitHub 开启分支保护，要求通过 CI 后合并）。
- **功能/修复分支**：从 `main` 切出，命名如 `feat/xxx`、`fix/xxx`、`docs/xxx`、`theme/xxx`。
- **Commit 信息**：建议采用简洁前缀，例如：
  - `feat: 新增xxx功能`
  - `fix: 修复xxx闪退`
  - `ui: 调整xxx样式`
  - `docs: 更新说明文档`
  - `chore: 升级依赖或调整CI`

## 协作分工建议（多人维护）

为减少旧反编译短包名目录的合并冲突，建议按边界分工：

1. **主题与视觉**：优先在 `tools/theme-studio/` 制作 `.jztheme` / `.jzcomponent`，完全不碰 Java 业务代码，零冲突。
2. **业务模块**：尽量按目录认领（`main` / `detail` / `account` / `chart` / `setting/auto` / `setting/backup`），新增功能优先放独立新类，减少直接大改旧短包名文件。
3. **数据与账务核心**：涉及 `entity/`、`c3/h.java`、备份恢复的改动，务必附带单元测试与人工核对记录。

## 提交前本地检查

```bash
# 1. Android 单元测试与 Debug 编译
./gradlew :app:testAstestDebugUnitTest :app:assembleAstestDebug

# 2. 发布安全扫描（确保无私钥、密码、本机路径泄漏）
node --test tools/scan-publication.test.mjs
node tools/scan-publication.mjs

# 3. 主题工坊测试（如修改了 tools/theme-studio）
node tools/theme-studio/tests/cli.cjs

# 4. 免费版 APK 合规核对（发版时）
node tools/check-free-apk.mjs <PATH_TO_APK>
```

## 隐私与版权要求

- 提交 Issue、PR 或测试样例时，**必须使用虚构数据**，严禁包含真实账单、短信全文、账号、keystore、签名口令或 API Key。
- 涉及第三方代码时，保留原有版权、来源、许可证和修改说明；不要把无法确认来源的反编译实现当作原创提交。
- 原创贡献以本项目 [MIT License](LICENSE) 提交，第三方材料保留原有条款。
