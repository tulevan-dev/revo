# Revo — Product Requirements

## 1. Product Scope (Confirmed)
**Revo — Review + Evolution. Tagline: Learn. Recall. Evolve.** Hệ thống quản lý và ôn tập kiến thức sau các buổi luyện Speaking với AI. Revo **không** là AI Speaking Coach và không xây AI Chat Application.

Vòng lặp cốt lõi: **PREPARE → LEARN → CAPTURE → STORE → REVIEW → ASSESS → ADAPT → PREPARE.**

Nguyên tắc dữ liệu: **AI tổng hợp → Revo kiểm tra → Người dùng xác nhận → Backend lưu.**

## 2. Phân loại thông tin
| Loại | Ví dụ |
|---|---|
| Confirmed Requirement | 8 nhóm MVP (Identity, Plan & Prompt, Import, KB, Exercise, SRS, Bot & Mini App, Feedback) |
| Confirmed Decision | Modular Monolith; Java+Spring Boot, React, PostgreSQL, Telegram Bot API + Mini App; thứ tự phase |
| Technical Recommendation | SM-2-lite + Scheduler interface; opaque session token; DB-backed job queue; VPS + Docker Compose + Caddy |
| Assumption | Giới hạn kích thước/định lượng trong Business Rules; 20 giây/thẻ; ngân sách thời gian; chi phí hosting |
| Dependency | File lộ trình `Khoa_02_English_Speaking_182_Ngay.html` (**đã có**, đã profile ở P00-T01) |
| Open Question | Voice Mode của ChatGPT/Claude có để lại nội dung đủ để tổng hợp JSON không? (kiểm chứng ở P00-T03) |
| Future Backlog / Out of Scope | Xem `Revo_Product_Backlog.md` |

## 3. Personas
- **Minh (chủ sản phẩm, Java Backend Dev):** học Speaking 30 phút/ngày theo lộ trình 182 ngày, muốn không quên và không lặp lỗi. Dùng cả ChatGPT Plus và Claude Pro.
- **Lan/Hùng (bạn bè, 1–4 người):** học tiếng Anh phục vụ công việc IT; dùng Telegram hằng ngày, ít kiên nhẫn với thao tác thủ công; có thể dùng một trong hai nền tảng AI.

**JTBD:** *Khi tôi vừa luyện Speaking xong, tôi muốn gom lại cái đã học vào một nơi và được nhắc ôn đúng lúc, để lần nói sau tôi dùng lại được thay vì quên.*

**Product principles:** (1) Telegram-first, không Telegram-only; (2) AI làm việc cần trí thông minh, Backend làm việc xác định; (3) mọi dữ liệu AI sinh ra phải qua kiểm tra và xác nhận; (4) không đo thứ không có dữ liệu; (5) ít nhưng đều — phiên ôn ngắn tốt hơn backlog lớn.

**Success metrics (MVP):** ≥5 buổi thật được import trong 2 tuần đầu dùng; ≥70% ngày có ít nhất 1 phiên ôn; thời gian từ kết thúc buổi học đến import xong ≤3 phút (đo ở dogfood); ≥2/3–5 bạn hoàn thành ≥3 vòng lặp trong pilot; chi phí vận hành ≤500.000 VNĐ/tháng.

## 4. Functional Requirements

### Identity

| ID | Requirement | Business Rules | Acceptance Criteria (Given/When/Then) |
|---|---|---|---|
| FR-ID-01 | Xác thực Telegram bằng initData, validate HMAC phía server, kiểm tra auth_date, từ chối dữ liệu giả/hết hạn. | BR-01,BR-26 | Given Mini App mở trong Telegram, When gửi initData hợp lệ, Then backend trả tên user đúng. *(kiểm chứng ở P00-T05)*<br>Given initData hợp lệ, When validate, Then trả user id/tên đúng. *(kiểm chứng ở P01-T06)* |
| FR-ID-02 | Tạo internal user identity và session; session có TTL, revoke được. | BR-26 | Given User đã có invite, When POST /auth/telegram với initData hợp lệ, Then 200 + token; GET /me trả đúng user. *(kiểm chứng ở P01-T07)*<br>Given User trong allowlist, When mở Mini App, Then Home hiện đúng tên trong ≤3s. *(kiểm chứng ở P01-T10)* |
| FR-ID-03 | Preferences: timezone, giờ nhắc, quiet hours, giới hạn thông báo, số thẻ mới/ngày. | BR-19,BR-16 | Given Job PENDING, When gọi markSent, Then SENT; gọi lại không đổi. *(kiểm chứng ở P04-T01)*<br>Given Planner chạy 2 lần liên tiếp, When chạy, Then không có job trùng. *(kiểm chứng ở P04-T04)* |
| FR-ID-04 | Ownership & data isolation: mọi resource gắn user_id, không truy cập chéo (chống IDOR). | BR-02 | Given DB rỗng, When chạy app, Then Flyway áp V1, ddl-auto=validate không lỗi. *(kiểm chứng ở P01-T03)*<br>Given User đã có invite, When POST /auth/telegram với initData hợp lệ, Then 200 + token; GET /me trả đúng user. *(kiểm chứng ở P01-T07)* |
| FR-ID-05 | Invite-only: chỉ user có invite hợp lệ hoặc owner bootstrap mới tạo được tài khoản. | BR-03 | Given Invite hợp lệ chưa dùng, When hai request đồng thời consume, Then đúng 1 request thành công. *(kiểm chứng ở P01-T08)*<br>Given 3 bạn dùng 7 ngày, When tổng kết, Then ≥2 người hoàn thành ≥3 vòng lặp. *(kiểm chứng ở P06-T10)* |
| FR-ID-06 | Data export (JSON) toàn bộ dữ liệu của chính user. | BR-25 | Given User đã xác nhận xóa, When thực hiện, Then không còn hàng nào có user_id đó ở mọi bảng. *(kiểm chứng ở P06-T04)* |
| FR-ID-07 | Account deletion: xóa vĩnh viễn dữ liệu user, giữ audit tối thiểu không PII. | BR-25 | Given User đã xác nhận xóa, When thực hiện, Then không còn hàng nào có user_id đó ở mọi bảng. *(kiểm chứng ở P06-T04)* |

### Learning Plan

| ID | Requirement | Business Rules | Acceptance Criteria (Given/When/Then) |
|---|---|---|---|
| FR-PLAN-01 | Import file lộ trình Speaking hiện có (HTML 'econ-prompts' chứa JSON 182 ngày) với validate & preview. | BR-23 | Given Có file lộ trình gốc, When chạy parser spike, Then in ra 182 ngày, 155 lesson, 27 review, ngày đầu 2026-11-16, ngày cuối 2027-05-16. *(kiểm chứng ở P00-T01)*<br>Given File Khoa_02, When parse, Then 182 ngày, 155 lesson, 27 review, ngày đầu 2026-11-16. *(kiểm chứng ở P05-T01)* |
| FR-PLAN-02 | Quản lý bài học theo ngày: xem Today's Lesson, trạng thái từng ngày, tiến độ tổng. | BR-23 | Given 155 ngày lesson, When parse, Then 155 parsed đủ 8 field. *(kiểm chứng ở P05-T03)*<br>Given Hôm nay là Day 20, When mở Today, Then hiển thị bài Day 20 đúng. *(kiểm chứng ở P05-T04)* |
| FR-PLAN-03 | Học bù/bỏ qua có chủ đích, lịch không tự dời. | BR-23 | Given Day 21 bị lỡ, When user chọn Học bù, Then trạng thái MAKEUP, lịch các ngày sau giữ nguyên. *(kiểm chứng ở P05-T05)* |
| FR-PLAN-04 | Sinh prompt từ Base Coach Prompt + Daily Lesson + mục tiêu + kiến thức cũ + lỗi sai + Export Instructions. | BR-21,BR-22,BR-27 | Given 155 ngày lesson, When parse, Then 155 parsed đủ 8 field. *(kiểm chứng ở P05-T03)*<br>Given Day 20 + context, When sinh prompt, Then chứa đủ 3 khối, token hợp lệ, độ dài ≤ 6.000. *(kiểm chứng ở P05-T07)* |
| FR-PLAN-05 | Chỉ đưa context tối thiểu cần thiết vào prompt (không gửi toàn bộ lịch sử). | BR-21 | Given KB 80 item, 12 đang yếu, When chọn context, Then ≤5 recall, ≤3 lỗi, ≤1.200 ký tự, có lý do. *(kiểm chứng ở P05-T06)*<br>Given Day 20 + context, When sinh prompt, Then chứa đủ 3 khối, token hợp lệ, độ dài ≤ 6.000. *(kiểm chứng ở P05-T07)* |
| FR-PLAN-06 | Copy prompt (Mini App và Bot) và ghi nhận đã dùng. | BR-27 | Given Prompt 5.500 ký tự, When /prompt, Then gửi thành 2 tin theo đúng thứ tự. *(kiểm chứng ở P05-T08)* |

### Session Import

| ID | Requirement | Business Rules | Acceptance Criteria (Given/When/Then) |
|---|---|---|---|
| FR-IMP-01 | JSON Schema có version (revo.session v1) và quy tắc tương thích ngược. | BR-09 | Given Có schema v0 và mẫu valid, When validate bằng công cụ JSON Schema bất kỳ, Then valid-* pass, invalid lỗi đúng chỗ. *(kiểm chứng ở P00-T02)*<br>Given Payload hợp lệ bọc trong ```json, When validate, Then ok=true. *(kiểm chứng ở P02-T01)* |
| FR-IMP-02 | Validation + normalization khi dán JSON, báo lỗi theo JSON Pointer. | BR-09 | Given 10 lần chạy đã ghi, When tính tỷ lệ hợp lệ, Then có số liệu thật, không phỏng đoán; ngưỡng đạt ≥80% sau tối đa 2 vòng chỉnh instructions. *(kiểm chứng ở P00-T03)*<br>Given Payload hợp lệ bọc trong ```json, When validate, Then ok=true. *(kiểm chứng ở P02-T01)* |
| FR-IMP-03 | Preview, chỉnh sửa và xác nhận trước khi lưu (AI→Revo kiểm tra→User xác nhận→Backend lưu). | BR-04 | Given KB đã có 'One reason is...', When import payload chứa lại, Then action=MERGE kèm id cũ. *(kiểm chứng ở P02-T05)*<br>Given Import VALIDATED, When confirm, Then 1 session, N items, occurrences đúng, import=CONFIRMED. *(kiểm chứng ở P02-T06)* |
| FR-IMP-04 | Duplicate detection, idempotency, transaction, provenance khi confirm. | BR-05,BR-06,BR-07 | Given 'I'm currently learning...' và 'i’m currently learning…', When normalize, Then cùng key. *(kiểm chứng ở P02-T03)*<br>Given Cùng payload gửi 2 lần, When POST /imports, Then trả cùng importId, không tạo bản ghi thứ 2. *(kiểm chứng ở P02-T04)* |
| FR-IMP-05 | Import lại, sửa hoặc xóa session đã lưu. | BR-10 | Given Session có item chỉ xuất hiện 1 lần, When xóa session, Then item chuyển ARCHIVED, không hard delete. *(kiểm chứng ở P02-T08)* |
| FR-IMP-06 | Phân biệt câu nói thực tế, lỗi sai thực tế, Native version và ví dụ do AI tạo. | BR-06 | Given Có schema v0 và mẫu valid, When validate bằng công cụ JSON Schema bất kỳ, Then valid-* pass, invalid lỗi đúng chỗ. *(kiểm chứng ở P00-T02)*<br>Given Import VALIDATED, When confirm, Then 1 session, N items, occurrences đúng, import=CONFIRMED. *(kiểm chứng ở P02-T06)* |

### Knowledge Base

| ID | Requirement | Business Rules | Acceptance Criteria (Given/When/Then) |
|---|---|---|---|
| FR-KB-01 | Lưu expressions và sentence patterns. | BR-07 | Given DB sau V1, When chạy V3, Then ddl-auto=validate pass và constraint hoạt động. *(kiểm chứng ở P02-T02)*<br>Given User B biết id item của user A, When GET /knowledge/{id}, Then 404 (không lộ tồn tại). *(kiểm chứng ở P02-T09)* |
| FR-KB-02 | Lưu Native versions, ý nghĩa, ví dụ sử dụng. | BR-06 | Given Import VALIDATED, When confirm, Then 1 session, N items, occurrences đúng, import=CONFIRMED. *(kiểm chứng ở P02-T06)*<br>Given User B biết id item của user A, When GET /knowledge/{id}, Then 404 (không lộ tồn tại). *(kiểm chứng ở P02-T09)* |
| FR-KB-03 | Lưu đoạn tổng hợp buổi học (summary). | BR-09 | Given Import VALIDATED, When confirm, Then 1 session, N items, occurrences đúng, import=CONFIRMED. *(kiểm chứng ở P02-T06)*<br>Given Có 3 session, When GET /sessions, Then trả đúng thứ tự và số lượng. *(kiểm chứng ở P02-T10)* |
| FR-KB-04 | Lưu original mistakes và corrected versions cần thiết. | BR-06 | Given DB sau V1, When chạy V3, Then ddl-auto=validate pass và constraint hoạt động. *(kiểm chứng ở P02-T02)* |
| FR-KB-05 | Theo dõi điểm yếu và nhóm lỗi lặp lại. | BR-24 | Given User B biết id item của user A, When GET /knowledge/{id}, Then 404 (không lộ tồn tại). *(kiểm chứng ở P02-T09)* |
| FR-KB-06 | Lưu source session và lịch sử xuất hiện của từng kiến thức. | BR-08 | Given DB sau V1, When chạy V3, Then ddl-auto=validate pass và constraint hoạt động. *(kiểm chứng ở P02-T02)*<br>Given Import VALIDATED, When confirm, Then 1 session, N items, occurrences đúng, import=CONFIRMED. *(kiểm chứng ở P02-T06)* |
| FR-KB-07 | Gộp kiến thức trùng nhưng giữ lịch sử/ngữ cảnh/nguồn; không gộp expression khác nghĩa. | BR-07,BR-08 | Given 'I'm currently learning...' và 'i’m currently learning…', When normalize, Then cùng key. *(kiểm chứng ở P02-T03)*<br>Given KB đã có 'One reason is...', When import payload chứa lại, Then action=MERGE kèm id cũ. *(kiểm chứng ở P02-T05)* |
| FR-KB-08 | Tìm kiếm và lọc cơ bản (text, kind, status, nhóm lỗi, session). | BR-02 | Given User B biết id item của user A, When GET /knowledge/{id}, Then 404 (không lộ tồn tại). *(kiểm chứng ở P02-T09)*<br>Given Có 50 item, When gõ 'reason', Then kết quả lọc <1s và đúng. *(kiểm chứng ở P02-T12)* |
| FR-KB-09 | Chỉ lưu kiến thức tổng hợp đã xác nhận; không lưu transcript/audio. | BR-09 | Given Payload hợp lệ bọc trong ```json, When validate, Then ok=true. *(kiểm chứng ở P02-T01)* |

### Exercise

| ID | Requirement | Business Rules | Acceptance Criteria (Given/When/Then) |
|---|---|---|---|
| FR-EX-01 | Flashcard English → Vietnamese. | BR-11 | Given Payload có 6 exercises hợp lệ, When confirm, Then 6 exercises lưu, liên kết đúng item. *(kiểm chứng ở P03-T01)*<br>Given Import 5 item mới, When confirm, Then 5 thẻ RECOGNITION, due ngày mai. *(kiểm chứng ở P03-T02)* |
| FR-EX-02 | Bài sửa lại câu từng nói sai. | BR-12 | Given Payload có 6 exercises hợp lệ, When confirm, Then 6 exercises lưu, liên kết đúng item. *(kiểm chứng ở P03-T01)*<br>Given Câu sai đã lưu, When user nhập bản sửa đúng, Then CORRECT và hiển thị native version. *(kiểm chứng ở P03-T08)* |
| FR-EX-03 | Bài vận dụng mẫu câu cũ trong tình huống mới. | BR-12 | Given Payload có 6 exercises hợp lệ, When confirm, Then 6 exercises lưu, liên kết đúng item. *(kiểm chứng ở P03-T01)*<br>Given Mẫu câu 'I'd like to...', When user nhập câu chứa mẫu, Then hiển thị rubric tự đánh giá, rating do user chọn. *(kiểm chứng ở P03-T09)* |
| FR-EX-04 | Hai hình thức trả lời: chọn đáp án và nhập văn bản (Active Recall). | BR-12 | Given Payload có 6 exercises hợp lệ, When confirm, Then 6 exercises lưu, liên kết đúng item. *(kiểm chứng ở P03-T01)*<br>Given Attempt gửi lại cùng client_attempt_id, When POST, Then 200 trả kết quả cũ, card chỉ cập nhật 1 lần. *(kiểm chứng ở P03-T05)* |
| FR-EX-05 | Đánh giá kết hợp Self-assessment, Rule-based, AI khi cần (AI không bắt buộc trong MVP). | BR-12 | Given Đáp án 'I'd like to...' thuộc accepted_answers, When user nhập 'i’d like to…', Then CORRECT sau normalize. *(kiểm chứng ở P03-T06)*<br>Given Mẫu câu 'I'd like to...', When user nhập câu chứa mẫu, Then hiển thị rubric tự đánh giá, rating do user chọn. *(kiểm chứng ở P03-T09)* |
| FR-EX-06 | Ưu tiên bài tập AI tạo sẵn sau buổi Speaking (exercises[] trong import); không gọi API cho mỗi câu. | BR-12 | Given Có schema v0 và mẫu valid, When validate bằng công cụ JSON Schema bất kỳ, Then valid-* pass, invalid lỗi đúng chỗ. *(kiểm chứng ở P00-T02)*<br>Given 10 lần chạy đã ghi, When tính tỷ lệ hợp lệ, Then có số liệu thật, không phỏng đoán; ngưỡng đạt ≥80% sau tối đa 2 vòng chỉnh instructions. *(kiểm chứng ở P00-T03)* |
| FR-EX-07 | Không chấm sai cách diễn đạt hợp lệ chỉ vì khác đáp án mẫu (accepted_answers + UNSURE). | BR-12 | Given Đáp án 'I'd like to...' thuộc accepted_answers, When user nhập 'i’d like to…', Then CORRECT sau normalize. *(kiểm chứng ở P03-T06)* |

### Spaced Repetition

| ID | Requirement | Business Rules | Acceptance Criteria (Given/When/Then) |
|---|---|---|---|
| FR-SRS-01 | Thuật toán SRS đã chọn (SM-2-lite sau Scheduler interface, log sẵn sàng cho FSRS) + trade-off. | BR-14 | Given Simulator đã chạy 3 thuật toán, When so sánh số liệu, Then có bảng reviews/day và retention, kèm giải thích giới hạn. *(kiểm chứng ở P00-T06)*<br>Given Thẻ GOOD lần 3 với interval 3d, ease 2.5, When next, Then interval 8d (làm tròn). *(kiểm chứng ở P03-T03)* |
| FR-SRS-02 | Review Card, Session, Attempt, Rating, Due, Interval, Memory State, Mastery, Queue. | BR-11,BR-13 | Given Import 5 item mới, When confirm, Then 5 thẻ RECOGNITION, due ngày mai. *(kiểm chứng ở P03-T02)*<br>Given Thẻ GOOD lần 3 với interval 3d, ease 2.5, When next, Then interval 8d (làm tròn). *(kiểm chứng ở P03-T03)* |
| FR-SRS-03 | Queue cân bằng mới/đến hạn/chưa thành thạo/lỗi lặp/thời gian rảnh. | BR-15,BR-16 | Given 30 thẻ quá hạn, budget 5, When build queue, Then 8 thẻ, ưu tiên lapse cao rồi overdue cao. *(kiểm chứng ở P03-T04)*<br>Given Có thẻ đến hạn, When chọn 5 phút, Then phiên 8 thẻ và tóm tắt cuối. *(kiểm chứng ở P03-T12)* |
| FR-SRS-04 | Phiên ôn linh hoạt: nhiều phiên/ngày, backlog, skip, suspend, relearn. | BR-13 | Given 30 thẻ quá hạn, budget 5, When build queue, Then 8 thẻ, ưu tiên lapse cao rồi overdue cao. *(kiểm chứng ở P03-T04)*<br>Given Attempt gửi lại cùng client_attempt_id, When POST, Then 200 trả kết quả cũ, card chỉ cập nhật 1 lần. *(kiểm chứng ở P03-T05)* |
| FR-SRS-05 | Phân biệt Recognition và Production; Mastery cần Production. | BR-17,BR-18 | Given Import 5 item mới, When confirm, Then 5 thẻ RECOGNITION, due ngày mai. *(kiểm chứng ở P03-T02)* |

### Telegram

| ID | Requirement | Business Rules | Acceptance Criteria (Given/When/Then) |
|---|---|---|---|
| FR-BOT-01 | Bot nhắc học và nhắc ôn theo lịch cố định theo timezone user. | BR-19,BR-20 | Given Job PENDING, When gọi markSent, Then SENT; gọi lại không đổi. *(kiểm chứng ở P04-T01)*<br>Given 2 poller chạy song song, When claim cùng lúc, Then mỗi job chỉ được 1 poller nhận. *(kiểm chứng ở P04-T02)* |
| FR-BOT-02 | Bot gửi prompt hôm nay (/prompt) và mở Mini App. | BR-27 | Given Update đã xử lý, When Telegram gửi lại cùng update_id, Then không gửi tin lần 2. *(kiểm chứng ở P01-T09)*<br>Given Prompt 5.500 ký tự, When /prompt, Then gửi thành 2 tin theo đúng thứ tự. *(kiểm chứng ở P05-T08)* |
| FR-BOT-03 | Nhắc import khi đã copy prompt nhưng chưa import. | BR-19 | Given Copy prompt lúc 20:00, When không import, Then nhắc lúc 23:00 nếu không trong quiet hours, ngược lại sáng hôm sau. *(kiểm chứng ở P05-T11)* |
| FR-BOT-04 | Bài tập nhanh trên Bot (inline keyboard). | BR-13 | Given Thẻ đến hạn, When user bấm Nhớ, Then attempt ghi nhận và due_at được cập nhật. *(kiểm chứng ở P04-T07)* |
| FR-BOT-05 | Snooze và deep link tới đúng màn hình Mini App. | BR-19 | Given User bấm Snooze 1h hai lần, When callback, Then chỉ dời một lần. *(kiểm chứng ở P04-T06)*<br>Given Tin nhắn nhắc ôn, When bấm nút, Then Mini App mở thẳng Daily Review. *(kiểm chứng ở P04-T08)* |
| FR-BOT-06 | Chống notification fatigue: giới hạn/ngày, quiet hours, giảm tần suất khi bị bỏ qua. | BR-19 | Given Đã gửi 3 tin hôm nay, When job thứ 4 đến hạn, Then CANCELLED(reason=daily_cap). *(kiểm chứng ở P04-T05)*<br>Given User đổi giờ nhắc, When lưu, Then job ngày mai theo giờ mới. *(kiểm chứng ở P04-T09)* |
| FR-BOT-07 | Mini App có đủ màn hình: Home/Today, Plan, Import/Preview, History, Library, Review, Exercise, Progress, Settings. | BR-26 | Given Chạy dev ngoài Telegram, When mở /, Then hiển thị shell với user mock. *(kiểm chứng ở P01-T05)*<br>Given User trong allowlist, When mở Mini App, Then Home hiện đúng tên trong ≤3s. *(kiểm chứng ở P01-T10)* |
| FR-BOT-08 | Mobile-first, dùng được trên Telegram Desktop. | - | Given Chạy dev ngoài Telegram, When mở /, Then hiển thị shell với user mock. *(kiểm chứng ở P01-T05)*<br>Given Danh sách màn, When rà soát, Then không còn màn trắng/lỗi thô. *(kiểm chứng ở P06-T09)* |

### Feedback

| ID | Requirement | Business Rules | Acceptance Criteria (Given/When/Then) |
|---|---|---|---|
| FR-FB-01 | Theo dõi: số kiến thức ghi nhớ, recall không nhìn tài liệu, vận dụng, lỗi lặp, completion, delayed recall, reuse. | BR-24 | Given 12 attempt PRODUCTION, When tính Active Recall, Then trả giá trị kèm sampleSize=12 và cảnh báo mẫu nhỏ. *(kiểm chứng ở P05-T09)*<br>Given Có 30 ngày dữ liệu, When mở Progress, Then hiển thị xu hướng và giới hạn từng chỉ số. *(kiểm chứng ở P05-T10)* |
| FR-FB-02 | Định nghĩa công thức, nguồn dữ liệu, giới hạn từng metric. | BR-24 | Given 12 attempt PRODUCTION, When tính Active Recall, Then trả giá trị kèm sampleSize=12 và cảnh báo mẫu nhỏ. *(kiểm chứng ở P05-T09)* |
| FR-FB-03 | Rule-based context selection đưa kiến thức chưa thành thạo vào prompt kế tiếp. | BR-21 | Given KB 80 item, 12 đang yếu, When chọn context, Then ≤5 recall, ≤3 lỗi, ≤1.200 ký tự, có lý do. *(kiểm chứng ở P05-T06)*<br>Given Day 20 + context, When sinh prompt, Then chứa đủ 3 khối, token hợp lệ, độ dài ≤ 6.000. *(kiểm chứng ở P05-T07)* |
| FR-FB-04 | Không tự chấm Pronunciation/Fluency khi không có dữ liệu phù hợp. | BR-24 | Given 12 attempt PRODUCTION, When tính Active Recall, Then trả giá trị kèm sampleSize=12 và cảnh báo mẫu nhỏ. *(kiểm chứng ở P05-T09)* |

## 5. Non-Functional Requirements

| ID | Requirement | Task kiểm chứng |
|---|---|---|
| NFR-SEC-01 | Bảo mật: OWASP ASVS L1 làm baseline; IDOR test cho mọi endpoint có resource id; secret không nằm trong repo. | P01-T11, P02-T13, P06-T01, P06-T02, P06-T03, P07-T02, P07-T05 |
| NFR-SEC-02 | Webhook chỉ chấp nhận request có X-Telegram-Bot-Api-Secret-Token đúng (so sánh constant-time). | P00-T04, P01-T09 |
| NFR-REL-01 | Mất server/restart không làm mất job; delivery at-least-once + dedupe, không tuyên bố exactly-once. | P04-T01, P04-T02, P04-T03, P04-T10 |
| NFR-REL-02 | Backup DB hằng ngày, restore drill thành công ≥ 2 lần trước release; RPO ≤ 24h, RTO ≤ 4h (assumption). | P00-T07, P01-T11, P01-T12, P06-T06 |
| NFR-PERF-01 | p95 API đọc ≤ 300ms trong server (không tính RTT mạng); Mini App Home tải ≤ 3s trên 4G (đo ở P06). | P06-T08 |
| NFR-OBS-01 | Mọi request/update/job có correlationId trong log; health + job lag có thể quan sát. | P01-T02, P04-T11, P06-T05 |
| NFR-COST-01 | Chi phí vận hành ≤ 500.000 VNĐ/tháng; MVP không phát sinh chi phí LLM API. | P00-T07, P01-T11, P07-T07 |
| NFR-MNT-01 | Modular monolith: boundary test (ArchUnit) chạy trong CI; schema thay đổi chỉ qua Flyway. | P00-T08, P01-T02, P06-T11 |
| NFR-TST-01 | Mỗi phase có test tự động cho business rule mới; CI xanh trước khi merge. | P01-T01, P01-T03, P01-T04, P03-T11, P06-T07, P06-T11 |
| NFR-UX-01 | Thao tác ôn 1 thẻ ≤ 2 chạm; import happy path ≤ 4 bước. | P02-T11, P03-T07, P06-T09 |

## 6. Business Rules

| ID | Rule |
|---|---|
| BR-01 | initData phải được validate server-side (HMAC), auth_date ≤ 24h; không bao giờ tin initDataUnsafe. |
| BR-02 | Mọi truy vấn scope theo user_id lấy từ session; không nhận user_id từ client. |
| BR-03 | Chỉ user có invite hợp lệ hoặc owner bootstrap mới được tạo tài khoản. |
| BR-04 | Dữ liệu import chỉ được ghi vào KB sau khi user xác nhận trên preview. |
| BR-05 | Import idempotent: cùng user + payload_sha256 đã CONFIRMED → trả kết quả cũ, không ghi lại. |
| BR-06 | Mỗi phần tử có provenance ∈ {LEARNER_UTTERANCE, LEARNER_MISTAKE, NATIVE_VERSION, AI_EXAMPLE}; AI_EXAMPLE không bao giờ được tính là câu người học đã nói. |
| BR-07 | Chỉ gộp knowledge khi cùng user, cùng kind, cùng normalized_key và sense tương thích; khác nghĩa → sense riêng + cảnh báo. |
| BR-08 | Gộp không xóa lịch sử: mọi occurrence, nguồn, ngữ cảnh được giữ. |
| BR-09 | Không lưu transcript/audio. Giới hạn (assumption): payload ≤ 200 KB, summary ≤ 1.500 ký tự, ≤ 40 items/session, ≤ 5 examples/item. |
| BR-10 | Xóa session xóa occurrences của nó; item mồ côi chuyển ARCHIVED (không hard-delete trừ khi user chọn). |
| BR-11 | Mỗi (knowledge_item, track) có tối đa 1 review card. |
| BR-12 | Rating ∈ {AGAIN,HARD,GOOD,EASY}. Trả lời text khác đáp án mẫu → UNSURE và để user tự đánh giá, không tự động AGAIN. |
| BR-13 | Submit attempt idempotent theo client_attempt_id; card cập nhật bằng optimistic lock (version). |
| BR-14 | Interval tối đa 180 ngày trong MVP (assumption); scheduler nằm sau interface để thay bằng FSRS. |
| BR-15 | Thứ tự ưu tiên queue: lỗi lặp/lapse cao > quá hạn (theo mức quá hạn) > thẻ mới (có cap). |
| BR-16 | Mặc định: 5 thẻ mới/ngày, 10 thẻ/phiên; user chỉnh được trong Settings. |
| BR-17 | Chỉ thành công ở track PRODUCTION mới đóng góp vào Mastery. |
| BR-18 | Mastered = interval ≥ 21 ngày AND 2 rating gần nhất ≥ GOOD AND ≥ 1 PRODUCTION GOOD+. |
| BR-19 | Tối đa 3 thông báo chủ động/ngày (mặc định), tôn trọng quiet hours và snooze; ≥ 3 thông báo liên tiếp không phản hồi → giảm tần suất. |
| BR-20 | Job: PENDING→CLAIMED→SENT|FAILED→(retry ≤5, exponential)→DEAD; DEAD báo admin; không hứa exactly-once. |
| BR-21 | Prompt chỉ chứa ≤ 5 recall items, ≤ 3 mẫu lỗi, ≤ 1.200 ký tự context (assumption), chọn bằng rule-based từ dữ liệu đã xác nhận. |
| BR-22 | Dữ liệu do user/AI sinh ra khi đưa vào prompt phải nằm trong khối DATA được phân tách/escape và coi là không tin cậy (prompt injection). |
| BR-23 | Lịch học không tự dời; học bù/bỏ qua là hành động chủ động của user. |
| BR-24 | Không chấm Pronunciation/Fluency; mọi metric phải nêu nguồn dữ liệu và giới hạn. |
| BR-25 | Xóa tài khoản = hard delete dữ liệu user trong ≤ 24h; giữ audit tối thiểu không PII. |
| BR-26 | Mini App gọi API bằng Bearer token (không cookie auth) → CSRF không áp dụng; CORS chỉ cho origin của Mini App. |
| BR-27 | prompt_token gắn 1 prompt với 1 user + 1 plan_day; import mang token của user khác bị từ chối; token quá 14 ngày vẫn nhận nhưng cảnh báo. |

## 7. Constraints
- 3–5 giờ/tuần, không deadline cứng; ngân sách ≤ 500.000 VNĐ/tháng; chỉ dùng tính năng hợp lệ của ChatGPT Plus và Claude Pro (không private API/cookie).
- MVP phải chạy không cần LLM API trả phí.
- Không Microservices/Kafka/Redis/Kubernetes/Vector DB/Elasticsearch/API Gateway/AI Agent Framework.

## 8. MVP vs Backlog
MVP = 8 nhóm FR ở mục 4. Post-MVP: MCP automation (Phase 7), Browser Extension, Semantic Search, Adaptive Learning nâng cao (xem Product Backlog).

## 9. Traceability Matrix (Requirement → Business Rule → Module → API → Database → Task → Test)
*Bảng sinh tự động từ dữ liệu task; mỗi requirement có ít nhất một task và một test.*

| Requirement | Business Rule | Module | API | Database | Task | Test |
|---|---|---|---|---|---|---|
| FR-ID-01 | BR-01,BR-26 | identity | POST /auth/telegram | users,auth_sessions | P00-T05, P01-T06, P06-T02 | P00-T05: Unit: vector hợp lệ/không hợp lệ/hết hạn/trùng field; P01-T06: Unit ≥ 10 case |
| FR-ID-02 | BR-26 | identity | POST /auth/telegram, POST /auth/logout, GET /me | users,auth_sessions | P01-T07, P01-T10 | P01-T07: Integration (Testcontainers) 5 case; P01-T10: Vitest + MSW mock API |
| FR-ID-03 | BR-19,BR-16 | identity | GET/PATCH /me/preferences | user_preferences | P04-T01, P04-T04, P04-T09 | P04-T01: Unit state machine 100% transition; P04-T04: Integration với Clock cố định |
| FR-ID-04 | BR-02 | platform | mọi endpoint | mọi bảng có user_id | P01-T03, P01-T07, P02-T02, P02-T09, P02-T10, P02-T13, P05-T02, P06-T10, P07-T02 | P01-T03: Integration: migration + repository smoke; P01-T07: Integration (Testcontainers) 5 case |
| FR-ID-05 | BR-03 | identity | POST /admin/invites, Telegram /start inv_* | invites,users | P01-T08, P06-T10 | P01-T08: Concurrency test 2 thread; P06-T10: Manual |
| FR-ID-06 | BR-25 | identity | GET /me/export | tất cả bảng của user | P06-T04 | P06-T04: Integration quét toàn bộ bảng bằng information_schema |
| FR-ID-07 | BR-25 | identity | DELETE /me | tất cả + audit_log | P06-T04 | P06-T04: Integration quét toàn bộ bảng bằng information_schema |
| FR-PLAN-01 | BR-23 | plan | POST /plans/imports, POST /plans/imports/{id}/confirm | learning_plans,plan_days | P00-T01, P05-T01, P05-T02 | P00-T01: Unit: ngày liên tục không thiếu/trùng; P05-T01: Unit trên file thật + fixture lỗi |
| FR-PLAN-02 | BR-23 | plan | GET /plan/today, GET /plan/days | plan_days,lesson_progress | P05-T03, P05-T04 | P05-T03: Unit trên toàn bộ file thật (golden test); P05-T04: Playwright |
| FR-PLAN-03 | BR-23 | plan | POST /plan/days/{n}/status | lesson_progress | P05-T05 | P05-T05: Integration |
| FR-PLAN-04 | BR-21,BR-22,BR-27 | plan | POST /plan/days/{n}/prompt | generated_prompts | P05-T03, P05-T07, P05-T12, P07-T01 | P05-T03: Unit trên toàn bộ file thật (golden test); P05-T07: Golden test 5 ngày |
| FR-PLAN-05 | BR-21 | plan | POST /plan/days/{n}/prompt | generated_prompts | P05-T06, P05-T07 | P05-T06: Unit 10 kịch bản; P05-T07: Golden test 5 ngày |
| FR-PLAN-06 | BR-27 | plan,telegram | POST /plan/days/{n}/prompt/copied | lesson_progress | P05-T08 | P05-T08: Integration |
| FR-IMP-01 | BR-09 | capture | GET /schemas/session/v1 | (file schema) | P00-T02, P02-T01, P02-T04 | P00-T02: Validate 3 mẫu bằng validator CLI/online offline; P02-T01: Parameterized test 12 fixture |
| FR-IMP-02 | BR-09 | capture | POST /imports | session_imports | P00-T03, P02-T01, P02-T04, P02-T11 | P00-T03: Mỗi lần chạy chạy qua validator; P02-T01: Parameterized test 12 fixture |
| FR-IMP-03 | BR-04 | capture | PUT /imports/{id}/items, POST /imports/{id}/confirm | session_imports | P02-T05, P02-T06, P02-T11, P02-T14, P07-T03, P07-T04 | P02-T05: Unit builder 10 kịch bản; P02-T06: Integration: inject lỗi giữa chừng |
| FR-IMP-04 | BR-05,BR-06,BR-07 | capture | POST /imports/{id}/confirm | study_sessions,knowledge_* | P02-T03, P02-T04, P02-T06, P07-T03 | P02-T03: Unit 25 cặp; P02-T04: Integration + concurrency (2 thread) |
| FR-IMP-05 | BR-10 | capture | POST /sessions/{id}/reimport, DELETE /sessions/{id} | study_sessions | P02-T08 | P02-T08: Integration 6 kịch bản |
| FR-IMP-06 | BR-06 | capture,knowledge | (trong schema) | knowledge_examples,learner_mistakes | P00-T02, P02-T06 | P00-T02: Validate 3 mẫu bằng validator CLI/online offline; P02-T06: Integration: inject lỗi giữa chừng |
| FR-KB-01 | BR-07 | knowledge | GET /knowledge | knowledge_items | P02-T02, P02-T09 | P02-T02: Integration: thử chèn trùng normalized_key; P02-T09: IDOR test cho mọi endpoint |
| FR-KB-02 | BR-06 | knowledge | GET /knowledge/{id} | knowledge_items,knowledge_examples | P02-T06, P02-T09 | P02-T06: Integration: inject lỗi giữa chừng; P02-T09: IDOR test cho mọi endpoint |
| FR-KB-03 | BR-09 | knowledge,capture | GET /sessions/{id} | study_sessions | P02-T06, P02-T10 | P02-T06: Integration: inject lỗi giữa chừng; P02-T10: Integration 4 case |
| FR-KB-04 | BR-06 | knowledge | GET /mistakes | learner_mistakes | P02-T02 | P02-T02: Integration: thử chèn trùng normalized_key |
| FR-KB-05 | BR-24 | knowledge | GET /weaknesses | mistake_categories,learner_mistakes | P02-T09 | P02-T09: IDOR test cho mọi endpoint |
| FR-KB-06 | BR-08 | knowledge | GET /knowledge/{id} | knowledge_occurrences | P02-T02, P02-T06, P02-T07, P02-T09, P02-T10, P02-T12 | P02-T02: Integration: thử chèn trùng normalized_key; P02-T06: Integration: inject lỗi giữa chừng |
| FR-KB-07 | BR-07,BR-08 | knowledge | (trong confirm) | knowledge_items,knowledge_occurrences | P02-T03, P02-T05, P02-T07 | P02-T03: Unit 25 cặp; P02-T05: Unit builder 10 kịch bản |
| FR-KB-08 | BR-02 | knowledge | GET /knowledge?q= | knowledge_items (pg_trgm) | P02-T09, P02-T12, P02-T14 | P02-T09: IDOR test cho mọi endpoint; P02-T12: Vitest + Playwright 3 flow |
| FR-KB-09 | BR-09 | capture | (validation) | session_imports | P02-T01 | P02-T01: Parameterized test 12 fixture |
| FR-EX-01 | BR-11 | exercise | GET /review/queue | exercises,review_cards | P03-T01, P03-T02, P03-T07, P04-T07 | P03-T01: Contract test v1 vẫn hợp lệ với schema v1.1; P03-T02: Integration: replay event 2 lần không tạo thẻ trùng |
| FR-EX-02 | BR-12 | exercise | GET /review/queue | exercises | P03-T01, P03-T08 | P03-T01: Contract test v1 vẫn hợp lệ với schema v1.1; P03-T08: Component test |
| FR-EX-03 | BR-12 | exercise | GET /review/queue | exercises | P03-T01, P03-T09 | P03-T01: Contract test v1 vẫn hợp lệ với schema v1.1; P03-T09: Component test |
| FR-EX-04 | BR-12 | exercise | POST /review/sessions/{id}/attempts | review_attempts | P03-T01, P03-T05, P03-T06, P03-T08 | P03-T01: Contract test v1 vẫn hợp lệ với schema v1.1; P03-T05: Concurrency: 2 thread cùng thẻ |
| FR-EX-05 | BR-12 | exercise | POST /review/sessions/{id}/attempts | review_attempts | P03-T06, P03-T09, P07-T06 | P03-T06: Unit 20 cặp; P03-T09: Component test |
| FR-EX-06 | BR-12 | capture,exercise | (trong schema) | exercises | P00-T02, P00-T03, P03-T01 | P00-T02: Validate 3 mẫu bằng validator CLI/online offline; P00-T03: Mỗi lần chạy chạy qua validator |
| FR-EX-07 | BR-12 | exercise | POST /review/sessions/{id}/attempts | review_attempts | P03-T06 | P03-T06: Unit 20 cặp |
| FR-SRS-01 | BR-14 | review | (nội bộ) | review_cards | P00-T06, P03-T03, P03-T13 | P00-T06: Unit: scheduler không trả interval âm hoặc vượt 180 ngày; P03-T03: Unit table-driven |
| FR-SRS-02 | BR-11,BR-13 | review | POST /review/sessions | review_* | P03-T02, P03-T03, P03-T05, P03-T11 | P03-T02: Integration: replay event 2 lần không tạo thẻ trùng; P03-T03: Unit table-driven |
| FR-SRS-03 | BR-15,BR-16 | review | GET /review/queue?budget= | review_cards | P03-T04, P03-T12, P03-T13 | P03-T04: Unit 12 kịch bản; P03-T12: Playwright flow đầy đủ |
| FR-SRS-04 | BR-13 | review | POST /review/cards/{id}/skip | review_cards | P03-T04, P03-T05, P03-T10 | P03-T04: Unit 12 kịch bản; P03-T05: Concurrency: 2 thread cùng thẻ |
| FR-SRS-05 | BR-17,BR-18 | review | GET /progress/overview | review_cards | P03-T02 | P03-T02: Integration: replay event 2 lần không tạo thẻ trùng |
| FR-BOT-01 | BR-19,BR-20 | assistant,telegram | (webhook/job) | notification_jobs | P04-T01, P04-T02, P04-T03, P04-T04, P04-T11 | P04-T01: Unit state machine 100% transition; P04-T02: Concurrency test 2 thread |
| FR-BOT-02 | BR-27 | telegram,plan | (webhook) | generated_prompts | P01-T09, P05-T08 | P01-T09: Integration: gửi cùng payload 2 lần; P05-T08: Integration |
| FR-BOT-03 | BR-19 | assistant | (job) | notification_jobs | P05-T11 | P05-T11: Integration |
| FR-BOT-04 | BR-13 | telegram,review | (callback_query) | review_attempts | P04-T07 | P04-T07: Integration callback → attempt |
| FR-BOT-05 | BR-19 | telegram | (callback_query) | user_preferences | P04-T06, P04-T08 | P04-T06: Integration; P04-T08: Vitest map whitelist |
| FR-BOT-06 | BR-19 | assistant | (job) | notification_jobs,user_preferences | P04-T05, P04-T09 | P04-T05: Unit policy 10 kịch bản; P04-T09: Integration + Vitest |
| FR-BOT-07 | BR-26 | frontend | (UI) | - | P01-T05, P01-T10, P02-T11, P02-T12, P03-T12, P04-T09, P05-T04, P05-T10 | P01-T05: Vitest: api client xử lý 401/ProblemDetail; P01-T10: Vitest + MSW mock API |
| FR-BOT-08 | - | frontend | (UI) | - | P01-T05, P06-T09 | P01-T05: Vitest: api client xử lý 401/ProblemDetail; P06-T09: Checklist thủ công |
| FR-FB-01 | BR-24 | progress | GET /progress/metrics | review_attempts,knowledge_occurrences | P05-T09, P05-T10 | P05-T09: Unit với dữ liệu seed; P05-T10: Vitest snapshot |
| FR-FB-02 | BR-24 | progress | GET /progress/metrics | - | P05-T09 | P05-T09: Unit với dữ liệu seed |
| FR-FB-03 | BR-21 | plan,review | POST /plan/days/{n}/prompt | review_cards | P05-T06, P05-T07, P05-T12, P07-T01 | P05-T06: Unit 10 kịch bản; P05-T07: Golden test 5 ngày |
| FR-FB-04 | BR-24 | progress | - | - | P05-T09 | P05-T09: Unit với dữ liệu seed |
| NFR-SEC-01 | — | platform | — | — | P01-T11, P02-T13, P06-T01, P06-T02, P06-T03, P07-T02, P07-T05 | Manual smoke 5 bước |
| NFR-SEC-02 | — | platform | — | — | P00-T04, P01-T09 | Manual: gửi 5 tin liên tiếp |
| NFR-REL-01 | — | platform | — | — | P04-T01, P04-T02, P04-T03, P04-T10 | Unit state machine 100% transition |
| NFR-REL-02 | — | platform | — | — | P00-T07, P01-T11, P01-T12, P06-T06 | Manual: kiểm tra lại giá trên trang chính thức ngày chốt |
| NFR-PERF-01 | — | platform | — | — | P06-T08 | Bảng đo trước/sau |
| NFR-OBS-01 | — | platform | — | — | P01-T02, P04-T11, P06-T05 | Unit: ArchitectureTest |
| NFR-COST-01 | — | platform | — | — | P00-T07, P01-T11, P07-T07 | Manual: kiểm tra lại giá trên trang chính thức ngày chốt |
| NFR-MNT-01 | — | platform | — | — | P00-T08, P01-T02, P06-T11 | Checklist consistency pass 100% |
| NFR-TST-01 | — | platform | — | — | P01-T01, P01-T03, P01-T04, P03-T11, P06-T07, P06-T11 | Manual: thử push trực tiếp main bị chặn |
| NFR-UX-01 | — | platform | — | — | P02-T11, P03-T07, P06-T09 | Vitest component test |
