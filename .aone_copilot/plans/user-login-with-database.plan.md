### user-login-with-database ###
升级现有的用户登录功能，集成数据库（H2/MySQL），实现完整的用户认证和登录态管理，为后续的页面推荐功能提供基础。

## 实施计划

### 1. 添加数据库相关依赖
- 添加 Spring Data JPA 依赖
- 添加 H2 数据库依赖（开发环境）
- 添加 MySQL 驱动依赖（生产环境可选）
- 添加密码加密依赖（Spring Security Crypto）

### 2. 配置数据库连接
- 在 `application.properties` 中配置 H2 数据库连接
- 配置 JPA 相关属性（自动建表、SQL 日志等）
- 配置数据库初始化脚本

### 3. 升级 User 实体类
**文件**: `src/main/java/com/example/silence/entity/User.java`
- 添加 JPA 注解（@Entity、@Table、@Id、@GeneratedValue 等）
- 添加时间戳字段（创建时间、更新时间）
- 添加用户状态字段（启用/禁用）
- 添加用户角色字段（为推荐功能预留）
- 添加用户偏好字段（为推荐功能预留，如 JSON 格式存储）

示例字段：
```java
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String username;
    
    @Column(nullable = false)
    private String password; // 加密后的密码
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @Column(name = "is_enabled")
    private Boolean isEnabled = true;
    
    @Column(name = "role")
    private String role = "USER"; // USER, ADMIN
    
    @Column(name = "preferences", columnDefinition = "TEXT")
    private String preferences; // JSON 格式存储用户偏好
}
```

### 4. 创建 UserRepository
**文件**: `src/main/java/com/example/silence/repository/UserRepository.java`
- 创建 JPA Repository 接口
- 定义根据用户名查询的方法
- 定义根据用户状态查询的方法

### 5. 创建密码加密工具类
**文件**: `src/main/java/com/example/silence/config/PasswordEncoderConfig.java`
- 配置 BCryptPasswordEncoder Bean
- 用于密码加密和验证

### 6. 升级 UserService
**文件**: `src/main/java/com/example/silence/service/UserService.java`
- 注入 UserRepository 和 PasswordEncoder
- 实现基于数据库的用户认证
- 实现用户注册功能（密码加密存储）
- 实现用户信息更新功能
- 实现用户偏好设置功能（为推荐功能预留）
- 移除内存中的 HashMap 存储

### 7. 创建登录拦截器
**文件**: `src/main/java/com/example/silence/interceptor/LoginInterceptor.java`
- 实现 HandlerInterceptor 接口
- 检查用户登录状态
- 拦截未登录用户访问受保护页面

**文件**: `src/main/java/com/example/silence/config/WebConfig.java`
- 配置拦截器
- 设置拦截路径和排除路径

### 8. 升级 LoginController
**文件**: `src/main/java/com/example/silence/controller/LoginController.java`
- 更新登录逻辑，使用数据库验证
- 在 Session 中存储更多用户信息（id、role、preferences）
- 添加记住我功能（可选）
- 优化错误处理和用户提示

### 9. 创建用户注册功能
**文件**: `src/main/java/com/example/silence/controller/RegisterController.java`
- 创建注册页面路由
- 实现用户注册逻辑
- 验证用户名唯一性
- 密码强度验证

**文件**: `src/main/resources/templates/register.html`
- 创建用户注册页面
- 包含用户名、密码、确认密码输入框
- 添加表单验证

### 10. 创建数据库初始化脚本
**文件**: `src/main/resources/data.sql`
- 插入测试用户数据（密码已加密）
- 包含不同角色的用户（普通用户、管理员）

### 11. 创建用户偏好管理功能（为推荐功能预留）
**文件**: `src/main/java/com/example/silence/controller/UserPreferenceController.java`
- 创建用户偏好设置接口
- 保存和获取用户偏好数据

**文件**: `src/main/java/com/example/silence/dto/UserPreferenceDTO.java`
- 定义用户偏好数据传输对象
- 包含推荐相关的偏好字段

### 12. 更新欢迎页面
**文件**: `src/main/resources/templates/welcome.html`
- 显示更多用户信息（角色、注册时间等）
- 添加用户偏好设置入口
- 为后续推荐功能预留展示区域

### 13. 测试和验证
- 测试用户注册功能
- 测试用户登录功能（数据库验证）
- 测试登录拦截器
- 测试密码加密和验证
- 验证 Session 管理
- 测试用户偏好保存和读取

## 技术要点

### 密码安全
- 使用 BCrypt 算法加密密码
- 密码强度验证（最少8位，包含字母和数字）
- 防止 SQL 注入（使用 JPA 参数化查询）

### Session 管理
- Session 超时设置
- Session 中存储必要的用户信息
- 登出时清理 Session

### 数据库设计
- 用户表包含基础信息和扩展字段
- 为推荐功能预留 preferences 字段（JSON 格式）
- 添加索引优化查询性能

### 为推荐功能预留
- 用户偏好字段（preferences）
- 用户行为记录接口
- 用户角色和权限管理

## 预期效果

1. 用户数据持久化存储在数据库中
2. 密码安全加密存储
3. 完整的用户注册和登录流程
4. 基于拦截器的登录态验证
5. 用户偏好管理功能
6. 为后续推荐功能提供数据基础


updateAtTime: 2026/3/17 17:00:05

planId: 57cdc79b-9a3f-45fc-a20c-a9c91c3bc04a

plan_status: review