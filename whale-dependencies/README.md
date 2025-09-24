# whale-dependencies

> 统一依赖版本管理，提供给外部项目使用
> - 专门用于声明依赖版本
> - 不参与 build，不被直接继承

## 外部依赖列表

| 依赖名称                              | 描述                      | 版本         |
|-----------------------------------|-------------------------|------------|
| spring-boot-dependencies          | Spring Boot 依赖          | 3.3.13     |
| spring-cloud-dependencies         | Spring Cloud 依赖         | 2023.0.6   |
| spring-cloud-alibaba-dependencies | Spring Cloud Alibaba 依赖 | 2023.0.3.3 |
| mybatis-plus-spring-boot3-starter | Mybatis-Plus 依赖         | 3.5.14     |
| javapoet                          | 用于自动生成代码                | 1.13.0     |

## 内部依赖列表

| 模块名称                         | 描述         |
|------------------------------|------------|
| whale-boot-starter-nacos     | 集成Nacos 配置 |
| whale-boot-starter-auto-curd | 自动生成CURD   |

## 版本兼容参考

- [Spring Boot 与 Spring Cloud 兼容性](https://spring.io/projects/spring-cloud#overview): 查看Release Train
- [Spring Cloud Alibaba 兼容性](https://github.com/alibaba/spring-cloud-alibaba/wiki/%E7%89%88%E6%9C%AC%E8%AF%B4%E6%98%8E):
  查看版本兼容性
- [Mybatis-Plus 与 Spring Boot 3 兼容性](https://baomidou.com/getting-started/#spring-boot3)