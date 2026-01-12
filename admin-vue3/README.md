# Admin Vue3

基于 Vue3 + Element Plus + TypeScript 的管理后台前端项目。

## 技术栈

| 框架 | 说明 | 版本 |
|------|------|------|
| [Vue](https://cn.vuejs.org/) | 渐进式 JavaScript 框架 | 3.5+ |
| [Vite](https://cn.vitejs.dev/) | 下一代前端构建工具 | 5.1+ |
| [Element Plus](https://element-plus.org/zh-CN/) | Vue 3 组件库 | 2.11+ |
| [TypeScript](https://www.typescriptlang.org/) | JavaScript 超集 | 5.2+ |
| [Pinia](https://pinia.vuejs.org/) | Vue 状态管理 | 2.1+ |
| [Vue Router](https://router.vuejs.org/) | Vue 路由 | 4.2+ |
| [UnoCSS](https://uno.antfu.me/) | 原子化 CSS 引擎 | 0.57+ |
| [Iconify](https://icon-sets.iconify.design/) | 图标库 | 3.1+ |
| [VueUse](https://vueuse.org/) | Vue 组合式工具集 | 10.6+ |

## 环境要求

- Node.js >= 18.0.0
- pnpm >= 8.6.0 (推荐)

## 快速开始

```bash
# 安装依赖
pnpm install

# 启动开发服务器
npm run dev

# 构建生产版本
npm run build:pro

# 代码检查
npm run lint
```

## 目录结构

```
src/
├── api/          # 接口请求
├── assets/       # 静态资源
├── components/   # 全局组件
├── config/       # 全局配置
├── hooks/        # 组合式函数
├── layout/       # 布局组件
├── locales/      # 国际化
├── plugins/      # 插件
├── router/       # 路由配置
├── store/        # 状态管理
├── styles/       # 全局样式
├── utils/        # 工具函数
└── views/        # 页面视图
```

## 开发工具

推荐使用 VS Code，配合以下插件：

| 插件 | 功能 |
|------|------|
| Vue - Official | Vue 语言支持 |
| UnoCSS | UnoCSS 智能提示 |
| Iconify IntelliSense | 图标预览 |
| ESLint | 代码检查 |
| Prettier | 代码格式化 |

## 环境配置

| 文件 | 说明 |
|------|------|
| `.env` | 通用配置 |
| `.env.dev` | 开发环境 |
| `.env.prod` | 生产环境 |

## 开源协议

[MIT License](LICENSE)
