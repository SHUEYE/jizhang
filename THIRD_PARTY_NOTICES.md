# 第三方组件说明

根目录 LICENSE 覆盖本项目有权授权的原创部分。第三方源码、生成代码、字体、Web 资源、Gradle Wrapper 和原生二进制保留各自许可证，不能仅因处于本仓库就认定为 MIT。

- `docs/dependencies.csv`：直接声明的 Maven 坐标及本机缓存 POM 中的许可证元数据。空项表示未取得信息，不表示没有限制。
- `docs/third-party-source-inventory.csv`：可辨认的第三方或待确认包路径及文件数量。目录归类用于审查，不能作为法律归属认定。
- `docs/native-libraries.csv`：随包原生库路径、大小与 SHA-256。
- `docs/gradle-LICENSE`、`docs/gradle-NOTICE`：来自所用 Gradle 发行包的许可资料（若发行包提供）。

这些清单不是完整 NOTICE。发布前还需要核对实际来源、修改情况、传递依赖及各组件要求携带的版权和许可证文本。当前尚未完成这些工作，见 `docs/RELEASE_READINESS.md`。
