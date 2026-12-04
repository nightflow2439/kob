# KOB

Spring Boot 学习项目。当前环境：

- Java 21（Eclipse Temurin）
- Spring Boot 4.2.0
- Maven Wrapper（无需单独安装 Maven）

## 运行

在项目根目录执行：

```powershell
.\mvnw.cmd spring-boot:run
```

启动后访问：

- 首页：http://localhost:8080
- 示例接口：http://localhost:8080/hello?name=KOB

也可以在 Cursor 中打开 `KobApplication.java`，运行 `main` 方法。

## 常用命令

```powershell
.\mvnw.cmd test          # 跑测试
.\mvnw.cmd -DskipTests package   # 打包成 jar
```

## 项目结构

```
src/main/java/com/kob/
  KobApplication.java          # 启动类
  controller/HelloController.java
src/main/resources/
  application.properties       # 端口等配置
  static/index.html
```

之后加依赖时，编辑根目录的 `pom.xml`，保存后 Maven 会自动刷新。
