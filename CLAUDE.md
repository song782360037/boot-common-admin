# Boot Common Admin - AI 开发上下文

## 项目概述

基于 ruoyi-vue-pro 精简的后台管理系统，采用 Spring Boot 3.4 + JDK 21 + Vue3 + Element Plus 技术栈。

## 技术栈

| 层级 | 技术 | 版本 |
|------|------|------|
| 后端框架 | Spring Boot | 3.4.5 |
| JDK | OpenJDK | 21 |
| ORM | MyBatis Plus | 3.5.7 |
| 缓存 | Redis (Redisson) | 5.0+ |
| 前端框架 | Vue | 3.5+ |
| UI 组件 | Element Plus | 2.11+ |
| 构建工具 | Vite | 5.1+ |
| 状态管理 | Pinia | 2.1+ |

## 项目结构

```
boot-common-admin/
├── admin-dependencies/          # Maven BOM 依赖版本管理
├── admin-framework/             # 框架核心模块
│   ├── admin-common/                   # 公共工具类、通用定义
│   ├── admin-spring-boot-starter-web/  # Web 配置、全局异常处理
│   ├── admin-spring-boot-starter-security/  # 认证授权
│   ├── admin-spring-boot-starter-mybatis/   # 数据库访问
│   ├── admin-spring-boot-starter-redis/     # Redis 缓存
│   ├── admin-spring-boot-starter-mq/        # 消息队列
│   ├── admin-spring-boot-starter-job/       # 定时任务
│   ├── admin-spring-boot-starter-excel/     # Excel 导入导出
│   ├── admin-spring-boot-starter-monitor/   # 监控
│   ├── admin-spring-boot-starter-protection/    # 限流/幂等/分布式锁
│   ├── admin-spring-boot-starter-websocket/     # WebSocket
│   ├── admin-spring-boot-starter-biz-tenant/    # 多租户
│   ├── admin-spring-boot-starter-biz-ip/        # IP 地区解析
│   └── admin-spring-boot-starter-biz-data-permission/  # 数据权限
├── admin-module-system/         # 系统管理模块（用户、角色、权限等）
├── admin-module-infra/          # 基础设施模块（代码生成、文件、任务等）
├── admin-server/                # 服务启动入口
├── admin-vue3/                  # 前端项目
├── sql/                         # 数据库脚本
└── script/                      # 部署脚本
```

## 后端开发规范

### 包名结构

```
cn.admin.boot
├── framework.[组件名]     # 框架层（如 security, mybatis, web）
├── module.[模块名]        # 业务模块层
│   ├── controller.admin   # 管理后台 Controller
│   ├── service            # Service 接口
│   ├── service.impl       # Service 实现
│   ├── dal.dataobject     # DO 实体类
│   ├── dal.mysql          # Mapper 接口
│   └── convert            # MapStruct 转换器
└── server                 # 启动模块
```

### 分层架构

```
Controller → Service → Mapper
     ↓           ↓         ↓
  VO/DTO       DO        SQL
```

- **Controller**: 仅处理参数校验和响应封装，不含业务逻辑
- **Service**: 业务逻辑处理，事务控制
- **Mapper**: 数据访问，继承 BaseMapperX

### 命名约定

| 类型 | 后缀 | 示例 |
|------|------|------|
| 控制器 | Controller | UserController |
| 服务接口 | Service | UserService |
| 服务实现 | ServiceImpl | UserServiceImpl |
| 数据对象 | DO | UserDO |
| 请求对象 | ReqVO | UserCreateReqVO |
| 响应对象 | RespVO | UserRespVO |
| 转换器 | Convert | UserConvert |
| Mapper | Mapper | UserMapper |

### API 规范

- 统一前缀: `/admin-api`
- 返回格式: `CommonResult<T>`
- 参数校验: JSR-303 注解
- 文档: SpringDoc (Knife4j)

### 异常处理

```java
// 抛出业务异常
throw exception(USER_NOT_EXISTS);

// ErrorCode 定义在各模块的 ErrorCodeConstants 中
```

## 前端开发规范

### 目录结构

```
admin-vue3/src/
├── api/          # 接口定义，按模块划分
├── components/   # 全局通用组件
├── views/        # 业务页面
├── store/        # Pinia 状态管理
├── router/       # 路由配置
├── hooks/        # 组合式函数
├── utils/        # 工具函数
├── config/       # 全局配置（含 Axios）
└── layout/       # 布局组件
```

### 编码规范

- 使用 `<script setup lang="ts">` 组合式 API
- 组件名使用大驼峰: `UserList.vue`
- API 文件按模块组织: `api/system/user/index.ts`

### 请求封装

```typescript
import request from '@/config/axios'

// GET 请求
export const getUser = (id: number) => request.get({ url: '/system/user/get', params: { id } })

// POST 请求
export const createUser = (data: UserVO) => request.post({ url: '/system/user/create', data })
```

### 路由权限

- 静态路由: `router/modules/remaining.ts`
- 动态路由: 后端菜单配置，自动生成

## 常用命令

### 后端

```bash
# 启动（开发环境）
mvn spring-boot:run -pl admin-server

# 打包
mvn clean package -DskipTests
```

### 前端

```bash
cd admin-vue3

# 安装依赖
pnpm install

# 开发模式
npm run dev

# 构建生产包
npm run build:pro

# 代码检查
npm run lint
```

## 配置文件

### 后端多环境

- `application.yaml` - 通用配置
- `application-local.yaml` - 本地开发
- `application-dev.yaml` - 开发环境
- `application-prod.yaml` - 生产环境

### 前端多环境

- `.env` - 通用配置
- `.env.dev` - 开发环境
- `.env.prod` - 生产环境

## 代码生成

1. 管理后台 → 基础设施 → 代码生成
2. 导入数据库表
3. 配置生成选项
4. 预览/下载代码

## 注意事项

1. **不要直接修改 admin-framework** 中的代码，除非是框架级别的通用功能
2. **业务代码放在 admin-module-*** 中
3. **新增模块参考 admin-module-system 的结构**
4. **前端新增页面需要在后台配置菜单和权限**
