# 1. 构建阶段 (使用 JDK 21 的 Maven 镜像)
FROM maven:3.9-eclipse-temurin-21 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
# 打包并跳过测试
RUN mvn clean package -DskipTests

# 2. 运行阶段 (使用 JRE 21 的运行环境)
FROM eclipse-temurin:21-jre
WORKDIR /app
# 把上一阶段打包好的 jar 复制过来
COPY --from=builder /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]