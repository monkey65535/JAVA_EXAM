# 异步（对应《Java进阶学习笔记》14. 异步）

## 原文讲了什么

- Spring Boot 开启异步：启动类加 `@EnableAsync`，方法上加 `@Async`，由默认线程池（`task-` 开头的线程）执行。
- 文档原话：「SpringBoot 提供的线程池用法，个人不推荐使用，直接使用线程池更灵活」。
- 文档示例 `OrderService.create()` 里用 `this.sendSms()` / `this.sendEmail()` 调用同类的 `@Async` 方法——**这是无效的**，因为 `this` 不是代理对象，`@Async` 不生效；原因在 19 章动态代理详细讲。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E14-1 | 在 `Application` 上加 `@EnableAsync` | `Application.java` |
| E14-2 | 给 `sendEmailAsync()` 加 `@Async` | `service/AsyncOrderService.java` |
| E14-3 | 给 `sendSmsAsync()` 加 `@Async` | `service/AsyncOrderService.java` |
| E14-4 | 给 `private sendSms()` 加 `@Async`，并保持 `create()` 通过 `this.sendSms()` 调用它 | `service/AsyncOrderService.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch14-async     # 或：mvn -pl ch14-async test
```

初始状态：5 个测试中 1 个通过（`this` 调用仍在原线程，这是预期现象），4 个未通过。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. 要 import `org.springframework.scheduling.annotation.EnableAsync` 与 `org.springframework.scheduling.annotation.Async`。
1. 外部调用 `service.sendEmailAsync()` 走代理对象，所以线程名应变成 `task-...`，与测试线程不同。
1. E14-4 调用后 `getSmsThread()` 应该等于调用线程名：private 方法本来就没法被代理重写，加上 `this.` 调用更是直接绕过代理。
1. 示例里用 `CompletableFuture.completedFuture(...)` 是为了测试好拿结果；真实业务里 `@Async` 方法返回 void 也可以。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch14-async` 的失败信息逐条排查。
