# 用户登录功能使用指南

## 功能概述

本项目已成功集成了完整的用户登录认证系统，包括：
- ✅ 数据库持久化（H2 内存数据库）
- ✅ 密码加密存储（BCrypt）
- ✅ 用户注册功能
- ✅ 登录认证和会话管理
- ✅ 登录拦截器
- ✅ 用户偏好管理（为推荐功能预留）

## 技术栈

- **Spring Boot**: 4.0.3
- **Java**: 17
- **数据库**: H2（开发环境）/ MySQL（生产环境可选）
- **ORM**: Spring Data JPA
- **密码加密**: BCrypt
- **模板引擎**: Thymeleaf

## 快速开始

### 1. 启动应用

```bash
./mvnw spring-boot:run
```

或者在 IDE 中直接运行 `SilenceApplication.java`

### 2. 访问应用

- **登录页面**: http://localhost:8080/login
- **注册页面**: http://localhost:8080/register
- **H2 控制台**: http://localhost:8080/h2-console（开发环境）

### 3. 测试账号

应用启动时会自动初始化以下测试账号：

| 用户名 | 密码 | 角色 |
|--------|------|------|
| admin  | admin123 | ADMIN |
| user   | user123  | USER  |
| test   | test123  | USER  |

## 主要功能

### 用户注册

1. 访问 http://localhost:8080/register
2. 输入用户名和密码（密码至少6位）
3. 确认密码
4. 点击"注册"按钮
5. 注册成功后自动跳转到登录页面

### 用户登录

1. 访问 http://localhost:8080/login
2. 输入用户名和密码
3. 点击"登录"按钮
4. 登录成功后跳转到欢迎页面

### 会话管理

- 登录后，用户信息会存储在 Session 中
- Session 超时时间：30分钟
- 未登录用户访问受保护页面会自动跳转到登录页面

### 用户偏好管理

提供了 RESTful API 用于管理用户偏好（为推荐功能预留）：

- **获取用户偏好**: `GET /api/preferences`
- **更新用户偏好**: `POST /api/preferences`

## 数据库配置

### H2 数据库（默认）

```properties
spring.datasource.url=jdbc:h2:mem:silencedb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
```

### 切换到 MySQL

修改 `application.properties`：

```properties
# 注释掉 H2 配置
# spring.datasource.url=jdbc:h2:mem:silencedb
# spring.datasource.driverClassName=org.h2.Driver

# 添加 MySQL 配置
spring.datasource.url=jdbc:mysql://localhost:3306/silence?useSSL=false&serverTimezone=UTC
spring.datasource.driverClassName=com.mysql.cj.jdbc.Driver
spring.datasource.username=root
spring.datasource.password=your_password

# 修改 JPA 方言
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

## 数据库表结构

### users 表

| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | BIGINT | 主键，自增 |
| username | VARCHAR(50) | 用户名，唯一 |
| password | VARCHAR(255) | 加密后的密码 |
| created_at | TIMESTAMP | 创建时间 |
| updated_at | TIMESTAMP | 更新时间 |
| is_enabled | BOOLEAN | 是否启用 |
| role | VARCHAR(20) | 用户角色 |
| preferences | TEXT | 用户偏好（JSON格式） |

## 安全特性

1. **密码加密**: 使用 BCrypt 算法加密存储密码
2. **SQL 注入防护**: 使用 JPA 参数化查询
3. **会话管理**: 基于 Spring Session 的会话管理
4. **登录拦截**: 未登录用户无法访问受保护资源

## API 接口

### 用户认证

- `GET /login` - 显示登录页面
- `POST /login` - 处理登录请求
- `GET /logout` - 退出登录

### 用户注册

- `GET /register` - 显示注册页面
- `POST /register` - 处理注册请求

### 用户偏好

- `GET /api/preferences` - 获取当前用户偏好
- `POST /api/preferences` - 更新当前用户偏好

## 为推荐功能预留的扩展

### 用户偏好字段

`preferences` 字段以 JSON 格式存储用户偏好，可用于个性化推荐：

```json
{
  "theme": "dark",
  "language": "zh-CN",
  "interests": ["技术", "科学", "旅游"],
  "emailNotification": true
}
```

### 扩展建议

1. **用户行为记录**: 创建 `user_behavior` 表记录用户浏览、点击等行为
2. **推荐算法**: 基于用户偏好和行为数据实现推荐算法
3. **内容标签**: 为内容添加标签，便于匹配用户兴趣
4. **协同过滤**: 基于相似用户的行为进行推荐

## 项目结构

```
src/main/java/com/example/silence/
├── config/
│   ├── DataInitializer.java          # 数据初始化
│   ├── PasswordEncoderConfig.java    # 密码加密配置
│   └── WebConfig.java                 # Web 配置
├── controller/
│   ├── LoginController.java          # 登录控制器
│   ├── RegisterController.java       # 注册控制器
│   └── UserPreferenceController.java # 用户偏好控制器
├── dto/
│   └── UserPreferenceDTO.java        # 用户偏好 DTO
├── entity/
│   └── User.java                     # 用户实体
├── interceptor/
│   └── LoginInterceptor.java         # 登录拦截器
├── repository/
│   └── UserRepository.java           # 用户仓库
├── service/
│   └── UserService.java              # 用户服务
└── SilenceApplication.java           # 应用入口

src/main/resources/
├── templates/
│   ├── login.html                    # 登录页面
│   ├── register.html                 # 注册页面
│   └── welcome.html                  # 欢迎页面
└── application.properties            # 应用配置
```

## 常见问题

### Q: 如何修改 Session 超时时间？

A: 在 `application.properties` 中修改：
```properties
server.servlet.session.timeout=60m  # 60分钟
```

### Q: 如何添加新的用户角色？

A: 在 `User` 实体类中的 `role` 字段设置新角色，并在业务逻辑中进行权限判断。

### Q: 如何查看 H2 数据库内容？

A: 访问 http://localhost:8080/h2-console，使用以下配置：
- JDBC URL: `jdbc:h2:mem:silencedb`
- User Name: `sa`
- Password: (留空)

### Q: 密码加密后如何验证？

A: 使用 `PasswordEncoder.matches(rawPassword, encodedPassword)` 方法验证。

## 下一步开发建议

1. **邮箱验证**: 添加邮箱注册和验证功能
2. **找回密码**: 实现密码重置功能
3. **记住我**: 实现"记住我"功能
4. **第三方登录**: 集成 OAuth2（微信、支付宝等）
5. **用户资料**: 添加用户头像、昵称等个人信息
6. **权限管理**: 基于角色的访问控制（RBAC）
7. **推荐系统**: 基于用户偏好实现内容推荐

## 技术支持

如有问题，请查看：
- Spring Boot 文档: https://spring.io/projects/spring-boot
- Spring Data JPA 文档: https://spring.io/projects/spring-data-jpa
- Spring Security 文档: https://spring.io/projects/spring-security
