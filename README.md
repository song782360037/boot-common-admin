## 项目简介

**Boot Common Admin** 是一个基于 [ruoyi-vue-pro](https://gitee.com/zhijiantianya/ruoyi-vue-pro) 精简后的快速开发平台，保留核心的系统管理和基础设施功能，适用于中小型项目的快速启动。

采用 Spring Boot 3.4 + JDK 21 + Vue3 + Element Plus 技术栈，前后端分离架构。

## 技术栈

| 技术 | 版本 | 说明 |
|------|------|------|
| Spring Boot | 3.4.5 | 应用开发框架 |
| JDK | 21 | Java 运行环境 |
| MySQL | 5.7 / 8.0+ | 数据库 |
| MyBatis Plus | 3.5.7 | ORM 框架 |
| Redis | 5.0+ | 缓存 |
| Vue | 3.2 | 前端框架 |
| Element Plus | - | UI 组件库 |

## 项目结构

```
boot-common-admin
├── admin-dependencies         # Maven 依赖版本管理
├── admin-framework            # 框架拓展模块
│   ├── admin-common                    # 公共工具类
│   ├── admin-spring-boot-starter-web   # Web 配置
│   ├── admin-spring-boot-starter-security  # 安全认证
│   ├── admin-spring-boot-starter-mybatis   # 数据库访问
│   ├── admin-spring-boot-starter-redis     # Redis 缓存
│   ├── admin-spring-boot-starter-mq        # 消息队列
│   ├── admin-spring-boot-starter-job       # 定时任务
│   ├── admin-spring-boot-starter-excel     # Excel 导入导出
│   ├── admin-spring-boot-starter-monitor   # 监控
│   ├── admin-spring-boot-starter-protection    # 限流/幂等/分布式锁
│   ├── admin-spring-boot-starter-websocket     # WebSocket
│   ├── admin-spring-boot-starter-biz-tenant    # 多租户
│   ├── admin-spring-boot-starter-biz-ip        # IP 地区
│   └── admin-spring-boot-starter-biz-data-permission  # 数据权限
├── admin-module-system        # 系统功能模块
├── admin-module-infra         # 基础设施模块
├── admin-server               # 服务端启动入口
├── admin-vue3                 # 前端项目 (Vue3 + Element Plus)
├── sql                        # SQL 脚本
└── script                     # 部署脚本
```

## 内置功能

### 系统功能

| 功能 | 描述 |
|------|------|
| 用户管理 | 系统用户配置 |
| 角色管理 | 角色菜单权限分配，数据权限划分 |
| 菜单管理 | 配置系统菜单、操作权限、按钮权限 |
| 部门管理 | 组织机构管理，树结构展现 |
| 岗位管理 | 用户职务配置 |
| 字典管理 | 系统常用数据维护 |
| 租户管理 | SaaS 多租户功能 |
| 租户套餐 | 租户菜单权限配置 |
| 通知公告 | 系统通知公告发布 |
| 操作日志 | 系统操作日志记录 |
| 登录日志 | 系统登录日志记录 |

### 基础设施

| 功能 | 描述 |
|------|------|
| 代码生成 | 前后端代码生成，支持 CRUD |
| 系统接口 | Swagger API 文档 |
| 配置管理 | 系统动态配置 |
| 定时任务 | 在线任务调度管理 |
| 文件服务 | 支持 S3、本地、FTP 等多种存储 |
| API 日志 | 接口访问日志、异常日志 |
| MySQL 监控 | 数据库连接池监控 |
| Redis 监控 | Redis 使用情况监控 |

## 快速开始

### 后端启动

1. 导入 `sql` 目录下的 SQL 脚本
2. 修改 `admin-server` 中的数据库、Redis 配置
3. 运行 `AdminServerApplication` 启动类

### 前端启动

```bash
cd admin-vue3
npm install
npm run dev
```

## 开源协议

本项目采用 [MIT License](LICENSE) 开源协议。

## 致谢

本项目基于 [ruoyi-vue-pro](https://gitee.com/zhijiantianya/ruoyi-vue-pro) 项目精简而来，感谢原作者的开源贡献。
