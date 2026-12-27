# Java 学习练习包（MySQL + Java 基础 + Java 进阶 · 逐节对照版）

按你 space0 里两套语雀笔记的原文逐节/逐章做的，两套大纲放在同一个 `java-practice/` 下，按章分文件夹：
- **MySQL** 对应 [《Java 基础学习笔记 · 3. mysql数据库》](https://goldpankit.yuque.com/org-wiki-goldpankit-opypff/full-stack/tfte45giapx9c6mk)：文档里出现的表名、字段、建表示例、增删改查标注图、子查询案例、分组示例全部在题库里还原；
- **Java 基础** 对应 [《Java 基础学习笔记 · 4. java基础》](https://goldpankit.yuque.com/org-wiki-goldpankit-opypff/full-stack/goqeepce4uuhcpug)：Java-1 ~ Java-15 每节都有对应实验或自测题；
- **Java 进阶** 对应 **《Java 进阶学习笔记》**（22 篇：1. 学习大纲 + 2~22 章）：ch02 ~ ch22 **每章一个独立 Maven 模块文件夹**（Spring Boot 3.5.16 + JDK 17），21 个模块、97 个 JUnit 测试，详见 [`java-advanced/README.md`](java-advanced/README.md)；
- 节与节的先后顺序也按文档排（先表设计/增删改查，再关联/子查询/分组/事务；先语法和面向对象，再集合/异常/线程/并发/流与反射；进阶部分按文档 ch02 ~ ch22 顺序）。

---

## 1. 目录与题量

```
java-practice/
├── README.md                         ← 本文件（总览 + 对照表 + 学习计划）
├── mysql/                            ← 《Java基础学习笔记 · 3. mysql数据库》逐节题库：M1~M11，共 47 题
│   ├── README.md                     ← 每节原文讲了什么 + 每题预期结果 + 提示
│   ├── 00_init.sql                   ← library_db：11 张表（system_user 等与文档一致）
│   ├── 01_seed.sql                   ← 测试数据（可重复执行，用于重置）
│   ├── 02_exercises.sql              ← 题目 + 作答区（在这里写 SQL）
│   ├── 03_cleanup_practice.sql       ← 清理自己建的练习表（system_notice / book_review / practice_menu_func）
│   └── docker-compose.yml            ← 可选：docker compose up -d 起一个 MySQL 8
├── java-basics/                      ← 《Java基础学习笔记 · 4. java基础》逐节题库：Java-1 ~ Java-15
    ├── README.md                     ← 每章原文讲了什么 + 对应文件 + 提示 + 口述自测
    ├── run-tests.sh                  ← Git Bash 一键编译 + 运行 AllTests
    ├── run-tests.bat                 ← Windows cmd / PowerShell 一键脚本
    ├── labs/ch01-jdk-jre/            ← Java-1：Hello.java + javac/java 命令行实验说明
    └── src/com/practice/
        ├── common/                   ← Check（断言工具）、AllTests（总入口）
        ├── ch01/                     ← Java-1：J01JdkInfo（观察 java.version / java.home）
        ├── ch02/                     ← Java-2：J02DataTypes（8 种基本类型、转换、默认值）
        ├── ch03/                     ← Java-3：Log（order 包）+ J03PackageImport（package / import）
        ├── ch04/                     ← Java-4：Counter + J04ClassObject（类、实例、static、修饰符）
        ├── ch05/                     ← Java-5：Book 实体类 + J05DeepClass（构造、getter/setter、toString/equals/hashCode）
        ├── ch06/                     ← Java-6：Member、VipMember、SealedRule + J06Inheritance（extends、final）
        ├── ch07/                     ← Java-7：AbstractFineRule/DailyFineRule + J07Abstract；J07Overload；J07Annotation
        ├── ch08/                     ← Java-8：BorrowStatus、FineRule、LibraryFineRule + J08EnumInterface
        ├── ch09/                     ← Java-9：MyStack、MyQueue、MyLinkedList、MenuNode + J09DataStructures
        ├── ch10/                     ← Java-10：J10Collection、J10Map、Result + J10Generic
        ├── ch11/                     ← Java-11：J11String（Builder/Buffer）、J11Date（Date/Calendar）
        ├── ch12/                     ← Java-12：OutOfStockException、IllegalPriceException、BookStore + J12Exception
        ├── ch13/                     ← Java-13：MyThread、MyRunnable + J13Thread
        ├── ch14/                     ← Java-14：BalanceAccount + J14Concurrency（synchronized / ReentrantLock）
        └── ch15/                     ← Java-15：J15IO（字节流/字符流）、J15Reflection（反射）
└── java-advanced/                    ← 《Java进阶学习笔记》2~22 章，按章分 21 个 Maven 模块
    ├── README.md                     ← 进阶总说明（逐章对照 + 环境 + 3 周计划 + 进度打卡）
    ├── run-tests.sh / run-tests.bat  ← 自动找 JDK 17+，跑全部或单章（./run-tests.sh 10）
    ├── ch02-springboot-setup/        ← 2. 搭建SpringBoot（E02-1 ~ E02-4）
    ├── ch03-thymeleaf-annotation-rest/ ← 3. Thymeleaf&注解&接口定义（E03-1 ~ E03-5-6）
    ├── ch04-ioc-di/                  ← 4. IoC & DI（E04-1 ~ E04-4）
    ├── ch05-bean-factory/            ← 5. IoC容器与Bean工厂（E05-1 ~ E05-4）
    ├── ch06-knife4j-bean/            ← 6. 集成knife4j接口文档&Bean注解（E06-1 ~ E06-3）
    ├── ch07-api-response/            ← 7. 接口响应对象封装（E07-1 ~ E07-6）
    ├── ch08-business-exception/      ← 8. 业务异常封装（E08-1）
    ├── ch09-global-exception/        ← 9. 全局异常处理（E09-1 ~ E09-3）
    ├── ch10-aop/                     ← 10. AOP（E10-1 ~ E10-4）
    ├── ch11-filter/                  ← 11. 过滤器（E11-1）
    ├── ch12-interceptor/             ← 12. 拦截器（E12-1 ~ E12-4）
    ├── ch13-filter-interceptor-aop/  ← 13. 过滤器&拦截器&AOP对比（E13-1 ~ E13-4）
    ├── ch14-async/                   ← 14. 异步（E14-1 ~ E14-4）
    ├── ch15-transaction/             ← 15. 事务（E15-1）
    ├── ch16-event/                   ← 16. 事件（E16-1 ~ E16-6）
    ├── ch17-config-split/            ← 17. 配置文件拆分（E17-1）
    ├── ch18-config-properties/       ← 18. 配置类（E18-1 ~ E18-3）
    ├── ch19-cglib-proxy/             ← 19. CGLIB动态代理（E19-1 ~ E19-2）
    ├── ch20-bean-enhance/            ← 20. Spring Bean增强（E20-1 ~ E20-5）
    ├── ch21-logging/                 ← 21. 日志处理（E21-1 ~ E21-4）
    └── ch22-mybatis-plus/            ← 22. 集成MyBatis Plus（E22-1 ~ E22-5）
```

| 部分 | 覆盖范围 | 题量 / 自测 |
| --- | --- | --- |
| MySQL | 文档 10 个小节 + 学习大纲中的事务 | **11 个模块（M1~M11）、47 题**，其中 36 道查询/写入题有明确预期结果（查询结果已用同数据仿真核对过） |
| Java 基础 | Java-1 ~ Java-15 全部 15 节 | **1 个命令行实验 + 20 个自测入口、250 个断言用例**（参考解 250 通过 / 0 未通过；初始 71 通过 / 164 未通过） |
| Java 进阶 | 《Java进阶学习笔记》2~22 章，共 21 章 | **21 个独立 Maven 模块、E02-1 ~ E22-5、97 个 JUnit 测试**（参考解 97 通过 / 0 未通过；初始 19 通过 / 78 未通过，其中 3 个为 error） |

---

## 2. 逐节对照总表

### MySQL：文档小节 → 题目（详见 `mysql/README.md`）

| 文档小节 | 原文要点 | 题目 |
| --- | --- | --- |
| 常见字段类型 | `varchar / longtext / int / tinyint(1 当 boolean) / decimal(10,2) / date / datetime / timestamp（2038 限制）` | M1-1 类型选择、M1-2 类型改错 |
| 建表语句 | `system_user` 标注图：自增主键、NOT NULL、DEFAULT NULL、utf8mb4、utf8mb4_general_ci、COMMENT、ENGINE=InnoDB、AUTO_INCREMENT=1026 | M2-1 读句、M2-2 建 `system_notice`、M2-3 给 `book` 加 `remark` |
| 表范式及案例 | 三条范式（原子性 / 一类信息 / 主键+通用字段）；`tables.sql`+`data.sql` 导入 | M3-1 范式诊断拆表、M3-2 查 `information_schema` 验证 11 张表、M3-3 建 `book_review` |
| 一对多：菜单和菜单功能 | `system_menu` 1──N `system_menu_func`（`menu_id` 指回菜单） | M4-1 建 `practice_menu_func`（含外键）、M4-2 菜单功能列表、M4-3 没配功能的菜单、M4-4 系统管理的子菜单 |
| 多对多：用户、角色和权限 | `system_user_role`（user_id+role_id）、`system_role_permission`（role_id+permission_id） | M5-1 设计原因+唯一约束、M5-2 用户角色、M5-3 角色权限、M5-4 给 sunqi 分配角色、M5-5 拥有授权权限的用户 |
| 增删改查语句 | 标注图：INSERT 指定库/表/字段/值顺序；UPDATE … SET … WHERE（不写 WHERE 改全表）；DELETE … WHERE；SELECT … AS … LEFT JOIN … ON … WHERE … ORDER BY DESC … LIMIT 0,10 | M6-1 INSERT、M6-2 UPDATE、M6-3 DELETE、M6-4 SELECT 分页（两条）、M6-5 复现标注图多表 SELECT |
| 一、关联查询 | JOIN 语法 | M7-1 三表借阅明细、M7-2 分类图书数（LEFT JOIN 计数）、M7-3 从未借出的书、M7-4 没发过文章的用户、M7-5 zhangsan 的全部权限（多对多） |
| 二、关系运算 | `IS NULL / IS NOT NULL / IN / NOT IN / AND / OR` | M8-1 ~ M8-5 五道条件查询（含 OR 括号优先级） |
| 三、子查询 | 案例 1：`IN (SELECT ...)`；案例 2：固定值字段、`COUNT`、写进 SELECT、相关子查询动态算「发布数」 | M9-1 复现案例 1、M9-2 复现案例 2 前半、M9-3 复现相关子查询、M9-4 两层 IN、M9-5 EXISTS、M9-6 NOT IN 与 NULL 陷阱 |
| 四、分组与统计函数 | 分组字段与查询字段一致；分组后过滤用 `HAVING`；`WHERE` 在 `GROUP BY` 前；`COUNT/SUM/AVG/MIN/MAX` | M10-1 复现 HAVING 示例、M10-2 复现 WHERE 在 GROUP BY 前、M10-3 五个聚合函数、M10-4 分类统计、M10-5 COUNT(列) 与 0 次借阅、M10-6 CASE WHEN 条件统计 |
| 数据库-事务（学习大纲） | 事务 | M11-1 借书事务提交、M11-2 库存不足回滚、M11-3 ACID 概念 |

### Java 基础：章节 → 题目（详见 `java-basics/README.md`）

| 章节 | 文档要点 | 对应文件 | 自测 |
| --- | --- | --- | --- |
| Java-1 JDK&JRE&.java和.class | JDK 编译+运行、JRE 只运行；源码/字节码；IDEA、JDK17 安装 | `labs/ch01-jdk-jre/`、`ch01/J01JdkInfo.java` | 命令行 4 步实验 + 4 问 |
| Java-2 数据类型&类型转换 | 8 种基本类型、值标记 L/D/F、引号、默认值 | `ch02/J02DataTypes.java` | 11 |
| Java-3 包&import | package、基础包名、import、通配符 | `ch03/order/Log.java`、`ch03/J03PackageImport.java` | 5 |
| Java-4 类&面向对象 | 类/实例/new、四种访问修饰符 | `ch04/Counter.java`、`ch04/J04ClassObject.java` | 5 |
| Java-5 深入 class | 实体类、构造、getter/setter、hashCode、equals、toString | `ch05/Book.java`、`ch05/J05DeepClass.java` | 18 |
| Java-6 继承 | extends、protected/public 继承、final 不可继承 | `ch06/Member.java`、`VipMember.java`、`SealedRule.java`、`J06Inheritance.java` | 11 |
| Java-7 抽象&重写&重载&注解 | abstract、重写、重载、@Override、@Deprecated | `ch07/` 的 5 个文件 | 7 + 8 + 3 |
| Java-8 枚举-接口 | enum 复合常量、interface 规范 | `ch08/` 的 4 个文件 | 15 |
| Java-9 数据结构 | 数组、链表、栈、队列、树 | `ch09/` 的 5 个文件 | 40 |
| Java-10 集合 | List/Set、Map 四种实现、泛型与泛型类 | `ch10/` 的 4 个文件 | 8 + 14 + 15 |
| Java-11 字符串&日期 | StringBuilder、StringBuffer、Date、Calendar | `ch11/J11String.java`、`J11Date.java` | 17 + 14 |
| Java-12 异常处理 | 异常体系（Error / RuntimeException / 受检）、自定义异常 | `ch12/` 的 4 个文件 | 25 |
| Java-13 线程入门 | MyThread、MyRunnable | `ch13/` 的 3 个文件 | 17 |
| Java-14 并发及解决方案 | 竞态演示、synchronized、ReentrantLock | `ch14/BalanceAccount.java`、`J14Concurrency.java` | 3 |
| Java-15 流和反射 | 输入/输出流、字节流/字符流、反射与 Spring IoC | `ch15/J15IO.java`、`J15Reflection.java` | 6 + 8 |

---

## 3. 本机环境检查结果

| 项 | 检查结果 | 建议 |
| --- | --- | --- |
| JDK | 已装 **JDK 1.8**（`C:\Program Files\Java\jdk-1.8`），`java` 可用，`javac` 不在 PATH | 脚本已自动定位 jdk-1.8 的 `javac.exe` 并跑通；文档推荐 **JDK 17**，有空可以装 17 并在 IDEA 里把 Project SDK 换成 17（代码兼容 8~21） |
| IDEA | 已装 **IntelliJ IDEA 2026.1.1** | 直接打开 `java-basics` 目录，运行 `AllTests` |
| MySQL | 未检测到 MySQL 服务，也没有 `mysql` 命令 | 按 `mysql/README.md` 用 Docker 起 MySQL 8，或安装 Windows 版 MySQL 8 + Navicat Premium Lite |
| Docker | Docker Desktop 已安装但守护进程未启动 | 先启动 Docker Desktop，再 `docker compose up -d` |
| Maven | 已装 3.9.8（默认跑在 JDK 1.8 上） | 基础练习不需要 Maven；**进阶练习（`java-advanced`）需要 Maven + JDK 17+**：脚本会自动改用 IDEA 自带的 JBR 25；首次会下载 Spring Boot 3.5.16 等依赖（约 1~2 分钟） |
| 数据库（进阶） | 本机未装 MySQL | 进阶 ch15/16 用 H2 + JdbcTemplate 演示真实事务，ch22 用 H2 MySQL 兼容模式跑真实 MyBatis Plus；换真实 MySQL 的说明见 `java-advanced/README.md` 第 5 节 |

---

## 4. 快速开始

### MySQL

```bash
cd java-practice/mysql
# 启动 Docker Desktop 后：
docker compose up -d
# 等约 20 秒，再导入（Git Bash）：
docker exec -i java-practice-mysql mysql -uroot -proot123456 < 00_init.sql
docker exec -i java-practice-mysql mysql -uroot -proot123456 library_db < 01_seed.sql
```

或用 Navicat：连接 `127.0.0.1:3306`（root / root123456）→ 右键连接「运行 SQL 文件」先跑 `00_init.sql`，再右键 `library_db` 跑 `01_seed.sql`（对应文档里「右键数据库 → 运行 SQL 文件」的步骤）。打开 `02_exercises.sql`，在每题 TODO 下方作答。

验证：`SHOW TABLES;` 应为 11 张；每模块预期结果见 `mysql/README.md`；数据乱了重跑 `01_seed.sql`。

### Java

```bash
cd java-practice/java-basics
./run-tests.sh        # Git Bash；Windows cmd 用 run-tests.bat；IDEA 跑 com.practice.common.AllTests
```

Java-1 先按 `labs/ch01-jdk-jre/README.md` 在命令行做 `javac` / `java` 实验，再做 `ch02` 之后的自测。

### Java 进阶（Spring Boot 3）

```bash
cd java-practice/java-advanced
./run-tests.sh              # 全部 21 章（-fae，某章失败不影响其它章）
./run-tests.sh 10           # 只跑 ch10 AOP
./run-tests.sh ch22-mybatis-plus
# Windows cmd：run-tests.bat  /  run-tests.bat 10
```

需要 JDK 17+（Spring Boot 3.x 要求）；脚本会自动查找 IDEA 自带的 JBR 25，也可自己装 JDK 17 并把 `JAVA_HOME` 指过去。
每章先看 `chNN-xxx/README.md` 的「原文讲了什么」，再按 `// TODO EXX-n` 改代码，最后跑该章测试。
初始 19 个通过、78 个未通过（97 个 JUnit 测试）；目标全部 `Failures: 0, Errors: 0`。逐章对照表 / 3 周计划 / 进度打卡都在 `java-advanced/README.md`。

---

## 5. 建议学习计划（每天 60~90 分钟，约 2 周；时间紧可拆成 3 周）

| 天 | 文档章节 | 做什么 | 当天检验（Checkpoint） |
| --- | --- | --- | --- |
| Day 1 | MySQL 安装 / 常见字段类型 / 建表语句 | 跑通 `00_init.sql`、`01_seed.sql`；M1-1、M1-2、M2-1 | 能说出 8 种字段类型的用途；能逐项解释 `system_user` 建表语句 |
| Day 2 | MySQL 建表语句 / 表范式及案例 | M2-2、M2-3、M3-1、M3-2、M3-3 | `system_notice`、`book_review` 能建成；`information_schema` 查到 11 张表；能口述三条范式 |
| Day 3 | MySQL 一对多 / 多对多 | M4-1~M4-4、M5-1~M5-5 | 能解释 `menu_id` 为什么放功能表、两张关联表为什么需要；`M4`、`M5` 查询结果一致 |
| Day 4 | MySQL 增删改查语句 | M6-1~M6-5；做完执行 `01_seed.sql` | 能默写 INSERT/UPDATE/DELETE/SELECT 基本语法，能说出漏写 WHERE 的后果；分页 `LIMIT 0,5` 与 `LIMIT 5,5` 会用 |
| Day 5 | MySQL 关联查询 / 关系运算 | M7-1~M7-5、M8-1~M8-5 | 分得清 INNER JOIN、LEFT JOIN、`LEFT JOIN ... IS NULL`；写条件时会主动加括号、判断 NULL |
| Day 6 | MySQL 子查询 / 分组与统计 | M9-1~M9-6、M10-1~M10-6 | 能闭卷写出文档案例 1、案例 2 和 HAVING 示例；能说清 WHERE 与 HAVING 的执行时机 |
| Day 7 | MySQL 事务 + 阶段复盘 | M11-1~M11-3；重做错题 | 能讲清 ACID、`stock > 0` 防超卖、回滚的意义；47 题全部能对结果 |
| Day 8 | Java-1 ~ Java-4 | 实验 01；J02、J03、J04 | 能解释 JDK/JRE、`.java/.class`；J02~J04 全绿；能口述四种访问修饰符范围 |
| Day 9 | Java-5 ~ Java-6 | J05、J06 | Book 的 equals/hashCode/toString 能自己写出来；能解释重写 `discountRate` 后 `pay()` 为什么按 0.8 算 |
| Day 10 | Java-7 ~ Java-8 | J07（3 个类）、J08 | 能区分重写与重载、抽象类与接口、`@Override` 与 `@Deprecated`；J07~J08 全绿 |
| Day 11 | Java-9 ~ Java-10 | J09（4 个练习）、J10（3 个类） | 能手写数组栈/循环队列/单向链表的增删查；能说清 HashMap / LinkedHashMap / TreeMap / ConcurrentHashMap 的区别；J09~J10 全绿 |
| Day 12 | Java-11 ~ Java-12 | J11、J12 | `StringBuilder` 与 `StringBuffer` 区别；异常体系能画出来；自定义异常两步能默写；J11~J12 全绿 |
| Day 13 | Java-13 ~ Java-15 | J13、J14、J15 | 能写 MyThread 和 MyRunnable；能解释为什么未加锁 `balance` 不是 0 以及两种解法；能说清字节流/字符流、反射如何创建实例；`AllTests` **总成绩 0 未通过** |
| Day 14 | 总复盘 | 重跑 `AllTests`；用 2 天时间挑错题重做；把 `java-basics/README.md` 第 4 节 15 道口述题 + `mysql/README.md` 各节思考题过一遍 | 能脱稿讲出每个章节的“它是什么、解决什么问题、代码长什么样” |

### 第二套：Java 进阶（与上面的基础/MySQL 并行或学完 Java-15 后开始，约 3 周）

详见 `java-advanced/README.md` 的「6. 建议学习计划」：

- 第 1 周：ch02 ~ ch10（Spring Boot 工程搭建、Thymeleaf/注解/REST、IoC/DI、Bean 工厂、knife4j/@Bean、ApiResponse、业务异常、全局异常、AOP）
- 第 2 周：ch11 ~ ch20（过滤器、拦截器、三者对比、异步、事务、事件、配置拆分、配置类、CGLIB 动态代理、Bean 增强）
- 第 3 周：ch21 ~ ch22（日志处理、MyBatis Plus）+ 全量复盘（`Tests run: 97, Failures: 0, Errors: 0`）

---

## 6. 做题规则

1. **先自己做，再看提示**：每题注释里有输入输出示例和预期，README 的提示只给方向和关键字，不给完整代码。
2. **不附参考答案**：避免忍不住先看。做完一个阶段把代码 / SQL 发我，我按 正确性 / 可读性 / 边界情况（NULL、逻辑删除、重复行）/ 性能意识 逐题批改。
3. **卡住**：把报错 + 你的思路发我，我给下一步提示；同一题问过两次或明确说想看讲解，我再展开完整写法。
4. **不要改测试**：`main` 里的断言、`Check`、`AllTests` 是判分依据；只改 TODO。
5. **重置**：MySQL 重跑 `01_seed.sql`（练习表用 `03_cleanup_practice.sql` 清）；Java 写坏了对照 `main` 里的期望值和 `[FAIL]` 输出排查。

---

## 7. 进度打卡

**MySQL（M1~M11）**

- [ ] M1 常见字段类型（M1-1、M1-2）
- [ ] M2 建表语句（M2-1 ~ M2-3）
- [ ] M3 表范式及案例（M3-1 ~ M3-3）
- [ ] M4 一对多：菜单与菜单功能（M4-1 ~ M4-4）
- [ ] M5 多对多：用户、角色和权限（M5-1 ~ M5-5）
- [ ] M6 增删改查语句（M6-1 ~ M6-5）
- [ ] M7 关联查询（M7-1 ~ M7-5）
- [ ] M8 关系运算（M8-1 ~ M8-5）
- [ ] M9 子查询（M9-1 ~ M9-6）
- [ ] M10 分组与统计函数（M10-1 ~ M10-6）
- [ ] M11 事务（M11-1 ~ M11-3）

**Java 进阶（ch02 ~ ch22，详见 `java-advanced/README.md` 的进度打卡）**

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
- [ ] `java-advanced` 全量自测 `Tests run: 97, Failures: 0, Errors: 0`

**Java 基础（Java-1 ~ Java-15）**

- [ ] Java-1 JDK & JRE & .java/.class（labs 实验 + 口述题）
- [ ] Java-2 数据类型 & 类型转换（J02）
- [ ] Java-3 包 & import（J03）
- [ ] Java-4 类 & 面向对象（J04）
- [ ] Java-5 深入 class：实体类 Book（J05）
- [ ] Java-6 继承与 final（J06）
- [ ] Java-7 抽象 / 重写 / 重载 / 注解（J07 三个类）
- [ ] Java-8 枚举与接口（J08）
- [ ] Java-9 数据结构：栈 / 队列 / 链表 / 树（J09）
- [ ] Java-10 集合与泛型（J10 三个类）
- [ ] Java-11 字符串与日期（J11 两个类）
- [ ] Java-12 异常处理（J12）
- [ ] Java-13 线程入门（J13）
- [ ] Java-14 并发及解决方案（J14）
- [ ] Java-15 流与反射（J15 两个类）
- [ ] `AllTests` 总成绩 0 未通过
- [ ] 15 道口述自测 + MySQL 各节思考题全部能脱稿回答
