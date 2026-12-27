# AOP（对应《Java进阶学习笔记》10. AOP）

## 原文讲了什么

- 面向切面编程：`JoinPoint`（连接点，可拿到目标对象、方法参数等）、`target`（方法所属对象，如某个 Service）。
- 文档 `LogAspect`：`@Aspect` + `@Component` + `@Order(2)`；切点 `execution(public * com.study.service.*.*(..))`；`@Before`、`@After`、`@Around`（可改参数/返回值，调用 `proceed()`）、`@AfterThrowing(throwing = "ex")`。
- 用 `TraceRecorder` 代替文档里的 `System.out.println`，方便断言执行顺序。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E10-1 | `before` 加 `@Before` 切 service 包，记录 `before` | `aspect/LogAspect.java` |
| E10-2 | `after` 加 `@After`，记录 `after` | `aspect/LogAspect.java` |
| E10-3 | `around` 加 `@Around`，`proceed()` 前后记录 `around-before` / `around-after` 并返回结果 | `aspect/LogAspect.java` |
| E10-4 | `afterThrowing` 加 `@AfterThrowing(..., throwing = "ex")`，记录 `throwing:` + 异常消息 | `aspect/LogAspect.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch10-aop     # 或：mvn -pl ch10-aop test
```

初始状态：4 个测试中 2 个通过（切点范围、注解元数据），2 个未通过。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. 切点字符串可以抽成常量复用，避免四处拼错：`execution(public * com.practice.adv.ch10.service.*.*(..))`。
1. `@Around` 的返回值就是最终调用结果；如果不返回 `proceed()` 的结果，`work("tom")` 会拿到 null。
1. `@After` 类似 finally，异常时也会执行；`@Around` 里如果不 catch，异常会继续往上抛，`around-after` 不会记录。
1. `@AfterThrowing` 第二个参数名要恰好对应 `throwing = "ex"`。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch10-aop` 的失败信息逐条排查。
