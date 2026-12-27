# 业务异常封装（对应《Java进阶学习笔记》8. 业务异常封装）

## 原文讲了什么

- 业务异常统一继承 `RuntimeException`（非受检），这样在 Service 中可以随时抛出，不需要在方法签名上声明。
- 文档的 `BusinessException`：`private Integer code;` + 构造方法 `BusinessException(Integer code, String message)`：`super(message); this.code = code;`，另有 getter/setter。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E08-1 | 构造方法调用 `super(message)` 并把 `code` 保存下来 | `core/exception/BusinessException.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch08-business-exception     # 或：mvn -pl ch08-business-exception test
```

初始状态：3 个测试中 2 个通过（继承关系 + setter），1 个未通过。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. `code` 字段已经声明好了，但 starter 里故意赋了 `null`。
1. 把 `this.code = null;` 改成 `this.code = code;`，并在方法第一行加 `super(message);`。
1. `getMessage()` 读取的是父类 `Throwable` 里的 message，所以必须 `super(message)` 才能拿到。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch08-business-exception` 的失败信息逐条排查。
