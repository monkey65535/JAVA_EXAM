# 全局异常处理（对应《Java进阶学习笔记》9. 全局异常处理）

## 原文讲了什么

- 文档解释：DispatcherServlet 的 `doDispatch` 内部本身就是 `try/catch`，捕获后去匹配注册的异常处理器；`@RestControllerAdvice` + `@ExceptionHandler` 就是把自己的处理器注册进去。
- `ApiResponse.response(HttpServletResponse, ApiResponse<?>)`：设置 `content-type: application/json;charset=UTF-8`，用 fastjson `JSON.toJSONString(...)` 序列化后写入输出流。
- `GlobalExceptionAdvice`：`@ExceptionHandler(BusinessException.class)` 返回 `failed(e.getCode(), e.getMessage())`；`@ExceptionHandler(Throwable.class)` 兜底返回 `failed("未知错误")`。
- 文档提醒 knife4j / springdoc 版本冲突会导致全局异常捕获异常，本模块直接使用 springdoc 2.8.13（`pom.xml` 已配好）。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E09-1 | 实现 `ApiResponse.response`：UTF-8 + content-type + fastjson 序列化写出 | `core/model/ApiResponse.java` |
| E09-2 | `handleBusinessException` 加 `@ExceptionHandler(BusinessException.class)` 并写回 `failed(e.getCode(), e.getMessage())` | `core/exception/GlobalExceptionAdvice.java` |
| E09-3 | `handleThrowable` 加 `@ExceptionHandler(Throwable.class)` 并写回 `failed("未知错误")` | `core/exception/GlobalExceptionAdvice.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch09-global-exception     # 或：mvn -pl ch09-global-exception test
```

初始状态：4 个测试中 2 个通过（正常接口、接口文档），2 个未通过（未处理的异常以 error 形式报告）。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. `ApiResponse.response` 里 catch 住 `IOException` 打堆栈即可（参考文档）。
1. `@ExceptionHandler` 的 import 是 `org.springframework.web.bind.annotation.ExceptionHandler`。
1. 业务异常要单独处理，不能让它落到 `Throwable` 兜底，否则 code 会丢。
1. 测试断言异常响应的 HTTP 状态仍是 200、`content-type` 含 `application/json`、`$.code` 为 40001 / 500。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch09-global-exception` 的失败信息逐条排查。
