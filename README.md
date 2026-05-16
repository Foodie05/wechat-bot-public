# WeChat Bot (Frontend + Backend)

一个基于 **Spring Boot + Vue3** 的微信机器人项目，支持：

- 微信个人号接入（`gewechat` 通道）
- 多 AI 提供方配置（管理台可切换）
- 群聊/私聊触发规则
- 图片识别、图片生成、定时任务等能力

## 项目结构

- `backend/`：Spring Boot 后端（消息回调、AI 调用、管理 API）
- `frontend/`：Vue3 + Vite 管理台
- `docs/`：部署与使用文档

## 快速开始

### 1) 启动后端

```bash
cd backend
mvn -DskipTests clean package
java -jar target/ai-wechat-bot.jar
```

健康检查：

- `http://localhost:9919/api/health`

### 2) 启动前端

```bash
cd frontend
npm install
npm run dev
```

访问：

- `http://localhost:5173/`

前端已默认代理：`/api -> http://localhost:9919`

## Docker 一键启动

```bash
docker compose up -d --build
```

默认访问：

- 管理台：`http://localhost:8081/`
- 后端 API：`http://localhost:9919/`

更多说明见 [docs/DEPLOY_DOCKER.md](docs/DEPLOY_DOCKER.md)。

## 配置说明

- 微信通道参数可在管理台配置，或通过 `backend/config.json` 初始化。
- AI 提供方建议通过管理台录入（避免硬编码在仓库中）。
- 生产环境请用环境变量注入敏感信息（示例）：

```bash
export ADMIN_AUTH_USERNAME="admin"
export ADMIN_AUTH_PASSWORD="<strong-password>"
export OPENAI_API_KEY="<your-api-key>"
export RAGFLOW_API_KEY="<your-ragflow-api-key>"
```

## 安全建议（公开仓库必看）

- 不要提交任何真实 `token`、`apiKey`、`password`。
- 不要提交运行期数据库文件（已在 `.gitignore` 忽略 `*.db`）。
- 建议上线前轮换所有测试密钥。

## 许可证

本项目沿用仓库内现有许可证与声明文件。
