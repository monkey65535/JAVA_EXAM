# Java 进阶练习包（Spring Boot 3 · 逐章对照版）

按 space0 语雀笔记 **《Java 进阶学习笔记》**（22 篇：1. 学习大纲 + 2~22 章）逐章做的配套练习，
与 `java-practice/` 下的 MySQL、Java 基础题库放在一起，但**每一章一个独立的 Maven 模块文件夹**。

- 每章 = 一个独立模块（`ch02` ~ `ch22`），有独立的 `pom.xml`、`README.md`、起步代码和 `src/test` 自测；
- 每章的练习点都用 `// TODO E10-1` 这样的编号标在代码里，测试断言信息里也带同一个编号；
- 初始状态故意留空 / 留错，直接跑测试会失败（信息会告诉你缺什么）；改完对应 TODO 后自测通过；
- 交付物里**不含参考答案**（只保留测试作为验收标准）。

---

## 1. 目录与题量

```
java-practice/
├── README.md                 ← 总说明（基础 + 进阶两套大纲）
├── mysql/                    ← 《Java基础学习笔记·3. mysql数据库》
├── java-basics/              ← 《Java基础学习笔记·4. java基础》
└── java-advanced/            ← 本目录：《Java进阶学习笔记》2~22 章，21 个模块
    ├── README.md             ← 本文件
    ├── pom.xml               ← 父工程：spring-boot-starter-parent 3.5.16 / Java 17
    ├── run-tests.sh          ← Git Bash：自动找 JDK 17+，跑全部或单章
    ├── run-tests.bat         ← Windows cmd / PowerShell 一键脚本
    ├── ch02-springboot-setup/
    │   ├── README.md         ← 本章原文要点 + 练习清单 + 提示
    │   ├── pom.xml
    │   └── src/main/java/com/practice/adv/ch02/...  +  src/test/java/...
    ├── ch03-thymeleaf-annotation-rest/
    ├── ch04-ioc-di/
    ├── ch05-bean-factory/
    ├── ch06-knife4j-bean/
    ├── ch07-api-response/
    ├── ch08-business-exception/
    ├── ch09-global-exception/
    ├── ch10-aop/
    ├── ch11-filter/
    ├── ch12-interceptor/
    ├── ch13-filter-interceptor-aop/
    ├── ch14-async/
    ├── ch15-transaction/
    ├── ch16-event/
    ├── ch17-config-split/
    ├── ch18-config-properties/
    ├── ch19-cglib-proxy/
    ├── ch20-bean-enhance/
    ├── ch21-logging/
    └── ch22-mybatis-plus/
```

| 部分 | 覆盖范围 | 练习题 | 自测 |
| --- | --- | --- | --- |
| Java 进阶 | 文档 2~22 章（共 21 章） | **E02-1 ~ E22-5**，覆盖每章正文出现的关键代码 | **21 个模块、97 个 JUnit 测试**；初始 19 通过 / 78 未通过（其中 3 个以 error 报告）；参考解 97 通过 / 0 未通过 |

各章测试数（初始通过数 → 全部通过后的结果）：

| 章节 | 测试数 | 初始通过 | 章节 | 测试数 | 初始通过 |
| --- | --- | --- | --- | --- | --- |
| 02 搭建 SpringBoot | 4 | 0 | 12 拦截器 | 3 | 1 |
| 03 Thymeleaf/注解/接口 | 15 | 0 | 13 过滤器/拦截器/AOP 对比 | 1 | 0 |
| 04 IoC & DI | 5 | 1 | 14 异步 | 5 | 1 |
| 05 IoC 容器与 Bean 工厂 | 5 | 1 | 15 事务 | 4 | 1 |
| 06 knife4j & Bean 注解 | 4 | 0 | 16 事件 | 3 | 0 |
| 07 接口响应对象 | 8 | 2 | 17 配置文件拆分 | 2 | 1 |
| 08 业务异常封装 | 3 | 2 | 18 配置类 | 4 | 0 |
| 09 全局异常处理 | 4 | 2 | 19 CGLIB 动态代理 | 4 | 1 |
| 10 AOP | 4 | 2 | 20 Spring Bean 增强 | 6 | 1 |
| 11 过滤器 | 2 | 1 | 21 日志处理 | 2 | 0 |
|  |  |  | 22 集成 MyBatis Plus | 9 | 2 |

---

## 2. 环境要求（重要）

| 项 | 情况 | 说明 |
| --- | --- | --- |
| JDK | **需要 JDK 17 或更高**（Spring Boot 3.x 最低要求，文档也强调至少 JDK 17） | 本机默认 `java` 是 JDK 1.8；`run-tests.sh` / `run-tests.bat` 会**自动探测** IDEA 2026.1.1 自带的 JBR 25（`C:\Program Files\JetBrains\IntelliJ IDEA 2026.1.1\jbr`），已实测可编译、可运行全部测试 |
| Maven | 本机已有 **Maven 3.9.8** | 首次跑会下载 Spring Boot 3.5.16 等依赖（约 1~2 分钟，之后走本地缓存 `~/.m2`） |
| IDEA | 2026.1.1 | 打开 `java-practice/java-advanced` 文件夹，Project SDK 选 17+（或 IDEA 自带 25），Maven 项目自动加载 |
| MySQL | 本机未安装 | **不影响**：ch15 / ch16 用 H2 + `JdbcTemplate` 演示真实事务，ch22 用 H2（MySQL 兼容模式）跑真实的 MyBatis Plus；其它章节不需要数据库 |
| 联网 | 首次需要 | 下载 Maven 依赖；之后可离线运行 |

> 为什么单独建 `java-advanced` 多模块工程？文档的进阶内容是 Spring Boot 项目，每个模块都必须是一个能独立启动测试的 Maven 工程；
> 如果只用一个模块，前一章没改对会让后面所有章都跑不起来。按章拆模块后，`./run-tests.sh 10` 只跑 ch10，互不干扰。

---

## 3. 运行方式

```bash
cd java-practice/java-advanced

# 跑全部 21 章（-fae：某章失败也继续跑完其它章，最后看总表）
./run-tests.sh

# 只跑某一章（章节号 / ch 前缀 / 完整目录名都可以）
./run-tests.sh 10
./run-tests.sh ch12
./run-tests.sh ch22-mybatis-plus

# Windows cmd / PowerShell
run-tests.bat
run-tests.bat 10

# 或在 IDEA 里：打开 ch10-aop/src/test/java/.../Ch10AopTest.java，点测试方法旁的 ▶
```

也可以只跑某章里的一个测试类：

```bash
mvn -pl ch10-aop test -Dtest=Ch10AopTest
```

**怎么看结果**：每个失败的测试都会打印 `E10-1: ...` 开头的断言信息（说明缺什么），
Maven 最后有 `Tests run: N, Failures: X, Errors: Y`；全部正确时 `Failures: 0, Errors: 0`。
初始状态的 3 个 error 不是环境问题（ch02 因为启动类还没加 `@SpringBootApplication`，ch09 因为异常还没被 `@ExceptionHandler` 接管）。

---

## 4. 逐章对照总表（文档 → 练习）

| 章节 | 文档原文要点 / 代码 | 对应练习 | 文件（`src/main/java/com/practice/adv/...`） |
| --- | --- | --- | --- |
| 2. 搭建SpringBoot | Maven 基础工程、`spring-boot-starter-parent` 3.5.16、`spring-boot-starter-web`、`application.yml` 端口、启动类、`TestController` `/test/hello` → `hello` | E02-1 ~ E02-4 | `ch02/Application.java`、`TestController.java`、`resources/application.yml` |
| 3. Thymeleaf&注解&接口定义 | Thymeleaf 依赖 + `PageController` + `templates/index.html`；元注解 `@Target/@Retention/@Documented/@Inherited` + `ApiMethod` + 反射读取；REST 五种 Method；`@RequestParam/@PathVariable/@RequestBody/MultipartFile/HttpServletResponse/HttpServletRequest` | E03-1 ~ E03-5-6 | `ch03/annotation/ApiMethod.java`、`DemoApi.java`；`ch03/web/PageController.java`、`TestController2.java`、`ParamController.java`；`templates/index.html` |
| 4. IoC & DI | `@Resource private TestService`；字段 / setter / 构造 / `@Bean` 方法参数 4 种注入；`controller -> service -> mapper` 反转 | E04-1 ~ E04-4 | `ch04/web/FieldController.java`、`SetterController.java`、`ConstructorController.java`；`config/ServiceConfig.java` |
| 5. IoC容器与Bean工厂 | `BeanFactory` 雏形：`ConcurrentHashMap` 实例池 + 类信息、`getBean` 查池/反射创建/递归注入单例 | E05-1 ~ E05-4 | `ch05/mini/MiniBeanFactory.java`（+ `TestService`、`TestController`） |
| 6. 集成knife4j接口文档&Bean注解 | knife4j 4.5.0 + springdoc 2.8.13 依赖；`@Configuration` + `@Bean OpenAPI`（title/version/description）；`@Bean` 方法参数注入 | E06-1 ~ E06-3 | `ch06/config/Knife4jConfig.java`、`AppConfig.java` |
| 7. 接口响应对象封装 | `ApiResponse<T>` 的 `code/message/data` 与 6 个静态工厂 `success(...)` / `failed(...)`；`@Schema` | E07-1 ~ E07-6 | `ch07/core/model/ApiResponse.java` |
| 8. 业务异常封装 | `BusinessException extends RuntimeException`，`(Integer code, String message)`：`super(message)` + 保存 code | E08-1 | `ch08/core/exception/BusinessException.java` |
| 9. 全局异常处理 | `ApiResponse.response`（fastjson + content-type）；`@RestControllerAdvice` + `@ExceptionHandler(BusinessException)` / `@ExceptionHandler(Throwable)`；springdoc 兼容 | E09-1 ~ E09-3 | `ch09/core/model/ApiResponse.java`、`core/exception/GlobalExceptionAdvice.java` |
| 10. AOP | `@Aspect + @Component + @Order(2)`；切点 `execution(public * ...service.*.*(..))`；`@Before/@After/@Around/@AfterThrowing`；`JoinPoint`/`ProceedingJoinPoint` | E10-1 ~ E10-4 | `ch10/aspect/LogAspect.java` |
| 11. 过滤器 | `AuthFilter implements Filter`：`@Order(1)`、读 `x-user-token`、为空写回 `failed(401,"未登录")` 不放行 | E11-1 | `ch11/filter/AuthFilter.java` |
| 12. 拦截器 | `TraceInterceptor implements HandlerInterceptor`：`preHandle` 读 `HandlerMethod` 上的 `@ApiMethod`、`postHandle`、`afterCompletion`；`WebMvcConfigurer` 注册 / 排除 / order | E12-1 ~ E12-4 | `ch12/interceptor/TraceInterceptor.java`、`config/TraceInterceptorConfig.java` |
| 13. 过滤器&拦截器&AOP对比 | 三者位置图（Filter 最外层 → DispatcherServlet → Interceptor → Controller → AOP 切 Service）；各自适用场景 | E13-1 ~ E13-4 | `ch13/filter/OrderFilter.java`、`interceptor/OrderInterceptor.java`、`config/OrderWebConfig.java`、`aspect/OrderAspect.java` |
| 14. 异步 | `@EnableAsync` + `@Async`；`this.sendSms()` 自调用导致 `@Async` 失效（文档注释「无效，讲动态代理时再讲」） | E14-1 ~ E14-4 | `ch14/Application.java`、`service/AsyncOrderService.java` |
| 15. 事务 | `@Transactional`：两次 insert 中间抛 `RuntimeException` 全部回滚（文档示例 `systemDictMapper.insert` + `systemDictDataMapper.insert`，本模块换 H2 + JdbcTemplate） | E15-1 | `ch15/service/DictService.java` |
| 16. 事件 | 事件对象 `OrderSmsEvent`；`@EventListener`；`@TransactionalEventListener` 四阶段 `BEFORE_COMMIT / AFTER_COMMIT / AFTER_ROLLBACK / AFTER_COMPLETION`；`ApplicationEventPublisher.publishEvent` | E16-1 ~ E16-6 | `ch16/listener/OrderEventListener.java`、`service/OrderService.java` |
| 17. 配置文件拆分 | `application-config/datasource/oss/security/session.yml` + 主配置 `spring.config.import` | E17-1 | `ch17/resources/application.yml`（5 个拆分文件已写好） |
| 18. 配置类 | `@Configuration + @ConfigurationProperties(prefix)`；`AppProperties`（id/mode/env/version/superAdminRole/localFileDirectory）、`SmsProperties`；`@Value("${app.id}")` | E18-1 ~ E18-3 | `ch18/config/AppProperties.java`、`SmsProperties.java`、`web/ConfigValueController.java` |
| 19. CGLIB动态代理 | CGLIB 代理逻辑：`Enhancer` 继承目标类 / 重写方法；JDK 接口代理；代理失效（this 自调用、private、final、static） | E19-1 ~ E19-2 | `ch19/proxy/CglibProxyFactory.java`、`JdkProxyFactory.java` |
| 20. Spring Bean增强 | 作用域（singleton / prototype）；`ApplicationContextAware`；`@PostConstruct`；`BeanPostProcessor` 初始化前后；`@Value`；`@Scope` | E20-1 ~ E20-5 | `ch20/bean/PrototypeBean.java`、`ContextAwareService.java`、`LifecycleBean.java`、`ValueBean.java`、`processor/TraceBeanPostProcessor.java` |
| 21. 日志处理 | logback 的 appender/root/level；`logback-spring.xml`；`<springProperty>` 读取 `logging.root.level` / `logging.appender`；`development` 控制台 + `production` `SizeAndTimeBasedRollingPolicy`（30 天 / 20MB） | E21-1 ~ E21-4 | `ch21/resources/logback-spring.xml`（注释里给了完整结构提示） |
| 22. 集成MyBatis Plus | `@MapperScan`、`BaseMapper<T>`、`@TableName/@TableId/@TableField(fill)`、`MetaObjectHandler` 自动填充、`QueryWrapper.lambda()`（`like/eq/orderByDesc`）、分页拦截器、`@Select` 自定义 SQL | E22-1 ~ E22-5 | `ch22/entity/SystemDict.java`、`handler/CommonMetaObjectHandler.java`、`config/MybatisPlusConfig.java`、`service/SystemDictService.java`、`dao/SystemDictDataMapper.java` |

每章更细的“原文讲了什么 → 每个 TODO 要做什么 → 提示”都在对应目录的 `README.md` 里。

---

## 5. 与文档的本地适配说明

1. **JDK**：本机默认 1.8，但 Spring Boot 3.5.16 要求 17+；脚本会自动用 IDEA 自带的 JBR 25。
2. **数据库**：本机没装 MySQL，不能直接照搬文档的 Druid + MySQL 配置：
   - ch15（事务）用 `spring-boot-starter-jdbc` + H2 + `JdbcTemplate`，事务管理器、回滚行为都是真实的；
   - ch16（事件）用 H2 内存库提供事务环境（`@TransactionalEventListener` 需要事务）；
   - ch22（MyBatis Plus）用 H2 的 `MODE=MySQL` 模式，实体、Mapper、`MetaObjectHandler`、分页拦截器、`QueryWrapper` 与文档完全一致；换真实 MySQL 只需改 `spring.datasource` 与 `DbType.MYSQL`。
3. **Lombok**：文档配置类用了 `@Data` 等 Lombok；练习里改写成显式的 getter/setter，避免 JDK 25 下注解处理器兼容问题，语义一致。
4. **依赖版本**：按文档：Spring Boot 3.5.16、knife4j 4.5.0（排除默认 UI）、springdoc 2.8.13、fastjson 1.2.83、MyBatis Plus 3.5.14 + `mybatis-plus-jsqlparser` 3.5.14；commons-lang3 用 3.18.0。`ch19` 没有引入第三方 cglib，直接用 Spring 重打包在 `spring-core` 里的 `org.springframework.cglib.proxy.*`。
5. **测试工具**：文档里用 `System.out.println` 观察 AOP / 拦截器 / 事件，练习里换成注入 `TraceRecorder` / `OrderRecorder` 记录事件字符串，这样可以写断言、也能看执行顺序。
6. **Spring 6.2 的事件顺序**：实测 `@TransactionalEventListener` 的 `AFTER_COMMIT` 与 `AFTER_COMPLETION` 都在 `afterCompletion` 回调里执行，两者先后取决于同步器注册顺序；所以 ch16 测试只强校验「`BEFORE_COMMIT` 最先、每个阶段是否触发」，不强制 `after-commit` 与 `after-completion` 的先后。
7. **文档中缺少代码的章节**：第 19 章正文只给代理逻辑，没有完整代码；练习按正文 1~4 步补了 `CglibProxyFactory` / `JdkProxyFactory` 的最小实现题，测试在 `Ch19ProxyTest`。

---

## 6. 建议学习计划（每天 60~90 分钟，约 3 周；时间充裕可按章放慢）

| 阶段 | 章节 | 做什么 | 当天检验（Checkpoint） |
| --- | --- | --- | --- |
| 第 1 周 Day 1 | ch02 + ch03 | E02-1~4、E03-1~3 | 能解释 `@SpringBootApplication` 做了什么、Thymeleaf 为什么返回 `"index"`；`/test/hello`、`/index` 自测通过 |
| Day 2 | ch03（续） | E03-4、E03-5-1~6 | 5 种 HTTP Method 映射会写；`@RequestParam / @PathVariable / @RequestBody / MultipartFile / response / request` 都能接参数 |
| Day 3 | ch04 + ch05 | E04-1~4、E05-1~4 | 能说清 4 种注入方式；能脱稿讲 `MiniBeanFactory` 的单例池 + 递归注入 |
| Day 4 | ch06 + ch07 | E06-1~3、E07-1~6 | 能解释 `@Configuration` 为什么是代理对象、`@Bean` 参数注入；6 个静态工厂能默写 |
| Day 5 | ch08 + ch09 | E08-1、E09-1~3 | 能画出 `BusinessException → RuntimeException → Throwable`；能解释 `@RestControllerAdvice` 在 `doDispatch` 的 `try/catch` 里怎么被匹配 |
| Day 6 | ch10 | E10-1~4 | 能解释 `@Before / @After / @Around / @AfterThrowing` 顺序与 `proceed()`；切点表达式会写 |
| Day 7 | 复盘 | 重跑 ch02~ch10；口述对比 | 能说出 IoC/DI/Bean 工厂关系、接口文档与统一响应的关系 |

| 阶段 | 章节 | 做什么 | 当天检验（Checkpoint） |
| --- | --- | --- | --- |
| 第 2 周 Day 8 | ch11 + ch12 | E11-1、E12-1~4 | 能说清 Filter 与 Interceptor 的位置差异、动手实现 token 拦截与注解读取 |
| Day 9 | ch13 | E13-1~4 | 能默写 9 步执行顺序，并说出三者的适用场景（对照文档图） |
| Day 10 | ch14 + ch15 | E14-1~4、E15-1 | 能解释 `this.sendSms()` 为什么异步失效；能解释事务回滚发生在哪一层 |
| Day 11 | ch16 + ch17 | E16-1~6、E17-1 | 能说清四个事务阶段；能独立拆分配置并用 `spring.config.import` 引入 |
| Day 12 | ch18 | E18-1~3 | 能说清 `@ConfigurationProperties` 的松散绑定；会写 `@Value` |
| Day 13 | ch19 + ch20 | E19-1~2、E20-1~5 | 能画 CGLIB/JDK 代理；能列出 4 种代理失效场景；能说清 Bean 生命周期、作用域、BeanPostProcessor |
| Day 14 | 复盘 | 重跑 ch11~ch20 | 能脱稿讲「Filter → Interceptor → AOP」、动态代理与异步/事务的关系 |

| 阶段 | 章节 | 做什么 | 当天检验（Checkpoint） |
| --- | --- | --- | --- |
| 第 3 周 Day 15 | ch21 + ch22 | E21-1~4、E22-1~3 | 能说清 logback 三要素；能配置 MyBatis Plus 自动填充 + 分页插件 |
| Day 16 | ch22（续） | E22-4、E22-5 | 能用 `QueryWrapper.lambda()` 写条件查询/分页；能用 `@Select` 写简单 SQL |
| Day 17 | 全量复盘 | `./run-tests.sh` 全绿；重做错题 | `Tests run: 97, Failures: 0, Errors: 0` |
| Day 18~21 | 对照文档回看 + 口述 | 每章 README 的“原文讲了什么”用自己的话复述；把项目换成真实 MySQL 试跑 ch22 | 能独立把 `java-advanced` 中的练习挪到一个完整 Spring Boot 项目里 |

---

## 7. 做题规则

1. **只改 `src/main` 下的 TODO 文件**；`src/test` 是验收标准，不要改测试（也不要把测试删掉）。
2. 每个 TODO 都带编号（如 `E10-3`），测试失败信息里也有同一编号；顺着编号找就行。
3. 先自己写，再看对应章节 README 的「提示」；卡住时把「报错 + 你的思路」发我，我给下一步方向，不直接贴答案。
4. 每章做完把 `./run-tests.sh <章号>` 的输出发我批改；同一章的错误可以汇总一次问。
5. 初始状态有少量测试会直接通过（如 getter/setter、切点范围、单例对照等），它们是对照/已实现部分，不用管；最终目标是你负责的章节全部 `Failures: 0, Errors: 0`。
6. 若你把某章的类改坏了导致编译失败，其他章仍可单独运行（`./run-tests.sh 12`）；修好后再跑全量。

---

## 8. 进度打卡

- [ ] ch02 搭建 SpringBoot（E02-1 ~ E02-4）
- [ ] ch03 Thymeleaf & 注解 & 接口定义（E03-1 ~ E03-5-6）
- [ ] ch04 IoC & DI（E04-1 ~ E04-4）
- [ ] ch05 IoC 容器与 Bean 工厂（E05-1 ~ E05-4）
- [ ] ch06 knife4j 接口文档 & Bean 注解（E06-1 ~ E06-3）
- [ ] ch07 接口响应对象封装（E07-1 ~ E07-6）
- [ ] ch08 业务异常封装（E08-1）
- [ ] ch09 全局异常处理（E09-1 ~ E09-3）
- [ ] ch10 AOP（E10-1 ~ E10-4）
- [ ] ch11 过滤器（E11-1）
- [ ] ch12 拦截器（E12-1 ~ E12-4）
- [ ] ch13 过滤器 & 拦截器 & AOP 对比（E13-1 ~ E13-4）
- [ ] ch14 异步（E14-1 ~ E14-4）
- [ ] ch15 事务（E15-1）
- [ ] ch16 事件（E16-1 ~ E16-6）
- [ ] ch17 配置文件拆分（E17-1）
- [ ] ch18 配置类（E18-1 ~ E18-3）
- [ ] ch19 CGLIB 动态代理（E19-1 ~ E19-2）
- [ ] ch20 Spring Bean 增强（E20-1 ~ E20-5）
- [ ] ch21 日志处理（E21-1 ~ E21-4）
- [ ] ch22 集成 MyBatis Plus（E22-1 ~ E22-5）
- [ ] `./run-tests.sh` 全绿：`Tests run: 97, Failures: 0, Errors: 0`
