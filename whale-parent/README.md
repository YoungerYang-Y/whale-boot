# whale-parent

> 父pom，依赖版本管理、插件管理
> - 作为除 dependencies 外所有业务模块的父项目
> - 只负责约束 build plugin、dependencyManagement
> - 不直接写具体依赖

## Plugin版本说明

| Plugin                   | Version | 用途                         |
|--------------------------|---------|----------------------------|
| spring-boot-maven-plugin | 3.5.5   | 支持 Spring Boot 项目的打包、运行和部署 |
| maven-compiler-plugin    | 3.11.0  | 编译                         |
| maven-surefire-plugin    | 3.2.5   | 单元测试                       |
| maven-clean-plugin       | 3.3.2   | 项目清理                       |
| maven-jar-plugin         | 3.4.2   | 打包成 JAR 文件                 |
