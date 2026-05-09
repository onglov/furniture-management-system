CREATE TABLE IF NOT EXISTS furniture_category (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  category_name VARCHAR(100) NOT NULL,
  category_desc VARCHAR(255),
  sort INT DEFAULT 0,
  status INT DEFAULT 1
);

CREATE TABLE IF NOT EXISTS furniture_product (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  product_name VARCHAR(120) NOT NULL,
  product_code VARCHAR(80) NOT NULL UNIQUE,
  category_id BIGINT NOT NULL DEFAULT 1,
  price DECIMAL(10,2) NOT NULL DEFAULT 0.00,
  stock INT NOT NULL DEFAULT 0,
  description TEXT,
  material VARCHAR(100),
  color VARCHAR(100),
  size VARCHAR(100),
  image_url VARCHAR(500),
  status INT DEFAULT 1,
  sales_volume INT DEFAULT 0,
  create_time BIGINT,
  update_time BIGINT,
  INDEX idx_furniture_category_id (category_id),
  INDEX idx_furniture_status (status)
);

ALTER TABLE furniture_product ADD COLUMN material VARCHAR(100);
ALTER TABLE furniture_product ADD COLUMN color VARCHAR(100);
ALTER TABLE furniture_product ADD COLUMN size VARCHAR(100);

CREATE TABLE IF NOT EXISTS user (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(80) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  email VARCHAR(120),
  phone VARCHAR(40),
  status INT DEFAULT 1,
  create_time BIGINT,
  update_time BIGINT
);

CREATE TABLE IF NOT EXISTS role (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  role_name VARCHAR(80) NOT NULL UNIQUE,
  description VARCHAR(255),
  status INT DEFAULT 1,
  create_time BIGINT,
  update_time BIGINT
);

CREATE TABLE IF NOT EXISTS permission (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  permission_name VARCHAR(100) NOT NULL,
  permission_desc VARCHAR(255),
  url VARCHAR(255),
  create_time BIGINT,
  update_time BIGINT
);

CREATE TABLE IF NOT EXISTS user_role (
  user_id BIGINT NOT NULL,
  role_id BIGINT NOT NULL,
  PRIMARY KEY (user_id, role_id)
);

CREATE TABLE IF NOT EXISTS role_permission (
  role_id BIGINT NOT NULL,
  permission_id BIGINT NOT NULL,
  PRIMARY KEY (role_id, permission_id)
);

CREATE TABLE IF NOT EXISTS orders (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  order_no VARCHAR(80) NOT NULL UNIQUE,
  user_id BIGINT,
  user_name VARCHAR(80),
  total_amount DECIMAL(10,2) DEFAULT 0.00,
  order_status INT DEFAULT 0,
  consignee VARCHAR(80),
  consignee_phone VARCHAR(40),
  consignee_address VARCHAR(255),
  payment_method VARCHAR(80),
  remark VARCHAR(500),
  create_time BIGINT,
  update_time BIGINT,
  INDEX idx_orders_user_id (user_id),
  INDEX idx_orders_status (order_status)
);

CREATE TABLE IF NOT EXISTS order_detail (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  order_id BIGINT NOT NULL,
  product_id BIGINT NOT NULL,
  product_name VARCHAR(120),
  product_code VARCHAR(80),
  price DECIMAL(10,2) DEFAULT 0.00,
  quantity INT DEFAULT 1,
  subtotal DECIMAL(10,2) DEFAULT 0.00,
  image_url VARCHAR(500),
  INDEX idx_order_detail_order_id (order_id)
);

CREATE TABLE IF NOT EXISTS announcement (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(150) NOT NULL,
  content TEXT,
  user_id BIGINT,
  create_time DATETIME,
  update_time DATETIME,
  status INT DEFAULT 1
);
