# 1. 构建阶段
FROM node:18-alpine AS builder
WORKDIR /app
COPY package*.json ./
RUN npm install
COPY . .
# 打包前端静态文件
RUN npm run build

# 2. 运行阶段 (使用 Nginx 部署)
FROM nginx:alpine
# 将打包好的 dist 目录复制过去
COPY --from=builder /app/dist /usr/share/nginx/html
# 【新增这一行】：用我们自己写的配置文件覆盖 Nginx 默认配置
COPY nginx.conf /etc/nginx/conf.d/default.conf
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
