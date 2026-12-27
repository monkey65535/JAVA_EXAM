# 事件（对应《Java进阶学习笔记》16. 事件）

## 原文讲了什么

- 事件是观察者模式的实现：核心业务完成后发布事件，用监听器去做额外的事情。
- 三步：① 创建事件对象（如 `OrderSmsEvent`，一个普通 POJO）；② 创建监听器（`@EventListener`，或更强的 `@TransactionalEventListener`）；③ 业务方法注入 `ApplicationEventPublisher` 并 `publishEvent(...)`。
- `@TransactionalEventListener` 默认 `phase = AFTER_COMMIT`；四个阶段：`BEFORE_COMMIT`（提交前，出错会跟着回滚）、`AFTER_COMMIT`（提交后）、`AFTER_ROLLBACK`（回滚后）、`AFTER_COMPLETION`（提交或回滚都会触发）。
- 文档 `OrderService.create()` 加了 `@Transactional`，因为 `@TransactionalEventListener` 需要事务。
- Spring 6.2 细节：`AFTER_COMMIT` 与 `AFTER_COMPLETION` 都在 `afterCompletion` 回调里执行，两者先后取决于同步器注册顺序；测试只强校验 `BEFORE_COMMIT` 最先生效，其余断言「是否触发」。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E16-1 | `handleOrderSmsEvent` 加 `@EventListener`，记录 `plain:订单号` | `listener/OrderEventListener.java` |
| E16-2 | `beforeCommit` 加 `@TransactionalEventListener(phase = BEFORE_COMMIT)`，记录 `before-commit:订单号` | `listener/OrderEventListener.java` |
| E16-3 | `afterCommit` 加 `@TransactionalEventListener(phase = AFTER_COMMIT)`，记录 `after-commit:订单号` | `listener/OrderEventListener.java` |
| E16-4 | `afterRollback` 加 `@TransactionalEventListener(phase = AFTER_ROLLBACK)`，记录 `after-rollback:订单号` | `listener/OrderEventListener.java` |
| E16-5 | `afterCompletion` 加 `@TransactionalEventListener(phase = AFTER_COMPLETION)`，记录 `after-completion:订单号` | `listener/OrderEventListener.java` |
| E16-6 | `OrderService` 用 `@Resource` 注入 `ApplicationEventPublisher`，在 `create` 中 `publishEvent(new OrderSmsEvent(orderId))` | `service/OrderService.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch16-event     # 或：mvn -pl ch16-event test
```

初始状态：3 个测试全部未通过。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. `@EventListener` 的 import 是 `org.springframework.context.event.EventListener`；事务监听器用 `org.springframework.transaction.event.TransactionalEventListener` 与 `TransactionPhase`。
1. 在 `create()` 中，事件应该在 `if (fail) throw ...` **之前**发布，这样回滚测试才能收到事件并验证只触发 AFTER_ROLLBACK / AFTER_COMPLETION。
1. 没有事务时直接 `publisher.publishEvent(...)`：普通 `@EventListener` 会收到，`@TransactionalEventListener` 不会（除非 `fallbackExecution = true`）。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch16-event` 的失败信息逐条排查。
