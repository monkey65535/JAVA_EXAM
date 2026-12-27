INSERT INTO system_dict (id, name, code, scopes, remark, created_by, created_at, deleted) VALUES
(1, '用户状态', 'user_status', 'ADMIN', '用户状态字典', 1, '2026-01-01 10:00:00', 0),
(2, '性别', 'gender', 'ADMIN', '性别字典', 1, '2026-01-02 10:00:00', 0),
(3, '订单状态', 'order_status', 'USER', '订单状态字典', 1, '2026-01-03 10:00:00', 0),
(4, '支付方式', 'pay_type', 'USER', '支付方式字典', 1, '2026-01-04 10:00:00', 0),
(5, '管理员状态', 'admin_status', 'ADMIN', '管理员状态字典', 1, '2026-01-05 10:00:00', 0),
(6, '菜单类型', 'menu_type', 'ADMIN', '菜单类型字典', 1, '2026-01-06 10:00:00', 0);
ALTER TABLE system_dict ALTER COLUMN id RESTART WITH 100;

INSERT INTO system_dict_data (dict_id, label, data_value, sort_no, created_at) VALUES
(1, '正常', '1', 1, '2026-01-01 10:00:00'),
(1, '停用', '0', 2, '2026-01-01 10:00:00'),
(2, '男', 'M', 1, '2026-01-02 10:00:00');
