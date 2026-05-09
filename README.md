# 家具信息管理系统

这是一个基于 Spring Boot、MyBatis、MySQL 和 Vue 3 的家具信息管理系统。项目提供家具资料维护、订单管理、用户/角色/权限管理、公告管理，以及家具描述生成接口。

## 技术栈

- 后端：Spring Boot 3.3.4、MyBatis、Spring Security、MySQL
- 前端：Vue 3、Element Plus、Axios、Vite
- 部署：Docker Compose、Nginx

## 功能

- 家具列表、搜索、新增、编辑、删除
- 家具分类、价格、库存、状态、销量、图片地址和描述维护
- AI 描述生成接口：`POST /api/ai/generate-description`
- 后台管理页面：用户、角色、权限、订单、公告
- 启动时自动初始化基础表结构和演示数据

默认后台账号：

- 用户名：`admin`
- 密码：`admin123`

## 本地运行

先创建 MySQL 数据库：

```sql
CREATE DATABASE IF NOT EXISTS furniture_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

确认 `src/main/resources/application.properties` 中的数据库账号密码正确，然后启动后端：

```bash
mvn spring-boot:run
```

启动前端：

```bash
cd frontend
npm install
npm run dev
```

访问地址：

- 前端：`http://localhost:3000`
- 后端 API：`http://localhost:8080/api`
- 后台登录页：`http://localhost:8080/login`

## Docker 运行

```bash
docker compose up --build
```

访问：

- 前端：`http://localhost:3000`
- 后端：`http://localhost:8080`
- MySQL 映射端口：`localhost:3307`

## 主要接口

- `GET /api/furniture`
- `GET /api/furniture/{id}`
- `POST /api/furniture`
- `PUT /api/furniture/{id}`
- `DELETE /api/furniture/{id}`
- `GET /api/furniture/search?keyword={keyword}`
- `POST /api/ai/generate-description`
- `POST /api/ai/chat`
