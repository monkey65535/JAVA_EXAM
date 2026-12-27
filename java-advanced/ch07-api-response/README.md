# 接口响应对象封装（对应《Java进阶学习笔记》7. 接口响应对象封装）

## 原文讲了什么

- 统一响应对象 `ApiResponse<T>`：`code`（响应码）、`message`（消息）、`data`（泛型数据）。
- 文档给出的全部静态工厂：`success(code, message, data)`、`success(data)`（200/成功）、`success()`（data 为 null）；`failed(code, message)`、`failed(message)`（500）、`failed()`（500/系统错误）。
- 类与字段带 `@Schema` 注解，供 knife4j/springdoc 生成接口文档。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E07-1 | `success(code, message, data)`：三个字段按参数赋值后返回 | `core/model/ApiResponse.java` |
| E07-2 | `success(data)` 等价于 `success(200, "成功", data)` | `core/model/ApiResponse.java` |
| E07-3 | `success()` 等价于 `success(null)` | `core/model/ApiResponse.java` |
| E07-4 | `failed(code, message)`：code / message 赋值，data 保持 null | `core/model/ApiResponse.java` |
| E07-5 | `failed(message)` 等价于 `failed(500, message)` | `core/model/ApiResponse.java` |
| E07-6 | `failed()` 等价于 `failed(500, "系统错误")` | `core/model/ApiResponse.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch07-api-response     # 或：mvn -pl ch07-api-response test
```

初始状态：8 个测试中 2 个通过（getter/setter、`@Schema` 注解检查），6 个未通过。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. 让 `success(data)` 调用 `success(200, "成功", data)`，让 `failed(message)` 调用 `failed(500, message)`，代码最短。
1. 注意 `failed` 不要给 `data` 赋任何值；测试断言 `getData()` 为 null。
1. 泛型方法签名 `<T> ApiResponse<T>` 已经给出，返回 `new ApiResponse<>()` 即可。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch07-api-response` 的失败信息逐条排查。
