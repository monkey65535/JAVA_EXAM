-- ============================================================
-- 图书馆借阅系统 · 初始化脚本（建库 + 建表）
-- 严格对照《3. mysql数据库》各节：
--   · 建表语句   -> system_user（字段、注释、通用字段与文档标注图一致）
--   · 一对多     -> system_menu 1──N system_menu_func
--   · 多对多     -> system_user N──N system_role（system_user_role）
--                   system_role N──N system_permission（system_role_permission）
--   · 文档示例表 -> article（发布数 / 子查询 / GROUP BY HAVING 示例用）
--   · 综合练习表 -> book_category / book / borrow_record（关联查询、分组、事务）
-- 用法：mysql -uroot -p < 00_init.sql
-- 注意：会先删除同名数据库 library_db，仅用于本地练习！
-- ============================================================

DROP DATABASE IF EXISTS `library_db`;
CREATE DATABASE `library_db` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `library_db`;

-- ------------------------------------------------------------
-- 1. system_user（对照文档「建表语句」标注图）
-- ------------------------------------------------------------
CREATE TABLE `system_user` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '用户名',
  `emp_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '工号',
  `birthday` date DEFAULT NULL COMMENT '生日',
  `gender` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '性别',
  `email` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '邮箱',
  `email_digest` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '邮箱摘要',
  `mobile` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '手机号码',
  `mobile_digest` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '手机号码摘要',
  `avatar` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '头像',
  `password` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '密码',
  `salt` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '密码盐',
  `fixed` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否为固定用户',
  `created_by` int DEFAULT NULL COMMENT '创建人',
  `created_at` datetime NOT NULL COMMENT '创建时间',
  `updated_by` int DEFAULT NULL COMMENT '更新人',
  `updated_at` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否已删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1026 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='系统用户';

-- ------------------------------------------------------------
-- 2. system_role（对照文档「多对多：用户、角色和权限」图）
-- ------------------------------------------------------------
CREATE TABLE `system_role` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `code` varchar(50) NOT NULL COMMENT '角色编码',
  `name` varchar(50) NOT NULL COMMENT '角色名称',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `fixed` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否为固定角色',
  `created_by` int DEFAULT NULL COMMENT '创建人',
  `created_at` datetime NOT NULL COMMENT '创建时间',
  `updated_by` int DEFAULT NULL COMMENT '更新人',
  `updated_at` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否已删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_role_code` (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='系统角色';

-- ------------------------------------------------------------
-- 3. system_user_role（多对多中间表：用户 N──N 角色）
-- ------------------------------------------------------------
CREATE TABLE `system_user_role` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` int NOT NULL COMMENT '用户ID',
  `role_id` int NOT NULL COMMENT '角色ID',
  `created_by` int DEFAULT NULL COMMENT '创建人',
  `created_at` datetime NOT NULL COMMENT '创建时间',
  `updated_by` int DEFAULT NULL COMMENT '更新人',
  `updated_at` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否已删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_role` (`user_id`, `role_id`),
  CONSTRAINT `fk_user_role_user` FOREIGN KEY (`user_id`) REFERENCES `system_user` (`id`),
  CONSTRAINT `fk_user_role_role` FOREIGN KEY (`role_id`) REFERENCES `system_role` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='用户角色关联表（多对多）';

-- ------------------------------------------------------------
-- 4. system_permission（权限表）
-- ------------------------------------------------------------
CREATE TABLE `system_permission` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `code` varchar(100) NOT NULL COMMENT '权限编码',
  `name` varchar(50) NOT NULL COMMENT '权限名称',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `created_by` int DEFAULT NULL COMMENT '创建人',
  `created_at` datetime NOT NULL COMMENT '创建时间',
  `updated_by` int DEFAULT NULL COMMENT '更新人',
  `updated_at` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否已删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_permission_code` (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='系统权限';

-- ------------------------------------------------------------
-- 5. system_role_permission（多对多中间表：角色 N──N 权限）
-- ------------------------------------------------------------
CREATE TABLE `system_role_permission` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `role_id` int NOT NULL COMMENT '角色ID',
  `permission_id` int NOT NULL COMMENT '权限ID',
  `created_by` int DEFAULT NULL COMMENT '创建人',
  `created_at` datetime NOT NULL COMMENT '创建时间',
  `updated_by` int DEFAULT NULL COMMENT '更新人',
  `updated_at` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否已删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_role_permission` (`role_id`, `permission_id`),
  CONSTRAINT `fk_role_permission_role` FOREIGN KEY (`role_id`) REFERENCES `system_role` (`id`),
  CONSTRAINT `fk_role_permission_permission` FOREIGN KEY (`permission_id`) REFERENCES `system_permission` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='角色权限关联表（多对多）';

-- ------------------------------------------------------------
-- 6. system_menu（对照文档「一对多：菜单和菜单功能表设计」图）
-- ------------------------------------------------------------
CREATE TABLE `system_menu` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `parent_id` int DEFAULT NULL COMMENT '父菜单ID，顶级为 NULL',
  `permission_id` int DEFAULT NULL COMMENT '查看该菜单需要的权限ID',
  `name` varchar(50) NOT NULL COMMENT '菜单名称',
  `type` tinyint NOT NULL DEFAULT '1' COMMENT '类型：0目录 1菜单',
  `uri` varchar(200) DEFAULT NULL COMMENT '路由地址',
  `icon` varchar(100) DEFAULT NULL COMMENT '图标',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `disabled` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否禁用：1是 0否',
  `sort` int NOT NULL DEFAULT '0' COMMENT '排序：越小越靠前',
  `created_by` int DEFAULT NULL COMMENT '创建人',
  `created_at` datetime NOT NULL COMMENT '创建时间',
  `updated_by` int DEFAULT NULL COMMENT '更新人',
  `updated_at` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否已删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='系统菜单';

-- ------------------------------------------------------------
-- 7. system_menu_func（菜单功能表：通过 menu_id 属于某个菜单 -> 一对多）
-- ------------------------------------------------------------
CREATE TABLE `system_menu_func` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `menu_id` int NOT NULL COMMENT '所属菜单ID',
  `permission_id` int DEFAULT NULL COMMENT '功能对应的权限ID',
  `name` varchar(50) NOT NULL COMMENT '功能名称',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `created_by` int DEFAULT NULL COMMENT '创建人',
  `created_at` datetime NOT NULL COMMENT '创建时间',
  `updated_by` int DEFAULT NULL COMMENT '更新人',
  `updated_at` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否已删除',
  PRIMARY KEY (`id`),
  KEY `idx_menu_func_menu` (`menu_id`),
  CONSTRAINT `fk_menu_func_menu` FOREIGN KEY (`menu_id`) REFERENCES `system_menu` (`id`),
  CONSTRAINT `fk_menu_func_permission` FOREIGN KEY (`permission_id`) REFERENCES `system_permission` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='菜单功能';

-- ------------------------------------------------------------
-- 8. article（文档「增删改查 / 子查询 / 分组与统计」示例表：一个用户发布多篇文章）
-- ------------------------------------------------------------
CREATE TABLE `article` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` int NOT NULL COMMENT '发布者用户ID',
  `title` varchar(200) NOT NULL COMMENT '文章标题',
  `content` longtext COMMENT '文章内容',
  `created_at` datetime NOT NULL COMMENT '创建时间',
  `updated_at` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否已删除',
  PRIMARY KEY (`id`),
  KEY `idx_article_user` (`user_id`),
  CONSTRAINT `fk_article_user` FOREIGN KEY (`user_id`) REFERENCES `system_user` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='文章';

-- ------------------------------------------------------------
-- 9. book_category（一对多：一个分类下有多本书）
-- ------------------------------------------------------------
CREATE TABLE `book_category` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(50) NOT NULL COMMENT '分类名称',
  `sort_no` int NOT NULL DEFAULT '0' COMMENT '排序号：越小越靠前',
  `created_at` datetime NOT NULL COMMENT '创建时间',
  `deleted` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否已删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_category_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='图书分类';

-- ------------------------------------------------------------
-- 10. book
-- ------------------------------------------------------------
CREATE TABLE `book` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `isbn` varchar(20) NOT NULL COMMENT 'ISBN 编号',
  `title` varchar(100) NOT NULL COMMENT '书名',
  `author` varchar(50) DEFAULT NULL COMMENT '作者',
  `publisher` varchar(100) DEFAULT NULL COMMENT '出版社',
  `publish_date` date DEFAULT NULL COMMENT '出版日期',
  `price` decimal(10,2) NOT NULL DEFAULT '10.00' COMMENT '定价（元）',
  `total_stock` int NOT NULL DEFAULT '0' COMMENT '馆藏总数',
  `stock` int NOT NULL DEFAULT '0' COMMENT '可借库存',
  `category_id` int NOT NULL COMMENT '分类ID',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态：1上架 0下架',
  `created_at` datetime NOT NULL COMMENT '创建时间',
  `updated_at` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否已删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_book_isbn` (`isbn`),
  KEY `idx_book_category` (`category_id`),
  CONSTRAINT `fk_book_category` FOREIGN KEY (`category_id`) REFERENCES `book_category` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='图书';

-- ------------------------------------------------------------
-- 11. borrow_record（借阅记录：system_user 1──N borrow_record，book 1──N borrow_record）
-- ------------------------------------------------------------
CREATE TABLE `borrow_record` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` int NOT NULL COMMENT '借阅人ID',
  `book_id` int NOT NULL COMMENT '图书ID',
  `borrow_date` datetime NOT NULL COMMENT '借出时间',
  `due_date` date NOT NULL COMMENT '应还日期',
  `return_date` datetime DEFAULT NULL COMMENT '实际归还时间，NULL 表示尚未归还',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '状态：0借阅中 1已归还 2逾期',
  `fine` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '逾期罚款（元）',
  `created_at` datetime NOT NULL COMMENT '创建时间',
  `updated_at` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_borrow_user` (`user_id`),
  KEY `idx_borrow_book` (`book_id`),
  CONSTRAINT `fk_borrow_user` FOREIGN KEY (`user_id`) REFERENCES `system_user` (`id`),
  CONSTRAINT `fk_borrow_book` FOREIGN KEY (`book_id`) REFERENCES `book` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='借阅记录';
