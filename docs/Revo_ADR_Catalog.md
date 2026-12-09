# Revo — ADR Catalog

Trạng thái: **Accepted** (đã chốt / khuyến nghị mặc định), **Proposed** (cần PoC xác nhận), **Pending Approval** (cần bạn phê duyệt). Phân loại: *CD* = Confirmed Decision, *TR* = Technical Recommendation.

| ADR | Quyết định | Loại | Trạng thái | Xác nhận ở |
|---|---|---|---|---|
| 001 | Modular Monolith | CD | Accepted | — |
| 002 | Stack: Java 21 + Spring Boot 4.1.x, React+TS+Vite, PostgreSQL | CD (stack) / TR (phiên bản) | Accepted | P01-T02 |
| 003 | Telegram: Webhook ở production, Mini App + Bot | CD/TR | Accepted | P00-T04 |
| 004 | Auth: initData → opaque session token | TR | Accepted | P01-T07 |
| 005 | AI-first Level 1, MCP ở Phase 7 | CD/TR | Proposed | P00-T03 |
| 006 | SRS: SM-2-lite sau Scheduler interface, log sẵn sàng FSRS | TR | Proposed | P00-T06, P03-T13 |
| 007 | Dedupe: normalized_key + sense_key; không stemming/semantic | TR | Accepted | P02-T03 |
| 008 | Job queue bằng PostgreSQL (SKIP LOCKED), không Redis/Kafka | TR | Accepted | P04-T02 |
| 009 | Hosting: 1 VPS (≥2 GB) + Docker Compose + Caddy | TR | Proposed | P00-T07 |
| 010 | Search: pg_trgm, không Elasticsearch/Vector DB | TR | Accepted | P02-T09 |
| 011 | Chấm điểm: self-assess + rule-based + UNSURE; AI tùy chọn | CD/TR | Accepted | P03-T06 |
| 012 | Test: JUnit + Testcontainers + ArchUnit + Playwright | TR | Accepted | P01-T03 |

## ADR-001 — Modular Monolith
**Bối cảnh:** 1 dev, 3–5h/tuần, 1–5 người dùng, ngân sách thấp. **Quyết định:** 1 deployable; module `identity, plan, capture, knowledge, exercise, review, assistant, telegram, progress, platform`; mỗi module có `api / domain / application / infra`, chỉ `api` được gọi chéo; ArchUnit kiểm trong CI. **Hệ quả (+):** 1 DB transaction cho confirm import, vận hành đơn giản, rẻ; (−): ranh giới dựa vào kỷ luật + test; muốn tách service sau phải đi qua `api` đã có. **Phương án loại:** Microservices (chi phí vận hành/học vượt giá trị; QFlow đã dùng để học việc này).

## ADR-002 — Technology stack & phiên bản
Đã xác minh (07/12/2026, nguồn spring.io & bài tổng hợp): Spring Boot **4.1** ra 10/06/2026, hỗ trợ Java 17–26; 4.1.2 (23/10/2026); **4.2.0-RC1** 23/10/2026, bản 4.2 dự kiến tháng 11/2026 → kiểm tra GA ở P01-T02. Boot 3.5 hết hỗ trợ OSS 30/06/2026 nên **không** chọn. Java 21 LTS (quen thuộc với QFlow; Boot 4.1 hỗ trợ); Java 25 LTS là đường nâng cấp. PostgreSQL: bản ổn định mới nhất mà image Testcontainers hỗ trợ (kiểm tra ở P01-T03). Frontend: React + TypeScript + Vite + Tailwind + TanStack Query. **Rủi ro:** Boot 4 là thế hệ mới (Spring Framework 7, Jackson 3) — tài liệu/AI cũ có thể sai; mitigate bằng đọc release notes và test.

## ADR-003 — Telegram
Webhook (push) cho production vì phản hồi tức thì, không giữ vòng lặp polling; dev dùng tunnel. Bảo vệ bằng `secret_token`. Dedupe `update_id`. Mini App cho UI phong phú, Bot cho nhắc và bài tập nhanh.

## ADR-004 — Authentication
`POST /auth/telegram` đổi initData lấy **opaque token** (256-bit, lưu SHA-256, TTL 8h trượt/24h tuyệt đối). Lý do: revoke tức thì, không cần refresh token vì initData có thể xác thực lại khi mở Mini App, ít bề mặt tấn công hơn JWT. Bearer header ⇒ không cookie ⇒ CSRF không áp dụng; CORS chỉ cho origin Mini App. Đánh đổi: tra DB mỗi request (chấp nhận được ở quy mô này).

## ADR-005 — AI strategy
Level 1 là mặc định, đo bằng PoC (ngưỡng ≥80% JSON hợp lệ sau tối đa 2 vòng chỉnh instructions). Nếu thất bại → schema tối giản + bước chỉnh sửa trong preview; **không** chuyển sang API trả phí mà không có Change Request.

## ADR-006 — Spaced Repetition
| Tiêu chí | Fixed | Leitner | SM-2(-lite) | FSRS |
|---|---|---|---|---|
| Độ phức tạp cài đặt | Rất thấp | Thấp | Thấp | Trung bình–cao |
| Cần tham số/dữ liệu | Không | Không | Không | Mặc định dùng được; tối ưu cần nhiều log |
| Phân biệt thẻ khó | Không | Gián tiếp | Ease factor | D/S/R |
| Hiệu quả (benchmark Anki) | Kém | Kém hơn SM-2 | Trung bình | Tốt hơn SM-2 cho đa số người dùng |
| Giải thích được/dễ test | Cao | Cao | Cao | Thấp hơn |
**Quyết định:** SM-2-lite (4 rating, trần 180 ngày) sau `Scheduler` interface; lưu `interval/ease before-after` để chuyển FSRS khi có ≥ ~1.000 lượt ôn. **Lý do:** dữ liệu rất ít, bạn cần hiểu và test được thuật toán, FSRS tự cài dễ sai mà khó kiểm chứng. **Hệ quả:** hiệu quả lịch ôn kém FSRS một phần; chấp nhận. Số liệu mô phỏng P00-T06 chỉ minh họa. Nguồn: Anki Manual (FSRS vs SM-2), repo open-spaced-repetition.

## ADR-007 — Dedupe
Hai tầng: tự động chỉ khi `normalized_key` + `sense` tương thích; nghi ngờ → cờ `needs_review` để người dùng quyết. Không stemming (làm mất nghĩa mẫu câu). Semantic search là Backlog.

## ADR-008 — Job queue trên PostgreSQL
`FOR UPDATE SKIP LOCKED` + lease + dedupe_key + state machine. At-least-once, **không** exactly-once. Đã có Postgres nên không thêm Redis/Kafka. Phương án thay: db-scheduler/JobRunr (bỏ qua vì mục tiêu học + kiểm soát); nâng cấp khi cần nhiều instance.

## ADR-009 — Hosting
Một VPS ≥ 2 GB RAM chạy Caddy + app + Postgres. Giá VPS biến động mạnh trong 2026 (nguồn ghi nhận nhiều đợt tăng giá; gói rẻ có thể không còn hàng) → **không chốt nhà cung cấp trước khi kiểm tra giá ngày mua** (P00-T07). Đo RTT từ Việt Nam; ưu tiên vùng gần (Singapore) nếu giá hợp lý. Đường lui: VPS nội địa hoặc PaaS nhỏ.

## ADR-010 … ADR-012
- **010** pg_trgm + `ILIKE` đủ cho hàng nghìn item; không search engine riêng.
- **011** Không "đánh sai" câu diễn đạt hợp lệ: `accepted_answers` do AI sinh + `UNSURE` + người dùng tự đánh giá.
- **012** Pyramid: nhiều unit/integration (Testcontainers), ít E2E (Playwright), ArchUnit cho kiến trúc, IDOR test tự động.

## Mẫu ADR
```
# ADR-0xx Tiêu đề
Trạng thái · Ngày · Bối cảnh · Quyết định · Phương án đã loại · Hệ quả (+/−) · Cách xác nhận · Liên kết task
```
