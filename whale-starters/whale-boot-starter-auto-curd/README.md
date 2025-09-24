# whale-boot-starter-auto-curd

> 自动化CURD脚手架，基于Mybatis-Plus快速生成CURD代码

## Q&A

### IDEA运行时报错：java: Compilation failed: internal java compiler error

- 问题根因：IDEA的编译器与JDK版本不匹配
- 解决方案：IDEA的配置勾选: Delegate IDE build/run actions to Maven

### 启动保持：Invalid value type for attribute 'factoryBeanObjectType': java.lang.String

- 问题根源：Mybatis-Plus依赖错误，依赖的mybatis-plus-boot-starter
- 解决方案：使用正确的依赖mybatis-plus-spring-boot3-starter:Latest Version