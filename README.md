# Meowkotoba（喵言叶）

Meowkotoba 是一个 Kotlin Multiplatform 学习语言应用的工程骨架，目标平台包括 Android、Web 和 Ktor 服务端。

## 模块地图

    meowkotoba/
    ├── shared/core-model    DTO、事件 Schema、枚举和跨端纯数据类
    ├── shared/core-domain   SRS 调度、统计聚合和业务规则
    ├── shared/core-data     Repository 接口和远端 API 抽象
    ├── shared/core-sync     outbox、同步批次和冲突合并
    ├── androidApp           Compose Android 应用（需要本机 Android SDK）
    ├── webApp               Kobweb Compose HTML 应用
    └── server               Ktor API、服务、Repository 边界和 Flyway 迁移

依赖方向保持单向：UI → core-data → core-domain → core-model；同步能力只通过抽象接口依赖数据层。

## 本地验证

当前环境没有 Android SDK，因此默认构建验证共享模块、Web 和服务端：

    gradle build

安装 Android SDK 后，可显式加入 Android 模块：

    gradle -PincludeAndroid :androidApp:assembleDebug

启动 PostgreSQL：

    docker compose up -d postgres

服务端默认端口为 8080，数据库连接配置见 server/src/main/resources/application.conf。

## 代码规范

代码遵循项目外部提供的 CODE_STYLE_GUIDE.md：文件头说明职责，按职责分区，单行单职责，控制行宽，注释解释意图和跨模块关系。
