# MySQL 题库说明（逐节对照《3. mysql数据库》）

题库在 [`02_exercises.sql`](02_exercises.sql)：按原文小节顺序分为 **M1~M11 共 11 个模块、47 题**。本文件给出每一节的**文档原文讲了什么、对应题目、预期结果、提示**。

## 0. 文档小节 → 题目对照总表

| 文档小节 | 原文讲了什么 | 题目 | 题型 |
| --- | --- | --- | --- |
| 安装 Navicat Premium Lite | 下载、注册、连接 MySQL；右键 →「运行 SQL 文件」 | 环境准备（见下） | 操作 |
| 常见字段类型 | `varchar` 可变字符串、`longtext` 长文本、`int` 整数、`tinyint(1)` 表达 boolean、`decimal(10,2)` 小数、`date`、`datetime`、`timestamp`（注意 2038） | M1-1、M1-2 | 类型选择 / 改错 |
| 建表语句 | 逐项标注 `system_user`：字段名、类型、NOT NULL、AUTO_INCREMENT、utf8mb4、utf8mb4_general_ci、DEFAULT NULL、COMMENT、PRIMARY KEY、ENGINE=InnoDB、AUTO_INCREMENT=1026、表注释 | M2-1、M2-2、M2-3 | 读句 / 建表 / 改表 |
| 表范式及案例 | 三句话：字段原子性；一张表只描述同一类信息；每表必须有主键 + 通用字段（创建人/创建时间/更新人/更新时间/是否已删除）。案例：`tables.sql` + `data.sql` 导入 | M3-1、M3-2、M3-3 | 诊断 / 查询 / 建模 |
| 一对多：菜单和菜单功能表设计 | 菜单 1──N 菜单功能，在功能表加 `menu_id` 指向菜单；`system_menu`、`system_menu_func` | M4-1 ~ M4-4 | 建表 / 3 条查询 |
| 多对多：用户、角色和权限的表设计 | 用户 N──N 角色 → `system_user_role`；角色 N──N 权限 → `system_role_permission`；`system_role`、`system_permission` | M5-1 ~ M5-5 | 设计说明 / 查询 / 插入 |
| 增删改查语句 | 标注图：INSERT（指定库、表、字段与值顺序）；UPDATE（SET 字段=值 WHERE 条件，不写条件改全表）；DELETE FROM … WHERE；SELECT 字段 AS 别名 / FROM / LEFT JOIN ON / WHERE / ORDER BY DESC / LIMIT 0,10 | M6-1 ~ M6-5 | 4 类 DML + 分页 + 多表 SELECT |
| 一、关联查询 | JOIN 语法（文档附 MySQL 8.4 join 手册） | M7-1 ~ M7-5 | INNER / LEFT / 反连接 / 多对多 |
| 二、关系运算 | 重点：`IS NULL`、`IS NOT NULL`、`IN`、`NOT IN`、`AND`、`OR` | M8-1 ~ M8-5 | 5 条条件查询 |
| 三、子查询 | 案例 1：`WHERE user_id IN (SELECT id FROM user WHERE id != 1)`；案例 2：固定值字段、`COUNT` 单独统计、写进 SELECT 字段、改成相关子查询算每人的「发布数」 | M9-1 ~ M9-6 | 复现案例 + 扩展 |
| 四、分组与统计函数 | 两条规则：分组字段与查询字段保持一致；分组后加条件用 `HAVING` 不用 `WHERE`。示例：LEFT JOIN + GROUP BY + HAVING 发布数 > 1；WHERE 在 GROUP BY 之前。聚合函数：`COUNT`/`SUM`/`AVG`/`MIN`/`MAX` | M10-1 ~ M10-6 | 复现示例 + 5 个聚合 |
| 数据库-事务（学习大纲） | 事务 | M11-1 ~ M11-3 | 提交 / 回滚 / 概念 |

---

## 1. 表与数据说明（`library_db`，共 11 张表）

- **文档同款系统表**：`system_user`（字段与建表标注图一致，含 `emp_no / email_digest / mobile_digest / avatar / salt / fixed` 等；`AUTO_INCREMENT` 从 1026 开始）、`system_role`、`system_user_role`、`system_permission`、`system_role_permission`、`system_menu`、`system_menu_func`。
- **文档示例表**：`article`（`id, user_id, title, content, created_at, updated_at, deleted`），用于复现增删改查 / 子查询 / 分组示例的「发布数」。
- **综合练习表**：`book_category`、`book`、`borrow_record`。

种子数据里刻意埋的特殊情况：

| 位置 | 特殊情况 |
| --- | --- |
| `system_user` | `id=5 zhaoliu` 是 `deleted=1`（逻辑删除）；`id=6 sunqi` 没有分配任何角色；`lisi` 和 `wangwu` 的 `mobile` 为 NULL，`wangwu` 和 `zhouba` 的 `email` 为 NULL，`wangwu` 的生日也为 NULL |
| `system_role` | `id=4 GUEST 访客` 没有分配任何用户、没有任何权限 |
| `article` | 各人发布数：admin(1)=3、zhangsan(2)=2、lisi(3)=1、wangwu(4)=0、zhaoliu(5)=1（但用户已删除）、sunqi(6)=2、zhouba(7)=1 |
| `system_menu` | `id=1、3` 是目录没有功能；`id=8 新增图书` 也没配置功能；`id=4、5、6` 的 `parent_id=3`（系统管理的子菜单） |
| `book` | `id=11 百年孤独` 已下架（`status=0`）；`id=12 呐喊` 已删除（`deleted=1`）；`id=10` 从未被借阅；`少儿` 分类下没有书 |
| `borrow_record` | `status` 0/1/2 各若干；`fine` 合计 38.40；已删除用户 zhaoliu 有一条历史借阅记录（id=19） |

### 环境准备

```bash
cd java-practice/mysql
# 启动 Docker Desktop 后：
docker compose up -d
# 等约 20 秒，依次导入：
docker exec -i java-practice-mysql mysql -uroot -proot123456 < 00_init.sql
docker exec -i java-practice-mysql mysql -uroot -proot123456 library_db < 01_seed.sql
```

Navicat 方式：连接 `127.0.0.1:3306`（root / root123456）→ 右键连接选「运行 SQL 文件」依次执行 `00_init.sql`、`01_seed.sql`（对应文档里「右键新建好的数据库 → 运行 SQL 文件」的步骤）。

- 自检：`USE library_db; SHOW TABLES;` 应为 **11 张表**；`SELECT COUNT(*) FROM system_user;` = 7；`SELECT COUNT(*) FROM article;` = 10；`SELECT COUNT(*) FROM borrow_record;` = 20。
- 数据改乱了：重新执行 `01_seed.sql`。
- 自己建过的练习表（`system_notice`、`book_review`、`practice_menu_func`）想重做时，执行 `03_cleanup_practice.sql` 删除后再建。

---

## 2. 逐节预期结果与提示

### M1 常见字段类型

| 题号 | 预期 / 判定标准 | 提示 |
| --- | --- | --- |
| M1-1 | ① `varchar(20)` ② `longtext` ③ `decimal(10,2)` ④ `int` ⑤ `tinyint(1)` ⑥ `date` ⑦ `datetime` ⑧ `timestamp` | 对照文档「常见字段类型」：长度固定的短字符串用 `varchar(n)`；长正文 `longtext`；金额必须定点数 `decimal`；boolean 用 `tinyint(1)`（1=true，0=false）；只要日期用 `date`；带时分秒用 `datetime`；时间戳用 `timestamp`（文档特别提醒：最高只能存到 2038-01-19） |
| M1-2 | 至少改对 6 处：`id` 改为 `int NOT NULL AUTO_INCREMENT` + 主键；`title` 缩短为 `varchar(100)` 或 `varchar(200)`（varchar 最多 65535 字节，5000 太长且浪费）；`content` 改 `longtext`；`price` 改 `decimal(10,2)`（`double` 有精度误差）；`is_top` 改 `tinyint(1) NOT NULL DEFAULT 0`；`publish_time` 改 `datetime` 或 `timestamp`；另加注释、字符集和通用字段 | 逐列问自己：这列存什么？最大多长？要不要精确小数？能不能用更省的类型？boolean 文档怎么写？ |

### M2 建表语句

| 题号 | 预期 / 判定标准 | 提示 |
| --- | --- | --- |
| M2-1 | 能用自己的话说清 8 项。参考：① `AUTO_INCREMENT` 自增，插入不指定 id 时自动 +1；② `NOT NULL` 不能为空，`DEFAULT NULL` 不填默认 NULL；③ 字符集 `utf8mb4`（支持中文和 emoji）；④ 排序规则 `utf8mb4_general_ci`（不区分大小写）；⑤ 主键唯一标识一行、不允许重复和 NULL；⑥ 存储引擎 InnoDB（支持事务、外键、行锁）；⑦ 下一条自增 id 从 1026 开始（文档示例值）；⑧ `COMMENT` 注释给人看，反引号包住标识符避免和关键字冲突 | 打开 `00_init.sql` 对照标注图逐项看 |
| M2-2 | 建表成功；`DESC system_notice;` 共 10 列：`id, title, content, notice_type, publish_status, created_by, created_at, updated_by, updated_at, deleted`；`SHOW CREATE TABLE` 显示 `ENGINE=InnoDB`、`CHARSET=utf8mb4`、`COLLATE=utf8mb4_general_ci`、表注释「系统公告」 | 完全照 `system_user` 的写法套：`id int NOT NULL AUTO_INCREMENT COMMENT '主键'`，通用字段照抄，最后 `PRIMARY KEY (\`id\`)`、`) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='系统公告';` |
| M2-3 | `remark` 紧跟在 `publisher` 后面，类型 `varchar(255)`、`DEFAULT NULL`、注释「备注」 | `ALTER TABLE \`book\` ADD COLUMN \`remark\` varchar(255) ... COMMENT '备注' AFTER \`publisher\`;` |

### M3 表范式及案例

| 题号 | 预期 / 判定标准 | 提示 |
| --- | --- | --- |
| M3-1 | 至少指出 4 处：① `reader_phones` 多个手机号拼一起，违反**字段原子性**；② 读者、图书、借阅三类信息混在一张表，违反**一张表只描述同一类信息**；③ 没有主键，也没有通用字段；④ `borrow_date` 用字符串存日期；⑤ 没有注释和字符集。拆表方案参考：`system_user`（读者信息）、`book`（图书信息，作者/出版社属于图书）、`borrow_record`（`user_id`、`book_id`、借出/归还时间）——就是本库 `system_user / book / borrow_record` 的结构 | 对照文档三句话逐条判断 |
| M3-2 | 1 行：`table_count = 11` | `SELECT COUNT(*) AS table_count FROM information_schema.TABLES WHERE TABLE_SCHEMA = 'library_db';`；再 `SHOW TABLES;` 数一遍 |
| M3-3 | `DESC book_review;` 共 10 列：`id, book_id, user_id, score, content, created_by, created_at, updated_by, updated_at, deleted`；`id` 是自增主键；每列有注释；表字符集 utf8mb4 | 「同一类信息」指这张表只描述“评论”这一件事：书、用户只用 id 引用，不在评论表里重复存书名、用户名 |

### M4 一对多：菜单和菜单功能表设计

| 题号 | 预期 / 判定标准 | 提示 |
| --- | --- | --- |
| M4-1 | `practice_menu_func` 建表成功；`SHOW CREATE TABLE` 能看到 10 列、`menu_id` 外键指向 `system_menu(id)`、`permission_id` 外键指向 `system_permission(id)` | 字段定义直接照 `00_init.sql` 的 `system_menu_func` 抄；外键写法 `CONSTRAINT fk_xxx FOREIGN KEY (menu_id) REFERENCES system_menu (id)` |
| M4-2 | 10 行：借阅管理-审核；用户管理-查看；角色管理-查看；角色管理-授权；菜单管理-管理；图书列表-查询；图书列表-新增；图书列表-编辑；图书列表-删除；我的借阅-查看 | `system_menu_func f INNER JOIN system_menu m ON f.menu_id = m.id`，`WHERE f.deleted = 0 AND m.deleted = 0 ORDER BY m.id, f.id` |
| M4-3 | 3 行：(1, 图书管理)、(3, 系统管理)、(8, 新增图书) | `system_menu m LEFT JOIN system_menu_func f ON f.menu_id = m.id AND f.deleted = 0 WHERE m.deleted = 0 AND f.id IS NULL`；`LEFT JOIN` 的过滤条件写在 `ON` 里 |
| M4-4 | 3 行：(4, 用户管理, /system/user)、(5, 角色管理, /system/role)、(6, 菜单管理, /system/menu) | `WHERE parent_id = (SELECT id FROM system_menu WHERE name = '系统管理') AND deleted = 0 ORDER BY sort, id` |

### M5 多对多：用户、角色和权限的表设计

| 题号 | 预期 / 判定标准 | 提示 |
| --- | --- | --- |
| M5-1 | ① 一个用户可有多个角色、一个角色也可给多个用户：若在 `system_user` 加 `role_id`，一个用户只能放一个角色（或一个角色只能放一个用户），要么角色字段塞多个 id 违反原子性；中间表把两个“一对多”拆成两个“一对多”，实现多对多。② `system_user_role` 是 `UNIQUE KEY uk_user_role (user_id, role_id)`，`system_role_permission` 是 `uk_role_permission (role_id, permission_id)`；去掉后同一用户会被重复分配同一角色、同一角色重复拥有同一权限，统计权限/角色时出现重复行。③ 外键保证 `user_id/role_id/permission_id` 必须真实存在，不能挂一个不存在的 id | 直接看 `SHOW CREATE TABLE` 的输出回答 |
| M5-2 | 7 行：`1 admin 系统管理员`、`2 zhangsan 图书管理员`、`2 zhangsan 普通读者`、`3 lisi 普通读者`、`4 wangwu 普通读者`、`6 sunqi 无角色`、`7 zhouba 图书管理员` | 两次 `LEFT JOIN`，`IFNULL(r.name, '无角色')`，`ORDER BY u.id, r.id`；注意 `zhaoliu` 已删除不显示 |
| M5-3 | 5 行：`(1, book:view, 查看图书)`、`(2, book:add, 新增图书)`、`(3, book:edit, 编辑图书)`、`(5, borrow:view, 查看借阅记录)`、`(6, borrow:audit, 借阅审核)` | 三表 `INNER JOIN`：`system_role` → `system_role_permission` → `system_permission`，`WHERE r.code = 'LIBRARIAN'` |
| M5-4 | 插入成功 1 行；查询 sunqi 的角色显示「普通读者」 | `INSERT INTO system_user_role (user_id, role_id, created_by, created_at) VALUES (6, 3, 1, NOW());`（不能写死 `id`，自增）；重复插入相同 `(user_id, role_id)` 会触发 `uk_user_role` 唯一索引报错（Duplicate entry） |
| M5-5 | 1 行：`(1, admin)` | 四表关联 + `DISTINCT`：`system_user` → `system_user_role` → `system_role_permission` → `system_permission`，`WHERE p.code = 'role:assign'` |

### M6 增删改查语句（做完请重新执行 `01_seed.sql`）

| 题号 | 预期 / 判定标准 | 提示 |
| --- | --- | --- |
| M6-1 | 新增 1 行，新文章 id 为 11（`article` 表 AUTO_INCREMENT 当前为 11） | `INSERT INTO article (user_id, title, content, created_at) VALUES (1, '前端转AI全栈之MySQL', '新内容', NOW());`；对应文档标注图「指定库、指定表、指定要插入的字段名称、按列顺序指定值」 |
| M6-2 | 该行 title 变为「前端转AI全栈之MySQL（修订）」，content 仍为「新内容」，updated_at 非空 | `UPDATE article SET title = '...', content = '新内容', updated_at = NOW() WHERE title = '前端转AI全栈之MySQL';`；不写 WHERE 会把全表每一行都改掉，生产环境是事故 |
| M6-3 | `SELECT * FROM article WHERE title = '前端转AI全栈之MySQL（修订）'` 返回 0 行；`SELECT COUNT(*) FROM article` 回到 10 | `DELETE FROM article WHERE title = '前端转AI全栈之MySQL（修订）';` |
| M6-4 | 第 1 页 5 行：`7 明朝那些事儿 358.20`、`3 Java核心技术 卷I 149.00`、`5 深入理解Java虚拟机 129.00`、`10 计算机网络：自顶向下方法 89.00`、`6 史记 88.00`；第 2 页 5 行：`1 红楼梦 59.70`、`4 MySQL必知必会 39.00`、`9 围城 36.10`、`8 活着 28.00`、`2 三体 23.00` | `SELECT id AS 图书ID, title AS 书名, price AS 定价 FROM book WHERE deleted = 0 AND status = 1 ORDER BY price DESC, id ASC LIMIT 0, 5;`；第二页只改 `LIMIT 5, 5`（第一个数是偏移量/索引，第二个是数量） |
| M6-5 | 3 行：`3 Docker 入门`、`2 Java基础怎么学`、`1 前端转AI全栈之MySQL` | `SELECT a.id AS 文章ID, a.title AS 文章标题 FROM article a LEFT JOIN system_user u ON u.id = a.user_id WHERE a.user_id = 1 ORDER BY a.id DESC LIMIT 0, 10;` |

### M7 关联查询

| 题号 | 预期结果 | 提示 |
| --- | --- | --- |
| M7-1 | 4 行：`(2, zhangsan, Java核心技术 卷I, 2026-02-15)`、`(4, wangwu, MySQL必知必会, 2026-02-24)`、`(10, wangwu, 史记, 2026-04-20)`、`(16, zhouba, Java核心技术 卷I, 2026-05-24)` | 三表 `INNER JOIN`：`borrow_record br` → `system_user u`（`br.user_id = u.id`）→ `book b`（`br.book_id = b.id`），`WHERE br.status = 0 ORDER BY br.due_date` |
| M7-2 | 4 行：`文学 5`、`计算机 4`、`历史 2`、`少儿 0` | `book_category c LEFT JOIN book b ON b.category_id = c.id AND b.deleted = 0 WHERE c.deleted = 0 GROUP BY c.id, c.name ORDER BY c.sort_no`；计数写 `COUNT(b.id)`，写 `COUNT(*)` 会把空分类算成 1 |
| M7-3 | 1 行：`(10, 计算机网络：自顶向下方法)` | `book b LEFT JOIN borrow_record br ON br.book_id = b.id WHERE b.deleted = 0 AND b.status = 1 AND br.id IS NULL` |
| M7-4 | 1 行：`(4, wangwu)` | `system_user u LEFT JOIN article a ON a.user_id = u.id AND a.deleted = 0 WHERE u.deleted = 0 AND a.id IS NULL`；如果把 `a.deleted = 0` 写到 WHERE 里，没文章的用户也会被过滤掉 |
| M7-5 | 5 行：`book:add 新增图书`、`book:edit 编辑图书`、`book:view 查看图书`、`borrow:audit 借阅审核`、`borrow:view 查看借阅记录` | 四表 `INNER JOIN` + `DISTINCT`，`WHERE u.username = 'zhangsan' AND u.deleted = 0 ORDER BY p.code` |

### M8 关系运算

| 题号 | 预期结果 | 提示 |
| --- | --- | --- |
| M8-1 | 3 行：`(3, lisi, NULL, lisi@library.test)`、`(4, wangwu, NULL, NULL)`、`(7, zhouba, 13800000007, NULL)` | `WHERE deleted = 0 AND (mobile IS NULL OR email IS NULL)`；括号不能省 |
| M8-2 | 3 行：`(1, admin)`、`(2, zhangsan)`、`(6, sunqi)` | `mobile IS NOT NULL AND email IS NOT NULL AND deleted = 0` |
| M8-3 | 7 行，文章 id：1、2、3、4、5、8、9 | `WHERE user_id IN (1, 2, 6) AND deleted = 0 ORDER BY id` |
| M8-4 | 3 行：`(1, admin, 13800000001)`、`(6, sunqi, 13800000006)`、`(7, zhouba, 13800000007)` | `deleted = 0 AND id NOT IN (2, 3) AND mobile IS NOT NULL`；不要写成 `id != 2 AND id != 3 OR mobile IS NOT NULL` |
| M8-5 | 4 行：`(2, 三体, 23.00, 4)`、`(4, MySQL必知必会, 39.00, 0)`、`(8, 活着, 28.00, 10)`、`(9, 围城, 36.10, 0)` | `WHERE deleted = 0 AND status = 1 AND (price < 30 OR stock = 0)`；括号不加会把未删除的下架书（百年孤独）也查出来 |

### M9 子查询

| 题号 | 预期结果 | 提示 |
| --- | --- | --- |
| M9-1 | 7 行，文章 id 4~10：`(4, 2, MyBatis 分页查询)`、`(5, 2, Spring Boot 起步)`、`(6, 3, 第一条博客)`、`(7, 5, 赵六的随笔)`、`(8, 6, 线程入门笔记)`、`(9, 6, 反射有什么用)`、`(10, 7, 图书管理系统中的 Redis)` | 文档原句是 `WHERE user_id IN (SELECT id FROM user WHERE id != 1)`；本库把 `user` 换成了 `system_user`，再加上 `deleted = 0` 和 `ORDER BY id` |
| M9-2 | a) 6 行：(1 admin 你好哇)、(2 zhangsan 你好哇)、(3 lisi 你好哇)、(4 wangwu 你好哇)、(6 sunqi 你好哇)、(7 zhouba 你好哇)；b) 1 行：发布数 = 3 | a) `SELECT id AS 用户ID, username AS 用户名, '你好哇' AS 自定义字段 FROM system_user WHERE deleted = 0 ORDER BY id;` b) `SELECT COUNT(id) AS 发布数 FROM article WHERE user_id = 1 AND deleted = 0;` |
| M9-3 | 6 行：`(1, admin, 3)`、`(2, zhangsan, 2)`、`(3, lisi, 1)`、`(4, wangwu, 0)`、`(6, sunqi, 2)`、`(7, zhouba, 1)` | 在 SELECT 字段里写 `(SELECT COUNT(a.id) FROM article a WHERE a.user_id = u.id AND a.deleted = 0) AS 发布数`；外层 `WHERE u.deleted = 0 ORDER BY u.id`。关键就是文档说的“动态化条件”：内层引用外层的 `u.id` |
| M9-4 | 2 行：`(2, zhangsan)`、`(6, sunqi)` | 三层条件：`id IN (SELECT user_id FROM borrow_record WHERE book_id IN (SELECT id FROM book WHERE author = '刘慈欣'))`，外层带 `deleted = 0`（赵六被排除）和 `ORDER BY id` |
| M9-5 | 3 行：`(2, zhangsan)`、`(3, lisi)`、`(4, wangwu)` | `WHERE u.deleted = 0 AND EXISTS (SELECT 1 FROM borrow_record br WHERE br.user_id = u.id AND br.status = 2)` |
| M9-6 | 1 行：`(6, sunqi)`；思考题：**不能**，`NOT IN (..., NULL)` 的结果恒为 UNKNOWN，整条查询返回空集；可以改用 `NOT EXISTS`，或在子查询里加 `WHERE user_id IS NOT NULL` | `id NOT IN (SELECT user_id FROM system_user_role WHERE deleted = 0)`，注意要和 M5-4 的插入互不影响时先重置 |

### M10 分组与统计函数

| 题号 | 预期结果 | 提示 |
| --- | --- | --- |
| M10-1 | 3 行：`(1, admin, 3)`、`(2, zhangsan, 2)`、`(6, sunqi, 2)` | `system_user u LEFT JOIN article a ON a.user_id = u.id AND a.deleted = 0 WHERE u.deleted = 0 GROUP BY u.id, u.username HAVING 发布数 > 1 ORDER BY 发布数 DESC, u.id`。分组字段 `u.id, u.username` 与 SELECT 的非聚合字段保持一致 |
| M10-2 | 1 行：`(1, admin, 3)`；思考题：`WHERE` 在分组**之前**执行，那时「发布数」还没算出来，所以不能用它过滤；`u.id` 是原表字段，分组前就存在，可以在 WHERE 里用 | 把 M10-1 的 `HAVING` 换成 `WHERE u.id = 1`（去掉 HAVING） |
| M10-3 | 1 行：`book_kinds=10, total_stock=33, max_price=358.20, min_price=23.00, avg_price=99.90` | `SELECT COUNT(*) , SUM(stock), MAX(price), MIN(price), ROUND(AVG(price), 2) FROM book WHERE deleted = 0 AND status = 1;` |
| M10-4 | 3 行：`(历史, 2, 223.10)`、`(计算机, 4, 101.50)`、`(文学, 4, 36.70)` | `book_category c INNER JOIN book b ON b.category_id = c.id WHERE c.deleted = 0 AND b.deleted = 0 AND b.status = 1 GROUP BY c.id, c.name ORDER BY avg_price DESC` |
| M10-5 | 11 行：`(8, 活着, 4)`、`(2, 三体, 3)`、`(3, Java核心技术 卷I, 3)`、`(1, 红楼梦, 2)`、`(4, MySQL必知必会, 2)`、`(5, 深入理解Java虚拟机, 2)`、`(6, 史记, 2)`、`(7, 明朝那些事儿, 1)`、`(9, 围城, 1)`、`(10, 计算机网络：自顶向下方法, 0)`、`(11, 百年孤独, 0)` | `book b LEFT JOIN borrow_record br ON br.book_id = b.id WHERE b.deleted = 0 GROUP BY b.id, b.title ORDER BY borrow_count DESC, b.id`；`COUNT(br.id)` 不统计 NULL，所以没借过的书显示 0 |
| M10-6 | 3 行：`(0, 借阅中, 4, 0.00)`、`(1, 已归还, 11, 0.00)`、`(2, 逾期, 5, 38.40)` | `CASE status WHEN 0 THEN '借阅中' WHEN 1 THEN '已归还' ELSE '逾期' END AS status_label`，`GROUP BY status ORDER BY status` |

### M11 事务

| 题号 | 预期结果 | 提示 |
| --- | --- | --- |
| M11-1 | 借阅记录新增 1 行（book_id=10）；`book` 表 id=10 的 `stock` 从 3 变为 2 | `START TRANSACTION;` → `INSERT INTO borrow_record (user_id, book_id, borrow_date, due_date, return_date, status, fine, created_at) VALUES (2, 10, '2026-06-20 09:00:00', '2026-07-04', NULL, 0, 0.00, '2026-06-20 09:00:00');` → `UPDATE book SET stock = stock - 1, updated_at = '2026-06-20 09:00:00' WHERE id = 10 AND stock > 0;` → `COMMIT;` |
| M11-2 | 回滚后 `book.stock` 仍为 0；`borrow_record` 总行数仍为 20（book_id=4 仍只有原来那 1 条，没有新增）；之后重新执行 `01_seed.sql` 复位 | `START TRANSACTION;` → INSERT（user_id=4, book_id=4）→ `UPDATE book SET stock = stock - 1 WHERE id = 4 AND stock > 0;`（影响 0 行）→ `ROLLBACK;` |
| M11-3 | 概念题参考：① A 原子性——借书的两步要么都成功要么都撤销；C 一致性——库存与借阅记录始终对得上；I 隔离性——两个同时借最后一本书的人互不干扰；D 持久性——COMMIT 后数据落盘。② 并发下“先查后改”有竞态（两人都查到 stock=1），`stock = stock - 1 ... AND stock > 0` 让数据库在行锁内完成判断和扣减，影响行数为 0 就说明抢光了。③ 漏写 WHERE 会把全表所有行都改了，而且这种修改已自动提交、事务救不回来（只能提前开事务并 ROLLBACK，或靠备份） | 用 M11-1 的借书场景把四个字母各套一句 |

---

## 3. 提交与批改

做完一个模块（或卡住想看讲解）就把 SQL 发给我，我按 **正确性 / 可读性 / 边界情况（NULL、逻辑删除、重复行）/ 性能意识** 逐题批改。参考答案不放在文件里，避免忍不住先看；你做完 20 题以上或明确说“想看答案”时，我再逐题展开。
