# Revo — Project Blueprint (Tài liệu tổng thể, 31 chương)

> **Revo = Review + Evolution — Learn. Recall. Evolve.**
> Phiên bản tài liệu 1.0 · Ngày 07/12/2026 · Trạng thái: Planning (chưa có mã nguồn/hạ tầng thật).
> Tài liệu chuyên sâu: `Revo_Product_Requirements.md` (FR/BR/AC/Traceability), `Revo_Implementation_Roadmap.md` (88 task), `Revo_Database_Design.md`, `Revo_API_Contracts.md`, `Revo_Telegram_Integration_Guide.md`, `Revo_AI_Integration_Guide.md`, `Revo_ADR_Catalog.md`, `Revo_Skill_Checklist.md`, `Revo_Product_Backlog.md`.

**Ký hiệu phân loại:** `[CR]` Confirmed Requirement · `[CD]` Confirmed Decision · `[TR]` Technical Recommendation · `[AS]` Assumption · `[OQ]` Open Question · `[DEP]` Dependency · `[FB]` Future Backlog · `[OOS]` Out of Scope.

**Context Verification.** Đã đọc file lộ trình thật `Khoa_02_English_Speaking_182_Ngay.html` `[DEP đã thỏa]`: JSON nhúng (`key, headline, desc, days[n,date,phase,title,kind,prompt]`), 182 ngày 16/11/2026 → 16/05/2027, 155 bài `lesson` + 27 buổi `review` (Chủ nhật; Day 181 là thứ Bảy), 6 nhóm nội dung (Giao tiếp cơ bản → Công việc → Java/Backend → Inventory & Debug → Thiết kế hệ thống → Phỏng vấn), mỗi prompt ≈1.5–2.3k ký tự với 8 trường (Topic, Goal, Recall from earlier, Expressions, Grammar focus, Role-play, Interview question, Success criteria). Prompt gốc **chưa có** Export Instructions và "Recall from earlier" là con trỏ tĩnh (vd `D015 (3 buổi)`). File gốc không tự dời lịch — Revo giữ nguyên quy tắc này (BR-23). Hôm nay (07/12/2026) bạn đang ở khoảng Day 22.

> Tài liệu tham chiếu `QFlow_Project_Blueprint.md` **không có trong tệp đính kèm**; cấu trúc, độ sâu và cách phân rã task được suy ra từ yêu cầu trong prompt. `[AS]`

---

## 0. Why This Project
**Giá trị thực tế.** Bạn luyện Speaking 30 phút/ngày với AI nhưng kiến thức rải rác trong nhiều chat; Revo gom, nhắc ôn và đưa lỗi sai quay lại buổi học sau.
**Giá trị học tập (50%).** Idempotency, transaction, job queue, Telegram integration, bảo mật, vận hành VPS — những chủ đề thực tế mà QFlow (Microservices) không dạy theo hướng đơn giản, ít hạ tầng.
**Điểm khác biệt:** không phải AI coach, không thay Anki; Revo là *lớp trí nhớ* nằm trên ChatGPT/Claude, kết nối trực tiếp với lộ trình học thật của bạn.
**Rủi ro chính:** (1) chất lượng/độ ổn định JSON do AI xuất `[OQ → P00-T03]`; (2) **lệch thời gian**: M2 chỉ đến sau khi khóa 182 ngày gần kết thúc (CR-001); (3) tăng giá hosting 2026; (4) bỏ giữa chừng do 3–5h/tuần; (5) Spring Boot 4 là thế hệ mới.

## 1. Product
- **Vision:** Mỗi buổi luyện nói đều để lại thứ có thể nhớ và dùng lại.
- **Problem statement:** Kiến thức nằm rải rác, học xong nhanh quên, lặp lỗi, không biết ôn gì/khi nào, khó đo ghi nhớ/vận dụng, quản lý lộ trình + prompt thủ công `[CR]`.
- **Users:** bạn + vài người bạn (invite-only). **Personas/JTBD/Principles/Success metrics:** xem Product Requirements §3.
- **Vòng lặp:** PREPARE → LEARN → CAPTURE → STORE → REVIEW → ASSESS → ADAPT → PREPARE.

```mermaid
flowchart LR
  P[PREPARE<br/>sinh prompt] --> L[LEARN<br/>luyện với AI] --> C[CAPTURE<br/>JSON export] --> S[STORE<br/>KB đã xác nhận]
  S --> R[REVIEW<br/>SRS + bài tập] --> A[ASSESS<br/>rating/metric] --> D[ADAPT<br/>chọn context] --> P
```
- **Phân vai** `[CR]`: ChatGPT/Claude = dạy, luyện, tổng hợp, phân tích, đánh giá ngôn ngữ · Revo Backend = deterministic (validation, scheduling, persistence, authz, statistics) · Telegram = kênh nhắc/ôn nhanh/Mini App.

## 2. Requirements & Features
Đầy đủ trong `Revo_Product_Requirements.md`: **52 Functional Requirements có ID** (FR-ID, PLAN, IMP, KB, EX, SRS, BOT, FB), **10 NFR**, **27 Business Rules**, Acceptance Criteria Given/When/Then và Traceability Matrix.

| Nhóm MVP | FR tiêu biểu | Phase |
|---|---|---|
| 01 Identity | FR-ID-01..07 | P1, P6 |
| 02 Plan & Prompt | FR-PLAN-01..06 | P5 |
| 03 Import | FR-IMP-01..06 | P2 |
| 04 Knowledge | FR-KB-01..09 | P2 |
| 05 Exercise | FR-EX-01..07 | P3 |
| 06 SRS | FR-SRS-01..05 | P3 |
| 07 Bot & Mini App | FR-BOT-01..08 | P4 (+UI các phase) |
| 08 Feedback | FR-FB-01..04 | P5 |

Backlog/Out of Scope: `Revo_Product_Backlog.md`.

## 3. User Journey & Business Flow
**Main flow (một ngày):** 08:00 Bot nhắc → mở Today → Copy prompt (có context) → luyện 30 phút trên ChatGPT/Claude → `export` → dán JSON vào Import → Preview → Xác nhận → Revo tạo thẻ → chiều/tối nhận nhắc ôn → Daily Review 3–10 phút → Progress.

**Alternative flow:** lỡ ngày → chọn *Học bù* hoặc *Bỏ qua* (không tự dời lịch) · ôn nhanh ngay trong Bot bằng inline keyboard · AI bị bỏ qua và nhập chỉ `items`+`mistakes` (schema tối giản).

**Exception flow:** JSON lỗi → báo theo JSON Pointer; trùng payload → trả kết quả cũ; initData hết hạn → mở lại từ Bot; user chặn bot (403) → đánh dấu, ngừng nhắc; backlog quá lớn → phiên giới hạn 15 thẻ.

```mermaid
sequenceDiagram
  actor U as Người dùng
  participant MA as Mini App
  participant BE as Backend
  participant AI as ChatGPT/Claude
  U->>MA: Today → Copy prompt
  MA->>BE: POST /plan/days/{n}/prompt
  BE-->>MA: prompt + prompt_token (context ≤1.200 ký tự)
  U->>AI: Dán prompt, luyện, gõ "export"
  AI-->>U: JSON revo.session v1
  U->>MA: Dán JSON
  MA->>BE: POST /imports
  BE->>BE: validate + hash + preview (không ghi KB)
  BE-->>MA: preview (CREATE/MERGE/CONFLICT)
  U->>MA: sửa + Xác nhận
  MA->>BE: POST /imports/{id}/confirm
  BE->>BE: 1 transaction: session+items+occurrences+mistakes+exercises
  BE-->>MA: ✔ đã lưu; sinh thẻ ôn (sau commit)
```
```mermaid
sequenceDiagram
  participant S as Scheduler
  participant DB as PostgreSQL
  participant TG as Telegram
  actor U as Người dùng
  S->>DB: claim job (SKIP LOCKED, lease)
  S->>S: NotificationPolicy (cap/quiet/snooze)
  S->>TG: sendMessage (+nút Snooze/Mở app)
  TG-->>S: ok / 429 / 403
  S->>DB: SENT | FAILED(backoff) | DEAD
  U->>TG: bấm nút → callback_query → handler idempotent
```

## 4. System Architecture `[CD: Modular Monolith]`
**C4 Context**
```mermaid
flowchart TB
  user([Người dùng]) -->|Telegram app| tg[Telegram Platform]
  user -->|luyện nói| ai[ChatGPT / Claude]
  tg -->|webhook + Mini App| revo[[Revo]]
  user -.copy/paste JSON & prompt.-> revo
  revo -->|Bot API| tg
  ai -.Post-MVP: MCP connector.-> revo
```
**Container**
```mermaid
flowchart LR
  subgraph VPS[1 VPS - Docker Compose]
    caddy[Caddy :443 TLS] --> app[Spring Boot app<br/>Modular Monolith]
    caddy --> static[React static build]
    app --> pg[(PostgreSQL)]
  end
  tg[Telegram] --> caddy
  backup[(Backup ngoài VPS)] <-.pg_dump mã hóa.- pg
```
**Component (module & phụ thuộc)**
```mermaid
flowchart TD
  telegram --> identity
  telegram --> assistant
  telegram --> review
  telegram --> plan
  capture --> knowledge
  capture --> review
  capture --> exercise
  plan --> knowledge
  plan --> review
  review --> exercise
  assistant --> review
  assistant --> plan
  progress --> review
  progress --> knowledge
  identity --> platform
  capture --> platform
```
**Quy tắc phụ thuộc:** (1) chỉ gọi qua package `api` của module khác; (2) không có vòng; (3) `platform` (web, security, error, time) không phụ thuộc module nghiệp vụ; (4) module không đọc bảng của module khác; (5) liên module bất đồng bộ qua `ApplicationEvent` sau commit (vd `SessionConfirmed` → `review` sinh thẻ); (6) ArchUnit kiểm trong CI (P01-T02).
**Package:** `com.revo.<module>.{api,domain,application,infra}`; repo: `backend/ frontend/ contracts/ deploy/ docs/ e2e/ spikes/`.
**Deployment:** xem chương 25. **Stack không dùng** `[CD]`: Microservices, Kafka, Redis, Kubernetes, Vector DB, Elasticsearch, API Gateway, AI Agent Framework.

## 5. Domain Design & State Machines
**Entities:** User, Plan/PlanDay/LessonProgress, GeneratedPrompt, SessionImport, StudySession, KnowledgeItem (+Examples, Occurrences), LearnerMistake/MistakeCategory, Exercise, ReviewCard, ReviewSession, ReviewAttempt, NotificationJob.
**Value objects:** NormalizedKey, SenseKey, Provenance, Rating, Track, MemoryState{interval, ease, reps, lapses, due}, PromptToken.
**Invariants (trích):** mỗi item có provenance (BR-06); 1 card/(item,track) (BR-11); interval ≤180 (BR-14); chỉ 1 plan ACTIVE/user; occurrence append-only; không transcript/audio (BR-09).
```mermaid
stateDiagram-v2
  [*] --> VALIDATED: dán JSON hợp lệ
  [*] --> REJECTED: lỗi schema
  VALIDATED --> VALIDATED: sửa items
  VALIDATED --> CONFIRMED: xác nhận (1 transaction)
  VALIDATED --> DISCARDED: hủy
  CONFIRMED --> [*]
```
```mermaid
stateDiagram-v2
  [*] --> NEW
  NEW --> LEARNING: lần ôn đầu
  LEARNING --> REVIEW: GOOD/EASY
  REVIEW --> LEARNING: AGAIN (lapse)
  REVIEW --> REVIEW: HARD/GOOD/EASY
  NEW --> SUSPENDED
  LEARNING --> SUSPENDED
  REVIEW --> SUSPENDED
  SUSPENDED --> REVIEW: resume
```
```mermaid
stateDiagram-v2
  [*] --> PENDING
  PENDING --> CLAIMED: poller (lease)
  CLAIMED --> SENT: Telegram OK
  CLAIMED --> FAILED: lỗi tạm thời
  FAILED --> CLAIMED: backoff đến hạn
  FAILED --> DEAD: >5 lần / lỗi vĩnh viễn
  CLAIMED --> PENDING: lease hết hạn
  PENDING --> CANCELLED: policy/đã import
```
Trạng thái bài học: `NOT_STARTED → PROMPT_COPIED → IMPORTED`, hoặc `SKIPPED`/`MAKEUP` do người dùng chọn.

## 6. Database Design
ERD, DDL đầy đủ, constraints, indexes, cardinality, ownership theo module, ranh giới transaction và kế hoạch Flyway V1–V7: **`Revo_Database_Design.md`**. Điểm cốt lõi: UNIQUE làm chốt chặn idempotency (`(user_id,payload_sha256)`, `(user_id,item_id,track)`, `(user_id,client_attempt_id)`, `dedupe_key`); mọi bảng có `user_id`; `pg_trgm` cho tìm kiếm; partial index cho queue/job.

## 7. API Design & Contracts
Catalog, lỗi RFC 9457, idempotency, ví dụ request/response và **JSON Schema `revo.session` v1**: **`Revo_API_Contracts.md`**. Quy tắc: Bearer token, `user_id` không đến từ client, tài nguyên người khác trả 404, body ≤200 KB, schema `additionalProperties:false`, versioning thêm-field-là-minor.

## 8. Telegram Integration
Hướng dẫn BotFather → dev tunnel → webhook → Mini App → initData → production: **`Revo_Telegram_Integration_Guide.md`**. Điểm quyết định: webhook + `secret_token`, dedupe `update_id`, tách bot dev/prod, giới hạn 1 tin/giây/chat, 403/429 xử lý khác nhau, `callback_data ≤ 64 byte` không đáng tin.

## 9. AI & MCP Integration
Feasibility Matrix, kiến trúc prompt 3 khối, Export Instructions, MCP tools, fallback, privacy, chi phí: **`Revo_AI_Integration_Guide.md`**. Kết luận: MVP không cần LLM API trả phí; ChatGPT (Plus/Pro, web, developer mode) và Claude (Pro, custom connector) **đều có đường MCP** theo tài liệu — nhưng đó là Phase 7 và còn cần kiểm chứng thực tế; không có tự động hóa khi bạn không mở AI.

## 10. Background Jobs & Events
**Scheduler:** Spring `@Scheduled` poll 10s + bảng `notification_jobs` (persistent) + `DailyPlanner` tạo job 24–48h tới với `dedupe_key=user:type:date`.
**Loại job:** LESSON_REMINDER, REVIEW_REMINDER (bỏ qua nếu 0 thẻ), IMPORT_REMINDER (sau 3h nếu đã copy prompt mà chưa import), QUICK_EXERCISE, ADMIN_ALERT.
**Locking:** `FOR UPDATE SKIP LOCKED` + lease 2 phút; stale CLAIMED quay lại PENDING.
**Retry:** exponential (30s, 2m, 10m, 1h, 6h), tối đa 5; 429 theo `retry_after`; 403 → user `BLOCKED_BOT`; 400 → DEAD.
**Delivery guarantee (trung thực):** *at-least-once với dedupe*; **không exactly-once**. Cửa sổ gửi trùng: app crash sau khi Telegram nhận, trước khi ghi `SENT`. Giảm bằng lease + state machine; chấp nhận rủi ro hiếm; đo ở P04-T10.
**Server restart:** job trong DB; poller khôi phục; planner idempotent. **Events nội bộ:** `SessionConfirmed`, `AttemptRecorded`, `PromptCopied` (in-process, sau commit, handler idempotent).
**Chống fatigue:** ≤3 tin/ngày; quiet hours; snooze; 3 lần liên tiếp không phản hồi → 1 tin/ngày.

## 11. Security & Privacy
| Mối đe dọa (STRIDE) | Kiểm soát | Task |
|---|---|---|
| Spoofing: giả user qua initDataUnsafe | HMAC validate, auth_date, constant-time | P01-T06 |
| Spoofing: giả webhook | `secret_token` constant-time; tùy chọn lọc IP | P00-T04, P01-T09 |
| Tampering: sửa payload import | Validate, hash, preview + xác nhận | P02-T04..T06 |
| Information disclosure/IDOR | `user_id` từ session; 404; test IDOR tự động | P02-T09, P02-T13 |
| XSS | React escape; không `dangerouslySetInnerHTML`; CSP | P02-T11, P06-T02 |
| CSRF | Bearer header, không cookie | P01-T07 |
| CORS | Chỉ origin Mini App | P06-T02 |
| Prompt injection (dữ liệu AI → prompt sau) | Khối DATA, giới hạn/escape, fixture độc | P05-T07, P07-T05 |
| DoS/abuse | Rate limit, giới hạn kích thước | P06-T02 |
| Lộ secret | `.env` 600, secret scanning, rotation drill | P06-T03 |
| Mất dữ liệu | Backup ngoài VPS + restore drill | P01-T12, P06-T06 |
**Authorization model:** mọi truy vấn qua repository có `user_id`; endpoint admin chỉ OWNER. **Privacy:** lưu tối thiểu (telegram id, tên, nội dung tổng hợp đã xác nhận), không transcript/audio, export + xóa tài khoản (P06-T04).

## 12. Frontend Architecture
**Sitemap/routes:** `/` Home · `/today` · `/plan` · `/import` · `/import/:id` (Preview) · `/sessions`, `/sessions/:id` · `/knowledge`, `/knowledge/:id` · `/review` (Daily Review) · `/review/:sessionId` (Exercise) · `/progress` · `/settings`.
```
┌───────────── Today ─────────────┐   ┌──── Daily Review ────┐
│ Day 22 · Topic …                │   │ ⏱ 3 | 5 | 10 phút    │
│ Goal · 3 Expressions            │   │ [Bắt đầu]  Còn 12 thẻ│
│ [ Sao chép prompt ]   [Import ] │   └──────────────────────┘
│ Ngày bị lỡ: 2  [Học bù][Bỏ qua] │   ┌──── Flashcard ───────┐
└─────────────────────────────────┘   │ One reason is...     │
[Home][Plan][Review][Library][More]   │ [Lật]  → AGAIN…EASY  │
```
**Công nghệ:** React + TypeScript + Vite + Tailwind; React Router; TanStack Query (server state); state UI cục bộ/Context; `lib/api.ts` (Bearer, ProblemDetail); `lib/telegram.ts` (mock khi dev). **Token chỉ trong bộ nhớ.** **UX:** mobile-first, vùng chạm ≥44px, ≤2 chạm/thẻ, nhãn provenance rõ (Bạn nói / Lỗi của bạn / Native / Ví dụ AI), theme theo `themeParams`, dùng được trên Telegram Desktop.

## 13. Observability
- **Log JSON** (Logback) + `correlationId` cho request/update/job (MDC, trả về header); không log token/initData/nội dung học đầy đủ.
- **Metrics (Micrometer/Actuator, bảo vệ):** import lỗi, job lag, tỷ lệ DEAD, thời gian xử lý attempt, số backlog.
- **Health:** `/actuator/health` tối giản + health indicator job quá hạn + kiểm tra `getWebhookInfo` định kỳ.
- **Alerting:** Telegram tới owner (gom nhóm 15 phút) khi job DEAD/lag>10 phút/backup lỗi 2 ngày; thêm uptime monitor ngoài (dịch vụ miễn phí — chọn ở P06-T05, chưa xác minh).
- **Quy mô hợp lý:** chưa cần Prometheus/Grafana (FB-09).

## 14. Failure Scenarios (24 tình huống)
Định dạng: **Problem → Why → Detect → Prevent → Recover → Trade-offs.**

| # | Problem | Why | Detect | Prevent | Recover | Trade-offs |
|---|---|---|---|---|---|---|
| 1 | Server restart làm mất nhắc | Job chỉ ở bộ nhớ | Job lag, `PENDING` quá hạn | Job lưu DB, poller + lease | Poller nhận lại khi khởi động | Poll 10s tốn ít tài nguyên; trễ tối đa ~10s |
| 2 | Gửi trùng thông báo | Crash sau khi Telegram nhận, trước khi ghi SENT | Hai tin cùng `dedupe_key`/log | Dedupe key, state machine, lease | Chấp nhận; user thấy 1 tin dư | Không thể exactly-once với Bot API |
| 3 | Webhook bị Telegram retry | Server trả non-2xx/timeout | `pending_update_count`, `last_error` | Trả 200 nhanh, dedupe `update_id` | Xử lý lại idempotent | Có thể bỏ lỡ update lỗi nếu nuốt exception → log FAILED |
| 4 | Giả webhook | Ai đó biết URL | Request thiếu/sai secret | `secret_token`, secret path, lọc IP | Xoay secret + `setWebhook` | Lọc IP cần cập nhật |
| 5 | Giả initData / replay | Tin `initDataUnsafe`; initData cũ | Log `AUTH_INVALID/EXPIRED` | HMAC + `auth_date` ≤24h | Revoke session; xoay token nếu rò rỉ | Phiên >24h phải mở lại |
| 6 | Import trùng (bấm 2 lần/2 tab) | Mạng chậm, double click | Unique violation, import đã CONFIRMED | `(user,sha256)` + confirm idempotent + advisory lock | Trả kết quả cũ | Hash khác nhau khi chỉ đổi khoảng trắng → canonicalize |
| 7 | JSON AI sai/cắt giữa chừng | Output dài, định dạng lạ | Validator pointer, tỷ lệ REJECTED | Giới hạn độ dài, schema chặt, hướng dẫn "shorter JSON" | Hỏi AI xuất lại rút gọn | Schema chặt → nhiều lần phải sửa |
| 8 | AI bịa câu người học | Hallucination | Preview cảnh báo; so với trí nhớ | Provenance bắt buộc, nhãn UI, preview+xác nhận | Bỏ chọn/xóa session | Tốn công xác nhận |
| 9 | Import lỗi giữa chừng | DB lỗi ở item #20 | Exception, rollback | 1 transaction | Rollback tự động | Transaction lớn hơn một chút |
| 10 | Gộp nhầm expression khác nghĩa | Dedupe quá tay | `needs_review`, user phản hồi | `sense_key`, không stemming, chỉ auto-merge khi nghĩa tương thích | `split` thủ công | Nhiều cảnh báo hơn |
| 11 | Cập nhật thẻ 2 lần (2 thiết bị) | Race | `REVIEW_ATTEMPT_CONFLICT`, test đồng thời | `@Version` + `client_attempt_id` | Client tải lại thẻ | Có thể phải retry |
| 12 | Mất mạng giữa phiên ôn | WebView/4G | Request lỗi | Hàng đợi gửi lại với cùng attempt id | Gửi lại tự động | Phức tạp UI nhỏ |
| 13 | Lệch ngày do timezone | Lưu giờ local, đổi múi giờ | Test ranh giới 00:00 | UTC trong DB, `ZoneId` theo user | Tính lại `due_at` | Hiển thị cần chuyển đổi |
| 14 | Backlog ngợp sau khi nghỉ | Thẻ dồn | Số thẻ quá hạn | Cap quá hạn/phiên (15), skip/suspend | Phiên nhỏ nhiều lần | Hoãn một số thẻ lâu hơn |
| 15 | User chặn bot (403) | Muốn ngừng nhắc | 403 từ Telegram | Phân loại lỗi | Đánh dấu `BLOCKED_BOT`, dừng gửi | Phải nhắc người dùng bật lại trong app |
| 16 | Vượt rate limit Telegram (429) | Burst | 429 + `retry_after` | Limiter 1 tin/giây/chat, 30/giây toàn bot | Chờ `retry_after` | Gửi chậm hơn |
| 17 | Mất/hỏng DB | Disk lỗi, xóa nhầm | Health, alert backup | pg_dump hằng ngày ngoài VPS, drill | Restore (RTO ≤4h) | Có thể mất ≤24h dữ liệu |
| 18 | Hết RAM/OOM trên VPS | JVM không giới hạn | Container restart, metric RAM | `-Xmx`, giới hạn memory compose, VPS ≥2 GB | Tăng RAM/giảm heap | Chi phí tăng |
| 19 | Let's Encrypt/HTTPS hỏng | DNS, rate limit, cert hết hạn | Telegram `last_error`, uptime monitor | Caddy tự gia hạn, theo dõi | Sửa DNS/chờ rate limit | Phụ thuộc bên thứ ba |
| 20 | Migration hỏng khi deploy | Lỗi SQL/checksum | Flyway fail khi khởi động | Chạy migration trên bản sao trước; expand→contract | Rollback image + restore nếu cần | Deploy chậm hơn |
| 21 | Rò rỉ bot token | Commit nhầm/log | Secret scanning, hành vi lạ | `.env` 600, scanning, runbook | `/revoke`, đổi token, `setWebhook` | Downtime vài phút |
| 22 | Prompt injection qua dữ liệu KB | Ghi chú do AI sinh chứa chỉ thị | Fixture độc, review prompt | Khối DATA, escape, giới hạn, KB chỉ gồm nội dung đã xác nhận | Xóa item độc; kiểm tra prompt | Giảm một phần, không tuyệt đối |
| 23 | Hosting đổi giá/hết hàng | Biến động 2026 | Kiểm tra giá định kỳ, budget alert | Ghi ngày kiểm giá, đường lui đã chọn | Di chuyển bằng backup + compose | Mất vài giờ di trú |
| 24 | Nền tảng AI đổi tính năng connector/UI | Sản phẩm thay đổi nhanh | PoC định kỳ | Level 1 không phụ thuộc connector; ghi ngày kiểm chứng | Dùng lại copy/paste | Phase 7 có thể bị trì hoãn |

## 15. Testing Strategy
| Loại | Công cụ | Phạm vi | Ví dụ bắt buộc |
|---|---|---|---|
| Unit | JUnit 5, AssertJ | Normalizer, Scheduler, Evaluator, Policy, Validator | Table-driven SM-2 ≥20 dòng; 25 cặp normalize |
| Integration | Spring Boot Test + Testcontainers PostgreSQL | Repository, transaction, API | Confirm rollback; UNIQUE idempotency |
| Contract | Validator JSON Schema + fixture; OpenAPI diff | `revo.session`, REST | 12 fixture hợp lệ/không hợp lệ; v1 vẫn hợp lệ khi lên 1.1 |
| E2E | Playwright (dev-mode initData giả, chỉ profile test) | 5 hành trình | onboarding, copy prompt, import→confirm, ôn, settings |
| Security | Test IDOR tham số hóa, fixture XSS/injection, tamper initData | Mọi endpoint có `{id}` | User B → 404 |
| Concurrency | ExecutorService + latch | Confirm, attempt, job claim | 2 thread cùng thẻ/job |
| Regression | Golden test (182 ngày, prompt generator), snapshot queue | Parser, prompt | 155 lesson parse đủ 8 field |
| Architecture | ArchUnit | Boundary module | Fail khi import `infra` của module khác |
| Frontend | Vitest + Testing Library + MSW | Component/api client | 401/ProblemDetail |
| Failure drills | Thủ công có ghi chép | Kill -9, restart DB, restore | P04-T10, P01-T12, P06-T06 |
**Nguyên tắc:** mỗi business rule mới có test; CI chặn merge; không test phụ thuộc thời gian thực (inject `Clock`); không flaky (chạy 50 lần ở P03-T11).

## 16. Performance Strategy
- **Workload (AS):** 1–5 user, ≤ 10 thẻ/phiên, ≤ 5.000 knowledge item, ≤ 20.000 attempt → rất nhỏ; nút thắt thật là **RTT mạng Việt Nam ↔ vùng VPS** và số request tuần tự của Mini App.
- **Điểm nghẽn tiềm năng:** truy vấn queue/metrics trên `review_attempts`; tìm kiếm trigram; JVM RAM; cold start container.
- **Đo:** NFR-PERF-01 (p95 đọc ≤300ms trong server; Home ≤3s trên 4G); k6/hey + `EXPLAIN ANALYZE` ở P06-T08; đo RTT ở P00-T07.
- **Tối ưu theo thứ tự:** (1) gộp request (một `GET /plan/today` thay vì nhiều); (2) index đã có; (3) cache ngắn trong tiến trình cho dữ liệu tĩnh (plan days); (4) phân trang keyset. **Không** thêm Redis/CDN khi chưa đo.

## 17. Knowledge Map
Bản đầy đủ (mức, feature, task, bằng chứng) ở `Revo_Skill_Checklist.md`. Tóm tắt phân loại:
- **CORE:** HMAC/initData, Spring Security, Flyway + constraint, Testcontainers, idempotency, transaction, optimistic locking, SKIP LOCKED job queue, Telegram Bot/Mini App, IDOR/XSS, Docker Compose/Caddy, backup/restore.
- **USEFUL:** Unicode normalization, SM-2/FSRS (khái niệm), rate limiting/CSP, Micrometer/MDC, Playwright, ASVS/STRIDE.
- **ADVANCED:** MCP + OAuth cho AI client, tự cài FSRS.
- **OPTIONAL:** semantic search, Prometheus/Grafana.
- **OVERENGINEERING (cho Revo):** Kafka, Redis, Kubernetes, microservices, Vector DB, API Gateway, Agent framework.

## 18. Technology Stack
| Lớp | Lựa chọn | Lý do | Alternatives (loại) | Phiên bản (kiểm chứng) | Phase |
|---|---|---|---|---|---|
| Ngôn ngữ | Java 21 LTS | Quen, LTS, Boot 4.1 hỗ trợ | Java 25 (nâng cấp sau), Kotlin | Boot 4.1 hỗ trợ Java 17–26 | P1 |
| Framework | Spring Boot 4.1.x | Thế hệ hiện hành; 3.5 hết OSS 30/06/2026 | 3.5 (EOL), 4.2 (RC1 23/10/2026 → kiểm GA) | 4.1.0 ra 10/06/2026; 4.1.2 23/10/2026 | P1 |
| DB | PostgreSQL | Ràng buộc mạnh, jsonb, pg_trgm, SKIP LOCKED | MySQL, SQLite | Bản mới nhất Testcontainers hỗ trợ — kiểm ở P01-T03 | P1 |
| Migration | Flyway | Quen thuộc | Liquibase | theo BOM Boot | P1 |
| Bảo mật | Spring Security (opaque token) | Revoke dễ | JWT | theo BOM | P1 |
| Frontend | React + TS + Vite + Tailwind + TanStack Query | Quen React, nhanh | Next.js (không cần SSR) | kiểm ở P01-T05 | P1 |
| Telegram | Bot API (webhook) + Mini App; gọi qua `RestClient` | Ít phụ thuộc, hiểu sâu | Thư viện bot Java | Bot API hiện hành: kiểm ở P00-T04 | P0 |
| Job | `@Scheduled` + bảng PostgreSQL | Đủ dùng, học được | db-scheduler/JobRunr | — | P4 |
| Test | JUnit 5, Testcontainers, ArchUnit, Playwright, Vitest | Xem ch.15 | — | kiểm ở P01 | P1+ |
| Ops | Docker Compose, Caddy, GitHub Actions | Đơn giản, HTTPS tự động | Nginx+certbot, K8s | — | P1 |
| AI | Level 1 copy/paste; MCP Phase 7; API tùy chọn | Ch.9 | — | Xác minh lại khi làm | P0/P7 |

## 19. Evolutionary Architecture
| Giai đoạn | Mục tiêu | Hạ tầng | Không xây trước |
|---|---|---|---|
| **PoC (P0)** | Giảm rủi ro giả định | Spike code, tunnel | Mọi thứ khác |
| **MVP (P1–P6)** | Vòng lặp khép kín cho 1–5 người | 1 VPS, 1 Postgres, 1 app | MCP, queue ngoài, cache |
| **V1 (sau MVP, P7)** | Giảm copy/paste | + endpoint `/mcp`, token | AI API mặc định tắt |
| **Future** | Khi có điều kiện kích hoạt (Backlog) | FSRS, semantic search, nhiều khóa học | Chỉ khi đo được nhu cầu |
**Giữ khả năng tiến hóa bằng:** `Scheduler` interface (đổi FSRS), `api` facade giữa module (tách service nếu cần), contract có version, review log đủ trường, dữ liệu export được.
**Giữ giá trị cho khóa hiện tại (CR-001):** từ P00-T02 dùng *Manual Capture Kit* (Export Instructions + lưu JSON từng buổi) để backfill ở P02-T14.

## 20. Detailed Development Roadmap (tóm tắt — chi tiết ở `Revo_Implementation_Roadmap.md`)
| Phase | Mục tiêu | Task | Effort | Lũy kế |
|---|---|---|---|---|
| 0 Foundation & PoC | Kiểm chứng giả định | 8 | 26h | 26h |
| 1 Walking Skeleton | Xuyên suốt + deploy | 12 | 37h | 63h |
| 2 Capture & KB | **Bắt đầu dùng thực tế** | 14 | 48h | 111h |
| 3 Exercise & Review | Ôn tập SRS | 13 | 42h | 153h |
| 4 Learning Assistant | Nhắc & ôn nhanh | 11 | 35h | 188h |
| 5 Plan & Feedback | Khép vòng, metric | 12 | 41h | 229h |
| 6 Hardening & Release | MVP v1.0 | 11 | 37h | 266h |
| 7 AI Automation (Post-MVP) | MCP/AI API chọn lọc | 7 | 24h | 290h |
Mỗi phase có Goal, Business Value, Scope, Dependencies, Technologies, Concepts, Task Breakdown, Effort, DoD, Demo, Interview Checkpoint. Mỗi task ≤4h với đủ trường yêu cầu (mục tiêu, req, dependency, kiến thức, bước, file, I/O, edge case, AC Given/When/Then, test, tài liệu, điều phải hiểu, DoD).

## 21. Development Order
**Quy tắc:** làm theo thứ tự trong Roadmap (đã kiểm tra mọi dependency đứng trước); task không cùng chuỗi phụ thuộc có thể xen kẽ khi bị kẹt (vd P01-T05 frontend skeleton song song với P01-T02..T04; P02-T10 và P02-T08 độc lập; P03-T07/T08/T09 UI độc lập sau P03-T05/T06; P05-T09..T10 song song với P05-T04..T08).
```mermaid
flowchart LR
  P0[P0 PoC 26h] --> P1[P1 Skeleton 37h] --> P2[P2 Capture/KB 48h] --> P3[P3 Review 42h] --> P4[P4 Assistant 35h] --> P5[P5 Plan/Feedback 41h] --> P6[P6 Hardening 37h] --> P7[P7 AI Post-MVP 24h]
  P0 -. Manual Capture Kit .-> P2
```
**Critical path (MVP, 143h theo chuỗi phụ thuộc dài nhất):** P00-T01→T02→T03→T08 → P01-T01→T02→T03→T07→T09→T11→T12 → P02-T01→T04→T05→T06→T07→T09→T12→T14 → P03-T01→T02→T03→T04→T05→T06→T08→T12→T13 → P04-T01→T02→T03→T11 → P05-T01→T03→T06→T07→T08→T11→T12 → P06-T01→T04→T10→T11. *Lưu ý:* do chỉ có một người làm tuần tự, **thời gian thực tế = tổng 266h**, không phải 143h; critical path chỉ cho biết chuỗi không thể song song hóa.

**Phase gates:** P0 (PoC có số liệu) · P1 (demo domain thật + restore #1) · P2 (≥5 buổi thật) · P3 (1 tuần ôn, không double-update) · P4 (failure drill) · P5 (14 ngày vòng lặp) · P6 (ASVS L1, restore #2, pilot, v1.0).
**Mốc sử dụng thực tế & lịch dự kiến** (bắt đầu 07/12/2026):
| Mốc | Lũy kế | 5h/tuần | 4h/tuần | 3h/tuần |
|---|---|---|---|---|
| M2a Import→Preview→Confirm dùng được (P02-T11) | 101h | 27/04/2027 | 01/06/2027 | 30/07/2027 |
| **M2 Bắt đầu dùng thực tế** (P02-T14) | 111h | 11/05/2027 | 19/06/2027 | 23/08/2027 |
| M3 Ôn tập hằng ngày | 153h | 09/07/2027 | 31/08/2027 | 29/11/2027 |
| M4 Trợ lý nhắc nhở | 188h | 27/08/2027 | 01/11/2027 | 18/02/2028 |
| M5 Vòng lặp khép kín | 229h | 23/10/2027 | 11/01/2028 | 24/05/2028 |
| **M6 MVP v1.0** | 266h | 14/12/2027 | 16/03/2028 | 18/08/2028 |
*(Ước tính dựa trên giả định AI viết phần lớn mã; không tính tuần nghỉ; không phải cam kết.)*

## 22. Debugging Lab
Quy trình **Observe → Reproduce → Investigate → Root Cause → Fix → Test → Prevent Regression**, mỗi bài cố ý "gài" lỗi để luyện.
| Lab | Triệu chứng | Gợi ý điều tra | Phòng tái diễn |
|---|---|---|---|
| L1 (P01) | `/auth/telegram` luôn 401 | So `data_check_string`, token bot sai môi trường, URL-decoding | Test vector có Unicode |
| L2 (P02) | Import lần 2 tạo bản ghi mới | Canonical JSON khác nhau (thứ tự key) | Test hash ổn định |
| L3 (P02) | Item tìm thấy ở user khác | Thiếu `user_id` trong query | Test IDOR tự động |
| L4 (P03) | Thẻ ôn 2 lần nhưng interval chỉ tăng 1 | Race không có `@Version` | Test 2 thread |
| L5 (P03) | Thẻ "đến hạn" lệch 1 ngày | UTC vs local midnight | Test ranh giới timezone |
| L6 (P04) | Nhắc không gửi sau restart | Job kẹt `CLAIMED` | Lease recovery + drill |
| L7 (P04) | Nhận 3 tin nhắn giống nhau | Planner chạy lại, thiếu dedupe | `dedupe_key` UNIQUE |
| L8 (P05) | Prompt dài >6.000 ký tự | Context không cắt | Ngân sách ký tự + test |
| L9 (P06) | Log chứa token | MDC/log request body | Test regex trên log |
| L10 (P06) | Restore xong thiếu dữ liệu | Backup rỗng/script lỗi | Drill kiểm số bản ghi |
Mỗi lab ghi vào `docs/debugging/Lxx.md` theo 7 bước.

## 23. Interview & Learning Mode
- **Lý thuyết:** idempotency vs dedupe; at-least-once vs exactly-once; optimistic vs pessimistic locking; JWT vs opaque token; CSRF khi dùng Bearer; HMAC & constant-time compare; webhook vs polling.
- **Source code:** giải thích `ConfirmImportService` (transaction + advisory lock + event sau commit); `AttemptService` (`@Version` + `client_attempt_id`); `JobPoller` (SKIP LOCKED + lease).
- **Debugging:** các Lab ch.22.
- **System design:** "Thiết kế hệ thống nhắc ôn cho 100.000 người dùng" — nêu điểm Revo-hiện-tại sẽ gãy trước (poller đơn, rate limit 30 msg/s, Postgres queue) và cách mở rộng (nhiều worker, paid broadcast, partition) **mà không** áp lên Revo hiện tại.
- **Production:** "Bot token bị lộ lúc 2h sáng"; "Restore từ backup"; "Telegram 429 hàng loạt".
- **Cách dùng:** sau mỗi phase trả lời Interview Checkpoint không nhìn tài liệu, ghi lại chỗ vấp vào `learning-log.md`.

## 24. Git Workflow, Documentation & ADR
- **Branching:** trunk-based nhẹ; `main` luôn deploy được; nhánh `feat/<task-id>-slug`; PR nhỏ (≈1 task); squash merge; tag `vX.Y.Z`.
- **Commit:** Conventional Commits (`feat(capture): P02-T06 confirm import transaction`).
- **PR template/Review checklist:** AC đạt? test mới? migration an toàn? IDOR/test bảo mật? log không lộ dữ liệu? tài liệu/ADR cập nhật? có cần cập nhật Traceability? (tự review bằng chính checklist).
- **CI/CD:** CI mỗi PR (backend, frontend, ArchUnit, contract test); CD thủ công có approval khi tag; rollback bằng image tag trước.
- **ADR:** thư mục `docs/adr`, mẫu ở `Revo_ADR_Catalog.md`; ADR mới khi đổi công nghệ/ranh giới.
- **Documentation governance:** Blueprint là tổng thể; tài liệu chuyên biệt là nguồn sự thật cho phần của nó; thay đổi scope → Change Request trong Backlog; Traceability Matrix cập nhật cùng PR đổi requirement.

## 25. Deployment & Operations
| Môi trường | Cách chạy |
|---|---|
| Local | `docker compose up` (Postgres) + app + Vite; tunnel cho Telegram; bot dev riêng |
| CI | GitHub Actions + Testcontainers |
| Production | 1 VPS ≥2 GB RAM: Caddy (443) → app + static; Postgres không public; firewall 22/80/443 |
**Docker Compose (prod) gồm:** caddy, app (`-Xmx` giới hạn, memory limit), postgres (volume), cron backup. **HTTPS:** Caddy tự cấp/gia hạn Let's Encrypt (cần domain). **Migrations:** Flyway chạy khi app khởi động; thay đổi phá vỡ theo expand→contract; thử trên bản sao DB trước. **Secrets:** `.env.prod` (600), không trong repo, xoay vòng theo runbook.
**Backup/Restore:** pg_dump hằng ngày, mã hóa, lưu ngoài VPS, giữ 14 + 8 bản; RPO ≤24h, RTO ≤4h (AS); drill #1 (P01-T12) và #2 (P06-T06).
**Rollback:** giữ 2 image tag; nếu migration không tương thích ngược → restore.
**Runbook (docs/ops/runbook.md):** deploy, rollback, restore, xoay secret, webhook lỗi, job DEAD, đầy disk, hết RAM, gia hạn domain.
**Vận hành khi máy cá nhân tắt:** toàn bộ chạy trên VPS; bạn chỉ cần Telegram + trình duyệt/ChatGPT/Claude.

## 26. Cost Analysis
> Giá hosting biến động mạnh trong 2026 (các nguồn thứ cấp ghi nhận ≥2 đợt tăng, có gói rẻ không còn hàng; mức 2 vCPU/4 GB dao động khoảng €6–€20/tháng tùy gói và thời điểm). **Phải kiểm tra lại trên trang giá chính thức ở P00-T07**; tỷ giá giả định 1 EUR ≈ 28.000–31.000 VNĐ `[AS]`.

| Hạng mục | Ước tính/tháng (VNĐ) | Loại | Ghi chú |
|---|---|---|---|
| VPS ≥2 GB RAM | 150.000–350.000 | Cố định | Gói €20 (≈560–620k) **vượt ngân sách** → chọn gói nhỏ/nhà cung cấp khác |
| Domain | ~20.000–35.000 (250–400k/năm `[AS]`) | Cố định | Cần cho HTTPS/webhook |
| Backup ngoài VPS | 0–50.000 | Biến đổi | Free tier/object storage dung lượng nhỏ — xác minh |
| AI API | **0** (MVP) | Biến đổi | ChatGPT Plus/Claude Pro đã có |
| Uptime monitor | 0 | — | Gói miễn phí |
| **Tổng MVP** | **≈170.000–435.000** | | Trong 500.000 |
**Free-tier:** GitHub Actions, GitHub repo private, Cloudflare Tunnel (dev). **Budget guard:** cảnh báo thủ công khi tổng >400.000; Phase 7: `BudgetGuard` + kill switch (P07-T07), ngân sách AI API mặc định 0.

## 27. Overengineering Control
| Mức | Hạng mục |
|---|---|
| **MUST HAVE** | Auth initData an toàn; import 2 bước + idempotency; KB có provenance; SM-2-lite + 3 loại bài tập; job persistent; deploy HTTPS; backup + restore drill; IDOR/XSS tests |
| **SHOULD HAVE** | Metric có công thức; nhắc import; export/xóa tài khoản; E2E 5 hành trình; rate limit |
| **NICE TO HAVE** | Phím tắt Desktop; biểu đồ xu hướng; alert gom nhóm; theme tùy biến |
| **DO NOT BUILD YET** | MCP (trước MVP), AI API, FSRS, semantic search, Prometheus/Grafana, i18n, multi-tenant, Redis/Kafka/K8s, microservices |
**Quy tắc kiểm tra:** thêm công nghệ chỉ khi (1) đo được nhu cầu, (2) giá trị rõ, (3) trade-off ghi trong ADR.

## 28. Expansion Roadmap
| Phiên bản | Điều kiện | Giá trị |
|---|---|---|
| V1 (P7) | MVP ổn định ≥1 tháng; copy/paste là ma sát chính | MCP đọc → ghi draft, bớt copy/paste |
| V1.1 | >30% câu UNSURE gây phiền | Chấm câu mở bằng AI API (có trần chi phí) |
| V2 | ≥1.000 lượt ôn | FSRS (tối ưu offline từ review log) |
| V2.1 | KB >2.000 item | Semantic search/nhóm nghĩa |
| V3 | Khóa học thứ 2/nhiều người dùng | Plan format khác, nhiều khóa |
Chi tiết/ID: `Revo_Product_Backlog.md` (FB-01…FB-10).

## 29. Portfolio & Public Release
- **README:** vấn đề, vòng lặp, kiến trúc (C4), cách chạy local, ảnh/GIF Mini App.
- **Demo:** video 2 phút: Today → Copy prompt → Import → Preview → Review → Progress.
- **CV (ví dụ ý):** "Thiết kế & vận hành Telegram Mini App + modular monolith (Spring Boot, PostgreSQL); import idempotent, job queue persistent (SKIP LOCKED), restore drill; 0 chi phí LLM API".
- **Diagrams:** C4 (ch.4), sequence (ch.3), ERD (DB doc).
- **Blog:** (1) Validate initData đúng cách; (2) Idempotent import & unique constraint; (3) Vì sao không exactly-once với Telegram; (4) Chọn SM-2-lite thay vì FSRS.
- **Public release:** repo public cần loại bỏ dữ liệu cá nhân/lộ trình riêng, secret, và kiểm tra giấy phép nội dung prompt.

## 30. Skill Progression Checklist
Tóm tắt (bản đầy đủ có bằng chứng ở `Revo_Skill_Checklist.md`):
| Cấp | Kỹ năng | Task bằng chứng |
|---|---|---|
| Fresher → Junior | Flyway/constraint, Testcontainers, Spring Security cơ bản, Docker Compose, Git/PR | P01 |
| Junior vững | Idempotency, transaction, IDOR/XSS, test hồi quy, restore | P02, P03 |
| Strong Junior | State machine, job queue, failure drill, observability, threat model, ADR | P04–P06 |
| Full-stack | Mini App mobile-first, server state, E2E | P01-T05, P03, P06-T09 |
| Mở rộng | MCP/OAuth cho AI client | P07 |

---
## Phụ lục A — Traceability & Consistency Review
**Traceability:** bảng đầy đủ *Requirement → Business Rule → Module → API → Database → Task → Test* nằm ở `Revo_Product_Requirements.md` §9, sinh tự động từ cùng dữ liệu với Roadmap.

**Kết quả kiểm tra tự động (07/12/2026):** 88 task, ID duy nhất; mọi dependency tồn tại và đứng trước task phụ thuộc; mọi task có AC Given/When/Then, test và ≤4h; **52/52 FR và 10/10 NFR có ≥1 task**; 27/27 BR được ít nhất một FR tham chiếu; không task tham chiếu requirement không tồn tại.

**Kiểm tra thủ công:**
| Hạng mục | Kết quả |
|---|---|
| Nhất quán giữa chương/tài liệu | Migration V1–V7, tên module, trạng thái job, enum provenance thống nhất (đã sửa đánh số Flyway giữa Roadmap và DB doc) |
| Security/testing/deployment không bị bỏ sót | Có từ P01 (initData, CI, deploy, backup) và P02 (IDOR/XSS); Phase 6 chỉ rà soát tổng |
| Kiến trúc hợp ngân sách/thời gian | Có — 1 VPS, không thành phần thừa; **thời gian là rủi ro** (CR-001) |
| Overengineering/ngoài phạm vi | Không có tính năng Out of Scope; MCP/AI API tách Phase 7 |
| AI integration dựa trên khả năng đã kiểm chứng | Phần MCP có nguồn tài liệu chính thức; phần Level 1, Voice, quota ghi rõ *Assumption/To verify* |
| Chưa làm được | `QFlow_Project_Blueprint.md` không có trong tệp; không truy cập trực tiếp trang chính thức Telegram/OpenAI/Anthropic ngoài kết quả tìm kiếm; giá hosting thiếu nguồn chính thức |
