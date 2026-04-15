# 算力租赁管理系统 — Claude Code 项目指南

## 项目概述
毕业设计项目，包含后端 API 服务与前端管理界面。支持三种角色：用户（租户）、管理员、检修人员。

## 目录结构

```
computing_resources/          # 后端（当前目录）
  src/main/java/com/cr/computing_resources/
    controller/               # REST API 控制器
    service/                  # Service 接口与实现
    mapper/                   # MyBatis-Plus Mapper 接口
    entity/                   # 数据库实体类
    dto/                      # 请求参数 DTO
    vo/                       # 响应视图对象 VO
    common/                   # Result、JwtUtil、拦截器、上下文等
    exception/                # 全局异常与业务异常
    config/                   # WebMvcConfig（CORS、拦截器）
  src/main/resources/
    application.yml           # 数据库配置
    com/cr/computing_resources/mapper/*.xml

computing_resources_ui/       # 前端（同级目录）
  src/
    api/                      # 按模块封装的 axios 请求
    views/                    # 页面视图（login / user / admin / inspector）
    stores/user.js            # Pinia 用户状态（token / role / userInfo）
    utils/request.js          # axios 实例（baseURL=/api，带 JWT 拦截）
    router/index.js           # 路由与角色权限守卫
  vite.config.js              # 开发代理 /api -> localhost:8080
```

## 技术栈

- **后端**：Spring Boot 4.0.5 + Java 21 + MyBatis-Plus 3.5.15 + MySQL + JWT (auth0)
- **前端**：Vue 3.5 + Vite 8 + Element Plus 2.13 + Pinia 3 + Vue-Router 4 + ECharts 6

## 开发约定

### 后端
- 统一返回 `Result<T>`（code=200 成功，500 业务错误）
- 控制器路径统一前缀 `/api`
- 权限控制：
  - `AuthInterceptor` 全局拦截，校验 JWT
  - `@RequireRole({"ADMIN","USER"})` 标注在方法或类上控制角色访问
  - `UserContext.getUserId()` / `getRole()` 获取当前登录用户
- 业务异常统一抛 `BusinessException`，由全局异常处理返回 Result.error
- 实体主键：数字型用 `IdType.AUTO`，字符型（如 equipmentId）用 `@TableId` 默认
- Mapper XML 放在 `resources/com/cr/computing_resources/mapper/**/*.xml`

### 前端
- API 请求全部走 `src/utils/request.js`，不要直接引入 axios
- 路由元信息 `meta.role` 用于权限守卫，值与后端 JWT role 一致：`USER` / `ADMIN` / `INSPECTOR`
- 页面布局：三种角色各有一个 Layout（`UserLayout.vue` / `AdminLayout.vue` / `InspectorLayout.vue`）
- 图标使用 `@element-plus/icons-vue`
- 开发时前端端口 `5173`，通过 Vite proxy 转发 `/api` 到后端 `8080`

## 常用命令

```bash
# 后端启动
./mvnw spring-boot:run

# 前端启动（在项目同级目录 computing_resources_ui 下）
cd ../computing_resources_ui && npm run dev

# 前端构建
cd ../computing_resources_ui && npm run build
```

## 数据库配置

`src/main/resources/application.yml`：
- URL: `jdbc:mysql://localhost:3306/computing_resources`
- 用户名: `root`
- 密码: `12345678`

## 核心模块关系

- **Equipment**（设备）→ 被 **Reservation**（预约）引用 → 核销后生成 **Consume**（消费）
- **User** 通过充值修改 `userBalance`，同时写入 **TransactionLog**（流水）
- **Request**（报修工单）由用户/管理员发起，管理员审批
- **Inspection / Maintenance** 由检修人员操作，管理员可查看

## 注意事项
- 当前密码校验为明文比对，无加密处理
- JWT 有效期 24 小时，密钥硬编码在 `JwtUtil.java`
- 用户登录时账号为数字型 `userId`（如 `10001`）
