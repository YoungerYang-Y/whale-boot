# whale-boot

> mono-repo底座项目，统一的构建入口

## 目标与原则

- 集中版本管理
- 可复用的公共模块
- 自动化治理
- 统一的安全策略
- 统一的测试策略
- 无侵入式的日志、监控、链路追踪
- 完整的文档

## 核心版本

- Java: 21
- Spring Boot: 3.5.5
- Spring Cloud: 2023.0.6
- Spring Cloud Alibaba: 2023.0.3.3

## 目录结构

```text

whale-boot/
 ├── whale-parent/          # 父pom，依赖版本管理、插件管理
 ├── whale-dependencies/    # BOM依赖管理
 ├── whale-common/          # 公共工具类 & 基础配置
 │     ├── common-core           # 核心工具（日志、异常、API响应体等）
 │     ├── common-db             # 数据库通用配置（MyBatis/JPA、多数据源）
 │     ├── common-redis          # Redis封装
 │     ├── common-mq             # 消息中间件封装
 │     └── common-security       # 安全认证封装
 ├── whale-starters/        # 自定义starter（方便扩展）
 │     ├── logging-spring-boot-starter
 │     ├── security-spring-boot-starter
 │     ├── redis-spring-boot-starter
 │     └── ...
 ├── whale-gateway/         # 网关服务
 ├── whale-auth/            # 认证/授权服务（SSO、OAuth2）
 ├── whale-monitor/         # 监控、链路追踪
 ├── whale-samples/         # 示例项目（演示如何快速使用底座）
 └── docs/                       # 使用文档、最佳实践



```

## boot版本管理

基于`flatten-maven-plugin`由`revision`统一控制`whale-boot`版本号。

## TODO

- [ ] 通过CI/CD实现自动化版本构建、测试、版本升级、发布
- [ ] 集成swagger
- [ ] 集成nacos
- [ ] 集成druid
- [ ] 基于auto service实现mybatis plus的代码生成
