INSERT IGNORE INTO furniture_category (id, category_name, category_desc, sort, status) VALUES
(1, '沙发', '客厅沙发类家具', 1, 1),
(2, '床', '卧室床类家具', 2, 1),
(3, '桌子', '餐桌、书桌、茶几等桌类家具', 3, 1),
(4, '椅子', '餐椅、办公椅、休闲椅等', 4, 1),
(5, '柜子', '衣柜、书柜、电视柜等', 5, 1),
(6, '其他', '其他家具', 99, 1);

INSERT IGNORE INTO role (id, role_name, description, status, create_time, update_time) VALUES
(1, 'ADMIN', '系统管理员', 1, UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
(2, 'USER', '普通用户', 1, UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000);

INSERT IGNORE INTO user (id, username, password, email, phone, status, create_time, update_time) VALUES
(1, 'admin', 'admin123', 'admin@example.com', '13800000000', 1, UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000);

INSERT IGNORE INTO user_role (user_id, role_id) VALUES (1, 1);

INSERT IGNORE INTO permission (id, permission_name, permission_desc, url, create_time, update_time) VALUES
(1, '首页', 'dashboard:view', '/dashboard', UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
(2, '家具管理', 'furniture:manage', '/furniture', UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
(3, '订单管理', 'order:manage', '/order', UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
(4, '用户管理', 'user:manage', '/user', UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000);

INSERT IGNORE INTO role_permission (role_id, permission_id) VALUES
(1, 1), (1, 2), (1, 3), (1, 4);

INSERT IGNORE INTO furniture_product
(id, product_name, product_code, category_id, price, stock, description, material, color, size, image_url, status, sales_volume, create_time, update_time)
VALUES
(1, '北欧三人沙发', 'SF-001', 1, 2999.00, 12, '适合客厅使用的三人位布艺沙发，坐感舒适，便于日常打理。', '布艺', '浅灰色', '2100*900*850mm', '', 1, 8, UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
(2, '实木餐桌', 'TB-001', 3, 1699.00, 20, '六人位实木餐桌，结构稳定，适合家庭餐厅和小型会客空间。', '实木', '原木色', '1600*800*760mm', '', 1, 15, UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000);

INSERT IGNORE INTO announcement (id, title, content, user_id, create_time, update_time, status) VALUES
(1, '系统上线', '家具信息管理系统已完成基础数据初始化。', 1, NOW(), NOW(), 1);
