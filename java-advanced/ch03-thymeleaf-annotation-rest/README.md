# Thymeleaf & 注解 & 接口定义（对应《Java进阶学习笔记》3. Thymeleaf&注解&接口定义）

## 原文讲了什么

- 集成 Thymeleaf：引入 `spring-boot-starter-thymeleaf`；`@Controller` 返回视图名 `index`，通过 `Model` 传 `message`，`templates/index.html` 用 `th:text="${message}"` 渲染。
- Java 注解与元注解：`@Target`（适用范围）、`@Retention`（SOURCE / CLASS / RUNTIME）、`@Documented`、`@Inherited`；运行时可通过反射读取注解。
- RESTful 接口定义：同一路径 `/test2/hello` 分别用 `@GetMapping`、`@PostMapping`、`@PutMapping`、`@PatchMapping`、`@DeleteMapping` 表示 获取 / 新增 / 全量替换 / 局部替换 / 删除。
- 参数接收：`@RequestParam`（query / 表单）、`@PathVariable`（路径占位）、`@RequestBody`（JSON 请求体）、`MultipartFile`（文件上传）、`HttpServletRequest` / `HttpServletResponse`（原生读写）。

## 本章练习

| 编号 | 要做的事 | 文件 |
| --- | --- | --- |
| E03-1 | `@ApiMethod` 补 `@Target(METHOD)`、`@Retention(RUNTIME)`、`@Documented` | `annotation/ApiMethod.java` |
| E03-2 | `PageController` 加 `@Controller`，映射 `GET /index`，model 放 `message="dynamic message"`，返回视图 `index` | `web/PageController.java` |
| E03-3 | `templates/index.html` 用 `th:text="${message}"` 渲染 message | `resources/templates/index.html` |
| E03-4 | `TestController2` 加 `@RestController` + `@RequestMapping("/test2")`，五个方法分别映射 GET/POST/PUT/PATCH/DELETE `/hello` 并返回对应中文 | `web/TestController2.java` |
| E03-5-1 | `GET /test/hello1?arg=1`：`@RequestParam(name="arg")` 绑定参数，返回 `hello1:1` | `web/ParamController.java` |
| E03-5-2 | `GET /test/hello2/1`：`@PathVariable` 绑定 `{id}`，返回 `hello2:1` | `web/ParamController.java` |
| E03-5-3 | `POST /test/hello3` JSON 请求体：`@RequestBody Map`，返回 `hello3:tom:18` | `web/ParamController.java` |
| E03-5-4 | `POST /test/hello4` multipart 文件：`@RequestParam("file") MultipartFile`，返回 `hello4:文件名:字节数` | `web/ParamController.java` |
| E03-5-5 | `POST /test/hello5`：通过 `HttpServletResponse` 设置 `text/plain;charset=UTF-8` 并写出 `hello5` | `web/ParamController.java` |
| E03-5-6 | `GET /test/hello6?name=tom` + 请求头 `auth: abc`：用 `HttpServletRequest` 读取，返回 `hello6:abc:tom` | `web/ParamController.java` |

## 运行自测

```bash
cd java-practice/java-advanced
./run-tests.sh ch03-thymeleaf-annotation-rest     # 或：mvn -pl ch03-thymeleaf-annotation-rest test
```

初始状态：15 个测试全部未通过（注解、Thymeleaf 视图/渲染、REST 5 个方法、参数绑定 6 个）。全部改完后应为 `Tests run: ... Failures: 0, Errors: 0`。

## 提示

1. 自定义注解默认保留策略是 CLASS，运行期反射读不到，所以 `@Retention(RetentionPolicy.RUNTIME)` 是关键。
1. `@Controller` + 返回 `"index"` 才会走视图解析；`@RestController` 会把返回值直接写进响应体。
1. `@RequestParam` 不写 `name` 时按参数名绑定；本题参数名叫 `argument` 而 query 叫 `arg`，所以必须写 `name = "arg"`。
1. `POST /test/hello3` 的 `Map` 里 `age` 会被 Jackson 解析成整数 18。
1. `HttpServletResponse` 写出前先 `setContentType`，再 `getOutputStream().write(...)`。

做完这一章，把结果发我批改；也可以对照 `./run-tests.sh ch03-thymeleaf-annotation-rest` 的失败信息逐条排查。
