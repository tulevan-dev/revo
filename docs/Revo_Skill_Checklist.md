# Revo — Skill Checklist & Knowledge Map

Phân loại: **CORE** (bắt buộc hiểu), **USEFUL**, **ADVANCED**, **OPTIONAL**, **OVERENGINEERING** (đừng làm bây giờ). Tick khi bạn **giải thích được bằng lời và có bằng chứng thực hành** (PR/test/log/drill).

## 1. Knowledge Map
| Kiến thức | Mức | Feature/Module | Task | Bằng chứng |
|---|---|---|---|---|
| HMAC-SHA256, constant-time compare, auth_date | CORE | identity | P00-T05, P01-T06 | Test vector pass |
| Spring Security filter chain, opaque token | CORE | identity | P01-T07 | IT 401/200 |
| Flyway, ràng buộc DB, partial index | CORE | mọi DB | P01-T03, P02-T02 | Migration + test vi phạm constraint |
| Testcontainers | CORE | testing | P01-T03 | CI xanh |
| Idempotency (hash/unique/attempt id) | CORE | capture, review | P02-T04, P03-T05 | Test song song |
| Transaction boundary, advisory lock | CORE | capture | P02-T06 | Test rollback |
| Optimistic locking | CORE | review | P03-T05, P03-T11 | Test 2 thread |
| JSON Schema, versioning | CORE | capture | P00-T02, P02-T01 | 12 fixture |
| Unicode normalization | USEFUL | knowledge | P02-T03 | Property test |
| IDOR / XSS / prompt injection | CORE | security | P02-T13, P05-T07 | Test tự động |
| SM-2, forgetting curve, FSRS (khái niệm) | USEFUL | review | P00-T06, P03-T03 | Simulator + ADR-006 |
| Queue/priority, Clock injection | CORE | review | P03-T04 | Test deterministic |
| Job queue SKIP LOCKED, lease | CORE | assistant | P04-T02 | Kill -9 drill |
| Telegram API: webhook, callback, limits | CORE | telegram | P00-T04, P04-T03 | Echo bot, 429 test |
| Rate limiting, CSP, CORS | USEFUL | security | P06-T02 | curl -I, test 429 |
| Docker Compose, Caddy, Linux hardening | CORE | ops | P01-T11 | HTTPS thật |
| Backup/restore, RPO/RTO | CORE | ops | P01-T12, P06-T06 | Drill #1, #2 |
| Observability: MDC, Micrometer | USEFUL | ops | P06-T05 | Log tra theo correlationId |
| React state/server state, TanStack Query | CORE | frontend | P01-T05, P02-T11 | Component test |
| Playwright E2E | USEFUL | testing | P06-T07 | 5 hành trình |
| OWASP ASVS L1, STRIDE | USEFUL | security | P06-T01 | Checklist |
| MCP, OAuth cho AI client | ADVANCED | Phase 7 | P07-T01..T05 | Connector chạy |
| FSRS tự cài đặt/tối ưu tham số | ADVANCED | Post-MVP | Backlog | — |
| Semantic search/embedding, Vector DB | OPTIONAL | Backlog | — | — |
| Kafka, Redis, Kubernetes, Microservices cho Revo | OVERENGINEERING | — | — | Không làm |

## 2. Checklist theo cấp độ
### Fresher → Junior vững (bắt buộc đạt sau MVP)
- [ ] Giải thích luồng initData → session token và mọi điểm có thể bị tấn công (P01-T06/T07)
- [ ] Viết/đọc migration Flyway an toàn, giải thích `ddl-auto=validate` (P01-T03)
- [ ] Phân biệt unit/integration/E2E; viết integration test bằng Testcontainers (P01-T03)
- [ ] Giải thích idempotency và 3 cơ chế đã dùng trong Revo (P02-T04, P03-T05)
- [ ] Vẽ lại ranh giới transaction của confirm import (P02-T06)
- [ ] Phát hiện & sửa 1 IDOR do chính bạn tạo ra (P02-T13)
- [ ] Triển khai & rollback bằng Docker Compose (P01-T11/T12)
- [ ] Thực hiện restore drill và nêu RTO đo được (P06-T06)

### Strong Junior (mục tiêu)
- [ ] Giải thích at-least-once vs exactly-once bằng ví dụ gửi Telegram (P04-T03/T09)
- [ ] Tự thiết kế state machine + test mọi transition (P04-T01)
- [ ] Đọc `EXPLAIN ANALYZE` và quyết định index (P06-T08)
- [ ] Viết ADR có trade-off và cách xác nhận (mọi phase)
- [ ] Tra lỗi production chỉ từ log + correlationId (P06-T05, Debugging Lab)
- [ ] Trình bày threat model STRIDE 4 luồng (P06-T01)

### Full-stack
- [ ] Mini App mobile-first với theme Telegram và xử lý lỗi/offline ngắn (P03-T07, P06-T09)
- [ ] Tách server state/UI state, test component (P01-T05)
- [ ] Hiển thị dữ liệu trung thực (sampleSize, giới hạn) (P05-T10)

### Học theo task (AI triển khai, bạn học lại)
Mỗi task có mục "Sau khi AI triển khai, bạn phải hiểu"; quy trình: (1) tự đọc diff, (2) giải thích lại không nhìn code, (3) sửa một bug cố ý, (4) ghi 3 dòng vào `docs/learning-log.md`.
