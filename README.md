# CodeCube

<p align="center">
  <img src="code-cube-frontend/public/favicon-large.svg" alt="CodeCube Logo" width="120" />
</p>

CodeCube 是一个面向开发者的智能代码生成与质量检测平台，融合了 AI 技术，支持多语言代码生成、质量检查、历史记录管理等功能。项目采用前后端分离架构，后端基于 Spring Boot，前端基于 Vue 3，具备良好的扩展性和易用性。

---

## 项目亮点
- **🤖 智能代码生成**: 支持HTML、多文件项目、Vue项目等多种生成模式
- **🎯 智能路由**: AI根据用户描述自动分析需求，选择最适合的代码生成类型
- 🧩 **可视化应用编辑**：通过点击展示的界面定位需修改部分，输入需求即可按照用户意愿实现精准的修改。
- 📊 **自动化质量分析**：集成代码质量检查系统，自动智能识别潜在问题并自己迭代优化代码直至无错误。
- 🗂️ **应用代码下载与一键部署**：生成的应用支持下载其源码，且生成的应用支持一键部署至服务器并能访问。

---

## 技术架构

### 后端
- **Spring Boot 3.5.4**：主框架，简化开发与部署。
- **Java 21**：高性能、现代化语言特性。
- **MySQL**：持久化存储，支持多表结构。
- **Redis**：会话与缓存管理，提升系统性能。
- **SpringDoc OpenAPI & Knife4j**：自动生成 RESTful API 文档，便于前后端联调与第三方集成。
- **LangChain4j**：AI开发集成框架。
- **MyBatis-Flex**：简化数据库操作。
- **Caffeine**： 高性能缓存。

### 前端
- **Vue 3 + TypeScript**：现代化响应式框架，类型安全。
- **Ant Design Vue**：高质量 UI 组件库，提升用户体验。
- **Pinia**：轻量级状态管理。
- **Vue Router**：前端路由管理。
- **Axios**：高效的 HTTP 请求库。
- **Markdown-it & Highlight.js**：支持 Markdown 渲染与代码高亮。
- **Vite**：极速开发与构建工具。
- **OpenAPI 自动类型生成**：后端接口类型自动同步到前端，提升开发效率。

## AI 能力
- **代码生成**：集成大语言模型（LLM），支持多语言、多文件代码生成。
- **代码质量检测**：自动化代码质量分析，输出改进建议。
- **Prompt 驱动**：通过可配置的 prompt 文件，灵活调整 AI 行为。
- **历史记录管理**：保存与检索用户的代码生成与质量检测历史。

## 架构
## 系统架构图

![系统架构图](code-cube-frontend/public/architecture.svg)

## 目录结构
```
code-cube/
├── code-cube-frontend/    # 前端源码（Vue 3）
├── src/                   # 后端源码（Java/Spring Boot）
│   ├── main/java/         # Java 业务代码
│   ├── main/resources/    # 配置、Mapper、Prompt、静态资源
│   └── test/              # 测试代码
├── sql/                   # 数据库建表脚本
├── tmp/                   # 代码生成与部署临时文件
├── public/                # 前端静态资源
├── pom.xml                # Maven 配置
└── README.md              # 项目说明文档
```

## 快速开始

### 环境准备
- JDK 21+
- Node.js 18+
- MySQL 8+
- Redis 6+
- LangChain4j 1.1.0


### 后端启动
```bash
mvnw spring-boot:run
```

### 前端启动
```bash
cd code-cube-frontend
npm install
npm run dev
```

### 数据库初始化
执行 `sql/create_table.sql` 初始化数据库。

## API 文档
- 访问 `/api/doc.html` 查看自动生成的接口文档（Knife4j）。

## 🖼️ 界面预览
### 首页
![首页](code-cube-frontend/public/主页.png)

### 对话页

![推荐页](code-cube-frontend/public/生成网站.png)

### 可视化修改

![可视化修改](code-cube-frontend/public/可视化修改.png)

### 部署网站

![部署网站](code-cube-frontend/public/部署.png)

### 应用管理页面

![应用管理页面](code-cube-frontend/public/应用管理.png)

### 用户管理页面

![用户管理页面](code-cube-frontend/public/用户管理.png)

### 注册页面

![注册页面](code-cube-frontend/public/注册.png)

### 登录页面

![登录页面](code-cube-frontend/public/登录.png)





## License
MIT

---

> 本项目致力于打造智能化、自动化的开发辅助平台，助力开发者高效创作与协作。
