# 测试造数平台

团队测试同学使用的造数据 Web 平台：左侧为功能目录，右侧为对应功能页。技术栈：**Spring Boot 3 (Java 21)** + **Vue 3 + Vite + Element Plus**，前后端分离。

## 功能概览

| 菜单         | 说明 |
|--------------|------|
| 首页         | 欢迎与说明 |
| 批量工艺发布 | 批量新增工艺并发布建模到本地，输入工艺数据，输出成功即可 |
| 订单工艺查询 | 根据订单号查询该订单下工艺 ID，用于测试 |

当前后端接口为**占位实现**，接入真实业务服务后即可用于造数。

## 环境要求

- **JDK 21**（推荐 [Eclipse Temurin](https://adoptium.net/) 或 Oracle JDK）
- **Node.js 18+**（用于前端）

## 快速启动

### 1. 启动后端

```bash
cd backend
./mvnw spring-boot:run
```

Windows 下若没有 `mvnw`，可先安装 Maven，再执行：

```bash
cd backend
mvn spring-boot:run
```

后端默认运行在 **http://localhost:8080**。

### 2. 启动前端

```bash
cd frontend
npm install
npm run dev
```

前端默认运行在 **http://localhost:5173**，开发时请求会通过 Vite 代理到 `http://localhost:8080`。

浏览器访问 **http://localhost:5173** 即可使用。

## 项目结构

```
test_platform/
├── backend/                    # Spring Boot 后端
│   ├── src/main/java/com/testplatform/
│   │   ├── TestPlatformApplication.java
│   │   ├── config/             # CORS 等配置
│   │   ├── controller/         # 工艺、健康检查等接口
│   │   └── dto/                # 请求/响应 DTO
│   └── pom.xml
├── frontend/                   # Vue 3 前端
│   ├── src/
│   │   ├── api/                # 请求封装、craft 接口
│   │   ├── router/             # 路由（左侧菜单对应）
│   │   ├── views/              # 首页、批量工艺、订单工艺查询
│   │   ├── App.vue             # 布局：左侧菜单 + 右侧内容
│   │   └── main.js
│   ├── index.html
│   ├── vite.config.js          # 开发代理 /api -> 8080
│   └── package.json
└── README.md
```

## 接入真实业务

- **批量工艺发布**：在 `CraftController.batchPublish` 中调用你们的「批量新增工艺 + 发布建模到本地」服务，请求体已用 `CraftBatchRequest` 解析好。
- **订单工艺查询**：在 `CraftController.getOrderCraftId` 中根据 `orderId`（及可选 `craftCode`）调用查询服务，将返回的工艺 ID 填入 `OrderCraftResult` 即可。

按需调整 DTO 字段与前端表单，与现有接口对齐。

## 构建与部署

- **后端**：`cd backend && mvn clean package`，运行 `java -jar target/test-platform-backend-1.0.0.jar`。
- **前端**：`cd frontend && npm run build`，将 `dist/` 部署到 Nginx 或静态服务器；生产环境需将接口地址指向后端（或 Nginx 反向代理 `/api` 到后端）。
