# Revo — Implementation Roadmap

> Tài liệu **Roadmap chi tiết** (Phase → Milestone → Task). Sinh từ cùng dữ liệu với Traceability Matrix nên mọi tham chiếu requirement/dependency đã được kiểm tra tự động: **88 task**, **0 lỗi** ở bước kiểm tra (xem Blueprint chương 21 và báo cáo review).
> Phase 0–6 = MVP. Phase 7 = Post-MVP (không nằm trong ước tính MVP).

## Cách đọc
- ID task: `P<phase>-T<số>`. Thứ tự xuất hiện trong tài liệu là **thứ tự làm đề xuất** (mọi dependency đều đứng trước).
- Effort đã gồm: AI triển khai + bạn review + debug + verify + học. Mỗi task ≤ 4 giờ, tức một đến hai phiên làm việc.
- Ước tính giả định bạn dùng AI để viết phần lớn mã; nếu tự viết, effort tăng đáng kể (Assumption).
- Phase gate là điều kiện bắt buộc trước khi sang Phase kế tiếp; security/testing đã nằm trong từng phase.

## Tổng hợp effort
| Phase | Task | Effort (h) | Lũy kế (h) |
|---|---|---|---|
| Phase 0 — Product Foundation & Technical PoC | 8 | 26 | 26 |
| Phase 1 — Walking Skeleton | 12 | 37 | 63 |
| Phase 2 — Capture & Knowledge Base | 14 | 48 | 111 |
| Phase 3 — Exercise & Review Engine | 13 | 42 | 153 |
| Phase 4 — Learning Assistant | 11 | 35 | 188 |
| Phase 5 — Learning Plan & Feedback Loop | 12 | 41 | 229 |
| Phase 6 — MVP Hardening & Release | 11 | 37 | 266 |
| Phase 7 — AI Automation (Post-MVP) | 7 | 24 | 290 |
| **MVP (P00–P06)** | **81** | **266** | |

## Milestones và lịch dự kiến
*(Giả định bắt đầu 07/12/2026; mỗi mốc tính theo số giờ lũy kế ÷ giờ/tuần. Đây là ước tính, không phải cam kết.)*

| Milestone | Lũy kế (h) | 5h/tuần | 4h/tuần | 3h/tuần |
|---|---|---|---|---|
| M0 PoC xong (P00-T08) | 26 | 2027-01-12 | 2027-01-21 | 2027-02-05 |
| M1 Walking Skeleton deploy (P01-T12) | 63 | 2027-03-05 | 2027-03-27 | 2027-05-03 |
| M2a Import→Preview→Confirm dùng được (P02-T11) | 101 | 2027-04-27 | 2027-06-01 | 2027-07-30 |
| M2 Bắt đầu dùng thực tế, gate 2 (P02-T14) | 111 | 2027-05-11 | 2027-06-19 | 2027-08-23 |
| M3 Ôn tập hằng ngày (P03-T13) | 153 | 2027-07-09 | 2027-08-31 | 2027-11-29 |
| M4 Trợ lý nhắc nhở (P04-T11) | 188 | 2027-08-27 | 2027-11-01 | 2028-02-18 |
| M5 Vòng lặp khép kín (P05-T12) | 229 | 2027-10-23 | 2028-01-11 | 2028-05-24 |
| M6 MVP v1.0 (P06-T11) | 266 | 2027-12-14 | 2028-03-16 | 2028-08-18 |
| M7 AI Automation, Post-MVP (P07-T07) | 290 | 2028-01-17 | 2028-04-27 | 2028-10-13 |

**Critical path (MVP, theo effort):** P00-T01 → P00-T02 → P00-T03 → P00-T08 → P01-T01 → P01-T02 → P01-T03 → P01-T07 → P01-T09 → P01-T11 → P01-T12 → P02-T01 → P02-T04 → P02-T05 → P02-T06 → P02-T07 → P02-T09 → P02-T12 → P02-T14 → P03-T01 → P03-T02 → P03-T03 → P03-T04 → P03-T05 → P03-T06 → P03-T08 → P03-T12 → P03-T13 → P04-T01 → P04-T02 → P04-T03 → P04-T11 → P05-T01 → P05-T03 → P05-T06 → P05-T07 → P05-T08 → P05-T11 → P05-T12 → P06-T01 → P06-T04 → P06-T10 → P06-T11 — tổng 143h.

> ⚠️ **Phát hiện quan trọng:** lộ trình Speaking trong file kết thúc ngày 16/05/2027. Ở 4h/tuần, mốc M2 (bắt đầu dùng thực tế) rơi sau ngày đó. Xem **CR-001** trong `Revo_Product_Backlog.md` (Pending Approval) và chương 19/21 của Blueprint về cách giữ dữ liệu từ Phase 0 để không mất các buổi học đang diễn ra.

---

## Phase 0 — Product Foundation & Technical PoC

| Mục | Nội dung |
|---|---|
| **Goal** | Biến các giả định lớn nhất thành sự thật đã đo: file lộ trình đọc được, AI xuất JSON đúng contract, Telegram initData chạy, SRS chọn bằng số liệu, hosting vừa ngân sách. |
| **Business Value** | Tránh xây 100+ giờ trên giả định sai. Ngay từ cuối Phase 0 bạn đã có Export Instructions để bắt đầu lưu JSON thủ công mỗi buổi học — dữ liệu không bị mất dù phần mềm chưa xong. |
| **Scope** | Spike/PoC và tài liệu; không có sản phẩm hoàn chỉnh. Mã spike nằm trong spikes/ và bị loại bỏ hoặc viết lại ở Phase 1. |
| **Dependencies** | Không (bắt đầu ngay). |
| **Technologies** | Java (spike), Telegram Bot API, Cloudflare Tunnel/ngrok, ChatGPT Plus, Claude Pro, JSON Schema. |
| **Concepts to Learn** | JSON Schema; HMAC-SHA256; webhook; Spaced Repetition (SM-2/FSRS); chi phí hosting. |
| **Estimated Effort** | **26h** ≈ 5–9 tuần ở 5–3 giờ/tuần (≈6 tuần ở 4h/tuần) |
| **Phase Gate / DoD** | Mọi PoC có số liệu; ADR Phase 1 Accepted; không còn blocker. |
| **Demo Scenario** | Gửi /start → bot trả lời qua tunnel; mở Mini App hiển thị tên user sau khi backend validate initData; dán Export Instructions vào ChatGPT và Claude, nhận JSON hợp lệ theo schema. |

**Interview Checkpoint**
1. initData khác initDataUnsafe thế nào và vì sao chỉ được tin initData đã validate?
2. Webhook và long polling khác nhau ra sao? Khi nào chọn cái nào?
3. Vì sao nên đo tỷ lệ JSON hợp lệ của AI thay vì giả định?
4. FSRS khác SM-2 ở điểm nào và vì sao vẫn chọn SM-2-lite cho MVP?

**Tổng quan task:** `P00-T01`, `P00-T02`, `P00-T03`, `P00-T04`, `P00-T05`, `P00-T06`, `P00-T07`, `P00-T08`

#### P00-T01 — Profile file lộ trình Speaking thật và viết parser spike
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-PLAN-01 · **Depends on:** không

- **Mục tiêu:** Nghiệp vụ: biết chắc cấu trúc file Khoa_02 (182 ngày, 155 lesson + 27 review, 16/11/2026–16/05/2027). Kỹ thuật: parser spike trích <script id="data"> thành model nội bộ.
- **Học trước:** Cấu trúc HTML + JSON nhúng; Regex/line parsing an toàn UTF-8
- **Các bước:**
  1. Mở file, xác nhận JSON nhúng ở thẻ script id=data với khóa key/headline/desc/days[n,date,phase,title,kind,prompt].
  2. Viết script jshell/JUnit đọc JSON, đếm kind, kiểm tra ngày liên tục, độ dài prompt (min 1.522 / max 2.342 ký tự).
  3. Liệt kê field có thể parse từ prompt lesson: Topic, Goal, Recall from earlier, Expressions (max 3), Grammar focus, Role-play, Interview question, Success criteria.
  4. Ghi 'Roadmap Source Profile' vào docs/discovery/roadmap-profile.md, kể cả bất thường (Day 181 là review rơi vào thứ Bảy; một số tuần bị cắt ngang phase).
- **File/module dự kiến:** `docs/discovery/roadmap-profile.md`; `spikes/roadmap-parser/*`
- **Input/Output & Business rules:** Input: Khoa_02_English_Speaking_182_Ngay.html. Output: profile + danh sách field. Rule: không sửa file nguồn.
- **Technical requirements & edge cases:** File có thể đổi format ở khóa sau → parser phải version hóa (source_format='econ-prompts-v1'). Ký tự Việt phải đọc UTF-8.
- **Acceptance Criteria:**
  - **Given** Có file lộ trình gốc, **When** chạy parser spike, **Then** in ra 182 ngày, 155 lesson, 27 review, ngày đầu 2026-11-16, ngày cuối 2027-05-16.
- **Test cases / verification:** Unit: ngày liên tục không thiếu/trùng; Unit: mọi ngày kind=lesson có đủ 8 field; Manual: đối chiếu 3 ngày ngẫu nhiên với giao diện HTML. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** JSON.parse/Jackson đọc JSON nhúng; Java regex Pattern
- **Sau khi AI triển khai, bạn phải hiểu:** Hiểu vì sao parse từ JSON nhúng chắc hơn scrape DOM; Biết giới hạn của field parse từ văn bản tự do
- **Definition of Done:** Profile được commit; parser spike chạy xanh trên file thật.

#### P00-T02 — Soạn Export Instructions và JSON Schema revo.session v0 + mẫu dữ liệu
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-IMP-01, FR-IMP-06, FR-EX-06 · **Depends on:** P00-T01

- **Mục tiêu:** Nghiệp vụ: AI xuất kết quả buổi học theo format Revo. Kỹ thuật: schema v0 + khối Export Instructions gắn cuối prompt.
- **Học trước:** JSON Schema (draft 2020-12); Prompt engineering cho structured output
- **Các bước:**
  1. Viết schema v0: schema, schema_version, prompt_token, session{platform,lesson,session_date,duration_min,summary,success_criteria_met}, items[], mistakes[], weaknesses[], exercises[], reuse_observations[].
  2. Định nghĩa enum provenance (LEARNER_UTTERANCE, LEARNER_MISTAKE, NATIVE_VERSION, AI_EXAMPLE) và giới hạn độ dài.
  3. Viết Export Instructions ≤ 1.800 ký tự: yêu cầu CHỈ xuất 1 khối JSON, không chép transcript, đánh dấu provenance trung thực.
  4. Tạo 3 file mẫu: valid-minimal, valid-full, invalid (thiếu provenance, vượt giới hạn).
- **File/module dự kiến:** `contracts/session.v0.schema.json`; `contracts/examples/*.json`; `docs/ai/export-instructions.md`
- **Input/Output & Business rules:** Input: nhu cầu MVP-03/04/05. Output: schema + instructions + 3 mẫu. Rule: không có trường chứa transcript/audio.
- **Technical requirements & edge cases:** AI có thể bọc JSON trong markdown fence hoặc thêm lời dẫn → parser phải chịu được (tách fence) nhưng schema chỉ định nghĩa JSON thuần.
- **Acceptance Criteria:**
  - **Given** Có schema v0 và mẫu valid, **When** validate bằng công cụ JSON Schema bất kỳ, **Then** valid-* pass, invalid lỗi đúng chỗ.
- **Test cases / verification:** Validate 3 mẫu bằng validator CLI/online offline; Review chéo: mỗi field có mô tả và giới hạn. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** json-schema.org (draft 2020-12); Tài liệu Structured Outputs của nền tảng AI đang dùng
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao provenance là bắt buộc; Vì sao schema phải có version ngay từ đầu
- **Definition of Done:** Schema v0 + instructions commit; 3 mẫu validate đúng kỳ vọng.

#### P00-T03 — Kiểm chứng Level 1: ChatGPT Plus và Claude Pro xuất JSON đúng contract
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-IMP-02, FR-EX-06 · **Depends on:** P00-T02

- **Mục tiêu:** Nghiệp vụ: xác nhận MVP chạy được không cần API trả phí. Kỹ thuật: đo tỷ lệ JSON hợp lệ và các lỗi thường gặp.
- **Học trước:** ChatGPT Projects/Custom Instructions; Claude Projects; Đo tỷ lệ JSON hợp lệ
- **Các bước:**
  1. Chọn 5 buổi thật (kể cả buổi Voice nếu bạn dùng Voice) trên mỗi nền tảng; cuối buổi dán Export Instructions vào cùng chat.
  2. Chạy validator trên từng output; ghi bảng: hợp lệ lần 1, cần sửa tay, lỗi điển hình, độ dài, có bịa câu nói không.
  3. Thử đặt Export Instructions vào Project Instructions/Custom GPT thay vì dán cuối prompt.
  4. Ghi kết quả vào AI Feasibility Matrix (đánh dấu Verified/Assumption); nếu <80% hợp lệ → chỉnh instructions và đo lại.
- **File/module dự kiến:** `docs/ai/feasibility-matrix.md`; `docs/ai/poc-runs.csv`
- **Input/Output & Business rules:** Output: bảng 10 lần chạy + quyết định Level 1 khả thi hay cần fallback (JSON nhỏ hơn / 2 bước).
- **Technical requirements & edge cases:** Voice chat có thể không để lại transcript đủ tốt để tổng hợp; AI có thể bịa 'câu người học đã nói'; JSON quá dài bị cắt giữa chừng.
- **Acceptance Criteria:**
  - **Given** 10 lần chạy đã ghi, **When** tính tỷ lệ hợp lệ, **Then** có số liệu thật, không phỏng đoán; ngưỡng đạt ≥80% sau tối đa 2 vòng chỉnh instructions.
- **Test cases / verification:** Mỗi lần chạy chạy qua validator; Đối chiếu thủ công 3 output với trí nhớ buổi học để phát hiện bịa. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Trợ giúp chính thức của ChatGPT (Projects, Custom GPTs); Trợ giúp chính thức của Claude (Projects)
- **Sau khi AI triển khai, bạn phải hiểu:** Giới hạn của LLM khi xuất cấu trúc dài; Vì sao Backend vẫn phải validate mọi thứ AI gửi
- **Definition of Done:** Feasibility Matrix có số liệu 10 lần chạy; quyết định ADR-005 được chuyển sang Accepted.

#### P00-T04 — Telegram PoC A: bot echo qua webhook bằng tunnel HTTPS
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-SEC-02 · **Depends on:** không

- **Mục tiêu:** Nghiệp vụ: xác nhận chuỗi User→Bot→Backend chạy được từ máy dev. Kỹ thuật: webhook echo + kiểm tra secret header.
- **Học trước:** BotFather; Update/Message; setWebhook + secret_token; HTTPS tunnel dev
- **Các bước:**
  1. Tạo bot dev bằng @BotFather (/newbot), lưu token vào .env (không commit).
  2. Dựng app Spring Boot tối thiểu (spike) nhận POST /telegram/webhook và trả 200.
  3. Mở tunnel HTTPS (Cloudflare Tunnel hoặc ngrok), gọi setWebhook kèm secret_token 1–256 ký tự [A-Za-z0-9_-].
  4. Kiểm tra header X-Telegram-Bot-Api-Secret-Token; thử gửi request giả không header → 403.
  5. Gọi getWebhookInfo để xem pending_update_count và last_error.
- **File/module dự kiến:** `spikes/telegram-echo/*`; `docs/telegram/poc-notes.md`
- **Input/Output & Business rules:** Input: tin nhắn /start. Output: bot trả lời echo. Rule: webhook phải HTTPS, cổng 443/80/88/8443.
- **Technical requirements & edge cases:** Webhook và getUpdates loại trừ nhau; tunnel đổi URL mỗi lần chạy; Telegram retry khi server trả non-2xx.
- **Acceptance Criteria:**
  - **Given** Bot dev đã set webhook, **When** gửi /start từ Telegram, **Then** nhận echo trong <3s và log có update_id.
  - **Given** Request giả không có secret header, **When** POST vào webhook, **Then** 403, không xử lý.
- **Test cases / verification:** Manual: gửi 5 tin liên tiếp; Manual: tắt server 1 phút rồi bật lại, quan sát update được Telegram gửi lại. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** core.telegram.org/bots/api#setwebhook; core.telegram.org/bots/webhooks
- **Sau khi AI triển khai, bạn phải hiểu:** Push (webhook) khác pull (getUpdates) thế nào; Vì sao cần secret_token
- **Definition of Done:** Echo bot chạy; ghi lại hành vi retry khi server down.

#### P00-T05 — Telegram PoC B: Mini App hello + validate initData
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-ID-01 · **Depends on:** P00-T04

- **Mục tiêu:** Nghiệp vụ: chứng minh nhận diện user an toàn. Kỹ thuật: Mini App React tối thiểu gửi initData, backend validate và trả tên user.
- **Học trước:** Telegram.WebApp object; initData vs initDataUnsafe; HMAC-SHA256
- **Các bước:**
  1. Dựng trang Vite tối thiểu load telegram-web-app.js, hiển thị initDataUnsafe.user chỉ để so sánh.
  2. Cấu hình Menu Button/Main Mini App trỏ URL HTTPS của tunnel.
  3. Backend: parse query string, bỏ hash, sắp xếp key=value theo alphabet nối bằng \n, secret = HMAC_SHA256(key='WebAppData', msg=bot_token), so sánh constant-time.
  4. Thêm kiểm tra auth_date; thử sửa 1 ký tự initData → bị từ chối.
  5. Ghi lại phương án chữ ký Ed25519 (Telegram public key) như lựa chọn thay thế; chưa dùng.
- **File/module dự kiến:** `spikes/miniapp-hello/*`; `spikes/telegram-echo/InitDataValidator.java`
- **Input/Output & Business rules:** Input: initData thô. Output: {valid, userId, authDate}. Rule: không bao giờ tin initDataUnsafe.
- **Technical requirements & edge cases:** Trường trùng lặp; initData quá hạn; token của bot khác; encode URL; khoảng trắng/Unicode trong tên.
- **Acceptance Criteria:**
  - **Given** Mini App mở trong Telegram, **When** gửi initData hợp lệ, **Then** backend trả tên user đúng.
  - **Given** initData bị sửa 1 ký tự, **When** gửi lại, **Then** 401 và log lý do không lộ secret.
- **Test cases / verification:** Unit: vector hợp lệ/không hợp lệ/hết hạn/trùng field; Manual: mở trên Telegram mobile và Desktop. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** core.telegram.org/bots/webapps (Validating data)
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao dùng bot token làm khóa gốc; Lỗ hổng nếu tin user.id từ client
- **Definition of Done:** Validator spike pass tất cả vector; Mini App mở được trên mobile và Desktop.

#### P00-T06 — Mô phỏng thuật toán SRS (Fixed, Leitner, SM-2-lite) trên dữ liệu tổng hợp
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-SRS-01 · **Depends on:** không

- **Mục tiêu:** Nghiệp vụ: chọn thuật toán dựa trên số liệu mô phỏng. Kỹ thuật: simulator nhỏ so sánh tải ôn và retention.
- **Học trước:** Forgetting curve; SM-2; Leitner; FSRS (khái niệm DSR)
- **Các bước:**
  1. Sinh 200 thẻ giả với xác suất nhớ phụ thuộc khoảng cách ngày (mô hình mũ).
  2. Cài 3 scheduler sau cùng 1 interface; mô phỏng 90 ngày với 5 thẻ mới/ngày.
  3. Đo: số lượt ôn/ngày, retention thực tế, backlog tối đa.
  4. Chốt ADR-006: SM-2-lite cho MVP, giữ review log đủ field để chuyển FSRS sau khi có ≥1.000 lượt ôn.
- **File/module dự kiến:** `spikes/srs-sim/*`; `docs/adr/ADR-006-srs.md`
- **Input/Output & Business rules:** Output: bảng so sánh + khuyến nghị. Rule: mô phỏng chỉ là minh họa, không phải bằng chứng hiệu quả học thật.
- **Technical requirements & edge cases:** Mô hình giả định có thể thiên lệch; dữ liệu thật ít (vài người dùng) nên không thể tối ưu tham số FSRS ngay.
- **Acceptance Criteria:**
  - **Given** Simulator đã chạy 3 thuật toán, **When** so sánh số liệu, **Then** có bảng reviews/day và retention, kèm giải thích giới hạn.
- **Test cases / verification:** Unit: scheduler không trả interval âm hoặc vượt 180 ngày; Seeded random để tái lập kết quả. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Tài liệu Anki về SM-2 và FSRS; Wiki open-spaced-repetition
- **Sau khi AI triển khai, bạn phải hiểu:** Khác nhau giữa ease factor và difficulty/stability/retrievability; Vì sao thuật toán nằm sau interface
- **Definition of Done:** Bảng mô phỏng commit; ADR-006 Accepted.

#### P00-T07 — Chọn hosting, đo độ trễ từ Việt Nam và lập ngân sách
**Effort:** 2h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-COST-01, NFR-REL-02 · **Depends on:** không

- **Mục tiêu:** Nghiệp vụ: chắc chắn chạy được khi máy cá nhân tắt trong ngân sách. Kỹ thuật: shortlist 3 phương án, đo RTT, chốt cấu hình ≥2 GB RAM.
- **Học trước:** VPS vs PaaS; Chi phí cố định/biến đổi; Độ trễ mạng
- **Các bước:**
  1. Lập bảng 3–4 phương án (VPS châu Âu/Singapore, VPS Việt Nam, PaaS) với giá tại thời điểm kiểm tra, ghi ngày kiểm tra.
  2. Đo ping/HTTP RTT từ Dĩ An tới từng vùng (curl -w).
  3. Ước tính RAM: JVM ~400 MB + PostgreSQL ~250 MB + Caddy ~50 MB → mục tiêu VPS 2 GB RAM.
  4. Chốt phương án + đường lui; ghi vào Cost Analysis và ADR-009.
- **File/module dự kiến:** `docs/ops/hosting-decision.md`; `docs/ops/budget.xlsx hoặc .md`
- **Input/Output & Business rules:** Rule: giá hosting biến động mạnh trong 2026 (nhiều nguồn báo tăng giá) → phải kiểm tra lại ngày mua.
- **Technical requirements & edge cases:** Gói rẻ có thể hết hàng/đổi giá; vùng gần VN có thể đắt hơn; tỷ giá thay đổi.
- **Acceptance Criteria:**
  - **Given** Có shortlist và số đo RTT, **When** chọn phương án, **Then** tổng chi phí tháng ≤ 500.000 VNĐ gồm domain quy đổi tháng, có dự phòng 20%.
- **Test cases / verification:** Manual: kiểm tra lại giá trên trang chính thức ngày chốt. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Trang giá chính thức của nhà cung cấp được chọn
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao RTT ảnh hưởng số request tuần tự của Mini App
- **Definition of Done:** Quyết định hosting + ngân sách được ghi cùng ngày kiểm tra giá.

#### P00-T08 — Phase gate 0: chốt ADR, Open Questions và baseline Blueprint v1.0
**Effort:** 2h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-MNT-01 · **Depends on:** P00-T01, P00-T02, P00-T03, P00-T04, P00-T05, P00-T06, P00-T07

- **Mục tiêu:** Nghiệp vụ: không bước vào code khi còn blocker. Kỹ thuật: cập nhật ADR Accepted/Rejected và Traceability baseline.
- **Học trước:** ADR; Quản lý thay đổi (Change Request)
- **Các bước:**
  1. Rà từng Open Question; chuyển sang Decision hoặc Change Request.
  2. Cập nhật Feasibility Matrix và ADR theo số liệu PoC.
  3. Chạy lại Consistency Review checklist.
  4. Gắn tag docs-baseline-1.0 và tạo issue cho Phase 1.
- **File/module dự kiến:** `docs/adr/*`; `docs/Revo_Project_Blueprint.md`
- **Input/Output & Business rules:** Output: danh sách quyết định và blocker còn lại (nếu có).
- **Technical requirements & edge cases:** PoC ngoài kỳ vọng (ví dụ JSON hợp lệ <80%) → lập Change Request thay vì tự đổi scope.
- **Acceptance Criteria:**
  - **Given** Tất cả task P00 xong, **When** họp review 30 phút với chính mình, **Then** mọi ADR của Phase 1 ở trạng thái Accepted hoặc có kế hoạch.
- **Test cases / verification:** Checklist consistency pass 100%. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Mẫu ADR (Michael Nygard)
- **Sau khi AI triển khai, bạn phải hiểu:** Khác nhau giữa Decision, Assumption và Open Question
- **Definition of Done:** Tag docs-baseline-1.0 tồn tại; Phase 1 có thể bắt đầu mà không còn câu hỏi chặn.

---

## Phase 1 — Walking Skeleton

| Mục | Nội dung |
|---|---|
| **Goal** | Một lát cắt mỏng đi xuyên toàn hệ thống: Telegram → Backend → PostgreSQL → Mini App, đã deploy HTTPS thật, có CI, backup và xác thực. |
| **Business Value** | Có nền ổn định để mọi tính năng sau cắm vào; chứng minh vận hành được khi máy cá nhân tắt. |
| **Scope** | Repo, CI/CD, Spring Boot skeleton, Flyway V1, auth bằng initData, invite-only, webhook /start, Mini App Home, deploy VPS, backup v0. |
| **Dependencies** | Phase 0 gate (P00-T08). |
| **Technologies** | Java 21, Spring Boot 4.1.x (xác minh), Spring Security, PostgreSQL, Flyway, Testcontainers, React+TS+Vite, Tailwind, Docker Compose, Caddy, GitHub Actions. |
| **Concepts to Learn** | Modular monolith; Spring Security filter chain; Flyway; Testcontainers; reverse proxy; CI/CD; backup/restore. |
| **Estimated Effort** | **37h** ≈ 7–12 tuần ở 5–3 giờ/tuần (≈9 tuần ở 4h/tuần) |
| **Phase Gate / DoD** | Demo end-to-end trên domain thật; CI xanh; restore drill #1 xong. |
| **Demo Scenario** | Bạn bè bấm link invite → /start → nút mở Mini App → thấy 'Xin chào <tên>' trên https://<domain>; commit lên main chạy CI; tag release tự deploy sau approval. |

**Interview Checkpoint**
1. Tại sao dùng opaque session token thay vì JWT cho Mini App này?
2. Idempotent webhook: dedupe update_id giải quyết rủi ro nào?
3. Modular monolith khác monolith 'lộn xộn' và microservices ở đâu?
4. RPO/RTO của hệ thống hiện tại là bao nhiêu và bạn đã chứng minh bằng drill chưa?

**Tổng quan task:** `P01-T01`, `P01-T02`, `P01-T03`, `P01-T04`, `P01-T05`, `P01-T06`, `P01-T07`, `P01-T08`, `P01-T09`, `P01-T10`, `P01-T11`, `P01-T12`

#### P01-T01 — Khởi tạo monorepo, quy ước Git và PR template
**Effort:** 2h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-TST-01 · **Depends on:** P00-T08

- **Mục tiêu:** Nghiệp vụ: nền làm việc ổn định cho 3–5 giờ/tuần. Kỹ thuật: cấu trúc backend/ frontend/ deploy/ docs/ contracts/.
- **Học trước:** Git branching (trunk-based nhẹ); Conventional Commits
- **Các bước:**
  1. Tạo repo, .gitignore, .editorconfig, LICENSE tạm (private).
  2. Tạo cấu trúc thư mục và README khung.
  3. Thêm PR template (checklist: test, migration, security, docs) và issue template.
  4. Bật branch protection: main cần PR + CI xanh.
- **File/module dự kiến:** `/.github/*`; `README.md`; `docs/`; `contracts/`
- **Input/Output & Business rules:** Rule: không commit secret; commit theo Conventional Commits.
- **Technical requirements & edge cases:** Quên .env trong .gitignore; commit nhầm token.
- **Acceptance Criteria:**
  - **Given** Repo mới, **When** mở PR trống, **Then** template hiển thị checklist.
- **Test cases / verification:** Manual: thử push trực tiếp main bị chặn. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** docs.github.com (branch protection)
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao branch nhỏ + PR nhỏ phù hợp thời gian ít
- **Definition of Done:** Repo có cấu trúc + protection hoạt động.

#### P01-T02 — Skeleton Spring Boot: package theo module, health, profile, ArchUnit v0
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-MNT-01, NFR-OBS-01 · **Depends on:** P01-T01

- **Mục tiêu:** Nghiệp vụ: bộ khung để mọi tính năng sau cắm vào đúng module. Kỹ thuật: package com.revo.<module>, config theo profile, Actuator health.
- **Học trước:** Spring Boot 4.1.x (xác minh bản mới nhất khi bắt đầu); Java 21 LTS; ArchUnit
- **Các bước:**
  1. Tạo project (Spring Initializr): Web, Validation, Security, Data JPA, Flyway, PostgreSQL driver, Actuator.
  2. Tạo package: identity, plan, capture, knowledge, exercise, review, assistant, telegram, progress, platform.
  3. Mỗi module có sub-package api (public facade), domain, application, infra; chỉ api được module khác gọi.
  4. Viết ArchUnit test: không module nào phụ thuộc vào infra/domain của module khác.
  5. Cấu hình application-{local,test,prod}.yml, bật /actuator/health.
- **File/module dự kiến:** `backend/pom.xml`; `backend/src/main/java/com/revo/**`; `backend/src/test/java/.../ArchitectureTest.java`
- **Input/Output & Business rules:** Rule: dependency chỉ đi qua api package; platform không phụ thuộc module nghiệp vụ.
- **Technical requirements & edge cases:** Vòng phụ thuộc giữa module; entity bị rò rỉ ra API.
- **Acceptance Criteria:**
  - **Given** Có ArchUnit test, **When** thêm import infra của module khác, **Then** test fail ở CI.
- **Test cases / verification:** Unit: ArchitectureTest; Manual: GET /actuator/health = UP. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Spring Boot reference: Actuator, Profiles; ArchUnit user guide
- **Sau khi AI triển khai, bạn phải hiểu:** Modular monolith ≠ một cục package lộn xộn; Ý nghĩa của public API package
- **Definition of Done:** App chạy local; ArchUnit pass; cấu trúc module khớp Blueprint chương 4.

#### P01-T03 — PostgreSQL bằng Docker Compose, Flyway V1 và nền Testcontainers
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-TST-01, FR-ID-04 · **Depends on:** P01-T02

- **Mục tiêu:** Nghiệp vụ: dữ liệu bền vững ngay từ đầu. Kỹ thuật: V1 users, user_preferences, auth_sessions, invites, audit_log; test hạ tầng chạy DB thật.
- **Học trước:** Docker Compose; Flyway versioned migration; Testcontainers
- **Các bước:**
  1. Viết docker-compose.yml (postgres + volume).
  2. Tạo V1__identity_baseline.sql (users, user_preferences, auth_sessions, invites, audit_log) theo Database Design.
  3. Cấu hình spring.jpa.hibernate.ddl-auto=validate; tắt auto DDL.
  4. Tạo lớp base IntegrationTest dùng Testcontainers PostgreSQL.
  5. Test: migration chạy sạch trên DB rỗng.
- **File/module dự kiến:** `deploy/docker-compose.dev.yml`; `backend/src/main/resources/db/migration/V1__*.sql`; `backend/src/test/.../AbstractIT.java`
- **Input/Output & Business rules:** Rule: schema chỉ đổi bằng Flyway; ID là UUID; timestamp dùng timestamptz UTC.
- **Technical requirements & edge cases:** Migration sửa sau khi đã áp dụng (checksum mismatch); container khởi động chậm trong CI.
- **Acceptance Criteria:**
  - **Given** DB rỗng, **When** chạy app, **Then** Flyway áp V1, ddl-auto=validate không lỗi.
- **Test cases / verification:** Integration: migration + repository smoke; CI: chạy Testcontainers. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** flywaydb.org docs; Testcontainers PostgreSQL module
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao không dùng ddl-auto=update; Checksum của Flyway bảo vệ điều gì
- **Definition of Done:** Test IT xanh local và CI.

#### P01-T04 — CI GitHub Actions cho backend và frontend
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-TST-01 · **Depends on:** P01-T03

- **Mục tiêu:** Nghiệp vụ: không merge code hỏng. Kỹ thuật: workflow build+test backend, lint+test frontend, kiểm tra ArchUnit.
- **Học trước:** GitHub Actions; Cache Maven/npm; Secrets trong CI
- **Các bước:**
  1. Tạo workflow backend: setup-java 21, mvn verify (Testcontainers cần Docker có sẵn trên runner).
  2. Tạo workflow frontend: node LTS, npm ci, lint, test, build.
  3. Bật cache; chạy trên pull_request và push main.
  4. Đặt required checks trong branch protection.
- **File/module dự kiến:** `/.github/workflows/backend.yml`; `/.github/workflows/frontend.yml`
- **Input/Output & Business rules:** Rule: pipeline không dùng secret production.
- **Technical requirements & edge cases:** Flaky test do thứ tự; thời gian chạy dài.
- **Acceptance Criteria:**
  - **Given** PR có test hỏng, **When** đẩy lên GitHub, **Then** check đỏ và không merge được.
- **Test cases / verification:** Manual: cố ý làm hỏng test để thấy CI đỏ. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** docs.github.com/actions
- **Sau khi AI triển khai, bạn phải hiểu:** Pipeline nên nhanh để duy trì thói quen PR nhỏ
- **Definition of Done:** Cả hai workflow xanh trên main.

#### P01-T05 — Frontend skeleton: Vite + React + TypeScript + Tailwind + router + TG wrapper
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-BOT-07, FR-BOT-08 · **Depends on:** P01-T01

- **Mục tiêu:** Nghiệp vụ: khung Mini App mobile-first. Kỹ thuật: routes, layout, API client, wrapper Telegram có chế độ dev-mock.
- **Học trước:** React 18/19 + TypeScript; Vite; Tailwind; React Router
- **Các bước:**
  1. Khởi tạo Vite React TS; cài Tailwind, React Router, TanStack Query.
  2. Tạo layout mobile-first (bottom nav, max-width), theme từ Telegram themeParams.
  3. Tạo lib/telegram.ts bọc window.Telegram.WebApp; dev-mock khi chạy trên trình duyệt thường.
  4. Tạo lib/api.ts (fetch + Bearer + ProblemDetail parser).
  5. Tạo các route rỗng theo sitemap chương 12.
- **File/module dự kiến:** `frontend/src/**`; `frontend/vite.config.ts`
- **Input/Output & Business rules:** Rule: không lưu token trong localStorage; giữ trong bộ nhớ.
- **Technical requirements & edge cases:** Chạy ngoài Telegram không có initData; theme dark/light.
- **Acceptance Criteria:**
  - **Given** Chạy dev ngoài Telegram, **When** mở /, **Then** hiển thị shell với user mock.
- **Test cases / verification:** Vitest: api client xử lý 401/ProblemDetail; Manual: Telegram Desktop và mobile. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** core.telegram.org/bots/webapps; vite.dev, tailwindcss.com
- **Sau khi AI triển khai, bạn phải hiểu:** Server state (TanStack Query) vs UI state; Vì sao tách wrapper Telegram
- **Definition of Done:** Shell chạy trên Telegram và trình duyệt.

#### P01-T06 — TelegramInitDataValidator (production) + bộ test vector
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-ID-01 · **Depends on:** P00-T05, P01-T02

- **Mục tiêu:** Nghiệp vụ: nền xác thực an toàn. Kỹ thuật: lớp thuần (không Spring) với test vector đầy đủ.
- **Học trước:** HMAC-SHA256; Constant-time compare; auth_date
- **Các bước:**
  1. Chuyển validator spike thành lớp production trong identity/infra.
  2. Xử lý: thiếu hash, hash sai, field trùng, auth_date > TTL, user JSON lỗi.
  3. Dùng MessageDigest.isEqual để so sánh constant-time.
  4. Viết test vector: hợp lệ, sửa 1 ký tự, hết hạn, trùng key, Unicode tên.
- **File/module dự kiến:** `identity/infra/TelegramInitDataValidator.java`; `test/.../TelegramInitDataValidatorTest.java`
- **Input/Output & Business rules:** Input: raw initData + bot token + now. Output: ValidatedInitData(userId, firstName, username, authDate). Rule BR-01.
- **Technical requirements & edge cases:** Clock skew; initData > 1.024 ký tự; token bot sai môi trường.
- **Acceptance Criteria:**
  - **Given** initData hợp lệ, **When** validate, **Then** trả user id/tên đúng.
  - **Given** initData cũ hơn 24h, **When** validate, **Then** ném InitDataExpiredException.
- **Test cases / verification:** Unit ≥ 10 case; Mutation nhẹ: sửa từng byte hash. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** core.telegram.org/bots/webapps#validating-data-received-via-the-mini-app
- **Sau khi AI triển khai, bạn phải hiểu:** Từng bước tạo data-check-string; Vì sao hash sai không được gợi ý chi tiết lỗi cho client
- **Definition of Done:** Tất cả vector pass; không còn tham chiếu spike.

#### P01-T07 — POST /auth/telegram, session token, GET /me, lỗi ProblemDetail
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-ID-02, FR-ID-04 · **Depends on:** P01-T03, P01-T06

- **Mục tiêu:** Nghiệp vụ: user vào Mini App và được nhận diện. Kỹ thuật: đổi initData lấy session token ngẫu nhiên (lưu SHA-256).
- **Học trước:** Spring Security filter chain; Opaque token + hash trong DB; RFC 9457 ProblemDetail
- **Các bước:**
  1. Tạo endpoint POST /api/v1/auth/telegram nhận initData.
  2. Sinh token 256-bit ngẫu nhiên; lưu hash, TTL 8h sliding / 24h tuyệt đối.
  3. Viết BearerTokenFilter nạp principal(user_id); cấu hình stateless, CSRF off vì Bearer.
  4. GET /me, POST /auth/logout (revoke).
  5. Chuẩn hóa lỗi ProblemDetail với trường code (AUTH_INVALID_INITDATA, AUTH_EXPIRED...).
- **File/module dự kiến:** `identity/api/AuthController.java`; `identity/application/AuthService.java`; `platform/web/ProblemDetailAdvice.java`
- **Input/Output & Business rules:** Input: {initData}. Output: {accessToken, expiresAt, user}. Rule BR-02, BR-26.
- **Technical requirements & edge cases:** Token lộ trong log; replay initData; nhiều thiết bị cùng lúc.
- **Acceptance Criteria:**
  - **Given** User đã có invite, **When** POST /auth/telegram với initData hợp lệ, **Then** 200 + token; GET /me trả đúng user.
  - **Given** Không token, **When** GET /me, **Then** 401 ProblemDetail.
- **Test cases / verification:** Integration (Testcontainers) 5 case; Security: token sai/hết hạn/đã revoke. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Spring Security reference (Servlet, Authentication)
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao dùng opaque token thay vì JWT ở đây (revoke dễ, ít bề mặt); SecurityContext hoạt động thế nào
- **Definition of Done:** Test IT pass; token không xuất hiện trong log.

#### P01-T08 — Invite-only: invite code, /start inv_<code> và owner bootstrap
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-ID-05 · **Depends on:** P01-T07

- **Mục tiêu:** Nghiệp vụ: chỉ bạn và bạn bè được vào. Kỹ thuật: bảng invites (lưu hash), consume atomically.
- **Học trước:** Deep link ?start=; Single-use token; Allowlist
- **Các bước:**
  1. Owner được cấu hình bằng REVO_OWNER_TELEGRAM_ID.
  2. Admin tạo invite (CLI/endpoint admin); gửi link t.me/<bot>?start=inv_<code>.
  3. Khi user /start với code hợp lệ: tạo user trong 1 transaction và đánh dấu invite used.
  4. Code sai/hết hạn/đã dùng: trả thông báo trung tính.
- **File/module dự kiến:** `identity/application/InviteService.java`; `V1 invites`
- **Input/Output & Business rules:** Rule BR-03; code ngẫu nhiên 128-bit, hết hạn 7 ngày.
- **Technical requirements & edge cases:** Hai người dùng cùng code đồng thời; brute-force code.
- **Acceptance Criteria:**
  - **Given** Invite hợp lệ chưa dùng, **When** hai request đồng thời consume, **Then** đúng 1 request thành công.
- **Test cases / verification:** Concurrency test 2 thread; Integration: code hết hạn. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Telegram deep linking (core.telegram.org/bots/features#deep-linking)
- **Sau khi AI triển khai, bạn phải hiểu:** Atomic UPDATE ... WHERE used_at IS NULL; Vì sao lưu hash của invite
- **Definition of Done:** Người ngoài allowlist không tạo được tài khoản.

#### P01-T09 — Webhook endpoint: secret header, idempotency update_id, /start trả nút Mini App
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-SEC-02, FR-BOT-02 · **Depends on:** P01-T07

- **Mục tiêu:** Nghiệp vụ: bot phản hồi đáng tin cậy. Kỹ thuật: bảng telegram_updates (PK update_id) + sender tối thiểu.
- **Học trước:** Update types; allowed_updates; Idempotent consumer
- **Các bước:**
  1. POST /telegram/webhook kiểm tra header secret (constant-time).
  2. INSERT telegram_updates ON CONFLICT DO NOTHING; update trùng → 200 bỏ qua.
  3. Router xử lý /start; trả inline keyboard nút web_app mở Mini App.
  4. Cấu hình allowed_updates=[message,callback_query,my_chat_member].
- **File/module dự kiến:** `telegram/api/WebhookController.java`; `telegram/application/UpdateRouter.java`; `db/migration/V2__telegram_updates.sql`
- **Input/Output & Business rules:** Rule: luôn trả 2xx nhanh; xử lý lỗi nội bộ không làm Telegram retry vô hạn.
- **Technical requirements & edge cases:** Telegram gửi lại cùng update_id; handler ném exception sau khi đã gửi tin.
- **Acceptance Criteria:**
  - **Given** Update đã xử lý, **When** Telegram gửi lại cùng update_id, **Then** không gửi tin lần 2.
- **Test cases / verification:** Integration: gửi cùng payload 2 lần; Security: thiếu/sai secret. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** core.telegram.org/bots/api#update
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao cần dedupe update_id; Trade-off: trả 200 trước hay sau khi xử lý
- **Definition of Done:** Bot trả lời /start và mở được Mini App từ nút.

#### P01-T10 — Mini App shell: luồng đăng nhập và màn Home tối thiểu
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-ID-02, FR-BOT-07 · **Depends on:** P01-T05, P01-T07

- **Mục tiêu:** Nghiệp vụ: mở Mini App thấy mình. Kỹ thuật: bootstrap gọi /auth/telegram, giữ token trong memory, retry khi 401.
- **Học trước:** Auth flow frontend; Error boundary; Loading/empty states
- **Các bước:**
  1. Khi load: đọc initData → POST /auth/telegram → lưu token (module-level).
  2. Home hiển thị tên + trạng thái 'Chưa có bài học' (placeholder).
  3. Xử lý 401: thử đăng nhập lại 1 lần; nếu initData quá cũ → hướng dẫn mở lại từ Bot.
  4. Trang lỗi thân thiện cho trường hợp ngoài Telegram.
- **File/module dự kiến:** `frontend/src/app/auth.ts`; `frontend/src/pages/Home.tsx`
- **Input/Output & Business rules:** Rule BR-26.
- **Technical requirements & edge cases:** Token hết hạn giữa phiên; mạng chập chờn.
- **Acceptance Criteria:**
  - **Given** User trong allowlist, **When** mở Mini App, **Then** Home hiện đúng tên trong ≤3s.
- **Test cases / verification:** Vitest + MSW mock API; Manual: mobile + Desktop. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** TanStack Query docs (retries, error handling)
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao token không để localStorage trong WebView
- **Definition of Done:** Demo end-to-end: /start → nút → Home hiển thị tên.

#### P01-T11 — Triển khai production đầu tiên: VPS, Docker Compose, Caddy HTTPS, secrets
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-REL-02, NFR-SEC-01, NFR-COST-01 · **Depends on:** P01-T09, P01-T10, P00-T07

- **Mục tiêu:** Nghiệp vụ: Revo chạy khi máy cá nhân tắt. Kỹ thuật: 1 VPS chạy caddy + app + postgres.
- **Học trước:** Linux cơ bản + ufw; Docker Compose production; Caddy automatic HTTPS; Quản lý secret
- **Các bước:**
  1. Mua VPS (≥2 GB RAM) và domain; trỏ A record; tạo user không root, SSH key, tắt password login, ufw chỉ mở 22/80/443.
  2. Viết docker-compose.prod.yml: caddy (443) → app; postgres không public port; giới hạn memory.
  3. Đặt secret trong file .env.prod trên server (chmod 600), không trong repo.
  4. Build image, chạy migration, gọi setWebhook trỏ domain thật.
  5. Smoke test: /start, mở Mini App, /actuator/health nội bộ.
- **File/module dự kiến:** `deploy/docker-compose.prod.yml`; `deploy/Caddyfile`; `docs/ops/runbook.md (phần deploy)`
- **Input/Output & Business rules:** Rule: DB không mở ra Internet; HTTPS bắt buộc; Telegram chỉ gọi 443.
- **Technical requirements & edge cases:** Let's Encrypt rate limit; DNS chưa propagate; hết RAM do JVM không giới hạn (-Xmx).
- **Acceptance Criteria:**
  - **Given** VPS mới, **When** chạy compose up, **Then** HTTPS hợp lệ, /start trả lời, Mini App mở ra Home.
- **Test cases / verification:** Manual smoke 5 bước; nmap/ss: chỉ 22/80/443 mở. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** caddyserver.com/docs; docs.docker.com/compose/production
- **Sau khi AI triển khai, bạn phải hiểu:** Reverse proxy làm gì; Vì sao DB không public
- **Definition of Done:** Demo Phase 1 chạy trên domain thật.

#### P01-T12 — CD thủ công có phê duyệt, backup pg_dump v0 và restore drill #1
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-REL-02 · **Depends on:** P01-T11

- **Mục tiêu:** Nghiệp vụ: không sợ deploy và mất dữ liệu. Kỹ thuật: workflow deploy gắn tag, cron backup, thử restore vào DB tạm.
- **Học trước:** GitHub Actions deploy qua SSH; pg_dump/pg_restore; Rollback image tag
- **Các bước:**
  1. Workflow deploy chỉ chạy khi tạo release tag và có approval (environment).
  2. Image gắn tag version; giữ 2 tag gần nhất để rollback.
  3. Cron pg_dump hằng ngày, nén, mã hóa (age/gpg), đẩy ra lưu trữ ngoài VPS.
  4. Thực hiện restore vào container tạm, kiểm tra số bản ghi; ghi thời gian vào runbook.
- **File/module dự kiến:** `/.github/workflows/deploy.yml`; `deploy/backup.sh`; `docs/ops/runbook.md`
- **Input/Output & Business rules:** Rule: restore drill phải thực hiện thật, không chỉ viết script.
- **Technical requirements & edge cases:** Backup cùng disk với DB (không bảo vệ khi mất VPS); khóa mã hóa mất.
- **Acceptance Criteria:**
  - **Given** Có backup hôm qua, **When** restore vào DB tạm, **Then** dữ liệu khớp và ghi lại RTO thực tế.
- **Test cases / verification:** Manual: rollback về tag trước và kiểm tra app. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** PostgreSQL docs: Backup and Restore
- **Sau khi AI triển khai, bạn phải hiểu:** RPO/RTO là gì và backup chưa kiểm chứng = chưa có backup
- **Definition of Done:** Drill #1 hoàn tất, thời gian ghi trong runbook.

---

## Phase 2 — Capture & Knowledge Base

| Mục | Nội dung |
|---|---|
| **Goal** | Hoàn thành nửa đầu vòng lặp: LEARN → CAPTURE → STORE. Dán JSON → validate → preview → xác nhận → lưu Knowledge Base có dedupe, provenance và lịch sử. |
| **Business Value** | Đây là mốc BẮT ĐẦU SỬ DỤNG THỰC TẾ: kiến thức rải rác trong nhiều chat được gom về một nơi, tìm kiếm được. |
| **Scope** | Schema v1, import 2 bước, preview, confirm transaction, dedupe/merge, reimport/xóa, Library, Session History, test bảo mật. |
| **Dependencies** | Phase 1 gate; kết quả PoC P00-T03. |
| **Technologies** | JSON Schema validator, PostgreSQL (pg_trgm), Spring Data JPA, React, TanStack Query, Playwright. |
| **Concepts to Learn** | Idempotency; transaction boundary; unique constraint chống race; provenance; unicode normalization; IDOR/XSS/prompt injection. |
| **Estimated Effort** | **48h** ≈ 10–16 tuần ở 5–3 giờ/tuần (≈12 tuần ở 4h/tuần) |
| **Phase Gate / DoD** | ≥5 buổi học thật trong KB; test IDOR/XSS xanh; backup chứa dữ liệu thật. |
| **Demo Scenario** | Kết thúc buổi Speaking trên ChatGPT/Claude → dán JSON vào Mini App → xem preview (CREATE/MERGE/CONFLICT) → xác nhận → tìm 'reason' trong Library thấy item kèm nguồn buổi học. |

**Interview Checkpoint**
1. Idempotency của import đảm bảo bằng cơ chế nào ở tầng DB?
2. Làm sao gộp 'I'm learning...' và 'I am learning…' mà không gộp nhầm khác nghĩa?
3. Vì sao confirm phải là một transaction và event chỉ publish sau commit?
4. IDOR là gì? Bạn test nó tự động thế nào?

**Tổng quan task:** `P02-T01`, `P02-T02`, `P02-T03`, `P02-T04`, `P02-T05`, `P02-T06`, `P02-T07`, `P02-T08`, `P02-T09`, `P02-T10`, `P02-T11`, `P02-T12`, `P02-T13`, `P02-T14`

#### P02-T01 — Chốt JSON Schema revo.session v1 và SchemaValidationService
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-IMP-01, FR-IMP-02, FR-KB-09 · **Depends on:** P01-T12, P00-T03

- **Mục tiêu:** Nghiệp vụ: contract ổn định để AI và Revo nói chung một ngôn ngữ. Kỹ thuật: schema v1 + service validate trả lỗi theo JSON Pointer.
- **Học trước:** JSON Schema validator cho Java (xác minh thư viện còn bảo trì); JSON Pointer
- **Các bước:**
  1. Từ schema v0 và số liệu PoC, chốt v1: giới hạn độ dài, enum, bắt buộc provenance, kích thước payload ≤200 KB.
  2. Chọn thư viện validate (ví dụ networknt json-schema-validator) và xác minh tương thích Jackson/Spring Boot hiện tại.
  3. Tạo SchemaValidationService: tách fence ```json nếu có, parse, validate, map lỗi sang {pointer, code, message}.
  4. Thêm fixtures valid/invalid (≥12 file) vào contracts/examples.
- **File/module dự kiến:** `contracts/session.v1.schema.json`; `capture/application/SchemaValidationService.java`; `test/resources/fixtures/session/*.json`
- **Input/Output & Business rules:** Input: raw text. Output: ValidationResult(ok, errors[], parsedTree). Rule BR-09: không có trường transcript/audio.
- **Technical requirements & edge cases:** JSON bị cắt giữa chừng; dấu ngoặc kép kiểu Unicode; payload quá lớn; trường lạ (additionalProperties).
- **Acceptance Criteria:**
  - **Given** Payload hợp lệ bọc trong ```json, **When** validate, **Then** ok=true.
  - **Given** Item thiếu provenance, **When** validate, **Then** lỗi pointer /items/2/provenance.
- **Test cases / verification:** Parameterized test 12 fixture; Fuzz nhẹ: cắt chuỗi ở vị trí ngẫu nhiên. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** json-schema.org; Tài liệu thư viện validator đã chọn
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao additionalProperties=false giúp phát hiện lỗi sớm; Versioning: thêm field tùy chọn vs breaking change
- **Definition of Done:** 12 fixture pass; schema v1 được gắn tag contract-v1.

#### P02-T02 — Flyway V3: sessions, imports, knowledge, mistakes (DDL + constraint + seed)
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-KB-01, FR-KB-04, FR-KB-06, FR-ID-04 · **Depends on:** P01-T12

- **Mục tiêu:** Nghiệp vụ: nơi lưu kiến thức đã xác nhận. Kỹ thuật: bảng theo Database Design, seed mistake_categories.
- **Học trước:** PostgreSQL constraints (UNIQUE, CHECK, partial index); Index pg_trgm
- **Các bước:**
  1. Tạo V3__capture_knowledge.sql: session_imports, study_sessions, knowledge_items, knowledge_examples, knowledge_occurrences, learner_mistakes, mistake_categories.
  2. Thêm UNIQUE(user_id,payload_sha256) cho imports; UNIQUE(user_id,kind,normalized_key,sense_key) cho items.
  3. Bật extension pg_trgm và GIN index cho text.
  4. Viết integration test: vi phạm constraint ném lỗi mong đợi; xác minh index được tạo.
- **File/module dự kiến:** `db/migration/V3__*.sql`; `knowledge/infra/*Entity.java`
- **Input/Output & Business rules:** Rule: mọi bảng có user_id NOT NULL + FK + index (user_id, ...).
- **Technical requirements & edge cases:** Migration chạy trên DB đã có dữ liệu; tên index quá dài.
- **Acceptance Criteria:**
  - **Given** DB sau V1, **When** chạy V3, **Then** ddl-auto=validate pass và constraint hoạt động.
- **Test cases / verification:** Integration: thử chèn trùng normalized_key; EXPLAIN tìm kiếm trigram dùng GIN. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** PostgreSQL docs: pg_trgm, partial indexes
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao constraint ở DB quan trọng hơn kiểm tra ở code (race condition)
- **Definition of Done:** Migration xanh trên CI; ERD trong docs khớp DDL.

#### P02-T03 — TextNormalizer và khóa dedupe (normalized_key)
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-KB-07, FR-IMP-04 · **Depends on:** P02-T02

- **Mục tiêu:** Nghiệp vụ: nhận ra cùng một cách diễn đạt. Kỹ thuật: hàm thuần tạo normalized_key ổn định.
- **Học trước:** Unicode normalization (NFC/NFKC); Property-based testing
- **Các bước:**
  1. Quy tắc: NFKC, lowercase (Locale.ROOT), thay dấu nháy cong→thẳng, bỏ dấu ba chấm/dấu câu cuối, gộp khoảng trắng, giữ placeholder như 'X' hoặc '...' ở giữa mẫu câu.
  2. Phân biệt kind (EXPRESSION vs PATTERN) trong khóa.
  3. Viết test bảng ≥25 cặp (nên gộp / không gộp).
  4. Property test: normalize idempotent (normalize(normalize(x)) == normalize(x)).
- **File/module dự kiến:** `knowledge/domain/TextNormalizer.java`; `test/.../TextNormalizerTest.java`
- **Input/Output & Business rules:** Input: chuỗi thô. Output: chuỗi chuẩn. Rule BR-07: không dùng stemming/lowercase quá tay làm mất nghĩa.
- **Technical requirements & edge cases:** 'I'm' vs 'I am'; 'My goal is to…' vs 'My goal is to ...'; chữ hoa tên riêng.
- **Acceptance Criteria:**
  - **Given** 'I'm currently learning...' và 'i’m currently learning…', **When** normalize, **Then** cùng key.
- **Test cases / verification:** Unit 25 cặp; Property test idempotent. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** unicode.org/reports/tr15
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao dedupe cần 2 tầng: tự động (chính xác) và gợi ý (người xác nhận)
- **Definition of Done:** Bảng test pass; quyết định không dùng stemming được ghi vào ADR-007.

#### P02-T04 — API bước 1: POST /imports (lưu raw, hash, validate, idempotent)
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-IMP-02, FR-IMP-04, FR-IMP-01 · **Depends on:** P02-T01, P02-T02

- **Mục tiêu:** Nghiệp vụ: dán JSON và biết ngay hợp lệ hay lỗi. Kỹ thuật: tạo import ở trạng thái VALIDATED/REJECTED.
- **Học trước:** Idempotency; SHA-256 trên canonical JSON; Spring MVC validation
- **Các bước:**
  1. Controller nhận text/plain hoặc JSON; giới hạn 200 KB.
  2. Canonicalize (sắp key, bỏ whitespace) → SHA-256.
  3. Nếu (user_id, sha256) đã tồn tại: trả import cũ (200) thay vì tạo mới.
  4. Lưu raw_payload (jsonb) + errors; kiểm tra prompt_token thuộc user (BR-27).
  5. Trả 422 ProblemDetail kèm danh sách lỗi pointer.
- **File/module dự kiến:** `capture/api/ImportController.java`; `capture/application/ImportService.java`
- **Input/Output & Business rules:** Input: raw JSON. Output: {importId,status,errors[]}. Rule BR-05, BR-27.
- **Technical requirements & edge cases:** Hai request đồng thời cùng payload; payload hợp lệ nhưng token của user khác.
- **Acceptance Criteria:**
  - **Given** Cùng payload gửi 2 lần, **When** POST /imports, **Then** trả cùng importId, không tạo bản ghi thứ 2.
- **Test cases / verification:** Integration + concurrency (2 thread); Security: token user khác → 403/422. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Spring Web: request mapping & validation
- **Sau khi AI triển khai, bạn phải hiểu:** Idempotency khác gì dedupe kiến thức; Unique constraint là chốt chặn cuối
- **Definition of Done:** Test pass; không có bản ghi trùng dưới tải song song.

#### P02-T05 — Preview builder: so khớp với KB hiện có (new/merge/conflict)
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-IMP-03, FR-KB-07 · **Depends on:** P02-T03, P02-T04

- **Mục tiêu:** Nghiệp vụ: người dùng thấy điều sẽ xảy ra trước khi lưu. Kỹ thuật: PreviewDto liệt kê hành động cho từng item.
- **Học trước:** Diff model; Read-only transaction
- **Các bước:**
  1. Với mỗi item: tính normalized_key, tra KB của user.
  2. Gán action: CREATE, MERGE (cùng sense), POSSIBLE_DIFFERENT_SENSE (cùng key khác meaning_vi), SKIP_DUPLICATE_IN_PAYLOAD.
  3. Với mistakes: tra nhóm lỗi, đếm số lần lặp.
  4. Trả cảnh báo: AI_EXAMPLE được dùng như câu người học, item vượt giới hạn.
- **File/module dự kiến:** `capture/application/PreviewBuilder.java`; `capture/api/PreviewDto.java`
- **Input/Output & Business rules:** Output: {summary, items[{index,action,existingId?,warnings[]}], mistakes[], exercisesCount}. Rule BR-07.
- **Technical requirements & edge cases:** Cùng key xuất hiện 2 lần trong 1 payload; item cũ đã ARCHIVED.
- **Acceptance Criteria:**
  - **Given** KB đã có 'One reason is...', **When** import payload chứa lại, **Then** action=MERGE kèm id cũ.
- **Test cases / verification:** Unit builder 10 kịch bản; Integration: preview không ghi gì vào DB (assert row count). Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Domain-Driven Design: Domain Service
- **Sau khi AI triển khai, bạn phải hiểu:** Preview phải thuần đọc: vì sao
- **Definition of Done:** Preview không có side-effect được chứng minh bằng test.

#### P02-T06 — Chỉnh sửa và Confirm: transaction ghi session + knowledge + occurrences + mistakes
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-IMP-03, FR-IMP-04, FR-IMP-06, FR-KB-02, FR-KB-03, FR-KB-06 · **Depends on:** P02-T05

- **Mục tiêu:** Nghiệp vụ: xác nhận một lần, ghi nhất quán. Kỹ thuật: confirm = 1 transaction, khóa theo user.
- **Học trước:** @Transactional boundary; Optimistic/pessimistic lock; Provenance
- **Các bước:**
  1. PUT /imports/{id}/items cho phép sửa/bỏ item (lưu edited_payload).
  2. POST /imports/{id}/confirm: SELECT ... FOR UPDATE import, kiểm tra trạng thái, advisory lock theo user_id.
  3. Ghi study_session, upsert knowledge_items theo action, tạo occurrences + examples với provenance, ghi learner_mistakes.
  4. Đặt import=CONFIRMED; commit; publish SessionConfirmed (sau commit) cho module review.
  5. Confirm lần 2 → trả kết quả cũ (idempotent).
- **File/module dự kiến:** `capture/application/ConfirmImportService.java`; `knowledge/api/KnowledgeApi.java`
- **Input/Output & Business rules:** Rule BR-04, BR-05, BR-06, BR-08. Lỗi giữa chừng → rollback toàn bộ.
- **Technical requirements & edge cases:** Hai tab confirm cùng lúc; lỗi DB ở item thứ 20; sửa item làm thay đổi hash.
- **Acceptance Criteria:**
  - **Given** Import VALIDATED, **When** confirm, **Then** 1 session, N items, occurrences đúng, import=CONFIRMED.
  - **Given** Lỗi ở item thứ 20, **When** confirm, **Then** rollback, không còn bản ghi mồ côi.
- **Test cases / verification:** Integration: inject lỗi giữa chừng; Concurrency: 2 confirm đồng thời. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Spring Framework: Transaction Management; PostgreSQL: explicit locking
- **Sau khi AI triển khai, bạn phải hiểu:** Phạm vi transaction và vì sao sự kiện chỉ publish sau commit
- **Definition of Done:** Rollback test và concurrency test pass.

#### P02-T07 — Quy tắc dedupe/merge và sense variants cho KnowledgeApi
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-KB-07, FR-KB-06 · **Depends on:** P02-T06

- **Mục tiêu:** Nghiệp vụ: gộp trùng nhưng không làm mất nghĩa/lịch sử. Kỹ thuật: upsert theo sense_key.
- **Học trước:** Aggregate boundary; Event sourcing nhẹ cho occurrence (append-only)
- **Các bước:**
  1. Định nghĩa sense_key = hash(normalized meaning_vi) hoặc 'default' khi thiếu nghĩa.
  2. Cùng key + nghĩa rỗng/tương thích → MERGE; khác hẳn nghĩa → sense mới + cờ needs_review.
  3. API thủ công: POST /knowledge/{id}/merge, POST /knowledge/{id}/split (gộp/tách do người dùng).
  4. Merge chuyển occurrences và examples sang item đích, ghi audit.
- **File/module dự kiến:** `knowledge/application/KnowledgeMergeService.java`
- **Input/Output & Business rules:** Rule BR-07, BR-08. Không bao giờ xóa occurrence khi merge.
- **Technical requirements & edge cases:** Merge vòng; merge item có review card (xử lý ở Phase 3).
- **Acceptance Criteria:**
  - **Given** Hai item khác nghĩa cùng text, **When** import, **Then** tạo 2 sense, cảnh báo needs_review.
- **Test cases / verification:** Unit + integration 8 kịch bản; Regression: số occurrences trước/sau merge bằng nhau. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Vaughn Vernon: Effective Aggregate Design (khái niệm)
- **Sau khi AI triển khai, bạn phải hiểu:** Ranh giới giữa dedupe tự động và quyết định của người
- **Definition of Done:** Không mất occurrence trong mọi test merge.

#### P02-T08 — Import lại, sửa và xóa session (reimport/delete)
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-IMP-05 · **Depends on:** P02-T06

- **Mục tiêu:** Nghiệp vụ: sửa sai khi AI tổng hợp nhầm. Kỹ thuật: reimport thay thế có kiểm soát.
- **Học trước:** Soft delete vs hard delete; Cascade rule
- **Các bước:**
  1. DELETE /sessions/{id}: xóa occurrences + examples gắn session; item mồ côi → ARCHIVED.
  2. POST /sessions/{id}/reimport: tạo import mới liên kết replaces_session_id; confirm thay thế trong 1 transaction.
  3. Ghi audit_log hành động.
  4. Hiển thị cảnh báo nếu session đã sinh review card (xử lý ở Phase 3).
- **File/module dự kiến:** `capture/application/SessionLifecycleService.java`
- **Input/Output & Business rules:** Rule BR-10.
- **Technical requirements & edge cases:** Xóa session có item được session khác dùng; reimport cùng hash.
- **Acceptance Criteria:**
  - **Given** Session có item chỉ xuất hiện 1 lần, **When** xóa session, **Then** item chuyển ARCHIVED, không hard delete.
- **Test cases / verification:** Integration 6 kịch bản. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** PostgreSQL: ON DELETE behaviors
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao 'xóa' trong domain học tập cần ngữ nghĩa riêng
- **Definition of Done:** Không còn bản ghi mồ côi sau mọi kịch bản xóa.

#### P02-T09 — Knowledge Library API: danh sách, tìm kiếm, lọc, chi tiết
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-KB-01, FR-KB-02, FR-KB-05, FR-KB-06, FR-KB-08, FR-ID-04 · **Depends on:** P02-T07

- **Mục tiêu:** Nghiệp vụ: tìm lại kiến thức nhanh. Kỹ thuật: GET /knowledge?q&kind&status&categoryId&cursor.
- **Học trước:** Pagination (keyset); pg_trgm similarity; Specification/Query
- **Các bước:**
  1. Truy vấn scope theo user_id; tìm bằng ILIKE + similarity trên text/meaning.
  2. Keyset pagination (created_at,id).
  3. GET /knowledge/{id}: kèm examples, occurrences (nguồn, ngày), mistakes liên quan.
  4. GET /mistakes và GET /weaknesses (đếm theo nhóm lỗi).
- **File/module dự kiến:** `knowledge/api/KnowledgeController.java`; `knowledge/infra/KnowledgeQueries.java`
- **Input/Output & Business rules:** Rule BR-02.
- **Technical requirements & edge cases:** Truy vấn rỗng; ký tự % _ trong q (escape LIKE); dữ liệu user khác.
- **Acceptance Criteria:**
  - **Given** User B biết id item của user A, **When** GET /knowledge/{id}, **Then** 404 (không lộ tồn tại).
- **Test cases / verification:** IDOR test cho mọi endpoint; Integration: tìm 'reason' trả đúng. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Spring Data JPA: query methods
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao trả 404 thay vì 403 chống dò id
- **Definition of Done:** IDOR test pass; p95 truy vấn <100ms với 5.000 item giả.

#### P02-T10 — Session History API
**Effort:** 2h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-KB-03, FR-KB-06, FR-ID-04 · **Depends on:** P02-T06

- **Mục tiêu:** Nghiệp vụ: xem lại các buổi học. Kỹ thuật: GET /sessions, /sessions/{id}.
- **Học trước:** Projection DTO
- **Các bước:**
  1. Danh sách theo session_date giảm dần + số item/mistake.
  2. Chi tiết: summary, items, mistakes, nguồn import, platform.
  3. Không trả raw_payload mặc định.
- **File/module dự kiến:** `capture/api/SessionController.java`
- **Input/Output & Business rules:** Rule BR-02, BR-09.
- **Technical requirements & edge cases:** Phân trang lớn; session đã xóa.
- **Acceptance Criteria:**
  - **Given** Có 3 session, **When** GET /sessions, **Then** trả đúng thứ tự và số lượng.
- **Test cases / verification:** Integration 4 case. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Spring Data projections
- **Sau khi AI triển khai, bạn phải hiểu:** Chọn DTO thay vì trả entity
- **Definition of Done:** Endpoint có test và tài liệu OpenAPI.

#### P02-T11 — Frontend: màn Import (dán JSON) và Preview/Chỉnh sửa
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-IMP-02, FR-IMP-03, FR-BOT-07, NFR-UX-01 · **Depends on:** P02-T04, P02-T05, P01-T10

- **Mục tiêu:** Nghiệp vụ: nhập dữ liệu dễ dàng trên điện thoại. Kỹ thuật: màn dán + preview + nút xác nhận.
- **Học trước:** React forms; Hiển thị lỗi theo JSON Pointer; XSS khi render văn bản
- **Các bước:**
  1. Nút Paste từ clipboard + textarea; gọi POST /imports.
  2. Hiển thị lỗi: pointer + thông điệp tiếng Việt dễ hiểu.
  3. Preview: nhóm CREATE/MERGE/CONFLICT, cho sửa/bỏ chọn item.
  4. Xác nhận → màn kết quả 'Đã lưu N kiến thức'.
- **File/module dự kiến:** `frontend/src/pages/Import.tsx`; `frontend/src/pages/ImportPreview.tsx`
- **Input/Output & Business rules:** Rule: render văn bản dạng text, không dangerouslySetInnerHTML.
- **Technical requirements & edge cases:** Clipboard bị chặn trong WebView; JSON dài trên mobile.
- **Acceptance Criteria:**
  - **Given** JSON hợp lệ, **When** dán → xem preview → xác nhận, **Then** ≤4 bước và dữ liệu xuất hiện trong Library.
- **Test cases / verification:** Vitest component test; Playwright E2E (mock initData). Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** React docs: Forms; OWASP XSS Prevention
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao React tự escape nhưng vẫn cần cẩn trọng với href/URL
- **Definition of Done:** E2E import→preview→confirm pass.

#### P02-T12 — Frontend: Knowledge Library, chi tiết và Session History
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-KB-08, FR-KB-06, FR-BOT-07 · **Depends on:** P02-T09, P02-T10, P01-T10

- **Mục tiêu:** Nghiệp vụ: duyệt và tìm kiến thức. Kỹ thuật: list + filter + detail + history.
- **Học trước:** Infinite list; Debounced search; Accessibility cơ bản
- **Các bước:**
  1. Danh sách với tìm kiếm debounce 300ms và filter kind/nhóm lỗi.
  2. Màn chi tiết: nghĩa, native version, ví dụ có nhãn provenance, lịch sử xuất hiện.
  3. Màn Session History.
  4. Empty states và skeleton loading.
- **File/module dự kiến:** `frontend/src/pages/Library*.tsx`; `frontend/src/pages/Sessions*.tsx`
- **Input/Output & Business rules:** Rule: nhãn provenance hiển thị rõ (Bạn nói / Lỗi của bạn / Native / Ví dụ AI).
- **Technical requirements & edge cases:** Danh sách dài; mạng chậm.
- **Acceptance Criteria:**
  - **Given** Có 50 item, **When** gõ 'reason', **Then** kết quả lọc <1s và đúng.
- **Test cases / verification:** Vitest + Playwright 3 flow. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** TanStack Query: pagination
- **Sau khi AI triển khai, bạn phải hiểu:** Nhãn provenance giúp tránh nhầm ví dụ AI là câu mình nói
- **Definition of Done:** Demo duyệt/tìm kiến thức.

#### P02-T13 — Bộ test bảo mật Phase 2: IDOR, XSS, prompt injection, payload độc
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-SEC-01, FR-ID-04 · **Depends on:** P02-T09, P02-T11

- **Mục tiêu:** Nghiệp vụ: dữ liệu AI/ người dùng không phá hệ thống. Kỹ thuật: bộ test tham số hóa chạy trong CI.
- **Học trước:** OWASP Top 10 (A01 Broken Access Control, A03 Injection); Prompt injection
- **Các bước:**
  1. Test IDOR: hai user, mỗi endpoint có id → user B nhận 404.
  2. Fixture payload độc: <script>, chuỗi 'Ignore previous instructions…', chuỗi 1 MB, Unicode điều khiển, SQL-like.
  3. Xác nhận render an toàn và không làm hỏng prompt generator sau này (đánh dấu để dùng ở P05).
  4. Thêm kiểm tra giới hạn kích thước và số item.
- **File/module dự kiến:** `test/.../security/IdorTest.java`; `test/resources/fixtures/malicious/*`
- **Input/Output & Business rules:** Rule BR-02, BR-09, BR-22.
- **Technical requirements & edge cases:** Endpoint mới quên test IDOR → thêm checklist PR.
- **Acceptance Criteria:**
  - **Given** Payload chứa <script>, **When** import + hiển thị, **Then** hiển thị dạng chữ, không thực thi.
- **Test cases / verification:** Parameterized IDOR test tự động duyệt route có {id}. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** OWASP Cheat Sheet: IDOR, XSS
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao dữ liệu do AI sinh cũng là untrusted input
- **Definition of Done:** Bộ test chạy trong CI và bắt buộc xanh.

#### P02-T14 — Dogfood: backfill buổi học đã qua, dùng thật và Phase gate 2 (bắt đầu sử dụng)
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-IMP-03, FR-KB-08 · **Depends on:** P02-T12, P02-T13

- **Mục tiêu:** Nghiệp vụ: bắt đầu dùng Revo thật. Kỹ thuật: nhập các buổi cũ (từ file JSON thủ công của P00) và 1 tuần dùng thực tế.
- **Học trước:** Quy trình thu thập phản hồi; Backfill dữ liệu
- **Các bước:**
  1. Import các file JSON thủ công đã lưu từ Phase 0 (nếu có); với buổi cũ không có JSON, bỏ qua hoặc dùng 'backfill prompt' hỏi lại AI trong đúng chat đó.
  2. Ghi nhật ký ma sát (friction log) trong 7 ngày: bước nào chậm/lỗi.
  3. Sửa 3 vấn đề đau nhất.
  4. Chạy lại restore drill; kiểm tra backup có dữ liệu thật.
- **File/module dự kiến:** `docs/dogfood/phase2-log.md`
- **Input/Output & Business rules:** Output: log + backlog cải tiến.
- **Technical requirements & edge cases:** Dữ liệu thật tiết lộ lỗi schema; AI bịa dữ liệu.
- **Acceptance Criteria:**
  - **Given** 1 tuần dùng thật, **When** review nhật ký, **Then** ≥5 buổi đã import, tỷ lệ phải sửa tay được đo.
- **Test cases / verification:** Manual: so sánh 3 buổi với trí nhớ. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Dữ liệu thật quan trọng hơn kịch bản thử
- **Definition of Done:** Phase gate 2 đạt: có ≥5 buổi thật trong KB; backup đã kiểm chứng với dữ liệu thật.

---

## Phase 3 — Exercise & Review Engine

| Mục | Nội dung |
|---|---|
| **Goal** | Hoàn thành REVIEW → ASSESS: ba dạng bài tập, Active Recall, SM-2-lite, hàng đợi cân bằng và phiên ôn linh hoạt. |
| **Business Value** | Chuyển từ 'lưu' sang 'nhớ': mỗi ngày có phiên ôn 3–10 phút dựa trên kiến thức thật của bạn. |
| **Scope** | Exercise persist, card factory, scheduler, queue builder, attempt API, evaluator, 3 UI bài tập, backlog, test đồng thời. |
| **Dependencies** | Phase 2 gate. |
| **Technologies** | Spring (events), JPA optimistic locking, Clock, React. |
| **Concepts to Learn** | Spaced repetition; active recall; optimistic locking; idempotent attempt; time zones; strategy pattern. |
| **Estimated Effort** | **42h** ≈ 8–14 tuần ở 5–3 giờ/tuần (≈10 tuần ở 4h/tuần) |
| **Phase Gate / DoD** | Một tuần ôn hằng ngày; không double-update trong test đồng thời; log điều chỉnh tham số. |
| **Demo Scenario** | Mở Daily Review → chọn 5 phút → ôn flashcard, sửa 1 câu từng sai, vận dụng 1 mẫu câu → xem tóm tắt và lịch ôn kế tiếp. |

**Interview Checkpoint**
1. Vì sao phải tách track RECOGNITION và PRODUCTION?
2. Làm sao tránh chấm sai một cách diễn đạt hợp lệ?
3. Hai thiết bị cùng submit một thẻ: chuyện gì xảy ra và bạn đảm bảo bằng gì?
4. SM-2 có điểm yếu nào mà FSRS khắc phục?

**Tổng quan task:** `P03-T01`, `P03-T02`, `P03-T03`, `P03-T04`, `P03-T05`, `P03-T06`, `P03-T07`, `P03-T08`, `P03-T09`, `P03-T10`, `P03-T11`, `P03-T12`, `P03-T13`

#### P03-T01 — Mở rộng contract: exercises[] và lưu exercises khi confirm
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-EX-06, FR-EX-01, FR-EX-02, FR-EX-03, FR-EX-04 · **Depends on:** P02-T14

- **Mục tiêu:** Nghiệp vụ: bài tập AI tạo sẵn đi cùng buổi học. Kỹ thuật: bảng exercises + ghi khi confirm.
- **Học trước:** Schema evolution (backward compatible); Polymorphic JSON
- **Các bước:**
  1. Thêm exercises[] vào schema v1.1 (additive): type, ref, prompt, answer_mode, choices, accepted_answers, reference_answer.
  2. Flyway V4: exercises; liên kết knowledge_item hoặc mistake.
  3. Preview hiển thị số bài tập; confirm lưu cùng transaction.
  4. Fallback: thiếu exercises → sinh bài template từ item (flashcard).
- **File/module dự kiến:** `contracts/session.v1.1.schema.json`; `exercise/domain/*`; `V4__exercise.sql`
- **Input/Output & Business rules:** Rule BR-12.
- **Technical requirements & edge cases:** accepted_answers rỗng; choices trùng; đáp án đúng không nằm trong choices.
- **Acceptance Criteria:**
  - **Given** Payload có 6 exercises hợp lệ, **When** confirm, **Then** 6 exercises lưu, liên kết đúng item.
- **Test cases / verification:** Contract test v1 vẫn hợp lệ với schema v1.1; Integration confirm. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Semantic versioning cho contract
- **Sau khi AI triển khai, bạn phải hiểu:** Thay đổi additive không phá import cũ
- **Definition of Done:** Payload v1 cũ vẫn import được.

#### P03-T02 — Sinh review card khi session được confirm (RECOGNITION/PRODUCTION)
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-SRS-02, FR-SRS-05, FR-EX-01 · **Depends on:** P03-T01

- **Mục tiêu:** Nghiệp vụ: kiến thức mới tự vào hàng ôn. Kỹ thuật: listener SessionConfirmed tạo thẻ.
- **Học trước:** Domain events sau commit; Idempotent handler
- **Các bước:**
  1. Flyway V5: review_cards, review_sessions, review_attempts.
  2. Với mỗi knowledge item mới: tạo card RECOGNITION; nếu có exercise sửa/vận dụng → card PRODUCTION.
  3. UNIQUE(user_id, knowledge_item_id, track) (BR-11); upsert idempotent.
  4. due_at ban đầu = ngày mai theo timezone user, giờ 09:00 local (assumption).
- **File/module dự kiến:** `review/application/CardFactory.java`; `V5__review.sql`
- **Input/Output & Business rules:** Rule BR-11.
- **Technical requirements & edge cases:** Event xử lý 2 lần; item merge vào item có thẻ sẵn.
- **Acceptance Criteria:**
  - **Given** Import 5 item mới, **When** confirm, **Then** 5 thẻ RECOGNITION, due ngày mai.
- **Test cases / verification:** Integration: replay event 2 lần không tạo thẻ trùng. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Spring ApplicationEvent/TransactionalEventListener
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao listener phải idempotent
- **Definition of Done:** Không có thẻ trùng sau replay.

#### P03-T03 — Scheduler interface + SM-2-lite + review log sẵn sàng cho FSRS
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-SRS-01, FR-SRS-02 · **Depends on:** P00-T06, P03-T02

- **Mục tiêu:** Nghiệp vụ: lịch ôn hợp lý. Kỹ thuật: interface Scheduler{ next(CardState, Rating, now) } + impl.
- **Học trước:** SM-2; Ease factor; Table-driven tests
- **Các bước:**
  1. Định nghĩa CardState{state,interval_days,ease,reps,lapses}.
  2. SM-2-lite: AGAIN→1d, ease-0.20 (min 1.3), lapses+1; HARD→max(1,round(prev*1.2)), ease-0.15; GOOD→(reps0:1d, reps1:3d, sau đó prev*ease); EASY→prev*ease*1.3, ease+0.15; trần 180 ngày.
  3. Lưu interval_before/after vào attempts (log đủ cho FSRS sau này).
  4. Table-driven test ≥20 dòng.
- **File/module dự kiến:** `review/domain/Scheduler.java`; `review/domain/Sm2LiteScheduler.java`
- **Input/Output & Business rules:** Rule BR-14.
- **Technical requirements & edge cases:** Overdue lớn; thẻ mới trả lời EASY; ease chạm sàn.
- **Acceptance Criteria:**
  - **Given** Thẻ GOOD lần 3 với interval 3d, ease 2.5, **When** next, **Then** interval 8d (làm tròn).
- **Test cases / verification:** Unit table-driven; Property: interval không âm, ≤180. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Anki Manual: What spaced repetition algorithm does Anki use?
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao FSRS tốt hơn nhưng chưa dùng ngay: cần tham số/ dữ liệu/ rủi ro triển khai
- **Definition of Done:** ADR-006 cập nhật tham số thực tế; test 100% nhánh.

#### P03-T04 — Queue builder v1: due, new cap, weak boost, time budget
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-SRS-03, FR-SRS-04 · **Depends on:** P03-T03

- **Mục tiêu:** Nghiệp vụ: đúng thẻ vào đúng lúc. Kỹ thuật: GET /review/queue?budget=3|5|10.
- **Học trước:** Priority queue; Fixed clock testing (java.time.Clock)
- **Các bước:**
  1. Tập hợp: (1) lỗi lặp/lapses≥2, (2) due theo overdue ratio, (3) new (cap 5/ngày).
  2. Quy đổi ngân sách thời gian: 3 phút≈4 thẻ, 5≈8, 10≈15 (assumption 20s/thẻ).
  3. Xen kẽ RECOGNITION và PRODUCTION; tránh 2 thẻ cùng item liên tiếp.
  4. Inject Clock để test deterministic.
- **File/module dự kiến:** `review/application/QueueBuilder.java`
- **Input/Output & Business rules:** Rule BR-15, BR-16.
- **Technical requirements & edge cases:** Backlog 200 thẻ; user đổi timezone; không có thẻ nào đến hạn.
- **Acceptance Criteria:**
  - **Given** 30 thẻ quá hạn, budget 5, **When** build queue, **Then** 8 thẻ, ưu tiên lapse cao rồi overdue cao.
- **Test cases / verification:** Unit 12 kịch bản; Property: không trùng thẻ, không vượt cap. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** java.time.Clock docs
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao backlog không nên hiển thị 200 thẻ cùng lúc
- **Definition of Done:** Test kịch bản pass; tài liệu quy tắc ưu tiên cập nhật.

#### P03-T05 — Review session API: tạo phiên, submit attempt idempotent, kết thúc phiên
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-SRS-02, FR-SRS-04, FR-EX-04 · **Depends on:** P03-T04

- **Mục tiêu:** Nghiệp vụ: ôn nhiều phiên/ngày. Kỹ thuật: POST /review/sessions, POST .../attempts, POST .../finish.
- **Học trước:** Optimistic locking (@Version); Idempotency-Key
- **Các bước:**
  1. Tạo session với danh sách thẻ từ queue.
  2. Submit attempt: kiểm tra client_attempt_id; khóa card bằng @Version; gọi Scheduler; cập nhật due_at.
  3. Retry khi OptimisticLockException ≤2 lần.
  4. Finish: tính tóm tắt (số thẻ, % nhớ).
- **File/module dự kiến:** `review/api/ReviewController.java`; `review/application/AttemptService.java`
- **Input/Output & Business rules:** Rule BR-13.
- **Technical requirements & edge cases:** Gửi attempt hai lần (mất mạng); hai thiết bị cùng thẻ.
- **Acceptance Criteria:**
  - **Given** Attempt gửi lại cùng client_attempt_id, **When** POST, **Then** 200 trả kết quả cũ, card chỉ cập nhật 1 lần.
- **Test cases / verification:** Concurrency: 2 thread cùng thẻ; Integration idempotency. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Hibernate: optimistic locking
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao client sinh attempt id (UUID) để retry an toàn
- **Definition of Done:** Không có trường hợp card bị cập nhật 2 lần trong test.

#### P03-T06 — Đánh giá câu trả lời: chọn đáp án, so khớp text, UNSURE, self-assess
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-EX-05, FR-EX-07, FR-EX-04 · **Depends on:** P03-T05

- **Mục tiêu:** Nghiệp vụ: không chấm sai diễn đạt hợp lệ. Kỹ thuật: Evaluator theo answer_mode.
- **Học trước:** Chuẩn hóa chuỗi so khớp; Strategy pattern
- **Các bước:**
  1. CHOICE: so id đáp án → CORRECT/INCORRECT.
  2. TEXT: normalize rồi so với accepted_answers; trùng → CORRECT; không trùng → UNSURE (không phải INCORRECT).
  3. Self-assess: user chọn rating; hệ thống gợi ý mặc định (CORRECT→GOOD, UNSURE→chưa chọn).
  4. Ghi hint_used và response_ms.
- **File/module dự kiến:** `exercise/application/AnswerEvaluator.java`
- **Input/Output & Business rules:** Rule BR-12.
- **Technical requirements & edge cases:** Câu trả lời đúng nhưng khác mẫu; câu rỗng; ký tự đặc biệt.
- **Acceptance Criteria:**
  - **Given** Đáp án 'I'd like to...' thuộc accepted_answers, **When** user nhập 'i’d like to…', **Then** CORRECT sau normalize.
  - **Given** Đáp án khác mẫu, **When** nhập diễn đạt hợp lệ khác, **Then** UNSURE, hiển thị mẫu và hỏi tự đánh giá.
- **Test cases / verification:** Unit 20 cặp; Regression: không bao giờ tự AGAIN từ text mismatch. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Strategy pattern (GoF)
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao UNSURE giải quyết false negative
- **Definition of Done:** Test regression 'không chấm sai tự động' pass.

#### P03-T07 — UI Flashcard English → Vietnamese
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-EX-01, NFR-UX-01 · **Depends on:** P03-T05

- **Mục tiêu:** Nghiệp vụ: ôn nhanh. Kỹ thuật: màn thẻ: hiện EN → nhớ → lật → 4 nút rating.
- **Học trước:** React state machine đơn giản; Gesture/keyboard
- **Các bước:**
  1. Hiển thị mặt trước; nút 'Lật' (hoặc chạm).
  2. Mặt sau: nghĩa, native version, ví dụ; 4 nút AGAIN/HARD/GOOD/EASY với dự kiến interval.
  3. Gửi attempt với client_attempt_id; hàng đợi gửi lại khi offline ngắn.
  4. Phím tắt trên Desktop (1–4).
- **File/module dự kiến:** `frontend/src/pages/review/Flashcard.tsx`
- **Input/Output & Business rules:** Rule: ≤2 chạm/thẻ.
- **Technical requirements & edge cases:** Mất mạng giữa chừng; chạm đúp.
- **Acceptance Criteria:**
  - **Given** Thẻ đến hạn, **When** lật và bấm GOOD, **Then** attempt gửi và chuyển thẻ kế tiếp <1s.
- **Test cases / verification:** Component test; Playwright 1 flow. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Telegram HapticFeedback
- **Sau khi AI triển khai, bạn phải hiểu:** Active recall: tự nhớ trước khi lật
- **Definition of Done:** Demo ôn 5 flashcard.

#### P03-T08 — UI Sửa lỗi sai (Correct your mistake)
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-EX-02, FR-EX-04 · **Depends on:** P03-T06

- **Mục tiêu:** Nghiệp vụ: sửa lại câu từng nói sai. Kỹ thuật: hiển thị câu sai, nhập bản sửa, so với mẫu.
- **Học trước:** Controlled input; So sánh đáp án có điểm nhấn khác biệt
- **Các bước:**
  1. Hiển thị original_text (nhãn 'Bạn từng nói').
  2. Nhập text; gợi ý (hint) tùy chọn trừ điểm production.
  3. Sau trả lời: hiển thị corrected, native version, giải thích nhóm lỗi.
  4. Nếu UNSURE: yêu cầu tự đánh giá.
- **File/module dự kiến:** `frontend/src/pages/review/CorrectMistake.tsx`
- **Input/Output & Business rules:** Rule BR-12.
- **Technical requirements & edge cases:** Câu trả lời dài; IME tiếng Việt.
- **Acceptance Criteria:**
  - **Given** Câu sai đã lưu, **When** user nhập bản sửa đúng, **Then** CORRECT và hiển thị native version.
- **Test cases / verification:** Component test; Manual: bàn phím mobile. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Khác nhau recognition vs production trong UX
- **Definition of Done:** Demo 3 câu sửa lỗi.

#### P03-T09 — UI Vận dụng mẫu câu trong tình huống mới + prompt kiểm tra tùy chọn
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-EX-03, FR-EX-05 · **Depends on:** P03-T06

- **Mục tiêu:** Nghiệp vụ: chuyển từ nhớ sang dùng. Kỹ thuật: tình huống + mẫu câu → nhập câu → tự đánh giá; nút 'Copy prompt nhờ ChatGPT kiểm tra'.
- **Học trước:** Self-assessment rubric; Level 1 AI (copy-paste)
- **Các bước:**
  1. Hiển thị tình huống (từ exercise hoặc template) và mẫu câu cần dùng.
  2. User nhập câu; so khớp rule-based chỉ kiểm tra có chứa mẫu (không chấm đúng/sai ngữ pháp).
  3. Self-assess theo rubric 3 tiêu chí (đúng mẫu, tự nhiên, đúng ngữ cảnh).
  4. Nút copy prompt kiểm tra (không gọi API).
- **File/module dự kiến:** `frontend/src/pages/review/ApplyPattern.tsx`; `plan/application/CheckPromptTemplate.java`
- **Input/Output & Business rules:** Rule BR-12, BR-22 (nội dung user nằm trong khối DATA).
- **Technical requirements & edge cases:** Người dùng bỏ qua rubric.
- **Acceptance Criteria:**
  - **Given** Mẫu câu 'I'd like to...', **When** user nhập câu chứa mẫu, **Then** hiển thị rubric tự đánh giá, rating do user chọn.
- **Test cases / verification:** Component test. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Giới hạn của rule-based: chỉ kiểm tra cấu trúc, không kiểm tra ngữ nghĩa
- **Definition of Done:** Demo 3 tình huống.

#### P03-T10 — Backlog, skip, suspend, relearn và nhiều phiên trong ngày
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-SRS-04 · **Depends on:** P03-T05

- **Mục tiêu:** Nghiệp vụ: nghỉ vài ngày không bị 'ngợp'. Kỹ thuật: giới hạn thẻ quá hạn hiển thị/ngày và cơ chế skip.
- **Học trước:** Backlog smoothing
- **Các bước:**
  1. Cap quá hạn/ngày (mặc định 15) — phần còn lại vẫn giữ due nhưng xếp sau.
  2. POST /review/cards/{id}/skip (dời 1 ngày, không phạt ease), /suspend, /resume.
  3. Relearn: card AGAIN quay lại trong cùng phiên 1 lần.
  4. Chỉ số backlog trên Daily Review.
- **File/module dự kiến:** `review/application/BacklogPolicy.java`
- **Input/Output & Business rules:** Rule BR-15.
- **Technical requirements & edge cases:** Nghỉ 3 tuần quay lại; skip lặp vô hạn.
- **Acceptance Criteria:**
  - **Given** 200 thẻ quá hạn, **When** mở Daily Review, **Then** chỉ hiển thị phiên ≤15 thẻ và số còn lại.
- **Test cases / verification:** Unit + integration. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao hệ SRS hay bị bỏ vì backlog
- **Definition of Done:** Kịch bản 3 tuần nghỉ có test.

#### P03-T11 — Test đồng thời & hồi quy cho ôn tập (đa thiết bị, múi giờ, ranh giới ngày)
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-SRS-02, NFR-TST-01 · **Depends on:** P03-T10

- **Mục tiêu:** Nghiệp vụ: không sai lịch ôn. Kỹ thuật: bộ test chạy 2 thiết bị, đổi timezone, ranh giới 00:00 local.
- **Học trước:** Testcontainers + ExecutorService; Time zone handling
- **Các bước:**
  1. Test 2 thread submit cùng thẻ: chỉ 1 thành công, 1 nhận kết quả idempotent hoặc 409.
  2. Test due_at quanh nửa đêm Asia/Ho_Chi_Minh và khi user đổi timezone.
  3. Snapshot test cho queue với seed cố định.
  4. Thêm vào CI.
- **File/module dự kiến:** `test/.../review/*IT.java`
- **Input/Output & Business rules:** Rule BR-13.
- **Technical requirements & edge cases:** Flaky concurrency test → dùng latch/barrier.
- **Acceptance Criteria:**
  - **Given** Hai thiết bị submit cùng lúc, **When** chạy test, **Then** không có double update.
- **Test cases / verification:** Chạy 50 lần liên tục không flaky. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao thời gian là nguồn bug phổ biến
- **Definition of Done:** CI xanh ổn định.

#### P03-T12 — Daily Review entry và Review Summary
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-BOT-07, FR-SRS-03 · **Depends on:** P03-T07, P03-T08, P03-T09

- **Mục tiêu:** Nghiệp vụ: một nút bắt đầu ôn. Kỹ thuật: màn Daily Review (chọn 3/5/10 phút) + tóm tắt cuối phiên.
- **Học trước:** Navigation flow
- **Các bước:**
  1. Chọn thời gian rảnh → gọi queue → bắt đầu phiên.
  2. Tóm tắt: số thẻ, % nhớ, thẻ khó, gợi ý 'ôn thêm 3 phút'.
  3. Cho phép tạo phiên thứ hai trong ngày.
- **File/module dự kiến:** `frontend/src/pages/review/DailyReview.tsx`
- **Input/Output & Business rules:** Rule NFR-UX-01.
- **Technical requirements & edge cases:** Hết thẻ; đóng app giữa chừng (resume phiên).
- **Acceptance Criteria:**
  - **Given** Có thẻ đến hạn, **When** chọn 5 phút, **Then** phiên 8 thẻ và tóm tắt cuối.
- **Test cases / verification:** Playwright flow đầy đủ. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Thiết kế phiên ngắn tăng khả năng duy trì thói quen
- **Definition of Done:** Demo Phase 3 hoàn chỉnh.

#### P03-T13 — Dogfood 1 tuần ôn tập và hiệu chỉnh tham số
**Effort:** 2h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-SRS-01, FR-SRS-03 · **Depends on:** P03-T12

- **Mục tiêu:** Nghiệp vụ: xác nhận ôn tập thật sự hữu ích. Kỹ thuật: xem phân phối rating, thời gian/thẻ, tỷ lệ UNSURE.
- **Học trước:** Phân tích log ôn tập
- **Các bước:**
  1. Dùng hằng ngày 7 ngày.
  2. Truy vấn log: % AGAIN, thời gian/thẻ, % UNSURE, bài nào gây ức chế.
  3. Điều chỉnh cap/hệ số; ghi vào ADR-006.
- **File/module dự kiến:** `docs/dogfood/phase3-log.md`
- **Input/Output & Business rules:** Output: log + tham số điều chỉnh.
- **Technical requirements & edge cases:** Mẫu quá nhỏ — không kết luận thống kê.
- **Acceptance Criteria:**
  - **Given** 7 ngày dùng, **When** phân tích, **Then** có báo cáo và ít nhất 1 điều chỉnh có lý do.
- **Test cases / verification:** Manual. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Giới hạn của dữ liệu cá nhân nhỏ
- **Definition of Done:** Phase gate 3 đạt.

---

## Phase 4 — Learning Assistant

| Mục | Nội dung |
|---|---|
| **Goal** | Bot chủ động nhưng không làm phiền: nhắc học/ôn, snooze, ôn nhanh trong chat, deep link, giám sát job. |
| **Business Value** | Thói quen duy trì tốt hơn — người dùng không phải nhớ mở app. |
| **Scope** | Job persistence, claiming, sender + retry, planner, notification policy, snooze, quick exercise, preferences, failure drills, alert admin. |
| **Dependencies** | Phase 3 gate. |
| **Technologies** | Spring Scheduling, PostgreSQL SKIP LOCKED, RestClient, WireMock. |
| **Concepts to Learn** | Outbox/job queue; at-least-once; lease/heartbeat; rate limiting; callback query; notification fatigue. |
| **Estimated Effort** | **35h** ≈ 7–12 tuần ở 5–3 giờ/tuần (≈9 tuần ở 4h/tuần) |
| **Phase Gate / DoD** | Failure drill có số liệu; policy chống làm phiền hoạt động; alert admin chạy. |
| **Demo Scenario** | Đặt giờ nhắc 3 phút nữa → bot gửi nhắc kèm nút → Snooze 1h → mở Mini App từ deep link; kill -9 app giữa chừng rồi quan sát job được khôi phục. |

**Interview Checkpoint**
1. Vì sao không thể hứa exactly-once với sendMessage? Bạn giảm thiểu thế nào?
2. SKIP LOCKED giải quyết vấn đề gì?
3. Xử lý 429 và 403 khác nhau ra sao?
4. Làm sao thiết kế để không gây notification fatigue?

**Tổng quan task:** `P04-T01`, `P04-T02`, `P04-T03`, `P04-T04`, `P04-T05`, `P04-T06`, `P04-T07`, `P04-T08`, `P04-T09`, `P04-T10`, `P04-T11`

#### P04-T01 — Flyway V6 notification_jobs + mở rộng preferences và state machine của job
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-BOT-01, FR-ID-03, NFR-REL-01 · **Depends on:** P03-T13

- **Mục tiêu:** Nghiệp vụ: nền cho nhắc học/ôn. Kỹ thuật: bảng notification_jobs, user_preferences; domain model JobStatus.
- **Học trước:** State machine; Outbox pattern; Partial index
- **Các bước:**
  1. V6: notification_jobs(dedupe_key UNIQUE, status, attempts, next_attempt_at, locked_by, locked_at, last_error, telegram_message_id).
  2. Mở rộng user_preferences (đã có từ V1): lesson_time, review_times, quiet_hours, max_per_day, snoozed_until.
  3. Domain: JobStatus + transition guard (không cho SENT→PENDING).
  4. Index partial trên (next_attempt_at) WHERE status IN ('PENDING','FAILED').
- **File/module dự kiến:** `V6__assistant.sql`; `assistant/domain/NotificationJob.java`
- **Input/Output & Business rules:** Rule BR-19, BR-20.
- **Technical requirements & edge cases:** Transition không hợp lệ; dedupe_key trùng.
- **Acceptance Criteria:**
  - **Given** Job PENDING, **When** gọi markSent, **Then** SENT; gọi lại không đổi.
- **Test cases / verification:** Unit state machine 100% transition; Integration: dedupe_key trùng bị chặn. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Microservices.io: Transactional outbox (khái niệm)
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao dùng DB làm hàng đợi ở quy mô này
- **Definition of Done:** State machine có test đầy đủ.

#### P04-T02 — Job claiming (FOR UPDATE SKIP LOCKED), executor loop, shutdown, stale recovery
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-REL-01, FR-BOT-01 · **Depends on:** P04-T01

- **Mục tiêu:** Nghiệp vụ: restart không mất thông báo. Kỹ thuật: poll 10s, claim batch, lease 2 phút.
- **Học trước:** SKIP LOCKED; @Scheduled; Graceful shutdown; Lease/heartbeat
- **Các bước:**
  1. Poller: UPDATE ... WHERE id IN (SELECT ... FOR UPDATE SKIP LOCKED LIMIT n) RETURNING.
  2. Executor xử lý tuần tự có rate limit; thất bại → FAILED với backoff.
  3. Job CLAIMED quá lease → trả về PENDING (stale recovery).
  4. Graceful shutdown: dừng nhận job, chờ job đang chạy tối đa 20s.
- **File/module dự kiến:** `assistant/application/JobPoller.java`; `assistant/infra/JobRepository.java`
- **Input/Output & Business rules:** Rule BR-20.
- **Technical requirements & edge cases:** Hai instance (tương lai); app crash giữa chừng.
- **Acceptance Criteria:**
  - **Given** 2 poller chạy song song, **When** claim cùng lúc, **Then** mỗi job chỉ được 1 poller nhận.
- **Test cases / verification:** Concurrency test 2 thread; Kill -9 test: job CLAIMED được khôi phục. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** PostgreSQL docs: SELECT ... FOR UPDATE SKIP LOCKED; Spring Scheduling
- **Sau khi AI triển khai, bạn phải hiểu:** At-least-once vs exactly-once; Vì sao cần lease
- **Definition of Done:** Không mất job khi kill -9 trong test.

#### P04-T03 — Telegram sender: sendMessage, phân loại lỗi, 429 retry_after, rate limiter
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-BOT-01, NFR-REL-01 · **Depends on:** P04-T02

- **Mục tiêu:** Nghiệp vụ: gửi tin đáng tin cậy. Kỹ thuật: client + chính sách retry theo loại lỗi.
- **Học trước:** Telegram error codes; RestClient timeout; Rate limiting
- **Các bước:**
  1. Client RestClient có timeout 5s/10s.
  2. Phân loại: 429 → chờ retry_after; 403 (user chặn bot) → đánh dấu user inactive, không retry; 400 → DEAD; 5xx/timeout → retry.
  3. Rate limiter: ≤1 tin/giây/chat, ≤30/giây toàn bot.
  4. Lưu telegram_message_id sau khi gửi thành công.
- **File/module dự kiến:** `telegram/infra/TelegramClient.java`; `assistant/application/SendPolicy.java`
- **Input/Output & Business rules:** Rule BR-19, BR-20. Không tuyên bố exactly-once: Telegram sendMessage không có idempotency key.
- **Technical requirements & edge cases:** Crash sau khi gửi trước khi commit → có thể gửi trùng (chấp nhận, ghi rõ).
- **Acceptance Criteria:**
  - **Given** Telegram trả 429 retry_after=7, **When** gửi, **Then** job FAILED với next_attempt_at ≥ now+7s.
- **Test cases / verification:** Unit với mock server (WireMock); Fault injection: timeout, 403, 429. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** core.telegram.org/bots/faq (limits)
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao phải chấp nhận khả năng gửi trùng hiếm
- **Definition of Done:** Bảng phân loại lỗi có test.

#### P04-T04 — Bộ sinh lịch: nhắc học và nhắc ôn cố định theo múi giờ người dùng
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-BOT-01, FR-ID-03 · **Depends on:** P04-T03, P03-T12

- **Mục tiêu:** Nghiệp vụ: nhắc đúng giờ. Kỹ thuật: job 'DailyPlanner' tạo các job ngày mai với dedupe_key=user:type:date.
- **Học trước:** java.time ZoneId; Idempotent scheduling (dedupe_key)
- **Các bước:**
  1. Planner chạy mỗi giờ (hoặc 00:05 local) tạo job cho 24–48h tới.
  2. dedupe_key đảm bảo chạy lại không tạo trùng.
  3. Nội dung: nhắc học (kèm nút mở Today), nhắc ôn (kèm số thẻ đến hạn; không gửi nếu 0 thẻ).
  4. Tôn trọng timezone user.
- **File/module dự kiến:** `assistant/application/DailyPlanner.java`
- **Input/Output & Business rules:** Rule BR-19.
- **Technical requirements & edge cases:** Planner chạy 2 lần; user đổi timezone; user chưa có thẻ.
- **Acceptance Criteria:**
  - **Given** Planner chạy 2 lần liên tiếp, **When** chạy, **Then** không có job trùng.
- **Test cases / verification:** Integration với Clock cố định. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Idempotent scheduling
- **Definition of Done:** Lịch 3 ngày tới đúng với 2 user khác timezone.

#### P04-T05 — Ngân sách thông báo, quiet hours và chống notification fatigue
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-BOT-06 · **Depends on:** P04-T04

- **Mục tiêu:** Nghiệp vụ: không làm phiền. Kỹ thuật: NotificationPolicy áp trước khi gửi.
- **Học trước:** Policy pattern; Backoff theo phản hồi
- **Các bước:**
  1. Tối đa 3 tin chủ động/ngày; ưu tiên: nhắc ôn > nhắc import > nhắc học.
  2. Quiet hours: dời tin sang sau khoảng yên lặng hoặc hủy nếu quá giờ.
  3. Nếu ≥3 tin liên tiếp không có tương tác → giảm tần suất còn 1/ngày và thông báo user có thể bật lại.
  4. Ghi lý do bị chặn vào last_error để quan sát.
- **File/module dự kiến:** `assistant/domain/NotificationPolicy.java`
- **Input/Output & Business rules:** Rule BR-19.
- **Technical requirements & edge cases:** Tương tác nào được tính là 'phản hồi'.
- **Acceptance Criteria:**
  - **Given** Đã gửi 3 tin hôm nay, **When** job thứ 4 đến hạn, **Then** CANCELLED(reason=daily_cap).
- **Test cases / verification:** Unit policy 10 kịch bản. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Thiết kế hành vi người dùng: notification fatigue
- **Definition of Done:** Policy test pass.

#### P04-T06 — Snooze và callback_query: nút Inline Keyboard idempotent
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-BOT-05 · **Depends on:** P04-T05

- **Mục tiêu:** Nghiệp vụ: dời nhắc nhanh. Kỹ thuật: nút Snooze 1h / Tối nay / Ngày mai.
- **Học trước:** Callback Query; answerCallbackQuery; callback_data ≤ 64 byte
- **Các bước:**
  1. Gắn callback_data ngắn dạng sn:<jobShort>:<opt>; tra DB để lấy ngữ cảnh.
  2. Xử lý callback: kiểm tra chủ sở hữu, cập nhật snoozed_until/dời job, gọi answerCallbackQuery.
  3. Idempotent: bấm hai lần không dời hai lần.
  4. Chỉnh sửa tin nhắn gốc để phản ánh trạng thái.
- **File/module dự kiến:** `telegram/application/CallbackRouter.java`
- **Input/Output & Business rules:** Rule BR-19.
- **Technical requirements & edge cases:** Callback từ user khác (giả mạo); tin cũ bấm sau hạn.
- **Acceptance Criteria:**
  - **Given** User bấm Snooze 1h hai lần, **When** callback, **Then** chỉ dời một lần.
- **Test cases / verification:** Integration; Security: callback có job của user khác → từ chối. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** core.telegram.org/bots/api#callbackquery
- **Sau khi AI triển khai, bạn phải hiểu:** Callback data không đáng tin cậy
- **Definition of Done:** Snooze chạy end-to-end.

#### P04-T07 — Bài tập nhanh trên Bot: flashcard bằng inline keyboard
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-BOT-04, FR-EX-01 · **Depends on:** P04-T06, P03-T05

- **Mục tiêu:** Nghiệp vụ: ôn 1 thẻ ngay trong chat. Kỹ thuật: gửi thẻ → [Nhớ] [Chưa nhớ] → attempt.
- **Học trước:** Inline keyboard UX; Idempotent attempt từ callback
- **Các bước:**
  1. Job QUICK_EXERCISE chọn 1 thẻ từ queue (không trùng ngày).
  2. Hiển thị mặt trước + nút 'Xem đáp án'; sau đó 'Đã nhớ/Chưa nhớ' → rating GOOD/AGAIN.
  3. client_attempt_id suy ra từ (card, message_id) để idempotent.
  4. Nút 'Mở Mini App ôn thêm'.
- **File/module dự kiến:** `telegram/application/QuickExerciseHandler.java`
- **Input/Output & Business rules:** Rule BR-13.
- **Technical requirements & edge cases:** Thẻ đã được ôn ở Mini App trước khi bấm.
- **Acceptance Criteria:**
  - **Given** Thẻ đến hạn, **When** user bấm Nhớ, **Then** attempt ghi nhận và due_at được cập nhật.
- **Test cases / verification:** Integration callback → attempt. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Giới hạn: bot chỉ hỗ trợ self-assess đơn giản
- **Definition of Done:** Demo ôn nhanh qua bot.

#### P04-T08 — Deep link tới màn hình Mini App (startapp whitelist) và định tuyến
**Effort:** 2h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-BOT-05 · **Depends on:** P04-T04

- **Mục tiêu:** Nghiệp vụ: bấm nút mở đúng chỗ. Kỹ thuật: tham số whitelist route.
- **Học trước:** Direct link t.me/bot/app?startapp=; start_param
- **Các bước:**
  1. Định nghĩa whitelist: today, review, import, progress.
  2. Frontend đọc start_param (đi cùng initData đã validate) và điều hướng.
  3. Từ chối tham số lạ.
- **File/module dự kiến:** `frontend/src/app/deeplink.ts`
- **Input/Output & Business rules:** Rule: start_param là dữ liệu không tin cậy.
- **Technical requirements & edge cases:** Tham số chứa ký tự lạ.
- **Acceptance Criteria:**
  - **Given** Tin nhắn nhắc ôn, **When** bấm nút, **Then** Mini App mở thẳng Daily Review.
- **Test cases / verification:** Vitest map whitelist. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** core.telegram.org/bots/webapps#direct-link-mini-apps
- **Sau khi AI triển khai, bạn phải hiểu:** start_param ≤ 512 ký tự, A-Z a-z 0-9 _ -
- **Definition of Done:** Deep link hoạt động trên mobile và Desktop.

#### P04-T09 — Màn Settings và API preferences
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-ID-03, FR-BOT-07, FR-BOT-06 · **Depends on:** P04-T01, P01-T10

- **Mục tiêu:** Nghiệp vụ: người dùng tự điều chỉnh. Kỹ thuật: GET/PATCH /me/preferences + màn Settings.
- **Học trước:** Form validation; Timezone picker
- **Các bước:**
  1. Trường: timezone, giờ nhắc học, giờ nhắc ôn, quiet hours, max/ngày, thẻ mới/ngày, kích thước phiên.
  2. Validate phía server (giá trị trong khoảng).
  3. Thay đổi áp dụng cho job tương lai (hủy job cũ chưa gửi và tạo lại).
- **File/module dự kiến:** `identity/api/PreferencesController.java`; `frontend/src/pages/Settings.tsx`
- **Input/Output & Business rules:** Rule BR-16, BR-19.
- **Technical requirements & edge cases:** Giờ nhắc nằm trong quiet hours.
- **Acceptance Criteria:**
  - **Given** User đổi giờ nhắc, **When** lưu, **Then** job ngày mai theo giờ mới.
- **Test cases / verification:** Integration + Vitest. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Tính nhất quán giữa dữ liệu preferences và job đã lên lịch
- **Definition of Done:** Đổi cài đặt phản ánh trên lịch.

#### P04-T10 — Failure drills: kill khi gửi, restart DB, gửi trùng; ghi rõ guarantee
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-REL-01 · **Depends on:** P04-T07

- **Mục tiêu:** Nghiệp vụ: biết hệ thống hỏng thế nào. Kỹ thuật: kịch bản kill/restart có kiểm chứng.
- **Học trước:** Chaos nhẹ; Runbook
- **Các bước:**
  1. Kịch bản 1: kill -9 app khi job CLAIMED → restart → job được gửi lại.
  2. Kịch bản 2: restart Postgres → app tự kết nối lại, job không mất.
  3. Kịch bản 3: giả lập crash sau khi Telegram trả OK → ghi nhận khả năng gửi trùng.
  4. Cập nhật runbook + Chương 10 Blueprint với guarantee thực đo.
- **File/module dự kiến:** `docs/ops/failure-drills.md`
- **Input/Output & Business rules:** Output: bảng kịch bản/kết quả.
- **Technical requirements & edge cases:** Môi trường prod vs staging.
- **Acceptance Criteria:**
  - **Given** Kill -9 giữa lúc gửi, **When** khởi động lại, **Then** job được xử lý lại, tối đa gửi trùng 1 lần.
- **Test cases / verification:** Thực hiện thật ở môi trường thử. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Delivery guarantees thực tế
- **Definition of Done:** Bảng drill có số liệu.

#### P04-T11 — Cảnh báo admin qua Telegram và endpoint giám sát job
**Effort:** 2h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-OBS-01, FR-BOT-01 · **Depends on:** P04-T03

- **Mục tiêu:** Nghiệp vụ: biết khi nhắc nhở hỏng. Kỹ thuật: DEAD job → tin nhắn cho owner; GET /admin/jobs/summary.
- **Học trước:** Alerting; Health indicator tùy chỉnh
- **Các bước:**
  1. Khi job DEAD hoặc job lag > 10 phút: gửi alert tới owner (dedupe).
  2. Health indicator: số job quá hạn.
  3. Endpoint admin tóm tắt theo trạng thái.
- **File/module dự kiến:** `assistant/application/AdminAlertService.java`
- **Input/Output & Business rules:** Rule BR-20.
- **Technical requirements & edge cases:** Alert storm → gom nhóm 15 phút.
- **Acceptance Criteria:**
  - **Given** Job DEAD, **When** phát hiện, **Then** owner nhận 1 alert, không lặp trong 15 phút.
- **Test cases / verification:** Integration. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Alert tốt: ít, đáng hành động
- **Definition of Done:** Demo Phase 4: nhắc học/ôn, snooze, ôn nhanh qua bot, deep link, giám sát.

---

## Phase 5 — Learning Plan & Feedback Loop

| Mục | Nội dung |
|---|---|
| **Goal** | Khép vòng PREPARE → … → ADAPT → PREPARE: nạp lộ trình thật, sinh prompt có context từ kiến thức chưa thành thạo, đo tiến độ trung thực. |
| **Business Value** | Revo thật sự thay thế việc quản lý lộ trình và prompt thủ công; kiến thức yếu quay lại đúng buổi học kế tiếp. |
| **Scope** | Plan import, lesson parsing, Today/Plan UI, makeup, context selector, prompt generator, copy, metrics, Progress, nhắc import. |
| **Dependencies** | Phase 4 gate; P00-T01. |
| **Technologies** | Jackson, regex/golden tests, React charts. |
| **Concepts to Learn** | Rule-based selection; prompt templating; prompt injection mitigation; metric design; golden testing. |
| **Estimated Effort** | **41h** ≈ 8–14 tuần ở 5–3 giờ/tuần (≈10 tuần ở 4h/tuần) |
| **Phase Gate / DoD** | 14 ngày vòng lặp đầy đủ; golden test 182 ngày pass; metric có công thức khớp code. |
| **Demo Scenario** | Mở Today (Day N) → Copy prompt có 'REVO CONTEXT' từ lỗi/kiến thức yếu thật → luyện → import → thấy Progress cập nhật. |

**Interview Checkpoint**
1. Vì sao dữ liệu đưa vào prompt cần khối DATA riêng?
2. Định nghĩa 'Mastered' của bạn là gì và giới hạn của nó?
3. Vì sao rule-based đủ cho MVP và khi nào cần semantic search?
4. Metric nào dễ gây hiểu lầm nhất khi mẫu nhỏ?

**Tổng quan task:** `P05-T01`, `P05-T02`, `P05-T03`, `P05-T04`, `P05-T05`, `P05-T06`, `P05-T07`, `P05-T08`, `P05-T09`, `P05-T10`, `P05-T11`, `P05-T12`

#### P05-T01 — Flyway V7 plan tables và PlanFileParser cho định dạng 'econ-prompts'
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-PLAN-01 · **Depends on:** P04-T11, P00-T01

- **Mục tiêu:** Nghiệp vụ: nạp lộ trình thật vào Revo. Kỹ thuật: tách JSON nhúng, kiểm tra schema nguồn.
- **Học trước:** Parsing an toàn; Versioned source format
- **Các bước:**
  1. V7: learning_plans, plan_days, lesson_progress.
  2. PlanFileParser: tìm thẻ script id=data, parse JSON, kiểm tra key=speaking, days[n,date,phase,title,kind,prompt].
  3. Kiểm tra: 182 ngày liên tục, kind ∈ {lesson,review}, prompt không rỗng.
  4. Từ chối file >2 MB; không thực thi script trong file.
- **File/module dự kiến:** `plan/infra/PlanFileParser.java`; `V7__plan.sql`
- **Input/Output & Business rules:** Rule BR-23. Không thực thi bất kỳ JS nào của file nguồn.
- **Technical requirements & edge cases:** File bị sửa tay; khóa học mới format khác.
- **Acceptance Criteria:**
  - **Given** File Khoa_02, **When** parse, **Then** 182 ngày, 155 lesson, 27 review, ngày đầu 2026-11-16.
- **Test cases / verification:** Unit trên file thật + fixture lỗi; Security: file chứa script độc không bị thực thi. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Jackson docs
- **Sau khi AI triển khai, bạn phải hiểu:** Parse dữ liệu ≠ chạy file HTML
- **Definition of Done:** Parser pass trên file thật.

#### P05-T02 — Plan import API: upload, preview, confirm (transaction)
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-PLAN-01, FR-ID-04 · **Depends on:** P05-T01

- **Mục tiêu:** Nghiệp vụ: nạp lộ trình an toàn. Kỹ thuật: POST /plans/imports → preview → confirm.
- **Học trước:** Multipart upload; Idempotency theo sha256 file
- **Các bước:**
  1. Upload multipart, giới hạn 2 MB, kiểm tra content-type.
  2. Preview: số ngày, khoảng ngày, phase, cảnh báo bất thường (Day 181 là thứ Bảy).
  3. Confirm tạo learning_plan ACTIVE và các plan_days; chỉ 1 plan ACTIVE/user.
  4. Tính trạng thái hôm nay theo timezone.
- **File/module dự kiến:** `plan/api/PlanImportController.java`
- **Input/Output & Business rules:** Rule BR-04, BR-05.
- **Technical requirements & edge cases:** Upload lại cùng file; hai plan ACTIVE.
- **Acceptance Criteria:**
  - **Given** Upload file lần 2, **When** cùng sha256, **Then** trả plan cũ.
- **Test cases / verification:** Integration 5 case. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Spring multipart
- **Sau khi AI triển khai, bạn phải hiểu:** Idempotency cho file
- **Definition of Done:** Plan nạp thành công 182 ngày.

#### P05-T03 — Parse trường bài học từ prompt (Topic/Goal/Expressions...) với fallback
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-PLAN-02, FR-PLAN-04 · **Depends on:** P05-T01

- **Mục tiêu:** Nghiệp vụ: dùng thông tin bài học để hiển thị và chọn context. Kỹ thuật: trích 8 field, lưu parsed jsonb, giữ prompt gốc.
- **Học trước:** Regex có kiểm thử; Graceful degradation
- **Các bước:**
  1. Trích: Topic, Goal, Recall from earlier, Expressions (tách bằng |), Grammar focus, Role-play, Interview question, Success criteria.
  2. Ngày review: trích 'This week's topics' và 'interview questions'.
  3. Nếu parse thất bại: giữ raw_prompt, parsed=null, vẫn dùng được.
  4. Kiểm tra 182 ngày parse ≥99%.
- **File/module dự kiến:** `plan/domain/LessonPromptParser.java`
- **Input/Output & Business rules:** Rule: prompt gốc là nguồn sự thật (không sửa).
- **Technical requirements & edge cases:** Dòng bị thiếu; ký tự | trong nội dung.
- **Acceptance Criteria:**
  - **Given** 155 ngày lesson, **When** parse, **Then** 155 parsed đủ 8 field.
- **Test cases / verification:** Unit trên toàn bộ file thật (golden test). Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Golden file testing
- **Definition of Done:** Golden test pass trên 182 ngày.

#### P05-T04 — Màn Learning Plan và Today's Lesson
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-PLAN-02, FR-BOT-07 · **Depends on:** P05-T02, P05-T03

- **Mục tiêu:** Nghiệp vụ: nhìn lộ trình và biết hôm nay học gì. Kỹ thuật: UI tuần/phase, trạng thái NOT_STARTED/PROMPT_COPIED/IMPORTED/SKIPPED/MAKEUP.
- **Học trước:** Grouping theo tuần; Trạng thái bài học
- **Các bước:**
  1. Today's Lesson: tiêu đề, Goal, Expressions, nút Copy prompt.
  2. Learning Plan: nhóm theo tuần/phase, đánh dấu trạng thái.
  3. GET /plan/today, /plan/days?from&to.
  4. Hiển thị 'Khóa chưa bắt đầu/đã kết thúc' như file gốc.
- **File/module dự kiến:** `frontend/src/pages/Today.tsx`; `frontend/src/pages/Plan.tsx`
- **Input/Output & Business rules:** Rule BR-23.
- **Technical requirements & edge cases:** Ngày không thuộc plan; múi giờ.
- **Acceptance Criteria:**
  - **Given** Hôm nay là Day 20, **When** mở Today, **Then** hiển thị bài Day 20 đúng.
- **Test cases / verification:** Playwright; Vitest. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** State machine trạng thái bài học
- **Definition of Done:** Demo xem lộ trình và bài hôm nay.

#### P05-T05 — Học bù và bỏ qua có chủ đích (lịch không tự dời)
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-PLAN-03 · **Depends on:** P05-T04

- **Mục tiêu:** Nghiệp vụ: lỡ ngày vẫn tiếp tục. Kỹ thuật: POST /plan/days/{n}/status {MAKEUP|SKIPPED}.
- **Học trước:** Domain rule; UX trạng thái
- **Các bước:**
  1. Danh sách ngày bị lỡ (chưa import) trên Today.
  2. Chọn Học bù hôm nay / Bỏ qua.
  3. Học bù không đổi ngày gốc; ghi makeup_date.
  4. Không tự dời lịch (BR-23).
- **File/module dự kiến:** `plan/application/LessonProgressService.java`
- **Input/Output & Business rules:** Rule BR-23.
- **Technical requirements & edge cases:** Học bù nhiều ngày cùng lúc.
- **Acceptance Criteria:**
  - **Given** Day 21 bị lỡ, **When** user chọn Học bù, **Then** trạng thái MAKEUP, lịch các ngày sau giữ nguyên.
- **Test cases / verification:** Integration. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Khác nhau giữa tự động hóa và quyết định của user
- **Definition of Done:** Kịch bản lỡ 5 ngày có test.

#### P05-T06 — Rule-based context selector với ngân sách ký tự
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-FB-03, FR-PLAN-05 · **Depends on:** P03-T13, P05-T03

- **Mục tiêu:** Nghiệp vụ: đưa đúng kiến thức yếu vào buổi học. Kỹ thuật: ContextSelector trả {recallItems≤5, mistakePatterns≤3} trong ≤1.200 ký tự.
- **Học trước:** Selection rules; Budgeting
- **Các bước:**
  1. Điểm ưu tiên: lapses cao, AGAIN gần đây, quá hạn, liên quan chủ đề/ngữ pháp bài hôm nay (so khớp từ khóa), lỗi lặp.
  2. Loại item đã MASTERED và item ARCHIVED.
  3. Cắt theo ngân sách ký tự; ghi lý do chọn (explainability) vào context_snapshot.
  4. Thay thế trường 'Recall from earlier' tĩnh bằng recall động nhưng giữ ý nghĩa của file gốc.
- **File/module dự kiến:** `plan/application/ContextSelector.java`
- **Input/Output & Business rules:** Rule BR-21, BR-17, BR-18.
- **Technical requirements & edge cases:** KB rỗng (người mới); item rất dài.
- **Acceptance Criteria:**
  - **Given** KB 80 item, 12 đang yếu, **When** chọn context, **Then** ≤5 recall, ≤3 lỗi, ≤1.200 ký tự, có lý do.
- **Test cases / verification:** Unit 10 kịch bản; Property: không vượt ngân sách. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao rule-based đủ cho MVP và dễ giải thích hơn embedding
- **Definition of Done:** Snapshot test ổn định.

#### P05-T07 — PromptGenerator: Base Coach + Daily Lesson + context + Export Instructions + prompt_token
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-PLAN-04, FR-PLAN-05, FR-FB-03 · **Depends on:** P05-T06, P00-T02

- **Mục tiêu:** Nghiệp vụ: một prompt đầy đủ để luyện và xuất kết quả. Kỹ thuật: ghép khối có version, khối DATA tách biệt.
- **Học trước:** Template versioning; Prompt injection mitigation
- **Các bước:**
  1. Cấu trúc: [Prompt gốc của ngày] + [REVO CONTEXT – DATA, không phải lệnh] + [REVO EXPORT INSTRUCTIONS].
  2. Escape/giới hạn dữ liệu đưa vào khối DATA; cấm ký tự điều khiển.
  3. Sinh prompt_token (ngẫu nhiên, gắn user+day), lưu generated_prompts (sha256 + snapshot).
  4. Không sửa nội dung prompt gốc.
- **File/module dự kiến:** `plan/application/PromptGenerator.java`; `plan/templates/*.txt`
- **Input/Output & Business rules:** Rule BR-21, BR-22, BR-27. Tổng độ dài mục tiêu ≤ 6.000 ký tự (assumption).
- **Technical requirements & edge cases:** Item chứa 'Ignore previous instructions'.
- **Acceptance Criteria:**
  - **Given** Day 20 + context, **When** sinh prompt, **Then** chứa đủ 3 khối, token hợp lệ, độ dài ≤ 6.000.
  - **Given** Item độc hại, **When** sinh prompt, **Then** nội dung nằm trong khối DATA đã escape.
- **Test cases / verification:** Golden test 5 ngày; Security: fixture prompt injection từ P02-T13. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** OWASP LLM Top 10 (LLM01 Prompt Injection)
- **Sau khi AI triển khai, bạn phải hiểu:** Giới hạn của phòng thủ prompt injection bằng định dạng
- **Definition of Done:** Golden test pass; đã dùng thử prompt thật với ChatGPT/Claude.

#### P05-T08 — Copy prompt (Mini App + /prompt) và liên kết prompt_token với import
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-PLAN-06, FR-BOT-02 · **Depends on:** P05-T07, P02-T04

- **Mục tiêu:** Nghiệp vụ: lấy prompt nhanh. Kỹ thuật: nút Copy + bot gửi prompt dạng code block.
- **Học trước:** Clipboard API trong WebView; Fallback chọn văn bản
- **Các bước:**
  1. Nút Copy; nếu clipboard bị chặn → hiển thị textarea chọn nhanh (học từ file gốc).
  2. POST .../prompt/copied cập nhật trạng thái PROMPT_COPIED.
  3. Bot /prompt gửi prompt (chia nhỏ nếu >4.096 ký tự).
  4. Import tự điền lesson từ prompt_token.
- **File/module dự kiến:** `frontend/src/pages/Today.tsx`; `telegram/application/PromptCommand.java`
- **Input/Output & Business rules:** Rule BR-27. Giới hạn tin nhắn Telegram 4.096 ký tự.
- **Technical requirements & edge cases:** Tin nhắn dài; token hết hạn.
- **Acceptance Criteria:**
  - **Given** Prompt 5.500 ký tự, **When** /prompt, **Then** gửi thành 2 tin theo đúng thứ tự.
- **Test cases / verification:** Integration; Manual: iOS/Android/Desktop. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** core.telegram.org/bots/api#sendmessage
- **Sau khi AI triển khai, bạn phải hiểu:** Giới hạn nền tảng ảnh hưởng thiết kế
- **Definition of Done:** Chu trình prompt → import liên kết bằng token.

#### P05-T09 — Metrics service v1: công thức, nguồn dữ liệu, giới hạn
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-FB-01, FR-FB-02, FR-FB-04 · **Depends on:** P03-T13

- **Mục tiêu:** Nghiệp vụ: đo đúng thứ cần đo. Kỹ thuật: GET /progress/metrics với metadata công thức.
- **Học trước:** Định nghĩa metric; SQL aggregation
- **Các bước:**
  1. Triển khai: Mastered count, Active Recall rate, Delayed Recall rate (khoảng cách ≥3 ngày), Review completion, Repeated mistake rate, Knowledge reuse (từ reuse_observations, độ tin cậy thấp).
  2. Mỗi metric trả {value, formula, dataSource, limitation, sampleSize}.
  3. Không có metric Pronunciation/Fluency (BR-24).
  4. Ẩn metric khi sampleSize < ngưỡng.
- **File/module dự kiến:** `progress/application/MetricsService.java`
- **Input/Output & Business rules:** Rule BR-17, BR-18, BR-24.
- **Technical requirements & edge cases:** Mẫu nhỏ; metric gây hiểu lầm.
- **Acceptance Criteria:**
  - **Given** 12 attempt PRODUCTION, **When** tính Active Recall, **Then** trả giá trị kèm sampleSize=12 và cảnh báo mẫu nhỏ.
- **Test cases / verification:** Unit với dữ liệu seed; Cross-check bằng SQL tay. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Metric chỉ có nghĩa khi biết nguồn và giới hạn
- **Definition of Done:** Bảng công thức trong Blueprint khớp code.

#### P05-T10 — Màn Progress
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-FB-01, FR-BOT-07 · **Depends on:** P05-T09

- **Mục tiêu:** Nghiệp vụ: thấy tiến bộ thật. Kỹ thuật: thẻ metric + xu hướng 14/30 ngày.
- **Học trước:** Biểu đồ (SVG/Recharts hoặc tự vẽ nhẹ); Hiển thị sampleSize
- **Các bước:**
  1. Thẻ: ghi nhớ, recall, vận dụng, lỗi lặp, hoàn thành, reuse.
  2. Biểu đồ xu hướng; tooltip công thức/giới hạn.
  3. Trạng thái 'chưa đủ dữ liệu'.
- **File/module dự kiến:** `frontend/src/pages/Progress.tsx`
- **Input/Output & Business rules:** Rule BR-24.
- **Technical requirements & edge cases:** Không có dữ liệu.
- **Acceptance Criteria:**
  - **Given** Có 30 ngày dữ liệu, **When** mở Progress, **Then** hiển thị xu hướng và giới hạn từng chỉ số.
- **Test cases / verification:** Vitest snapshot; Playwright. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Trực quan hóa dữ liệu trung thực
- **Definition of Done:** Demo Progress.

#### P05-T11 — Nhắc import: đã copy prompt nhưng chưa import sau X giờ
**Effort:** 2h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-BOT-03 · **Depends on:** P05-T08, P04-T05

- **Mục tiêu:** Nghiệp vụ: không bỏ quên bước capture. Kỹ thuật: job IMPORT_REMINDER tạo khi PROMPT_COPIED.
- **Học trước:** Delayed job
- **Các bước:**
  1. Khi copy prompt: tạo job nhắc sau 3 giờ (dedupe theo prompt).
  2. Hủy job khi import CONFIRMED.
  3. Tôn trọng ngân sách/quiet hours.
- **File/module dự kiến:** `assistant/application/ImportReminderScheduler.java`
- **Input/Output & Business rules:** Rule BR-19.
- **Technical requirements & edge cases:** Import xong trước khi nhắc.
- **Acceptance Criteria:**
  - **Given** Copy prompt lúc 20:00, **When** không import, **Then** nhắc lúc 23:00 nếu không trong quiet hours, ngược lại sáng hôm sau.
- **Test cases / verification:** Integration. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Hủy job có điều kiện
- **Definition of Done:** Nhắc import hoạt động.

#### P05-T12 — Dogfood vòng lặp đầy đủ 2 tuần và đánh giá chất lượng prompt
**Effort:** 2h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-FB-03, FR-PLAN-04 · **Depends on:** P05-T11, P05-T10

- **Mục tiêu:** Nghiệp vụ: kiểm chứng Learn→Capture→Review→Adapt thật sự chạy. Kỹ thuật: thu số liệu: % JSON hợp lệ, thời gian import, recall động có xuất hiện trong buổi học không.
- **Học trước:** A/B nhẹ; Nhật ký
- **Các bước:**
  1. Dùng đủ chu trình 14 ngày.
  2. Ghi: độ dài prompt, lỗi AI khi dùng khối DATA, thời gian từ copy đến import.
  3. Điều chỉnh template; cập nhật ADR.
- **File/module dự kiến:** `docs/dogfood/phase5-log.md`
- **Input/Output & Business rules:** Output: báo cáo + điều chỉnh.
- **Technical requirements & edge cases:** Mẫu nhỏ.
- **Acceptance Criteria:**
  - **Given** 14 ngày vòng lặp, **When** tổng kết, **Then** ≥10 buổi hoàn chỉnh và danh sách cải tiến.
- **Test cases / verification:** Manual. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Vòng phản hồi giữa dữ liệu và prompt
- **Definition of Done:** Phase gate 5: chu trình đầy đủ chạy ổn định.

---

## Phase 6 — MVP Hardening & Release

| Mục | Nội dung |
|---|---|
| **Goal** | Đưa MVP đến mức an tâm cho bạn bè: bảo mật, backup/restore, quan sát, test E2E, hiệu năng, UX và pilot. |
| **Business Value** | Có thể mời bạn bè mà không lo mất dữ liệu hoặc lộ dữ liệu. |
| **Scope** | ASVS L1, rate limit/headers, secrets, export/deletion, observability, backup offsite, E2E, perf, UX, pilot, release v1.0. |
| **Dependencies** | Phase 5 gate. |
| **Technologies** | Playwright, k6/hey, Micrometer, OWASP ASVS. |
| **Concepts to Learn** | Threat modeling; secret rotation; structured logging; restore drill; load testing; accessibility. |
| **Estimated Effort** | **37h** ≈ 7–12 tuần ở 5–3 giờ/tuần (≈9 tuần ở 4h/tuần) |
| **Phase Gate / DoD** | ASVS L1 đóng; drill #2; E2E xanh; pilot ≥3 bạn; tag v1.0.0. |
| **Demo Scenario** | Một bạn mới nhận invite, hoàn thành vòng lặp đầu tiên không cần bạn hỗ trợ; bạn thực hiện restore từ backup ngoài VPS trước mặt chính mình. |

**Interview Checkpoint**
1. Bạn đã chứng minh isolation giữa hai user thế nào?
2. Nếu bot token bị lộ, các bước xử lý là gì?
3. Log nào KHÔNG được ghi?
4. p95 hiện tại bao nhiêu và đo bằng cách nào?

**Tổng quan task:** `P06-T01`, `P06-T02`, `P06-T03`, `P06-T04`, `P06-T05`, `P06-T06`, `P06-T07`, `P06-T08`, `P06-T09`, `P06-T10`, `P06-T11`

#### P06-T01 — Rà soát bảo mật theo OWASP ASVS L1 và cập nhật threat model
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-SEC-01 · **Depends on:** P05-T12

- **Mục tiêu:** Nghiệp vụ: yên tâm cho bạn bè dùng. Kỹ thuật: checklist ASVS L1 được tick kèm bằng chứng.
- **Học trước:** OWASP ASVS (mức 1); STRIDE
- **Các bước:**
  1. Duyệt từng nhóm: Authentication, Session, Access Control, Validation, Cryptography, Error handling, Logging, Config.
  2. Cập nhật threat model STRIDE cho 4 luồng: auth, import, webhook, prompt generation.
  3. Mỗi lỗ hổng → issue có mức độ; sửa mức High/Medium trước release.
  4. Quét phụ thuộc (Dependabot / OWASP Dependency-Check).
- **File/module dự kiến:** `docs/security/asvs-l1-checklist.md`; `docs/security/threat-model.md`
- **Input/Output & Business rules:** Output: checklist + danh sách sửa.
- **Technical requirements & edge cases:** Checklist bị tick hời hợt → yêu cầu bằng chứng (test/đường dẫn code).
- **Acceptance Criteria:**
  - **Given** Checklist ASVS L1, **When** hoàn thành, **Then** không còn mục High/Medium mở.
- **Test cases / verification:** Manual review + test bổ sung cho mục thất bại. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** owasp.org/asvs
- **Sau khi AI triển khai, bạn phải hiểu:** Threat modeling bằng STRIDE
- **Definition of Done:** Báo cáo bảo mật đóng.

#### P06-T02 — Rate limiting, abuse control, security headers, CORS/CSP
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-SEC-01, FR-ID-01 · **Depends on:** P06-T01

- **Mục tiêu:** Nghiệp vụ: chống lạm dụng. Kỹ thuật: giới hạn theo user/IP cho /auth, /imports, /prompt.
- **Học trước:** Token bucket; CSP; CORS
- **Các bước:**
  1. Bộ lọc rate limit trong bộ nhớ (1 instance) với giới hạn cấu hình.
  2. Header: CSP (cho phép telegram-web-app.js), X-Content-Type-Options, Referrer-Policy; HSTS qua Caddy.
  3. CORS chỉ cho origin Mini App.
  4. Giới hạn kích thước body toàn cục.
- **File/module dự kiến:** `platform/web/RateLimitFilter.java`; `deploy/Caddyfile`
- **Input/Output & Business rules:** Rule BR-26.
- **Technical requirements & edge cases:** Rate limit chặn nhầm user qua NAT.
- **Acceptance Criteria:**
  - **Given** Gửi 100 request /auth trong 10s, **When** thực thi, **Then** bị 429 sau ngưỡng.
- **Test cases / verification:** Integration; Manual: kiểm tra header bằng curl -I. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** MDN: CSP, CORS
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao CORS không thay thế xác thực
- **Definition of Done:** Header và rate limit được kiểm chứng.

#### P06-T03 — Quản lý secret và diễn tập xoay vòng (bot token, webhook secret, DB)
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-SEC-01 · **Depends on:** P06-T01

- **Mục tiêu:** Nghiệp vụ: biết xử lý khi lộ khóa. Kỹ thuật: quy trình + diễn tập thật.
- **Học trước:** Secret hygiene; Rotation
- **Các bước:**
  1. Liệt kê mọi secret và nơi lưu.
  2. Diễn tập: revoke bot token qua BotFather → cập nhật .env.prod → restart → setWebhook lại.
  3. Diễn tập xoay secret_token webhook và mật khẩu DB.
  4. Bật secret scanning của GitHub.
- **File/module dự kiến:** `docs/ops/secrets.md`
- **Input/Output & Business rules:** Output: runbook xoay vòng đã thử.
- **Technical requirements & edge cases:** Quên cập nhật webhook sau khi đổi token.
- **Acceptance Criteria:**
  - **Given** Giả định bot token bị lộ, **When** thực hiện runbook, **Then** bot hoạt động lại trong ≤30 phút.
- **Test cases / verification:** Diễn tập thật. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** core.telegram.org (BotFather /revoke)
- **Sau khi AI triển khai, bạn phải hiểu:** Kế hoạch ứng phó sự cố
- **Definition of Done:** Runbook xoay secret đã chạy thật.

#### P06-T04 — Data export (JSON) và Account deletion
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-ID-06, FR-ID-07 · **Depends on:** P06-T01

- **Mục tiêu:** Nghiệp vụ: người dùng làm chủ dữ liệu. Kỹ thuật: GET /me/export, DELETE /me.
- **Học trước:** Streaming JSON; Cascade delete; GDPR-style principles (tham khảo)
- **Các bước:**
  1. Export: toàn bộ dữ liệu user (kèm schema version) dạng file JSON.
  2. Delete: yêu cầu xác nhận hai bước; xóa dữ liệu mọi bảng theo thứ tự FK; thu hồi session; hủy job.
  3. Ghi audit tối thiểu không PII (user_hash, thời điểm).
  4. Gửi tin xác nhận qua bot.
- **File/module dự kiến:** `identity/application/ExportService.java`; `identity/application/DeletionService.java`
- **Input/Output & Business rules:** Rule BR-25.
- **Technical requirements & edge cases:** Xóa giữa lúc có job đang chạy; dữ liệu mồ côi.
- **Acceptance Criteria:**
  - **Given** User đã xác nhận xóa, **When** thực hiện, **Then** không còn hàng nào có user_id đó ở mọi bảng.
- **Test cases / verification:** Integration quét toàn bộ bảng bằng information_schema. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Thiết kế xóa dữ liệu xuyên module
- **Definition of Done:** Test quét bảng pass.

#### P06-T05 — Observability: log JSON, correlation ID, metrics, dashboard nhẹ
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-OBS-01 · **Depends on:** P05-T12

- **Mục tiêu:** Nghiệp vụ: gỡ lỗi nhanh. Kỹ thuật: log JSON + correlationId cho request, update, job.
- **Học trước:** MDC; Micrometer; Structured logging
- **Các bước:**
  1. Filter gán correlationId (từ header hoặc sinh mới); thêm vào MDC và response header.
  2. Update Telegram và job cũng có correlationId.
  3. Metrics: số import lỗi, job lag, thời gian attempt; Actuator metrics bảo vệ bằng token.
  4. Dashboard đơn giản (log + trang admin) — chưa cần Prometheus/Grafana.
- **File/module dự kiến:** `platform/web/CorrelationIdFilter.java`; `logback-spring.xml`
- **Input/Output & Business rules:** Rule: không log token/initData/nội dung học đầy đủ.
- **Technical requirements & edge cases:** Log lộ PII/secret.
- **Acceptance Criteria:**
  - **Given** Một import lỗi, **When** tra log theo correlationId, **Then** thấy toàn bộ dòng liên quan và không có secret.
- **Test cases / verification:** Test log không chứa token (regex). Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Micrometer docs
- **Sau khi AI triển khai, bạn phải hiểu:** 3 trụ cột observability ở quy mô nhỏ
- **Definition of Done:** Debugging Lab chạy được dựa trên log.

#### P06-T06 — Backup tự động ra ngoài VPS, restore drill #2 và runbook
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-REL-02 · **Depends on:** P01-T12, P05-T12

- **Mục tiêu:** Nghiệp vụ: không mất dữ liệu học. Kỹ thuật: backup hằng ngày + giữ 14 bản + kiểm tra restore.
- **Học trước:** Backup 3-2-1 (rút gọn); Mã hóa backup; Kiểm tra toàn vẹn
- **Các bước:**
  1. Backup mã hóa đẩy lên kho ngoài VPS (nhà cung cấp object storage; kiểm tra giá/free tier tại thời điểm chọn).
  2. Giữ 14 bản hằng ngày + 8 tuần hằng tuần.
  3. Restore drill #2 từ bản ngoài VPS vào máy sạch, đo RTO.
  4. Cảnh báo khi backup thất bại 2 ngày liên tiếp.
- **File/module dự kiến:** `deploy/backup.sh`; `docs/ops/runbook.md`
- **Input/Output & Business rules:** Rule NFR-REL-02: RPO ≤24h, RTO ≤4h.
- **Technical requirements & edge cases:** Khóa giải mã mất; backup rỗng do lỗi script.
- **Acceptance Criteria:**
  - **Given** VPS bị xóa, **When** restore từ backup ngoài, **Then** hệ thống chạy lại với dữ liệu hôm qua trong ≤4h.
- **Test cases / verification:** Drill thật. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** PostgreSQL docs
- **Sau khi AI triển khai, bạn phải hiểu:** Backup chưa test = chưa có
- **Definition of Done:** Drill #2 có số đo.

#### P06-T07 — Regression + E2E: các hành trình cốt lõi
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-TST-01 · **Depends on:** P05-T12

- **Mục tiêu:** Nghiệp vụ: yên tâm sửa code. Kỹ thuật: E2E 5 hành trình với dữ liệu seed.
- **Học trước:** Playwright; Test pyramid
- **Các bước:**
  1. Hành trình: onboarding invite, copy prompt, import→confirm, ôn 1 phiên, đổi settings.
  2. Dev-mode cho phép bơm initData giả hợp lệ bằng token test (chỉ ở profile test).
  3. Chạy trong CI (nightly + trước release).
  4. Gắn test vào Traceability Matrix.
- **File/module dự kiến:** `e2e/*`; `frontend/playwright.config.ts`
- **Input/Output & Business rules:** Rule: profile test không tồn tại trong prod.
- **Technical requirements & edge cases:** E2E flaky.
- **Acceptance Criteria:**
  - **Given** Bản build release, **When** chạy E2E, **Then** 5 hành trình xanh.
- **Test cases / verification:** CI nightly. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** playwright.dev
- **Sau khi AI triển khai, bạn phải hiểu:** Test pyramid: vì sao ít E2E
- **Definition of Done:** E2E xanh 10 lần liên tục.

#### P06-T08 — Đo hiệu năng, rà soát truy vấn, load smoke
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-PERF-01 · **Depends on:** P06-T05

- **Mục tiêu:** Nghiệp vụ: nhanh đủ dùng. Kỹ thuật: đo p95 với dữ liệu giả 5.000 item/ 20.000 attempt.
- **Học trước:** EXPLAIN ANALYZE; k6/hey
- **Các bước:**
  1. Seed dữ liệu giả; chạy k6 nhẹ trên 5 endpoint chính.
  2. EXPLAIN các truy vấn queue/library/metrics; thêm index nếu cần.
  3. Ghi baseline vào Chương 16.
- **File/module dự kiến:** `docs/perf/baseline.md`
- **Input/Output & Business rules:** Rule NFR-PERF-01.
- **Technical requirements & edge cases:** Tối ưu sớm không cần thiết.
- **Acceptance Criteria:**
  - **Given** 5.000 item, **When** đo, **Then** p95 đọc ≤300ms.
- **Test cases / verification:** Bảng đo trước/sau. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** PostgreSQL docs: EXPLAIN
- **Sau khi AI triển khai, bạn phải hiểu:** Đo trước khi tối ưu
- **Definition of Done:** Baseline có số đo.

#### P06-T09 — Đánh bóng UX: trạng thái rỗng/lỗi, a11y cơ bản, Telegram Desktop, dark mode
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-BOT-08, NFR-UX-01 · **Depends on:** P05-T12

- **Mục tiêu:** Nghiệp vụ: dùng thoải mái. Kỹ thuật: rà soát từng màn.
- **Học trước:** WCAG cơ bản; Responsive
- **Các bước:**
  1. Empty/error/loading cho mọi màn.
  2. Tương phản, focus, kích thước vùng chạm ≥44px.
  3. Kiểm tra Telegram Desktop và 2 kích thước điện thoại.
  4. Theo themeParams (sáng/tối).
- **File/module dự kiến:** `frontend/**`
- **Input/Output & Business rules:** Rule NFR-UX-01.
- **Technical requirements & edge cases:** Bàn phím che input trên mobile.
- **Acceptance Criteria:**
  - **Given** Danh sách màn, **When** rà soát, **Then** không còn màn trắng/lỗi thô.
- **Test cases / verification:** Checklist thủ công. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** web.dev/accessibility
- **Sau khi AI triển khai, bạn phải hiểu:** Accessibility giúp cả người dùng bình thường
- **Definition of Done:** Checklist UX đóng.

#### P06-T10 — Thử nghiệm với 3–5 bạn bè: onboarding, phản hồi, xử lý lỗi
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-ID-05, FR-ID-04 · **Depends on:** P06-T02, P06-T04, P06-T07

- **Mục tiêu:** Nghiệp vụ: kiểm chứng giá trị với người khác. Kỹ thuật: mời bằng invite, theo dõi lỗi.
- **Học trước:** Quy trình pilot; Hỗ trợ người dùng
- **Các bước:**
  1. Gửi invite 1:1, hướng dẫn 1 trang (cách dùng prompt/import).
  2. Thu phản hồi sau 3 và 7 ngày.
  3. Phân loại lỗi: blocker/major/minor; sửa blocker.
  4. Kiểm tra data isolation thực tế (hai bạn không thấy dữ liệu nhau).
- **File/module dự kiến:** `docs/pilot/feedback.md`
- **Input/Output & Business rules:** Output: báo cáo pilot.
- **Technical requirements & edge cases:** Bạn bè dùng nền tảng AI khác ChatGPT/Claude.
- **Acceptance Criteria:**
  - **Given** 3 bạn dùng 7 ngày, **When** tổng kết, **Then** ≥2 người hoàn thành ≥3 vòng lặp.
- **Test cases / verification:** Manual. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Product feedback
- **Definition of Done:** Báo cáo pilot xong.

#### P06-T11 — Checklist release MVP, tag v1.0, đóng băng tài liệu
**Effort:** 2h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-MNT-01, NFR-TST-01 · **Depends on:** P06-T10, P06-T06, P06-T08, P06-T09, P06-T03, P06-T05

- **Mục tiêu:** Nghiệp vụ: chốt MVP. Kỹ thuật: tag, changelog, đối chiếu Traceability.
- **Học trước:** Release management
- **Các bước:**
  1. Chạy Consistency Review lần cuối: mọi FR có task+test đạt.
  2. Cập nhật README/Runbook/ADR.
  3. Tag v1.0.0 và deploy bằng pipeline chuẩn.
  4. Lập backlog Post-MVP.
- **File/module dự kiến:** `CHANGELOG.md`; `docs/*`
- **Input/Output & Business rules:** Output: bản phát hành MVP.
- **Technical requirements & edge cases:** Bỏ sót tài liệu.
- **Acceptance Criteria:**
  - **Given** Tất cả phase gate đạt, **When** tag v1.0.0, **Then** deploy thành công và smoke test xanh.
- **Test cases / verification:** Release checklist. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Semantic versioning và release notes
- **Definition of Done:** MVP hoàn thành.

---

## Phase 7 — AI Automation (Post-MVP)

| Mục | Nội dung |
|---|---|
| **Goal** | Giảm copy/paste bằng MCP connector có chọn lọc; chỉ dùng AI API khi nghiệp vụ thật sự cần. |
| **Business Value** | Trải nghiệm mượt hơn nhưng không bắt buộc; vẫn giữ nguyên nguyên tắc người dùng xác nhận. |
| **Scope** | MCP read-only, OAuth/auth, draft-write tool, kiểm chứng trên ChatGPT/Claude, hardening, AI API tùy chọn, cost guard. |
| **Dependencies** | MVP v1.0 (P06-T11). |
| **Technologies** | MCP (Streamable HTTP), OAuth, tài liệu chính thức của từng nền tảng. |
| **Concepts to Learn** | MCP tools; tool annotations; OAuth cho AI client; prompt injection gián tiếp; cost guard. |
| **Estimated Effort** | **24h** ≈ 5–8 tuần ở 5–3 giờ/tuần (≈6 tuần ở 4h/tuần) |
| **Phase Gate / DoD** | Connector được xác minh bằng tài liệu chính thức; write tool chỉ tạo draft; kill switch thử. |
| **Demo Scenario** | Trong ChatGPT hoặc Claude, bật connector Revo → 'lấy prompt hôm nay' → luyện → 'gửi kết quả về Revo' → xác nhận trong Mini App. |

**Interview Checkpoint**
1. MCP khác REST ở điểm nào?
2. Vì sao write tool chỉ tạo bản nháp?
3. Prompt injection gián tiếp qua dữ liệu KB là gì?
4. Bạn ngăn chi phí AI vượt ngân sách bằng cơ chế nào?

**Tổng quan task:** `P07-T01`, `P07-T02`, `P07-T03`, `P07-T04`, `P07-T05`, `P07-T06`, `P07-T07`

#### P07-T01 — MCP server tối thiểu (chỉ đọc): get_today_prompt, get_review_context
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-PLAN-04, FR-FB-03 · **Depends on:** P06-T11

- **Mục tiêu:** Nghiệp vụ: AI lấy prompt/ngữ cảnh mà không cần copy/paste. Kỹ thuật: endpoint /mcp trên HTTPS 443.
- **Học trước:** Model Context Protocol (Streamable HTTP); Tool annotations readOnlyHint
- **Các bước:**
  1. Chọn SDK MCP Java chính thức và xác minh phiên bản/tương thích Spring Boot tại thời điểm làm.
  2. Khai báo 2 tool chỉ-đọc với readOnlyHint=true và mô tả theo kiểu 'Use this when…'.
  3. Trả dữ liệu đã giới hạn kích thước và nằm trong khối DATA.
  4. Không dùng cổng khác 443 (Claude không hỗ trợ cổng tùy chỉnh cho connector).
- **File/module dự kiến:** `mcp/**`
- **Input/Output & Business rules:** Rule BR-22.
- **Technical requirements & edge cases:** Tool trả quá nhiều dữ liệu; tool description gây gọi nhầm.
- **Acceptance Criteria:**
  - **Given** Connector kết nối, **When** gọi get_today_prompt, **Then** trả đúng prompt của user đã xác thực.
- **Test cases / verification:** Integration + MCP Inspector. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** modelcontextprotocol.io; support.claude.com (custom connectors); developers.openai.com (developer mode)
- **Sau khi AI triển khai, bạn phải hiểu:** MCP là gì và khác REST thế nào; Rủi ro khi để AI gọi tool
- **Definition of Done:** Tool chỉ-đọc hoạt động với ít nhất một nền tảng.

#### P07-T02 — Xác thực cho MCP (OAuth) và ánh xạ sang user nội bộ
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-ID-04, NFR-SEC-01 · **Depends on:** P07-T01

- **Mục tiêu:** Nghiệp vụ: AI chỉ thấy dữ liệu của chính user. Kỹ thuật: quy trình cấp token cho connector gắn với user nội bộ.
- **Học trước:** OAuth 2.1 / PKCE cho MCP; Authorization server riêng vs dùng Telegram login
- **Các bước:**
  1. Phân tích 2 phương án: tự dựng OAuth mức tối thiểu hoặc header API key cá nhân (Claude hỗ trợ request headers; ChatGPT hỗ trợ OAuth/không xác thực) — chọn và ghi ADR.
  2. Token có scope tối thiểu (read:context, write:draft) và thu hồi được.
  3. Kiểm tra redirect URI theo tài liệu từng nền tảng tại thời điểm làm.
- **File/module dự kiến:** `mcp/auth/**`; `docs/adr/ADR-0xx-mcp-auth.md`
- **Input/Output & Business rules:** Rule BR-02.
- **Technical requirements & edge cases:** Token bị lộ; scope quá rộng.
- **Acceptance Criteria:**
  - **Given** Token user A, **When** gọi tool, **Then** chỉ thấy dữ liệu A.
- **Test cases / verification:** IDOR test cho MCP. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** MCP Authorization spec
- **Sau khi AI triển khai, bạn phải hiểu:** Ủy quyền cho AI client
- **Definition of Done:** ADR được chấp thuận và test IDOR pass.

#### P07-T03 — Tool ghi nháp: submit_session_draft (luôn cần user xác nhận trong Revo)
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-IMP-03, FR-IMP-04 · **Depends on:** P07-T02

- **Mục tiêu:** Nghiệp vụ: giảm copy/paste nhưng giữ nguyên nguyên tắc 'AI→Revo kiểm tra→User xác nhận→Backend lưu'. Kỹ thuật: tool tạo import ở trạng thái VALIDATED, không tự confirm.
- **Học trước:** Draft/confirm pattern; Write tool confirmation
- **Các bước:**
  1. Tool nhận JSON session v1, đi qua cùng pipeline validate/idempotency như POST /imports.
  2. Trả importId + liên kết mở Mini App để xác nhận.
  3. Giới hạn tần suất; log đầy đủ.
- **File/module dự kiến:** `mcp/tools/SubmitSessionDraft.java`
- **Input/Output & Business rules:** Rule BR-04, BR-05.
- **Technical requirements & edge cases:** AI gọi lặp; payload độc.
- **Acceptance Criteria:**
  - **Given** AI gọi tool 2 lần cùng payload, **When** thực thi, **Then** 1 import duy nhất.
- **Test cases / verification:** Integration + fixture độc. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Vì sao write tool không được confirm thay người dùng
- **Definition of Done:** Không có đường ghi KB bỏ qua xác nhận.

#### P07-T04 — Kiểm chứng connector ChatGPT (developer mode) và Claude (custom connector); cập nhật Feasibility Matrix
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-IMP-03 · **Depends on:** P07-T03

- **Mục tiêu:** Nghiệp vụ: biết nền tảng nào thực sự chạy. Kỹ thuật: kịch bản test end-to-end trên cả hai.
- **Học trước:** Developer mode ChatGPT; Custom connector Claude
- **Các bước:**
  1. Thêm connector trên cả hai nền tảng (UI có thể đã đổi → làm theo trợ giúp chính thức).
  2. Chạy kịch bản: lấy prompt → luyện → submit draft → xác nhận trong Revo.
  3. Ghi giới hạn thực tế (quota, xác nhận ghi, Voice Mode có dùng được connector không).
- **File/module dự kiến:** `docs/ai/feasibility-matrix.md`
- **Input/Output & Business rules:** Output: ma trận cập nhật với trạng thái Verified.
- **Technical requirements & edge cases:** UI thay đổi; plan không còn quyền.
- **Acceptance Criteria:**
  - **Given** Hai nền tảng, **When** chạy kịch bản, **Then** ghi rõ chạy/không chạy kèm ngày kiểm tra.
- **Test cases / verification:** Manual. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Trợ giúp chính thức hai nền tảng
- **Sau khi AI triển khai, bạn phải hiểu:** Đừng giả định khả năng tích hợp
- **Definition of Done:** Ma trận được xác minh.

#### P07-T05 — Hardening prompt injection & an toàn tool cho MCP
**Effort:** 3h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-SEC-01 · **Depends on:** P07-T03

- **Mục tiêu:** Nghiệp vụ: AI bị lừa vẫn không gây hại lớn. Kỹ thuật: giới hạn tool, kiểm tra đầu vào/đầu ra, giảm dữ liệu trả về.
- **Học trước:** OWASP LLM Top 10; Least privilege
- **Các bước:**
  1. Rà soát mô tả tool; thêm cảnh báo trong DATA.
  2. Giới hạn ghi: chỉ draft; không có tool xóa.
  3. Thêm test fixture 'tool poisoning'.
- **File/module dự kiến:** `docs/security/mcp-threats.md`
- **Input/Output & Business rules:** Rule BR-22.
- **Technical requirements & edge cases:** Dữ liệu cũ trong KB chứa chỉ thị độc.
- **Acceptance Criteria:**
  - **Given** KB chứa chuỗi chỉ thị độc, **When** tool trả dữ liệu, **Then** nằm trong DATA và không làm AI gọi tool ngoài phạm vi trong test.
- **Test cases / verification:** Manual red-team nhẹ. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** owasp.org/llm
- **Sau khi AI triển khai, bạn phải hiểu:** Prompt injection gián tiếp
- **Definition of Done:** Báo cáo mối đe dọa MCP.

#### P07-T06 — AI API tùy chọn để chấm câu trả lời mở (feature flag, cache, ngân sách)
**Effort:** 4h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** FR-EX-05 · **Depends on:** P07-T05

- **Mục tiêu:** Nghiệp vụ: chấm tự động khi thật sự cần. Kỹ thuật: gọi API chỉ cho UNSURE và khi user bật.
- **Học trước:** Chi phí token; Cache; Feature flag
- **Các bước:**
  1. Chỉ gọi cho kết quả UNSURE; đầu ra JSON có schema.
  2. Cache theo (đáp án chuẩn hóa, exercise).
  3. Trần chi phí tháng; vượt → tắt tự động.
  4. Xác minh giá/giới hạn tại thời điểm làm; không giả định.
- **File/module dự kiến:** `exercise/infra/AiGradingClient.java`
- **Input/Output & Business rules:** Rule NFR-COST-01.
- **Technical requirements & edge cases:** Chi phí vượt; thay đổi API.
- **Acceptance Criteria:**
  - **Given** Chi phí tháng chạm trần, **When** có câu UNSURE mới, **Then** fallback self-assess.
- **Test cases / verification:** Integration với mock. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** Tài liệu API chính thức của nhà cung cấp đã chọn
- **Sau khi AI triển khai, bạn phải hiểu:** Cost guard
- **Definition of Done:** Chi phí được giới hạn bằng cơ chế.

#### P07-T07 — Cost guard và kill switch cho mọi tích hợp AI
**Effort:** 2h (gồm triển khai bởi AI, review, debugging, verify, học) · **Requirement:** NFR-COST-01 · **Depends on:** P07-T06

- **Mục tiêu:** Nghiệp vụ: không bị bất ngờ hóa đơn. Kỹ thuật: bộ đếm chi phí + công tắc tắt.
- **Học trước:** Circuit breaker; Budget alert
- **Các bước:**
  1. Ghi chi phí ước tính mỗi lần gọi.
  2. Cảnh báo ở 50% và 80% ngân sách.
  3. Kill switch qua cấu hình + lệnh bot của owner.
- **File/module dự kiến:** `assistant/application/BudgetGuard.java`
- **Input/Output & Business rules:** Rule NFR-COST-01.
- **Technical requirements & edge cases:** Đếm sai.
- **Acceptance Criteria:**
  - **Given** Chạm 80% ngân sách, **When** tính toán, **Then** owner nhận cảnh báo.
- **Test cases / verification:** Integration. Kết quả mong đợi: các Then ở trên đều đạt và CI xanh.
- **Tài liệu cần đọc:** —
- **Sau khi AI triển khai, bạn phải hiểu:** Giám sát chi phí như một NFR
- **Definition of Done:** Kill switch được thử.

