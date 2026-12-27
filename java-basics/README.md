# Java 基础练习 · 逐节对照《4. java基础》

对应文档：语雀 [《4. java基础》](https://goldpankit.yuque.com/org-wiki-goldpankit-opypff/full-stack/goqeepce4uuhcpug)（Java-1 ~ Java-15 全部 15 节，包含正文、图片标注与代码块里讲到的内容）。

- **Java-1**：命令行实验（`labs/ch01-jdk-jre/`）
- **Java-2 ~ Java-15**：20 个自测入口、**250 个断言用例**；参考解 250 通过 / 0 未通过；空白初始状态是 **71 通过 / 164 未通过**（通过的多数是空值、空数组等边界分支，其余断言会在你补全后逐个变绿）。
- 兼容 JDK 8 及以上（你本机是 JDK 1.8，大纲推荐装 JDK 17，都能跑）。
- 进阶部分（《Java 进阶学习笔记》2~22 章，Spring Boot 3）见 [../java-advanced/README.md](../java-advanced/README.md)。

---

## 1. 怎么运行

**IDEA**：打开 `java-practice/java-basics` 目录 → 运行 `com.practice.common.AllTests` 的 `main`；或单独运行某一章的 `Jxx` 类。第一次跑之前请确认 Project SDK 已选择（JDK 8 / 17 / 21 都行）。

**命令行**（Git Bash）：

```bash
cd java-practice/java-basics
./run-tests.sh
```

Windows cmd / PowerShell 用 `run-tests.bat`；控制台中文乱码时先执行 `chcp 65001`。

---

## 2. 章节 → 文档讲了什么 → 对应题目

| 章节 | 文档原文讲了什么 | 位置（`src/com/practice/` 下） | 你要做什么 | 自测断言 |
| --- | --- | --- | --- | --- |
| Java-1 JDK&JRE&.java和.class | JDK 能编译 .java 也能运行 .class；JRE 只能运行 .class；.java 是源码、.class 是编译产物；安装 IDEA 社区版；JDK 推荐装 17 | `labs/ch01-jdk-jre/`（`Hello.java`、`README.md`）；`ch01/J01JdkInfo.java` | 按 README 跑 `javac` → `java` → 把 `.java` 改名后再运行；回答 4 个问题；运行 `J01JdkInfo` 观察 `java.version` / `java.home` | 命令行 4 步实验（见实验室 README） |
| Java-2 数据类型&类型转换 | 八种基本类型（字节数、范围、默认值、`tinyint` 类比等）；值标记 `L / D / F`；`""` 字符串与 `''` 字符；boolean 不能与数字互转 | `ch02/J02DataTypes.java` | 完成 5 个方法：`totalFen`、`formatPrice`、`nextChar`、`addAsByte`、`defaultValues` | 11 |
| Java-3 包&import | 包 = 划分模块的目录；每个类用 `package` 指定包；基础包名是公司域名倒过来（`com.douyin`）；`import 包.类` 或通配符 | `ch03/order/Log.java`、`ch03/J03PackageImport.java` | 补 `Log` 的有参构造和 `format()`；读懂 `package` / `import` 的写法 | 5 |
| Java-4 类&面向对象 | 类 = 印钞版（属性 + 方法）；`new` 出来的是实例；访问修饰符表：`private` / 不写 / `protected` / `public` | `ch04/Counter.java`、`ch04/J04ClassObject.java` | 补 `Counter`：实例字段 `count` 各自独立、`static totalCreated` 全部实例共享 | 5 |
| Java-5 深入 class | 实体类与表结构一一对应；无参/有参构造方法；getter/setter；`hashCode`（默认与对象地址有关，重写 equals 要同时重写 hashCode）；`equals`；`toString` 都来自 Object | `ch05/Book.java`、`ch05/J05DeepClass.java` | 按 6 个字段（对应 `book` 表）补全 Book 的全部方法 | 18 |
| Java-6 继承 | `A extends B`：B 中 protected / public 的属性和方法会被继承；`final` 修饰的类不能被继承 | `ch06/Member.java`、`ch06/VipMember.java`、`ch06/SealedRule.java`、`ch06/J06Inheritance.java` | `VipMember` 重写 `discountRate()` 返回 0.8；给 `SealedRule` 加 `final` | 11 |
| Java-7 抽象&重写&重载&注解 | 抽象类用 `abstract` 标记，抽象方法硬性要求子类实现；重写 = 子类覆盖父类方法；重载 = 同名不同参数（返回值不同不构成重载）；注解 `@Override`、`@Deprecated` | `ch07/AbstractFineRule.java`、`DailyFineRule.java`、`J07Abstract.java`；`J07Overload.java`；`J07Annotation.java` | 实现 `DailyFineRule.calc`；完成 3 个重载 `calcFine`；给 `legacyFine` 加 `@Deprecated` | 7 + 8 + 3 |
| Java-8 枚举-接口 | `enum` 是“变异的类”，用于定义复合型常量；`interface` 用于定义规范 | `ch08/BorrowStatus.java`、`FineRule.java`、`LibraryFineRule.java`、`J08EnumInterface.java` | 补全枚举构造与 `fromCode`；实现接口 `fine()`（每天 0.5，封顶 50） | 15 |
| Java-9 数据结构 | 数组（查询快、插入慢）；链表（查询慢、插入快）；栈（后进先出）；队列（先进先出）；树（父子关系，如文件夹、后台菜单） | `ch09/MyStack.java`、`MyQueue.java`、`MyLinkedList.java`、`MenuNode.java`、`J09DataStructures.java` | 用数组实现栈与循环队列；实现单向链表；递归求菜单树的节点数与深度 | 40 |
| Java-10 集合 | 集合是对数据结构的封装（Collection / Map）；Map 的 4 种实现：`HashMap` 无序、`LinkedHashMap` 按插入顺序、`TreeMap` 按 key 排序、`ConcurrentHashMap` 线程安全；泛型限制类型、也能写泛型类 | `ch10/J10Collection.java`；`J10Map.java`；`Result.java`、`J10Generic.java` | List/Set 去重保序、排序、交集；分别用 4 种 Map 统计词频 + `topKey`；补全泛型 `Result<T>` | 8 + 14 + 15 |
| Java-11 字符串&日期 | `+` 拼接会产生临时字符串，大量拼接用 `StringBuilder`（非线程安全）或 `StringBuffer`（线程安全）；`Date` 接收日期数据；`Calendar` 类似 dayjs 处理日期 | `ch11/J11String.java`、`ch11/J11Date.java` | 反转/脱敏/数数；分别用 Builder 与 Buffer 拼接；日期解析、格式化、加减天数、相差天数、闰年 | 17 + 14 |
| Java-12 异常处理 | 异常体系：`Throwable` → `Error`（OOM、NoClassDefFoundError）/ `Exception` → `RuntimeException`（NPE、IndexOutOfBounds、NumberFormat）与非运行时受检异常（FileNotFound、Parse）；自定义异常两步：继承 Exception 或 RuntimeException + 构造方法 `super(message)` | `ch12/OutOfStockException.java`、`IllegalPriceException.java`、`BookStore.java`、`J12Exception.java` | 给两个自定义异常补 `super(message)`；实现借书/改价校验；异常分类、安全除法、try/catch/finally 顺序 | 25 |
| Java-13 线程入门 | 测试代码 `MyThread`（继承 Thread）与 `MyRunnable`（实现 Runnable） | `ch13/MyThread.java`、`MyRunnable.java`、`J13Thread.java` | 两种方式各自算 1~n 的和并记录线程名；实现多线程分段求和 | 17 |
| Java-14 并发及解决方案 | 文档代码：两线程各循环 1000 次 `balance` 加/减 1，不加保护结果不是 0；解决方案：`synchronized` 方法、`ReentrantLock` 的 `lock()` / `unlock()` | `ch14/BalanceAccount.java`、`ch14/J14Concurrency.java` | 给 `computeSynchronized` 加 `synchronized`；用 `lock` 保护 `computeWithLock`；运行观察未加锁的 `[DEMO]` 结果 | 3 |
| Java-15 流和反射 | 流按方向分输入/输出（以程序为准），按数据分字节流（音视频）/字符流（txt，对字节流的封装）；反射是动态创建实例的机制，Spring IoC 用到它 | `ch15/J15IO.java`、`ch15/J15Reflection.java` | 字符流统计行数/关键词行数，字节流复制二进制；反射创建 `Book`、调用 `setTitle` / `getTitle`、列出字段 | 6 + 8 |

> 目录里标了 **不要改** 的：`common/Check.java`（断言工具）、`common/AllTests.java`（总入口）、各测试类的 `main`、以及已写好的父类/接口（`Member`、`AbstractFineRule`、`FineRule`、`MenuNode`、`Hello.java`）。

---

## 3. 逐章提示（卡住再看）

### Java-1（实验）
- `javac -d out Hello.java` 生成 `out/Hello.class`；`java -cp out Hello` 运行的是**类名**不是文件名。
- 把 `Hello.java` 改名后仍然能运行 → 说明运行靠 `.class`；删掉 `javac` 只留 `java` 就不能编译 → 这就是 JDK 与 JRE 的区别。
- 本机是 JDK 1.8，不支持 `java Xxx.java` 单文件直接运行（JDK 11+ 才支持），所以 `J01JdkInfo` 请用 IDEA 运行或先 `javac` 编译。

### Java-2
- `int * int` 结果还是 `int`，会溢出；`(long) priceFen * count` 先转 long。
- 整数除法 `7 / 2 == 3`；`char` 本质是 0~65535 的数字，`(char) (c + 1)`。
- `byte` 范围 -128~127，`(byte) 200` 溢出成 -56。
- 类成员不初始化时：整型 0、float/double 0.0、char `'\u0000'`（打印成整数是 0）、boolean false。

### Java-3
- `package com.practice.ch03.order;` 必须是文件里第一条非注释语句；`Log` 的完整类名是 `com.practice.ch03.order.Log`。
- `J03PackageImport` 用了 `import com.practice.ch03.order.Log;` 后才可以只写 `Log`；删掉 import 就得写全限定名。

### Java-4
- `count` 是实例属性：`new` 一个对象就有一份；`totalCreated` 是 `static`：所有对象共享。
- 构造方法里直接写 `totalCreated++;`，`increment()` 里 `count++;`，`getCount()` 里 `return count;`。

### Java-5
- 构造方法里 `this.id = id;` 区分属性和参数；`toString` 按下面格式：
  `Book{id=1, isbn='9787020002207', title='红楼梦', author='曹雪芹', price=59.7, stock=6}`。
- `equals` 模板：`this == o` → true；`o == null || getClass() != o.getClass()` → false；强转后 `Objects.equals(isbn, other.isbn)`。
- `hashCode` 用 `Objects.hash(isbn)`。

### Java-6
- `VipMember extends Member`，构造方法第一行 `super(name, borrowCount);`。
- `VipMember.discountRate()` 返回 `0.8` 并加 `@Override`；`pay(100)` 继承自父类，里面调用的是重写后的 `discountRate()`，所以得到 80。
- `SealedRule` 改成 `public final class SealedRule`。

### Java-7
- `DailyFineRule.calc`：`days <= 0` 返回 0，否则 `days * dailyRate`；父类的 `calcWithCap` 已写好，不用改。
- 重载：三参版本可以写 `return Math.min(calcFine(days, dailyRate), max);`；`days <= 0` 时两参版本返回 0，`Math.min(0, max)` 仍是 0。
- 注解：在 `legacyFine` 方法上方加一行 `@Deprecated`；`@Override` 保持写在 `DailyFineRule.calc` 和 `VipMember.discountRate` 上。思考：`String f(int)` 与 `int f(int)` 能重载吗？（不能，方法签名不含返回值）

### Java-8
- enum 构造方法必须是 private；`BorrowStatus.values()` 返回全部常量；`fromCode` 遍历 `values()` 找 `code` 相等的，找不到返回 `null`。
- 接口实现方法必须写 `public`；`fine`：`days <= 0` 返回 0，否则 `Math.min(days * 0.5, 50.0)`。

### Java-9
- 栈：`push` 写 `data[size++] = value`；`pop` 空栈返回 -1，否则 `return data[--size]`；`peek` 看 `data[size - 1]`。
- 队列：`head` 指向队头、`tail` 指向下一个入队位置，两者都 `(index + 1) % data.length` 循环移动。
- 链表：`addLast` 注意空链表时 `head = tail = 新节点`；`removeAt` 分删头、删尾、删中间三种情况。
- 树：`treeSize = 1 + 各子树 size 之和`；`treeDepth = 1 + 各子树 depth 的最大值`（空节点 -1，叶子 0）。

### Java-10
- 集合：`new ArrayList<>(new LinkedHashSet<>(Arrays.asList(items)))`；排序用 `Collections.sort(list, new Comparator<String>() { ... })`，长度降序、同长度 `a.compareTo(b)`；交集用 `addAll` + `retainAll`。
- Map：统计词频就是 `get(w)` 为 null 放 1、否则 +1；分别 `new HashMap<>()`、`new LinkedHashMap<>()`、`new TreeMap<>()`、`new ConcurrentHashMap<>()` 即可得到四种特性；`topKey` 比较 value 用 `equals` / `compareTo`（别用 `==` 比较 Integer），value 相同比 `key.compareTo`。
- 泛型：`private Result(boolean success, T data, String message)`；`ok` 返回 `new Result<T>(true, data, "ok")`；`fail` 返回 `new Result<T>(false, null, message)`；`map` 失败时返回 `new Result<R>(false, null, message)`，成功时 `mapper.apply(data)`。

### Java-11
- `reverse`：`new StringBuilder(s).reverse().toString()`；`maskMobile` 先判 `null` 和长度；`countChar` 遍历 `charAt`。
- `joinWithBuilder` / `joinWithBuffer`：只有不是第一个元素才 append 分隔符；空数组/null 返回 `""`。
- 日期：`parse` 把 `ParseException` 捕获成返回 `null`；`addDays` 用 `Calendar` 并返回 `getTime()`，不要改入参；`daysBetween` 是 `(int) ((end.getTime() - start.getTime()) / 86400000L)`；闰年 `(y % 4 == 0 && y % 100 != 0) || y % 400 == 0`。

### Java-12
- 自定义异常：两个文件的 `super();` 分别改成 `super("库存不足: " + bookTitle);` 和 `super("非法价格: " + price);`。
- `BookStore.borrow` 顺序：`count <= 0` 抛 `IllegalArgumentException` → 书不存在或库存不足抛 `OutOfStockException` → 才扣库存。
- `classify`：`Error` → `"Error"`；`RuntimeException` → `"运行时异常"`；其他 → `"受检异常"`。
- `trace`：try 追加 `try;` 后抛 `IllegalStateException`，catch 追加 `catch;`，finally 追加 `finally;`。
- 思考：如果 finally 里写了 `return`，会覆盖 try/catch 的返回值，所以一般不在 finally 里 return（本练习不要求）。

### Java-13
- `MyThread.run` 和 `MyRunnable.run` 逻辑一样：循环累加 1~n 赋给 `result`，`runThreadName = Thread.currentThread().getName()`。
- `sumWithThreads`：分块思路——`base = len / n`、`rem = len % n`，前 `rem` 段多分 1 个；每个 `SumTask` 自己的 `sum` 字段，主线程 `start()` 全部 → `join()` 全部 → 累加。
- 思考：两个线程同时 `total += x` 会怎样？（接着看 Java-14）

### Java-14
- 方法签名前加 `synchronized`：`public synchronized void computeSynchronized(int value)`。
- 锁版本：`lock.lock(); try { balance = balance + value; } finally { lock.unlock(); }`。
- 自测里 `synchronized` 除了并发跑 100000 次，还会反射检查方法是否带 `synchronized` 修饰符；锁版本靠并发压力结果检查，请确保 unlock 一定执行。
- 观察 `[DEMO]`：未加锁跑 20000 次，结果经常不是 0，这就是文档说的“读取-计算-赋值”被交错执行。

### Java-15
- IO：用 `try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8)))`；`in.read(buffer)` 返回本次读取字节数，`-1` 结束，`out.write(buffer, 0, len)` 要写 `len`。
- 反射：`Class.forName(className).getDeclaredConstructor().newInstance()`，捕获 `ReflectiveOperationException` 包成 `RuntimeException`；`getMethod(name, paramTypes).invoke(target, args)`；字段名 `getDeclaredFields()` → `getName()` → `Arrays.sort`。
- 注意：反射调用 `createInstance("com.practice.ch05.Book")` 依赖 ch05 的 Book 已完成（有 public 无参构造）。

---

## 4. 每节口述自测（先自己答，再找我核对）

1. **Java-1**：JDK 和 JRE 的区别？`.java` 和 `.class` 是什么关系？为什么开发只装 JDK？
2. **Java-2**：八种基本类型各占几个字节？`L / D / F` 分别标记什么类型？类成员默认值有哪些？`char` 能存中文吗？
3. **Java-3**：`package` 和 `import` 分别解决什么问题？为什么基础包名用公司域名倒过来？
4. **Java-4**：类与实例的区别？四种访问修饰符（含不写）的可见范围分别是什么？
5. **Java-5**：什么是实体类？构造方法什么时候被调用？为什么重写 `equals` 必须同时重写 `hashCode`？
6. **Java-6**：`extends` 能继承父类的哪些成员？`final` 修饰类有什么效果？
7. **Java-7**：抽象类和抽象方法的关系？重写与重载的区别？`@Override`、`@Deprecated` 各表示什么？
8. **Java-8**：枚举为什么说是“变异的类”？接口用来做什么？
9. **Java-9**：数组、链表各自查询/插入的优缺点？栈和队列的区别？树适合表示什么业务数据？
10. **Java-10**：`HashMap`、`LinkedHashMap`、`TreeMap`、`ConcurrentHashMap` 的区别？泛型起什么作用？
11. **Java-11**：为什么大量拼接字符串不用 `+`？`StringBuilder` 和 `StringBuffer` 怎么选？`Date` 和 `Calendar` 各管什么？
12. **Java-12**：`Error`、`RuntimeException`、受检异常的区别？各举两个文档里的例子。自定义异常两步是哪两步？
13. **Java-13**：创建线程的两种方式？直接调用 `run()` 和调用 `start()` 有什么区别？
14. **Java-14**：为什么两线程各执行 1000 次 `balance += 1 / -= 1` 最后可能不是 0？`synchronized` 和 `ReentrantLock` 怎么解决？
15. **Java-15**：输入流与输出流以谁为准？字节流和字符流的区别与适用场景？反射能做什么、Spring IoC 为什么用它？

---

## 5. 做题约定与批改

- 一次做 2~3 题，改完跑一次 `AllTests`，看到本节全绿再下一题；只改 TODO 所在的类/方法，**不要改 `main` 测试和 `Check`**。
- 做完一个阶段（如 Java-2~Java-5、Java-6~Java-8、Java-9~Java-11、Java-12~Java-15）把代码发我，我按 **正确性 / 可读性 / 边界处理 / 命名** 逐题 review；卡住超过 20 分钟直接发报错和思路，我给提示而不是直接贴答案。
- 参考答案文件不随题库附带，避免先看；想看某题讲解或对答案时直接说“看第 Jxx 题讲解”。
