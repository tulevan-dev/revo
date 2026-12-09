# Revo

Hệ thống ôn tập kiến thức sau buổi luyện Speaking với AI (Telegram Bot + Mini App + Backend).

Tài liệu: [docs/README.md](docs/README.md) · Quy tắc cho AI: [CLAUDE.md](CLAUDE.md)

## Cấu trúc

| Thư mục | Nội dung |
|---|---|
| `backend/` | Spring Boot 4.1, Java 21, modular monolith (`com.revo.<module>`) |
| `frontend/` | React, TypeScript, Vite, Tailwind |
| `deploy/` | Docker Compose |
| `contracts/` | JSON Schema và các contract dùng chung |
| `docs/` | Tài liệu dự án |

## Chạy local

Cần JDK 21, Node 24+ và Docker. Các lệnh dưới đây dùng PowerShell, bắt đầu từ gốc repo.

```powershell
# 1. PostgreSQL ở cổng 5433
docker compose -f deploy/docker-compose.dev.yml up -d --wait

# 2. Backend: http://localhost:8080/actuator/health
cd backend
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=local"

# 3. Frontend, ở terminal khác: http://localhost:5173
cd frontend
npm ci
npm run dev
```

Muốn đổi cổng hoặc tài khoản DB: copy `.env.example` thành `.env`, sửa, rồi thêm `--env-file .env` vào lệnh compose.

## Kiểm tra

```powershell
# Trong backend/ (cần Docker đang chạy cho Testcontainers)
.\mvnw.cmd verify
.\mvnw.cmd spotless:apply   # tự format Java

# Trong frontend/
npm run lint
npm test
npm run build
```
