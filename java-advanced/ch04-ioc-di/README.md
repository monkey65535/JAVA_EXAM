# IoC & DI（对应《Java进阶学习笔记》4. IoC & DI）

## 原文讲了什么

- IoC（控制反转）与 DI（依赖注入）：对象不再自己 `new` 依赖，而是由容器创建并注入；`controller -> service -> mapper` 的创建方向反了过来。
- 文档列出的 4 种注入方式：字段上的 `@Resource` / `@Autowired`；setter 方法上的 `@Resource` / `@Autowired`；构造方法参数；`@Bean` 工厂方法参数。
- `@Resource` 默认按名称，`@Autowired` 默认按类型；单构造方法可以省略注解。
- 文档用 `@Resource private TestService testService;` 说明「只声明依赖，没有 new，但 Spring 会自动注入」。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E04-1 | `FieldController.testService` 加 `@Resource` | `web/FieldController.java` |
| E04-2 | `SetterController.setTestService` 加 `@Autowired`（或 `@Resource`） | `web/SetterController.java` |
| E04-3 | `ConstructorController` 构造方法增加 `TestService` 参数并赋值 | `web/ConstructorController.java` |
| E04-4 | `ServiceConfig.orderService` 加 `@Bean` 与 `TestService` 参数，返回 `new OrderService(testService)` | `config/ServiceConfig.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch04-ioc-di     # 或：mvn -pl ch04-ioc-di test
```

初始状态：5 个测试中 1 个通过（`new` 出来的对象没有依赖注入的对照测试），4 个未通过。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. 字段注入时 `@Resource` 直接写在字段上即可，不需要 setter。
1. setter 注入必须把注解写在 setter 方法上，Spring 才会调用它。
1. 构造方法注入是官方推荐的不可变写法：`private final TestService testService;`。
1. `@Bean` 方法的参数由容器自动注入；`/field`、`/setter`、`/constructor` 都应返回 `service-hello`。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch04-ioc-di` 的失败信息逐条排查。
