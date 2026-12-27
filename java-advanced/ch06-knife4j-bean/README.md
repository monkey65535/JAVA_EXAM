# 集成 knife4j 接口文档 & Bean 注解（对应《Java进阶学习笔记》6. 集成knife4j接口文档&Bean注解）

## 原文讲了什么

- 引入 knife4j 依赖（文档版本 4.5.0，排除旧的 `springdoc-openapi-starter-webmvc-ui`，再单独引入 2.8.13，并处理 commons-lang3 版本）。
- `@Configuration`：标记配置类，Spring 会读取其中的 `@Bean` 工厂方法，并把返回对象加入 IoC 容器。
- `@Bean`：标记工厂方法；方法参数会被自动注入；配合 `@Configuration` 默认生成 CGLIB 代理，保证多次调用得到同一个单例。
- 文档的 `Knife4jConfig` 用 `@Bean` 注册 `OpenAPI`：title `Study项目接口文档`、version `1.0.0`、description `提供...系统接口`，供 `/v3/api-docs` 与 `/doc.html` 展示。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E06-1 | `Knife4jConfig` 加 `@Configuration` | `config/Knife4jConfig.java` |
| E06-2 | `customOpenAPI()` 加 `@Bean`，返回文档同款 title / version / description 的 `OpenAPI` | `config/Knife4jConfig.java` |
| E06-3 | `AppConfig.banner` 加 `@Bean` 与 `GreetingService` 参数，返回 `new Banner(greetingService)` | `config/AppConfig.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch06-knife4j-bean     # 或：mvn -pl ch06-knife4j-bean test
```

初始状态：4 个测试全部未通过。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. `Info` 类是 `io.swagger.v3.oas.models.info.Info`。
1. `/v3/api-docs` 返回的 JSON 里 `$.info.title` 应该是 `Study项目接口文档`。
1. 验证 `@Configuration` 代理增强：对 `Knife4jConfig` 调用两次 `customOpenAPI()`，`assertSame` 会通过。
1. `@Bean` 的 `Banner` 方法参数不要自己 `new GreetingService()`，交给 Spring 注入。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch06-knife4j-bean` 的失败信息逐条排查。
