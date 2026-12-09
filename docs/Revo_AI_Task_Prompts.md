# Revo — AI Task Prompts (Vibe Coding Pack)

Mỗi task trong Roadmap có **một prompt dán thẳng** cho AI coding tool (Claude Code, Cursor, Codex…) và **checklist review 10%** của bạn.
Tổng 88 task: Tier A (đọc từng dòng) **26**, Tier B **38**, Tier C (chạy & xem) **24**.

**Cách dùng một task (6 bước, chi tiết ở `Revo_Vibe_Coding_Playbook.md`):**
1. `git switch -c feat/<task-id>-<slug>` từ `main` mới nhất.
2. Mở phiên AI **mới** (context sạch), dán prompt của task.
3. Cho AI chạy; yêu cầu nó dừng và hỏi nếu mơ hồ.
4. Chạy lệnh verify chuẩn; đọc báo cáo của AI.
5. Review theo Tier (khối "Review của bạn").
6. Merge qua PR khi CI xanh; ghi 3 dòng vào `docs/learning-log.md`.

> Prompt đã chèn sẵn BR liên quan, AC, edge case và ràng buộc. Nếu AI làm sai 2 lần liên tiếp, đừng vá tiếp: bỏ nhánh, siết prompt (thêm ví dụ/ràng buộc) và làm lại.


---

## Phase 0 — Product Foundation & Technical PoC

### P00-T01 — Profile file lộ trình Speaking thật và viết parser spike  `Tier C` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.0,1,9; AI_Integration_Guide; Telegram_Integration_Guide.

TASK P00-T01 — Profile file lộ trình Speaking thật và viết parser spike
Điều kiện: các task không đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: biết chắc cấu trúc file Khoa_02 (182 ngày, 155 lesson + 27 review, 16/11/2026–16/05/2027). Kỹ thuật: parser spike trích <script id="data"> thành model nội bộ.

YÊU CẦU LIÊN QUAN
- FR-PLAN-01: Import file lộ trình Speaking hiện có (HTML 'econ-prompts' chứa JSON 182 ngày) với validate & preview.
BUSINESS RULES ÁP DỤNG
- BR-23: Lịch học không tự dời; học bù/bỏ qua là hành động chủ động của user.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Mở file, xác nhận JSON nhúng ở thẻ script id=data với khóa key/headline/desc/days[n,date,phase,title,kind,prompt].
2. Viết script jshell/JUnit đọc JSON, đếm kind, kiểm tra ngày liên tục, độ dài prompt (min 1.522 / max 2.342 ký tự).
3. Liệt kê field có thể parse từ prompt lesson: Topic, Goal, Recall from earlier, Expressions (max 3), Grammar focus, Role-play, Interview question, Success criteria.
4. Ghi 'Roadmap Source Profile' vào docs/discovery/roadmap-profile.md, kể cả bất thường (Day 181 là review rơi vào thứ Bảy; một số tuần bị cắt ngang phase).

FILE/MODULE DỰ KIẾN: docs/discovery/roadmap-profile.md; spikes/roadmap-parser/*
INPUT/OUTPUT & RULES: Input: Khoa_02_English_Speaking_182_Ngay.html. Output: profile + danh sách field. Rule: không sửa file nguồn.
EDGE CASES CẦN XỬ LÝ: File có thể đổi format ở khóa sau → parser phải version hóa (source_format='econ-prompts-v1'). Ký tự Việt phải đọc UTF-8.

ACCEPTANCE CRITERIA
- Given Có file lộ trình gốc, When chạy parser spike, Then in ra 182 ngày, 155 lesson, 27 review, ngày đầu 2026-11-16, ngày cuối 2027-05-16.

TEST PHẢI VIẾT (và phải chạy xanh): Unit: ngày liên tục không thiếu/trùng; Unit: mọi ngày kind=lesson có đủ 8 field; Manual: đối chiếu 3 ngày ngẫu nhiên với giao diện HTML.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `docs/discovery/roadmap-profile.md`, `spikes/roadmap-parser/*` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Hiểu vì sao parse từ JSON nhúng chắc hơn scrape DOM · Biết giới hạn của field parse từ văn bản tự do
- Verify: lệnh test CI xanh + Unit: ngày liên tục không thiếu/trùng.
- Gợi ý red flag riêng task: File có thể đổi format ở khóa sau → parser phải version hóa (source_format='econ-prompts-v1'). Ký tự Việt phải đọc UTF-8.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P00-T02 — Soạn Export Instructions và JSON Schema revo.session v0 + mẫu dữ liệu  `Tier B` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.0,1,9; AI_Integration_Guide; Telegram_Integration_Guide.

TASK P00-T02 — Soạn Export Instructions và JSON Schema revo.session v0 + mẫu dữ liệu
Điều kiện: các task P00-T01 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: AI xuất kết quả buổi học theo format Revo. Kỹ thuật: schema v0 + khối Export Instructions gắn cuối prompt.

YÊU CẦU LIÊN QUAN
- FR-IMP-01: JSON Schema có version (revo.session v1) và quy tắc tương thích ngược.
- FR-IMP-06: Phân biệt câu nói thực tế, lỗi sai thực tế, Native version và ví dụ do AI tạo.
- FR-EX-06: Ưu tiên bài tập AI tạo sẵn sau buổi Speaking (exercises[] trong import); không gọi API cho mỗi câu.
BUSINESS RULES ÁP DỤNG
- BR-09: Không lưu transcript/audio. Giới hạn (assumption): payload ≤ 200 KB, summary ≤ 1.500 ký tự, ≤ 40 items/session, ≤ 5 examples/item.
- BR-06: Mỗi phần tử có provenance ∈ {LEARNER_UTTERANCE, LEARNER_MISTAKE, NATIVE_VERSION, AI_EXAMPLE}; AI_EXAMPLE không bao giờ được tính là câu người học đã nói.
- BR-12: Rating ∈ {AGAIN,HARD,GOOD,EASY}. Trả lời text khác đáp án mẫu → UNSURE và để user tự đánh giá, không tự động AGAIN.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Viết schema v0: schema, schema_version, prompt_token, session{platform,lesson,session_date,duration_min,summary,success_criteria_met}, items[], mistakes[], weaknesses[], exercises[], reuse_observations[].
2. Định nghĩa enum provenance (LEARNER_UTTERANCE, LEARNER_MISTAKE, NATIVE_VERSION, AI_EXAMPLE) và giới hạn độ dài.
3. Viết Export Instructions ≤ 1.800 ký tự: yêu cầu CHỈ xuất 1 khối JSON, không chép transcript, đánh dấu provenance trung thực.
4. Tạo 3 file mẫu: valid-minimal, valid-full, invalid (thiếu provenance, vượt giới hạn).

FILE/MODULE DỰ KIẾN: contracts/session.v0.schema.json; contracts/examples/*.json; docs/ai/export-instructions.md
INPUT/OUTPUT & RULES: Input: nhu cầu MVP-03/04/05. Output: schema + instructions + 3 mẫu. Rule: không có trường chứa transcript/audio.
EDGE CASES CẦN XỬ LÝ: AI có thể bọc JSON trong markdown fence hoặc thêm lời dẫn → parser phải chịu được (tách fence) nhưng schema chỉ định nghĩa JSON thuần.

ACCEPTANCE CRITERIA
- Given Có schema v0 và mẫu valid, When validate bằng công cụ JSON Schema bất kỳ, Then valid-* pass, invalid lỗi đúng chỗ.

TEST PHẢI VIẾT (và phải chạy xanh): Validate 3 mẫu bằng validator CLI/online offline; Review chéo: mỗi field có mô tả và giới hạn.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `contracts/session.v0.schema.json`, `contracts/examples/*.json`, `docs/ai/export-instructions.md` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Vì sao provenance là bắt buộc · Vì sao schema phải có version ngay từ đầu
- Verify: lệnh test CI xanh + Validate 3 mẫu bằng validator CLI/online offline.
- Gợi ý red flag riêng task: AI có thể bọc JSON trong markdown fence hoặc thêm lời dẫn → parser phải chịu được (tách fence) nhưng schema chỉ định nghĩa JSON thuần.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P00-T03 — Kiểm chứng Level 1: ChatGPT Plus và Claude Pro xuất JSON đúng contract  `Tier B` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.0,1,9; AI_Integration_Guide; Telegram_Integration_Guide.

TASK P00-T03 — Kiểm chứng Level 1: ChatGPT Plus và Claude Pro xuất JSON đúng contract
Điều kiện: các task P00-T02 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: xác nhận MVP chạy được không cần API trả phí. Kỹ thuật: đo tỷ lệ JSON hợp lệ và các lỗi thường gặp.

YÊU CẦU LIÊN QUAN
- FR-IMP-02: Validation + normalization khi dán JSON, báo lỗi theo JSON Pointer.
- FR-EX-06: Ưu tiên bài tập AI tạo sẵn sau buổi Speaking (exercises[] trong import); không gọi API cho mỗi câu.
BUSINESS RULES ÁP DỤNG
- BR-09: Không lưu transcript/audio. Giới hạn (assumption): payload ≤ 200 KB, summary ≤ 1.500 ký tự, ≤ 40 items/session, ≤ 5 examples/item.
- BR-12: Rating ∈ {AGAIN,HARD,GOOD,EASY}. Trả lời text khác đáp án mẫu → UNSURE và để user tự đánh giá, không tự động AGAIN.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Chọn 5 buổi thật (kể cả buổi Voice nếu bạn dùng Voice) trên mỗi nền tảng; cuối buổi dán Export Instructions vào cùng chat.
2. Chạy validator trên từng output; ghi bảng: hợp lệ lần 1, cần sửa tay, lỗi điển hình, độ dài, có bịa câu nói không.
3. Thử đặt Export Instructions vào Project Instructions/Custom GPT thay vì dán cuối prompt.
4. Ghi kết quả vào AI Feasibility Matrix (đánh dấu Verified/Assumption); nếu <80% hợp lệ → chỉnh instructions và đo lại.

FILE/MODULE DỰ KIẾN: docs/ai/feasibility-matrix.md; docs/ai/poc-runs.csv
INPUT/OUTPUT & RULES: Output: bảng 10 lần chạy + quyết định Level 1 khả thi hay cần fallback (JSON nhỏ hơn / 2 bước).
EDGE CASES CẦN XỬ LÝ: Voice chat có thể không để lại transcript đủ tốt để tổng hợp; AI có thể bịa 'câu người học đã nói'; JSON quá dài bị cắt giữa chừng.

ACCEPTANCE CRITERIA
- Given 10 lần chạy đã ghi, When tính tỷ lệ hợp lệ, Then có số liệu thật, không phỏng đoán; ngưỡng đạt ≥80% sau tối đa 2 vòng chỉnh instructions.

TEST PHẢI VIẾT (và phải chạy xanh): Mỗi lần chạy chạy qua validator; Đối chiếu thủ công 3 output với trí nhớ buổi học để phát hiện bịa.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `docs/ai/feasibility-matrix.md`, `docs/ai/poc-runs.csv` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Giới hạn của LLM khi xuất cấu trúc dài · Vì sao Backend vẫn phải validate mọi thứ AI gửi
- Verify: lệnh test CI xanh + Mỗi lần chạy chạy qua validator.
- Gợi ý red flag riêng task: Voice chat có thể không để lại transcript đủ tốt để tổng hợp; AI có thể bịa 'câu người học đã nói'; JSON quá dài bị cắt giữa chừng.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P00-T04 — Telegram PoC A: bot echo qua webhook bằng tunnel HTTPS  `Tier B` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.0,1,9; AI_Integration_Guide; Telegram_Integration_Guide.

TASK P00-T04 — Telegram PoC A: bot echo qua webhook bằng tunnel HTTPS
Điều kiện: các task không đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: xác nhận chuỗi User→Bot→Backend chạy được từ máy dev. Kỹ thuật: webhook echo + kiểm tra secret header.

YÊU CẦU LIÊN QUAN
- NFR-SEC-02: Webhook chỉ chấp nhận request có X-Telegram-Bot-Api-Secret-Token đúng (so sánh constant-time).
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Tạo bot dev bằng @BotFather (/newbot), lưu token vào .env (không commit).
2. Dựng app Spring Boot tối thiểu (spike) nhận POST /telegram/webhook và trả 200.
3. Mở tunnel HTTPS (Cloudflare Tunnel hoặc ngrok), gọi setWebhook kèm secret_token 1–256 ký tự [A-Za-z0-9_-].
4. Kiểm tra header X-Telegram-Bot-Api-Secret-Token; thử gửi request giả không header → 403.
5. Gọi getWebhookInfo để xem pending_update_count và last_error.

FILE/MODULE DỰ KIẾN: spikes/telegram-echo/*; docs/telegram/poc-notes.md
INPUT/OUTPUT & RULES: Input: tin nhắn /start. Output: bot trả lời echo. Rule: webhook phải HTTPS, cổng 443/80/88/8443.
EDGE CASES CẦN XỬ LÝ: Webhook và getUpdates loại trừ nhau; tunnel đổi URL mỗi lần chạy; Telegram retry khi server trả non-2xx.

ACCEPTANCE CRITERIA
- Given Bot dev đã set webhook, When gửi /start từ Telegram, Then nhận echo trong <3s và log có update_id.
- Given Request giả không có secret header, When POST vào webhook, Then 403, không xử lý.

TEST PHẢI VIẾT (và phải chạy xanh): Manual: gửi 5 tin liên tiếp; Manual: tắt server 1 phút rồi bật lại, quan sát update được Telegram gửi lại.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `spikes/telegram-echo/*`, `docs/telegram/poc-notes.md` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Push (webhook) khác pull (getUpdates) thế nào · Vì sao cần secret_token
- Verify: lệnh test CI xanh + Manual: gửi 5 tin liên tiếp.
- Gợi ý red flag riêng task: Webhook và getUpdates loại trừ nhau; tunnel đổi URL mỗi lần chạy; Telegram retry khi server trả non-2xx.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P00-T05 — Telegram PoC B: Mini App hello + validate initData  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.0,1,9; AI_Integration_Guide; Telegram_Integration_Guide.

TASK P00-T05 — Telegram PoC B: Mini App hello + validate initData
Điều kiện: các task P00-T04 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: chứng minh nhận diện user an toàn. Kỹ thuật: Mini App React tối thiểu gửi initData, backend validate và trả tên user.

YÊU CẦU LIÊN QUAN
- FR-ID-01: Xác thực Telegram bằng initData, validate HMAC phía server, kiểm tra auth_date, từ chối dữ liệu giả/hết hạn.
BUSINESS RULES ÁP DỤNG
- BR-01: initData phải được validate server-side (HMAC), auth_date ≤ 24h; không bao giờ tin initDataUnsafe.
- BR-26: Mini App gọi API bằng Bearer token (không cookie auth) → CSRF không áp dụng; CORS chỉ cho origin của Mini App.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Dựng trang Vite tối thiểu load telegram-web-app.js, hiển thị initDataUnsafe.user chỉ để so sánh.
2. Cấu hình Menu Button/Main Mini App trỏ URL HTTPS của tunnel.
3. Backend: parse query string, bỏ hash, sắp xếp key=value theo alphabet nối bằng \n, secret = HMAC_SHA256(key='WebAppData', msg=bot_token), so sánh constant-time.
4. Thêm kiểm tra auth_date; thử sửa 1 ký tự initData → bị từ chối.
5. Ghi lại phương án chữ ký Ed25519 (Telegram public key) như lựa chọn thay thế; chưa dùng.

FILE/MODULE DỰ KIẾN: spikes/miniapp-hello/*; spikes/telegram-echo/InitDataValidator.java
INPUT/OUTPUT & RULES: Input: initData thô. Output: {valid, userId, authDate}. Rule: không bao giờ tin initDataUnsafe.
EDGE CASES CẦN XỬ LÝ: Trường trùng lặp; initData quá hạn; token của bot khác; encode URL; khoảng trắng/Unicode trong tên.

ACCEPTANCE CRITERIA
- Given Mini App mở trong Telegram, When gửi initData hợp lệ, Then backend trả tên user đúng.
- Given initData bị sửa 1 ký tự, When gửi lại, Then 401 và log lý do không lộ secret.

TEST PHẢI VIẾT (và phải chạy xanh): Unit: vector hợp lệ/không hợp lệ/hết hạn/trùng field; Manual: mở trên Telegram mobile và Desktop.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `spikes/miniapp-hello/*`, `spikes/telegram-echo/InitDataValidator.java` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Vì sao dùng bot token làm khóa gốc · Lỗ hổng nếu tin user.id từ client
- Verify: lệnh test CI xanh + Unit: vector hợp lệ/không hợp lệ/hết hạn/trùng field.
- Gợi ý red flag riêng task: Trường trùng lặp; initData quá hạn; token của bot khác; encode URL; khoảng trắng/Unicode trong tên.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P00-T06 — Mô phỏng thuật toán SRS (Fixed, Leitner, SM-2-lite) trên dữ liệu tổng hợp  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.0,1,9; AI_Integration_Guide; Telegram_Integration_Guide.

TASK P00-T06 — Mô phỏng thuật toán SRS (Fixed, Leitner, SM-2-lite) trên dữ liệu tổng hợp
Điều kiện: các task không đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: chọn thuật toán dựa trên số liệu mô phỏng. Kỹ thuật: simulator nhỏ so sánh tải ôn và retention.

YÊU CẦU LIÊN QUAN
- FR-SRS-01: Thuật toán SRS đã chọn (SM-2-lite sau Scheduler interface, log sẵn sàng cho FSRS) + trade-off.
BUSINESS RULES ÁP DỤNG
- BR-14: Interval tối đa 180 ngày trong MVP (assumption); scheduler nằm sau interface để thay bằng FSRS.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Sinh 200 thẻ giả với xác suất nhớ phụ thuộc khoảng cách ngày (mô hình mũ).
2. Cài 3 scheduler sau cùng 1 interface; mô phỏng 90 ngày với 5 thẻ mới/ngày.
3. Đo: số lượt ôn/ngày, retention thực tế, backlog tối đa.
4. Chốt ADR-006: SM-2-lite cho MVP, giữ review log đủ field để chuyển FSRS sau khi có ≥1.000 lượt ôn.

FILE/MODULE DỰ KIẾN: spikes/srs-sim/*; docs/adr/ADR-006-srs.md
INPUT/OUTPUT & RULES: Output: bảng so sánh + khuyến nghị. Rule: mô phỏng chỉ là minh họa, không phải bằng chứng hiệu quả học thật.
EDGE CASES CẦN XỬ LÝ: Mô hình giả định có thể thiên lệch; dữ liệu thật ít (vài người dùng) nên không thể tối ưu tham số FSRS ngay.

ACCEPTANCE CRITERIA
- Given Simulator đã chạy 3 thuật toán, When so sánh số liệu, Then có bảng reviews/day và retention, kèm giải thích giới hạn.

TEST PHẢI VIẾT (và phải chạy xanh): Unit: scheduler không trả interval âm hoặc vượt 180 ngày; Seeded random để tái lập kết quả.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `spikes/srs-sim/*`, `docs/adr/ADR-006-srs.md` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Khác nhau giữa ease factor và difficulty/stability/retrievability · Vì sao thuật toán nằm sau interface
- Verify: lệnh test CI xanh + Unit: scheduler không trả interval âm hoặc vượt 180 ngày.
- Gợi ý red flag riêng task: Mô hình giả định có thể thiên lệch; dữ liệu thật ít (vài người dùng) nên không thể tối ưu tham số FSRS ngay.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P00-T07 — Chọn hosting, đo độ trễ từ Việt Nam và lập ngân sách  `Tier C` · 2h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.0,1,9; AI_Integration_Guide; Telegram_Integration_Guide.

TASK P00-T07 — Chọn hosting, đo độ trễ từ Việt Nam và lập ngân sách
Điều kiện: các task không đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: chắc chắn chạy được khi máy cá nhân tắt trong ngân sách. Kỹ thuật: shortlist 3 phương án, đo RTT, chốt cấu hình ≥2 GB RAM.

YÊU CẦU LIÊN QUAN
- NFR-COST-01: Chi phí vận hành ≤ 500.000 VNĐ/tháng; MVP không phát sinh chi phí LLM API.
- NFR-REL-02: Backup DB hằng ngày, restore drill thành công ≥ 2 lần trước release; RPO ≤ 24h, RTO ≤ 4h (assumption).
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Lập bảng 3–4 phương án (VPS châu Âu/Singapore, VPS Việt Nam, PaaS) với giá tại thời điểm kiểm tra, ghi ngày kiểm tra.
2. Đo ping/HTTP RTT từ Dĩ An tới từng vùng (curl -w).
3. Ước tính RAM: JVM ~400 MB + PostgreSQL ~250 MB + Caddy ~50 MB → mục tiêu VPS 2 GB RAM.
4. Chốt phương án + đường lui; ghi vào Cost Analysis và ADR-009.

FILE/MODULE DỰ KIẾN: docs/ops/hosting-decision.md; docs/ops/budget.xlsx hoặc .md
INPUT/OUTPUT & RULES: Rule: giá hosting biến động mạnh trong 2026 (nhiều nguồn báo tăng giá) → phải kiểm tra lại ngày mua.
EDGE CASES CẦN XỬ LÝ: Gói rẻ có thể hết hàng/đổi giá; vùng gần VN có thể đắt hơn; tỷ giá thay đổi.

ACCEPTANCE CRITERIA
- Given Có shortlist và số đo RTT, When chọn phương án, Then tổng chi phí tháng ≤ 500.000 VNĐ gồm domain quy đổi tháng, có dự phòng 20%.

TEST PHẢI VIẾT (và phải chạy xanh): Manual: kiểm tra lại giá trên trang chính thức ngày chốt.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `docs/ops/hosting-decision.md`, `docs/ops/budget.xlsx hoặc .md` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Vì sao RTT ảnh hưởng số request tuần tự của Mini App
- Verify: lệnh test CI xanh + Manual: kiểm tra lại giá trên trang chính thức ngày chốt.
- Gợi ý red flag riêng task: Gói rẻ có thể hết hàng/đổi giá; vùng gần VN có thể đắt hơn; tỷ giá thay đổi.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P00-T08 — Phase gate 0: chốt ADR, Open Questions và baseline Blueprint v1.0  `Tier B` · 2h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.0,1,9; AI_Integration_Guide; Telegram_Integration_Guide.

TASK P00-T08 — Phase gate 0: chốt ADR, Open Questions và baseline Blueprint v1.0
Điều kiện: các task P00-T01, P00-T02, P00-T03, P00-T04, P00-T05, P00-T06, P00-T07 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: không bước vào code khi còn blocker. Kỹ thuật: cập nhật ADR Accepted/Rejected và Traceability baseline.

YÊU CẦU LIÊN QUAN
- NFR-MNT-01: Modular monolith: boundary test (ArchUnit) chạy trong CI; schema thay đổi chỉ qua Flyway.
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Rà từng Open Question; chuyển sang Decision hoặc Change Request.
2. Cập nhật Feasibility Matrix và ADR theo số liệu PoC.
3. Chạy lại Consistency Review checklist.
4. Gắn tag docs-baseline-1.0 và tạo issue cho Phase 1.

FILE/MODULE DỰ KIẾN: docs/adr/*; docs/Revo_Project_Blueprint.md
INPUT/OUTPUT & RULES: Output: danh sách quyết định và blocker còn lại (nếu có).
EDGE CASES CẦN XỬ LÝ: PoC ngoài kỳ vọng (ví dụ JSON hợp lệ <80%) → lập Change Request thay vì tự đổi scope.

ACCEPTANCE CRITERIA
- Given Tất cả task P00 xong, When họp review 30 phút với chính mình, Then mọi ADR của Phase 1 ở trạng thái Accepted hoặc có kế hoạch.

TEST PHẢI VIẾT (và phải chạy xanh): Checklist consistency pass 100%.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `docs/adr/*`, `docs/Revo_Project_Blueprint.md` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Khác nhau giữa Decision, Assumption và Open Question
- Verify: lệnh test CI xanh + Checklist consistency pass 100%.
- Gợi ý red flag riêng task: PoC ngoài kỳ vọng (ví dụ JSON hợp lệ <80%) → lập Change Request thay vì tự đổi scope.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.


---

## Phase 1 — Walking Skeleton

### P01-T01 — Khởi tạo monorepo, quy ước Git và PR template  `Tier C` · 2h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.4,11,18,25; Database_Design §V1–V2; Telegram_Integration_Guide §3–4.

TASK P01-T01 — Khởi tạo monorepo, quy ước Git và PR template
Điều kiện: các task P00-T08 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: nền làm việc ổn định cho 3–5 giờ/tuần. Kỹ thuật: cấu trúc backend/ frontend/ deploy/ docs/ contracts/.

YÊU CẦU LIÊN QUAN
- NFR-TST-01: Mỗi phase có test tự động cho business rule mới; CI xanh trước khi merge.
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Tạo repo, .gitignore, .editorconfig, LICENSE tạm (private).
2. Tạo cấu trúc thư mục và README khung.
3. Thêm PR template (checklist: test, migration, security, docs) và issue template.
4. Bật branch protection: main cần PR + CI xanh.

FILE/MODULE DỰ KIẾN: /.github/*; README.md; docs/; contracts/
INPUT/OUTPUT & RULES: Rule: không commit secret; commit theo Conventional Commits.
EDGE CASES CẦN XỬ LÝ: Quên .env trong .gitignore; commit nhầm token.

ACCEPTANCE CRITERIA
- Given Repo mới, When mở PR trống, Then template hiển thị checklist.

TEST PHẢI VIẾT (và phải chạy xanh): Manual: thử push trực tiếp main bị chặn.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `/.github/*`, `README.md`, `docs/`, `contracts/` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Vì sao branch nhỏ + PR nhỏ phù hợp thời gian ít
- Verify: lệnh test CI xanh + Manual: thử push trực tiếp main bị chặn.
- Gợi ý red flag riêng task: Quên .env trong .gitignore; commit nhầm token.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P01-T02 — Skeleton Spring Boot: package theo module, health, profile, ArchUnit v0  `Tier C` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.4,11,18,25; Database_Design §V1–V2; Telegram_Integration_Guide §3–4.

TASK P01-T02 — Skeleton Spring Boot: package theo module, health, profile, ArchUnit v0
Điều kiện: các task P01-T01 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: bộ khung để mọi tính năng sau cắm vào đúng module. Kỹ thuật: package com.revo.<module>, config theo profile, Actuator health.

YÊU CẦU LIÊN QUAN
- NFR-MNT-01: Modular monolith: boundary test (ArchUnit) chạy trong CI; schema thay đổi chỉ qua Flyway.
- NFR-OBS-01: Mọi request/update/job có correlationId trong log; health + job lag có thể quan sát.
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Tạo project (Spring Initializr): Web, Validation, Security, Data JPA, Flyway, PostgreSQL driver, Actuator.
2. Tạo package: identity, plan, capture, knowledge, exercise, review, assistant, telegram, progress, platform.
3. Mỗi module có sub-package api (public facade), domain, application, infra; chỉ api được module khác gọi.
4. Viết ArchUnit test: không module nào phụ thuộc vào infra/domain của module khác.
5. Cấu hình application-{local,test,prod}.yml, bật /actuator/health.

FILE/MODULE DỰ KIẾN: backend/pom.xml; backend/src/main/java/com/revo/**; backend/src/test/java/.../ArchitectureTest.java
INPUT/OUTPUT & RULES: Rule: dependency chỉ đi qua api package; platform không phụ thuộc module nghiệp vụ.
EDGE CASES CẦN XỬ LÝ: Vòng phụ thuộc giữa module; entity bị rò rỉ ra API.

ACCEPTANCE CRITERIA
- Given Có ArchUnit test, When thêm import infra của module khác, Then test fail ở CI.

TEST PHẢI VIẾT (và phải chạy xanh): Unit: ArchitectureTest; Manual: GET /actuator/health = UP.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `backend/pom.xml`, `backend/src/main/java/com/revo/**`, `backend/src/test/java/.../ArchitectureTest.java` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Modular monolith ≠ một cục package lộn xộn · Ý nghĩa của public API package
- Verify: lệnh test CI xanh + Unit: ArchitectureTest.
- Gợi ý red flag riêng task: Vòng phụ thuộc giữa module; entity bị rò rỉ ra API.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P01-T03 — PostgreSQL bằng Docker Compose, Flyway V1 và nền Testcontainers  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.4,11,18,25; Database_Design §V1–V2; Telegram_Integration_Guide §3–4.

TASK P01-T03 — PostgreSQL bằng Docker Compose, Flyway V1 và nền Testcontainers
Điều kiện: các task P01-T02 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: dữ liệu bền vững ngay từ đầu. Kỹ thuật: V1 users, user_preferences, auth_sessions, invites, audit_log; test hạ tầng chạy DB thật.

YÊU CẦU LIÊN QUAN
- NFR-TST-01: Mỗi phase có test tự động cho business rule mới; CI xanh trước khi merge.
- FR-ID-04: Ownership & data isolation: mọi resource gắn user_id, không truy cập chéo (chống IDOR).
BUSINESS RULES ÁP DỤNG
- BR-02: Mọi truy vấn scope theo user_id lấy từ session; không nhận user_id từ client.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Viết docker-compose.yml (postgres + volume).
2. Tạo V1__identity_baseline.sql (users, user_preferences, auth_sessions, invites, audit_log) theo Database Design.
3. Cấu hình spring.jpa.hibernate.ddl-auto=validate; tắt auto DDL.
4. Tạo lớp base IntegrationTest dùng Testcontainers PostgreSQL.
5. Test: migration chạy sạch trên DB rỗng.

FILE/MODULE DỰ KIẾN: deploy/docker-compose.dev.yml; backend/src/main/resources/db/migration/V1__*.sql; backend/src/test/.../AbstractIT.java
INPUT/OUTPUT & RULES: Rule: schema chỉ đổi bằng Flyway; ID là UUID; timestamp dùng timestamptz UTC.
EDGE CASES CẦN XỬ LÝ: Migration sửa sau khi đã áp dụng (checksum mismatch); container khởi động chậm trong CI.

ACCEPTANCE CRITERIA
- Given DB rỗng, When chạy app, Then Flyway áp V1, ddl-auto=validate không lỗi.

TEST PHẢI VIẾT (và phải chạy xanh): Integration: migration + repository smoke; CI: chạy Testcontainers.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `deploy/docker-compose.dev.yml`, `backend/src/main/resources/db/migration/V1__*.sql`, `backend/src/test/.../AbstractIT.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Vì sao không dùng ddl-auto=update · Checksum của Flyway bảo vệ điều gì
- Verify: lệnh test CI xanh + Integration: migration + repository smoke.
- Gợi ý red flag riêng task: Migration sửa sau khi đã áp dụng (checksum mismatch); container khởi động chậm trong CI.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P01-T04 — CI GitHub Actions cho backend và frontend  `Tier C` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.4,11,18,25; Database_Design §V1–V2; Telegram_Integration_Guide §3–4.

TASK P01-T04 — CI GitHub Actions cho backend và frontend
Điều kiện: các task P01-T03 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: không merge code hỏng. Kỹ thuật: workflow build+test backend, lint+test frontend, kiểm tra ArchUnit.

YÊU CẦU LIÊN QUAN
- NFR-TST-01: Mỗi phase có test tự động cho business rule mới; CI xanh trước khi merge.
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Tạo workflow backend: setup-java 21, mvn verify (Testcontainers cần Docker có sẵn trên runner).
2. Tạo workflow frontend: node LTS, npm ci, lint, test, build.
3. Bật cache; chạy trên pull_request và push main.
4. Đặt required checks trong branch protection.

FILE/MODULE DỰ KIẾN: /.github/workflows/backend.yml; /.github/workflows/frontend.yml
INPUT/OUTPUT & RULES: Rule: pipeline không dùng secret production.
EDGE CASES CẦN XỬ LÝ: Flaky test do thứ tự; thời gian chạy dài.

ACCEPTANCE CRITERIA
- Given PR có test hỏng, When đẩy lên GitHub, Then check đỏ và không merge được.

TEST PHẢI VIẾT (và phải chạy xanh): Manual: cố ý làm hỏng test để thấy CI đỏ.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `/.github/workflows/backend.yml`, `/.github/workflows/frontend.yml` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Pipeline nên nhanh để duy trì thói quen PR nhỏ
- Verify: lệnh test CI xanh + Manual: cố ý làm hỏng test để thấy CI đỏ.
- Gợi ý red flag riêng task: Flaky test do thứ tự; thời gian chạy dài.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P01-T05 — Frontend skeleton: Vite + React + TypeScript + Tailwind + router + TG wrapper  `Tier C` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.4,11,18,25; Database_Design §V1–V2; Telegram_Integration_Guide §3–4.

TASK P01-T05 — Frontend skeleton: Vite + React + TypeScript + Tailwind + router + TG wrapper
Điều kiện: các task P01-T01 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: khung Mini App mobile-first. Kỹ thuật: routes, layout, API client, wrapper Telegram có chế độ dev-mock.

YÊU CẦU LIÊN QUAN
- FR-BOT-07: Mini App có đủ màn hình: Home/Today, Plan, Import/Preview, History, Library, Review, Exercise, Progress, Settings.
- FR-BOT-08: Mobile-first, dùng được trên Telegram Desktop.
BUSINESS RULES ÁP DỤNG
- BR-26: Mini App gọi API bằng Bearer token (không cookie auth) → CSRF không áp dụng; CORS chỉ cho origin của Mini App.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Khởi tạo Vite React TS; cài Tailwind, React Router, TanStack Query.
2. Tạo layout mobile-first (bottom nav, max-width), theme từ Telegram themeParams.
3. Tạo lib/telegram.ts bọc window.Telegram.WebApp; dev-mock khi chạy trên trình duyệt thường.
4. Tạo lib/api.ts (fetch + Bearer + ProblemDetail parser).
5. Tạo các route rỗng theo sitemap chương 12.

FILE/MODULE DỰ KIẾN: frontend/src/**; frontend/vite.config.ts
INPUT/OUTPUT & RULES: Rule: không lưu token trong localStorage; giữ trong bộ nhớ.
EDGE CASES CẦN XỬ LÝ: Chạy ngoài Telegram không có initData; theme dark/light.

ACCEPTANCE CRITERIA
- Given Chạy dev ngoài Telegram, When mở /, Then hiển thị shell với user mock.

TEST PHẢI VIẾT (và phải chạy xanh): Vitest: api client xử lý 401/ProblemDetail; Manual: Telegram Desktop và mobile.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `frontend/src/**`, `frontend/vite.config.ts` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Server state (TanStack Query) vs UI state · Vì sao tách wrapper Telegram
- Verify: lệnh test CI xanh + Vitest: api client xử lý 401/ProblemDetail.
- Gợi ý red flag riêng task: Chạy ngoài Telegram không có initData; theme dark/light.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P01-T06 — TelegramInitDataValidator (production) + bộ test vector  `Tier A` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.4,11,18,25; Database_Design §V1–V2; Telegram_Integration_Guide §3–4.

TASK P01-T06 — TelegramInitDataValidator (production) + bộ test vector
Điều kiện: các task P00-T05, P01-T02 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: nền xác thực an toàn. Kỹ thuật: lớp thuần (không Spring) với test vector đầy đủ.

YÊU CẦU LIÊN QUAN
- FR-ID-01: Xác thực Telegram bằng initData, validate HMAC phía server, kiểm tra auth_date, từ chối dữ liệu giả/hết hạn.
BUSINESS RULES ÁP DỤNG
- BR-01: initData phải được validate server-side (HMAC), auth_date ≤ 24h; không bao giờ tin initDataUnsafe.
- BR-26: Mini App gọi API bằng Bearer token (không cookie auth) → CSRF không áp dụng; CORS chỉ cho origin của Mini App.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Chuyển validator spike thành lớp production trong identity/infra.
2. Xử lý: thiếu hash, hash sai, field trùng, auth_date > TTL, user JSON lỗi.
3. Dùng MessageDigest.isEqual để so sánh constant-time.
4. Viết test vector: hợp lệ, sửa 1 ký tự, hết hạn, trùng key, Unicode tên.

FILE/MODULE DỰ KIẾN: identity/infra/TelegramInitDataValidator.java; test/.../TelegramInitDataValidatorTest.java
INPUT/OUTPUT & RULES: Input: raw initData + bot token + now. Output: ValidatedInitData(userId, firstName, username, authDate). Rule BR-01.
EDGE CASES CẦN XỬ LÝ: Clock skew; initData > 1.024 ký tự; token bot sai môi trường.

ACCEPTANCE CRITERIA
- Given initData hợp lệ, When validate, Then trả user id/tên đúng.
- Given initData cũ hơn 24h, When validate, Then ném InitDataExpiredException.

TEST PHẢI VIẾT (và phải chạy xanh): Unit ≥ 10 case; Mutation nhẹ: sửa từng byte hash.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `identity/infra/TelegramInitDataValidator.java`, `test/.../TelegramInitDataValidatorTest.java` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Từng bước tạo data-check-string · Vì sao hash sai không được gợi ý chi tiết lỗi cho client
- Verify: lệnh test CI xanh + Unit ≥ 10 case.
- Gợi ý red flag riêng task: Clock skew; initData > 1.024 ký tự; token bot sai môi trường.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P01-T07 — POST /auth/telegram, session token, GET /me, lỗi ProblemDetail  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.4,11,18,25; Database_Design §V1–V2; Telegram_Integration_Guide §3–4.

TASK P01-T07 — POST /auth/telegram, session token, GET /me, lỗi ProblemDetail
Điều kiện: các task P01-T03, P01-T06 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: user vào Mini App và được nhận diện. Kỹ thuật: đổi initData lấy session token ngẫu nhiên (lưu SHA-256).

YÊU CẦU LIÊN QUAN
- FR-ID-02: Tạo internal user identity và session; session có TTL, revoke được.
- FR-ID-04: Ownership & data isolation: mọi resource gắn user_id, không truy cập chéo (chống IDOR).
BUSINESS RULES ÁP DỤNG
- BR-26: Mini App gọi API bằng Bearer token (không cookie auth) → CSRF không áp dụng; CORS chỉ cho origin của Mini App.
- BR-02: Mọi truy vấn scope theo user_id lấy từ session; không nhận user_id từ client.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Tạo endpoint POST /api/v1/auth/telegram nhận initData.
2. Sinh token 256-bit ngẫu nhiên; lưu hash, TTL 8h sliding / 24h tuyệt đối.
3. Viết BearerTokenFilter nạp principal(user_id); cấu hình stateless, CSRF off vì Bearer.
4. GET /me, POST /auth/logout (revoke).
5. Chuẩn hóa lỗi ProblemDetail với trường code (AUTH_INVALID_INITDATA, AUTH_EXPIRED...).

FILE/MODULE DỰ KIẾN: identity/api/AuthController.java; identity/application/AuthService.java; platform/web/ProblemDetailAdvice.java
INPUT/OUTPUT & RULES: Input: {initData}. Output: {accessToken, expiresAt, user}. Rule BR-02, BR-26.
EDGE CASES CẦN XỬ LÝ: Token lộ trong log; replay initData; nhiều thiết bị cùng lúc.

ACCEPTANCE CRITERIA
- Given User đã có invite, When POST /auth/telegram với initData hợp lệ, Then 200 + token; GET /me trả đúng user.
- Given Không token, When GET /me, Then 401 ProblemDetail.

TEST PHẢI VIẾT (và phải chạy xanh): Integration (Testcontainers) 5 case; Security: token sai/hết hạn/đã revoke.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `identity/api/AuthController.java`, `identity/application/AuthService.java`, `platform/web/ProblemDetailAdvice.java` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Vì sao dùng opaque token thay vì JWT ở đây (revoke dễ, ít bề mặt) · SecurityContext hoạt động thế nào
- Verify: lệnh test CI xanh + Integration (Testcontainers) 5 case.
- Gợi ý red flag riêng task: Token lộ trong log; replay initData; nhiều thiết bị cùng lúc.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P01-T08 — Invite-only: invite code, /start inv_<code> và owner bootstrap  `Tier A` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.4,11,18,25; Database_Design §V1–V2; Telegram_Integration_Guide §3–4.

TASK P01-T08 — Invite-only: invite code, /start inv_<code> và owner bootstrap
Điều kiện: các task P01-T07 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: chỉ bạn và bạn bè được vào. Kỹ thuật: bảng invites (lưu hash), consume atomically.

YÊU CẦU LIÊN QUAN
- FR-ID-05: Invite-only: chỉ user có invite hợp lệ hoặc owner bootstrap mới tạo được tài khoản.
BUSINESS RULES ÁP DỤNG
- BR-03: Chỉ user có invite hợp lệ hoặc owner bootstrap mới được tạo tài khoản.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Owner được cấu hình bằng REVO_OWNER_TELEGRAM_ID.
2. Admin tạo invite (CLI/endpoint admin); gửi link t.me/<bot>?start=inv_<code>.
3. Khi user /start với code hợp lệ: tạo user trong 1 transaction và đánh dấu invite used.
4. Code sai/hết hạn/đã dùng: trả thông báo trung tính.

FILE/MODULE DỰ KIẾN: identity/application/InviteService.java; V1 invites
INPUT/OUTPUT & RULES: Rule BR-03; code ngẫu nhiên 128-bit, hết hạn 7 ngày.
EDGE CASES CẦN XỬ LÝ: Hai người dùng cùng code đồng thời; brute-force code.

ACCEPTANCE CRITERIA
- Given Invite hợp lệ chưa dùng, When hai request đồng thời consume, Then đúng 1 request thành công.

TEST PHẢI VIẾT (và phải chạy xanh): Concurrency test 2 thread; Integration: code hết hạn.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `identity/application/InviteService.java`, `V1 invites` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Atomic UPDATE ... WHERE used_at IS NULL · Vì sao lưu hash của invite
- Verify: lệnh test CI xanh + Concurrency test 2 thread.
- Gợi ý red flag riêng task: Hai người dùng cùng code đồng thời; brute-force code.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P01-T09 — Webhook endpoint: secret header, idempotency update_id, /start trả nút Mini App  `Tier A` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.4,11,18,25; Database_Design §V1–V2; Telegram_Integration_Guide §3–4.

TASK P01-T09 — Webhook endpoint: secret header, idempotency update_id, /start trả nút Mini App
Điều kiện: các task P01-T07 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: bot phản hồi đáng tin cậy. Kỹ thuật: bảng telegram_updates (PK update_id) + sender tối thiểu.

YÊU CẦU LIÊN QUAN
- NFR-SEC-02: Webhook chỉ chấp nhận request có X-Telegram-Bot-Api-Secret-Token đúng (so sánh constant-time).
- FR-BOT-02: Bot gửi prompt hôm nay (/prompt) và mở Mini App.
BUSINESS RULES ÁP DỤNG
- BR-27: prompt_token gắn 1 prompt với 1 user + 1 plan_day; import mang token của user khác bị từ chối; token quá 14 ngày vẫn nhận nhưng cảnh báo.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. POST /telegram/webhook kiểm tra header secret (constant-time).
2. INSERT telegram_updates ON CONFLICT DO NOTHING; update trùng → 200 bỏ qua.
3. Router xử lý /start; trả inline keyboard nút web_app mở Mini App.
4. Cấu hình allowed_updates=[message,callback_query,my_chat_member].

FILE/MODULE DỰ KIẾN: telegram/api/WebhookController.java; telegram/application/UpdateRouter.java; db/migration/V2__telegram_updates.sql
INPUT/OUTPUT & RULES: Rule: luôn trả 2xx nhanh; xử lý lỗi nội bộ không làm Telegram retry vô hạn.
EDGE CASES CẦN XỬ LÝ: Telegram gửi lại cùng update_id; handler ném exception sau khi đã gửi tin.

ACCEPTANCE CRITERIA
- Given Update đã xử lý, When Telegram gửi lại cùng update_id, Then không gửi tin lần 2.

TEST PHẢI VIẾT (và phải chạy xanh): Integration: gửi cùng payload 2 lần; Security: thiếu/sai secret.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `telegram/api/WebhookController.java`, `telegram/application/UpdateRouter.java`, `db/migration/V2__telegram_updates.sql` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Vì sao cần dedupe update_id · Trade-off: trả 200 trước hay sau khi xử lý
- Verify: lệnh test CI xanh + Integration: gửi cùng payload 2 lần.
- Gợi ý red flag riêng task: Telegram gửi lại cùng update_id; handler ném exception sau khi đã gửi tin.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P01-T10 — Mini App shell: luồng đăng nhập và màn Home tối thiểu  `Tier C` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.4,11,18,25; Database_Design §V1–V2; Telegram_Integration_Guide §3–4.

TASK P01-T10 — Mini App shell: luồng đăng nhập và màn Home tối thiểu
Điều kiện: các task P01-T05, P01-T07 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: mở Mini App thấy mình. Kỹ thuật: bootstrap gọi /auth/telegram, giữ token trong memory, retry khi 401.

YÊU CẦU LIÊN QUAN
- FR-ID-02: Tạo internal user identity và session; session có TTL, revoke được.
- FR-BOT-07: Mini App có đủ màn hình: Home/Today, Plan, Import/Preview, History, Library, Review, Exercise, Progress, Settings.
BUSINESS RULES ÁP DỤNG
- BR-26: Mini App gọi API bằng Bearer token (không cookie auth) → CSRF không áp dụng; CORS chỉ cho origin của Mini App.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Khi load: đọc initData → POST /auth/telegram → lưu token (module-level).
2. Home hiển thị tên + trạng thái 'Chưa có bài học' (placeholder).
3. Xử lý 401: thử đăng nhập lại 1 lần; nếu initData quá cũ → hướng dẫn mở lại từ Bot.
4. Trang lỗi thân thiện cho trường hợp ngoài Telegram.

FILE/MODULE DỰ KIẾN: frontend/src/app/auth.ts; frontend/src/pages/Home.tsx
INPUT/OUTPUT & RULES: Rule BR-26.
EDGE CASES CẦN XỬ LÝ: Token hết hạn giữa phiên; mạng chập chờn.

ACCEPTANCE CRITERIA
- Given User trong allowlist, When mở Mini App, Then Home hiện đúng tên trong ≤3s.

TEST PHẢI VIẾT (và phải chạy xanh): Vitest + MSW mock API; Manual: mobile + Desktop.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `frontend/src/app/auth.ts`, `frontend/src/pages/Home.tsx` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Vì sao token không để localStorage trong WebView
- Verify: lệnh test CI xanh + Vitest + MSW mock API.
- Gợi ý red flag riêng task: Token hết hạn giữa phiên; mạng chập chờn.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P01-T11 — Triển khai production đầu tiên: VPS, Docker Compose, Caddy HTTPS, secrets  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.4,11,18,25; Database_Design §V1–V2; Telegram_Integration_Guide §3–4.

TASK P01-T11 — Triển khai production đầu tiên: VPS, Docker Compose, Caddy HTTPS, secrets
Điều kiện: các task P01-T09, P01-T10, P00-T07 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: Revo chạy khi máy cá nhân tắt. Kỹ thuật: 1 VPS chạy caddy + app + postgres.

YÊU CẦU LIÊN QUAN
- NFR-REL-02: Backup DB hằng ngày, restore drill thành công ≥ 2 lần trước release; RPO ≤ 24h, RTO ≤ 4h (assumption).
- NFR-SEC-01: Bảo mật: OWASP ASVS L1 làm baseline; IDOR test cho mọi endpoint có resource id; secret không nằm trong repo.
- NFR-COST-01: Chi phí vận hành ≤ 500.000 VNĐ/tháng; MVP không phát sinh chi phí LLM API.
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Mua VPS (≥2 GB RAM) và domain; trỏ A record; tạo user không root, SSH key, tắt password login, ufw chỉ mở 22/80/443.
2. Viết docker-compose.prod.yml: caddy (443) → app; postgres không public port; giới hạn memory.
3. Đặt secret trong file .env.prod trên server (chmod 600), không trong repo.
4. Build image, chạy migration, gọi setWebhook trỏ domain thật.
5. Smoke test: /start, mở Mini App, /actuator/health nội bộ.

FILE/MODULE DỰ KIẾN: deploy/docker-compose.prod.yml; deploy/Caddyfile; docs/ops/runbook.md (phần deploy)
INPUT/OUTPUT & RULES: Rule: DB không mở ra Internet; HTTPS bắt buộc; Telegram chỉ gọi 443.
EDGE CASES CẦN XỬ LÝ: Let's Encrypt rate limit; DNS chưa propagate; hết RAM do JVM không giới hạn (-Xmx).

ACCEPTANCE CRITERIA
- Given VPS mới, When chạy compose up, Then HTTPS hợp lệ, /start trả lời, Mini App mở ra Home.

TEST PHẢI VIẾT (và phải chạy xanh): Manual smoke 5 bước; nmap/ss: chỉ 22/80/443 mở.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `deploy/docker-compose.prod.yml`, `deploy/Caddyfile`, `docs/ops/runbook.md (phần deploy)` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Reverse proxy làm gì · Vì sao DB không public
- Verify: lệnh test CI xanh + Manual smoke 5 bước.
- Gợi ý red flag riêng task: Let's Encrypt rate limit; DNS chưa propagate; hết RAM do JVM không giới hạn (-Xmx).
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P01-T12 — CD thủ công có phê duyệt, backup pg_dump v0 và restore drill #1  `Tier A` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.4,11,18,25; Database_Design §V1–V2; Telegram_Integration_Guide §3–4.

TASK P01-T12 — CD thủ công có phê duyệt, backup pg_dump v0 và restore drill #1
Điều kiện: các task P01-T11 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: không sợ deploy và mất dữ liệu. Kỹ thuật: workflow deploy gắn tag, cron backup, thử restore vào DB tạm.

YÊU CẦU LIÊN QUAN
- NFR-REL-02: Backup DB hằng ngày, restore drill thành công ≥ 2 lần trước release; RPO ≤ 24h, RTO ≤ 4h (assumption).
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Workflow deploy chỉ chạy khi tạo release tag và có approval (environment).
2. Image gắn tag version; giữ 2 tag gần nhất để rollback.
3. Cron pg_dump hằng ngày, nén, mã hóa (age/gpg), đẩy ra lưu trữ ngoài VPS.
4. Thực hiện restore vào container tạm, kiểm tra số bản ghi; ghi thời gian vào runbook.

FILE/MODULE DỰ KIẾN: /.github/workflows/deploy.yml; deploy/backup.sh; docs/ops/runbook.md
INPUT/OUTPUT & RULES: Rule: restore drill phải thực hiện thật, không chỉ viết script.
EDGE CASES CẦN XỬ LÝ: Backup cùng disk với DB (không bảo vệ khi mất VPS); khóa mã hóa mất.

ACCEPTANCE CRITERIA
- Given Có backup hôm qua, When restore vào DB tạm, Then dữ liệu khớp và ghi lại RTO thực tế.

TEST PHẢI VIẾT (và phải chạy xanh): Manual: rollback về tag trước và kiểm tra app.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `/.github/workflows/deploy.yml`, `deploy/backup.sh`, `docs/ops/runbook.md` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: RPO/RTO là gì và backup chưa kiểm chứng = chưa có backup
- Verify: lệnh test CI xanh + Manual: rollback về tag trước và kiểm tra app.
- Gợi ý red flag riêng task: Backup cùng disk với DB (không bảo vệ khi mất VPS); khóa mã hóa mất.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.


---

## Phase 2 — Capture & Knowledge Base

### P02-T01 — Chốt JSON Schema revo.session v1 và SchemaValidationService  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.3,5,11; Database_Design §V3; API_Contracts §1–3.

TASK P02-T01 — Chốt JSON Schema revo.session v1 và SchemaValidationService
Điều kiện: các task P01-T12, P00-T03 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: contract ổn định để AI và Revo nói chung một ngôn ngữ. Kỹ thuật: schema v1 + service validate trả lỗi theo JSON Pointer.

YÊU CẦU LIÊN QUAN
- FR-IMP-01: JSON Schema có version (revo.session v1) và quy tắc tương thích ngược.
- FR-IMP-02: Validation + normalization khi dán JSON, báo lỗi theo JSON Pointer.
- FR-KB-09: Chỉ lưu kiến thức tổng hợp đã xác nhận; không lưu transcript/audio.
BUSINESS RULES ÁP DỤNG
- BR-09: Không lưu transcript/audio. Giới hạn (assumption): payload ≤ 200 KB, summary ≤ 1.500 ký tự, ≤ 40 items/session, ≤ 5 examples/item.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Từ schema v0 và số liệu PoC, chốt v1: giới hạn độ dài, enum, bắt buộc provenance, kích thước payload ≤200 KB.
2. Chọn thư viện validate (ví dụ networknt json-schema-validator) và xác minh tương thích Jackson/Spring Boot hiện tại.
3. Tạo SchemaValidationService: tách fence ```json nếu có, parse, validate, map lỗi sang {pointer, code, message}.
4. Thêm fixtures valid/invalid (≥12 file) vào contracts/examples.

FILE/MODULE DỰ KIẾN: contracts/session.v1.schema.json; capture/application/SchemaValidationService.java; test/resources/fixtures/session/*.json
INPUT/OUTPUT & RULES: Input: raw text. Output: ValidationResult(ok, errors[], parsedTree). Rule BR-09: không có trường transcript/audio.
EDGE CASES CẦN XỬ LÝ: JSON bị cắt giữa chừng; dấu ngoặc kép kiểu Unicode; payload quá lớn; trường lạ (additionalProperties).

ACCEPTANCE CRITERIA
- Given Payload hợp lệ bọc trong ```json, When validate, Then ok=true.
- Given Item thiếu provenance, When validate, Then lỗi pointer /items/2/provenance.

TEST PHẢI VIẾT (và phải chạy xanh): Parameterized test 12 fixture; Fuzz nhẹ: cắt chuỗi ở vị trí ngẫu nhiên.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `contracts/session.v1.schema.json`, `capture/application/SchemaValidationService.java`, `test/resources/fixtures/session/*.json` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Vì sao additionalProperties=false giúp phát hiện lỗi sớm · Versioning: thêm field tùy chọn vs breaking change
- Verify: lệnh test CI xanh + Parameterized test 12 fixture.
- Gợi ý red flag riêng task: JSON bị cắt giữa chừng; dấu ngoặc kép kiểu Unicode; payload quá lớn; trường lạ (additionalProperties).
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P02-T02 — Flyway V3: sessions, imports, knowledge, mistakes (DDL + constraint + seed)  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.3,5,11; Database_Design §V3; API_Contracts §1–3.

TASK P02-T02 — Flyway V3: sessions, imports, knowledge, mistakes (DDL + constraint + seed)
Điều kiện: các task P01-T12 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: nơi lưu kiến thức đã xác nhận. Kỹ thuật: bảng theo Database Design, seed mistake_categories.

YÊU CẦU LIÊN QUAN
- FR-KB-01: Lưu expressions và sentence patterns.
- FR-KB-04: Lưu original mistakes và corrected versions cần thiết.
- FR-KB-06: Lưu source session và lịch sử xuất hiện của từng kiến thức.
- FR-ID-04: Ownership & data isolation: mọi resource gắn user_id, không truy cập chéo (chống IDOR).
BUSINESS RULES ÁP DỤNG
- BR-07: Chỉ gộp knowledge khi cùng user, cùng kind, cùng normalized_key và sense tương thích; khác nghĩa → sense riêng + cảnh báo.
- BR-06: Mỗi phần tử có provenance ∈ {LEARNER_UTTERANCE, LEARNER_MISTAKE, NATIVE_VERSION, AI_EXAMPLE}; AI_EXAMPLE không bao giờ được tính là câu người học đã nói.
- BR-08: Gộp không xóa lịch sử: mọi occurrence, nguồn, ngữ cảnh được giữ.
- BR-02: Mọi truy vấn scope theo user_id lấy từ session; không nhận user_id từ client.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Tạo V3__capture_knowledge.sql: session_imports, study_sessions, knowledge_items, knowledge_examples, knowledge_occurrences, learner_mistakes, mistake_categories.
2. Thêm UNIQUE(user_id,payload_sha256) cho imports; UNIQUE(user_id,kind,normalized_key,sense_key) cho items.
3. Bật extension pg_trgm và GIN index cho text.
4. Viết integration test: vi phạm constraint ném lỗi mong đợi; xác minh index được tạo.

FILE/MODULE DỰ KIẾN: db/migration/V3__*.sql; knowledge/infra/*Entity.java
INPUT/OUTPUT & RULES: Rule: mọi bảng có user_id NOT NULL + FK + index (user_id, ...).
EDGE CASES CẦN XỬ LÝ: Migration chạy trên DB đã có dữ liệu; tên index quá dài.

ACCEPTANCE CRITERIA
- Given DB sau V1, When chạy V3, Then ddl-auto=validate pass và constraint hoạt động.

TEST PHẢI VIẾT (và phải chạy xanh): Integration: thử chèn trùng normalized_key; EXPLAIN tìm kiếm trigram dùng GIN.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `db/migration/V3__*.sql`, `knowledge/infra/*Entity.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Vì sao constraint ở DB quan trọng hơn kiểm tra ở code (race condition)
- Verify: lệnh test CI xanh + Integration: thử chèn trùng normalized_key.
- Gợi ý red flag riêng task: Migration chạy trên DB đã có dữ liệu; tên index quá dài.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P02-T03 — TextNormalizer và khóa dedupe (normalized_key)  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.3,5,11; Database_Design §V3; API_Contracts §1–3.

TASK P02-T03 — TextNormalizer và khóa dedupe (normalized_key)
Điều kiện: các task P02-T02 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: nhận ra cùng một cách diễn đạt. Kỹ thuật: hàm thuần tạo normalized_key ổn định.

YÊU CẦU LIÊN QUAN
- FR-KB-07: Gộp kiến thức trùng nhưng giữ lịch sử/ngữ cảnh/nguồn; không gộp expression khác nghĩa.
- FR-IMP-04: Duplicate detection, idempotency, transaction, provenance khi confirm.
BUSINESS RULES ÁP DỤNG
- BR-07: Chỉ gộp knowledge khi cùng user, cùng kind, cùng normalized_key và sense tương thích; khác nghĩa → sense riêng + cảnh báo.
- BR-08: Gộp không xóa lịch sử: mọi occurrence, nguồn, ngữ cảnh được giữ.
- BR-05: Import idempotent: cùng user + payload_sha256 đã CONFIRMED → trả kết quả cũ, không ghi lại.
- BR-06: Mỗi phần tử có provenance ∈ {LEARNER_UTTERANCE, LEARNER_MISTAKE, NATIVE_VERSION, AI_EXAMPLE}; AI_EXAMPLE không bao giờ được tính là câu người học đã nói.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Quy tắc: NFKC, lowercase (Locale.ROOT), thay dấu nháy cong→thẳng, bỏ dấu ba chấm/dấu câu cuối, gộp khoảng trắng, giữ placeholder như 'X' hoặc '...' ở giữa mẫu câu.
2. Phân biệt kind (EXPRESSION vs PATTERN) trong khóa.
3. Viết test bảng ≥25 cặp (nên gộp / không gộp).
4. Property test: normalize idempotent (normalize(normalize(x)) == normalize(x)).

FILE/MODULE DỰ KIẾN: knowledge/domain/TextNormalizer.java; test/.../TextNormalizerTest.java
INPUT/OUTPUT & RULES: Input: chuỗi thô. Output: chuỗi chuẩn. Rule BR-07: không dùng stemming/lowercase quá tay làm mất nghĩa.
EDGE CASES CẦN XỬ LÝ: 'I'm' vs 'I am'; 'My goal is to…' vs 'My goal is to ...'; chữ hoa tên riêng.

ACCEPTANCE CRITERIA
- Given 'I'm currently learning...' và 'i’m currently learning…', When normalize, Then cùng key.

TEST PHẢI VIẾT (và phải chạy xanh): Unit 25 cặp; Property test idempotent.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `knowledge/domain/TextNormalizer.java`, `test/.../TextNormalizerTest.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Vì sao dedupe cần 2 tầng: tự động (chính xác) và gợi ý (người xác nhận)
- Verify: lệnh test CI xanh + Unit 25 cặp.
- Gợi ý red flag riêng task: 'I'm' vs 'I am'; 'My goal is to…' vs 'My goal is to ...'; chữ hoa tên riêng.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P02-T04 — API bước 1: POST /imports (lưu raw, hash, validate, idempotent)  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.3,5,11; Database_Design §V3; API_Contracts §1–3.

TASK P02-T04 — API bước 1: POST /imports (lưu raw, hash, validate, idempotent)
Điều kiện: các task P02-T01, P02-T02 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: dán JSON và biết ngay hợp lệ hay lỗi. Kỹ thuật: tạo import ở trạng thái VALIDATED/REJECTED.

YÊU CẦU LIÊN QUAN
- FR-IMP-02: Validation + normalization khi dán JSON, báo lỗi theo JSON Pointer.
- FR-IMP-04: Duplicate detection, idempotency, transaction, provenance khi confirm.
- FR-IMP-01: JSON Schema có version (revo.session v1) và quy tắc tương thích ngược.
BUSINESS RULES ÁP DỤNG
- BR-09: Không lưu transcript/audio. Giới hạn (assumption): payload ≤ 200 KB, summary ≤ 1.500 ký tự, ≤ 40 items/session, ≤ 5 examples/item.
- BR-05: Import idempotent: cùng user + payload_sha256 đã CONFIRMED → trả kết quả cũ, không ghi lại.
- BR-06: Mỗi phần tử có provenance ∈ {LEARNER_UTTERANCE, LEARNER_MISTAKE, NATIVE_VERSION, AI_EXAMPLE}; AI_EXAMPLE không bao giờ được tính là câu người học đã nói.
- BR-07: Chỉ gộp knowledge khi cùng user, cùng kind, cùng normalized_key và sense tương thích; khác nghĩa → sense riêng + cảnh báo.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Controller nhận text/plain hoặc JSON; giới hạn 200 KB.
2. Canonicalize (sắp key, bỏ whitespace) → SHA-256.
3. Nếu (user_id, sha256) đã tồn tại: trả import cũ (200) thay vì tạo mới.
4. Lưu raw_payload (jsonb) + errors; kiểm tra prompt_token thuộc user (BR-27).
5. Trả 422 ProblemDetail kèm danh sách lỗi pointer.

FILE/MODULE DỰ KIẾN: capture/api/ImportController.java; capture/application/ImportService.java
INPUT/OUTPUT & RULES: Input: raw JSON. Output: {importId,status,errors[]}. Rule BR-05, BR-27.
EDGE CASES CẦN XỬ LÝ: Hai request đồng thời cùng payload; payload hợp lệ nhưng token của user khác.

ACCEPTANCE CRITERIA
- Given Cùng payload gửi 2 lần, When POST /imports, Then trả cùng importId, không tạo bản ghi thứ 2.

TEST PHẢI VIẾT (và phải chạy xanh): Integration + concurrency (2 thread); Security: token user khác → 403/422.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `capture/api/ImportController.java`, `capture/application/ImportService.java` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Idempotency khác gì dedupe kiến thức · Unique constraint là chốt chặn cuối
- Verify: lệnh test CI xanh + Integration + concurrency (2 thread).
- Gợi ý red flag riêng task: Hai request đồng thời cùng payload; payload hợp lệ nhưng token của user khác.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P02-T05 — Preview builder: so khớp với KB hiện có (new/merge/conflict)  `Tier B` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.3,5,11; Database_Design §V3; API_Contracts §1–3.

TASK P02-T05 — Preview builder: so khớp với KB hiện có (new/merge/conflict)
Điều kiện: các task P02-T03, P02-T04 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: người dùng thấy điều sẽ xảy ra trước khi lưu. Kỹ thuật: PreviewDto liệt kê hành động cho từng item.

YÊU CẦU LIÊN QUAN
- FR-IMP-03: Preview, chỉnh sửa và xác nhận trước khi lưu (AI→Revo kiểm tra→User xác nhận→Backend lưu).
- FR-KB-07: Gộp kiến thức trùng nhưng giữ lịch sử/ngữ cảnh/nguồn; không gộp expression khác nghĩa.
BUSINESS RULES ÁP DỤNG
- BR-04: Dữ liệu import chỉ được ghi vào KB sau khi user xác nhận trên preview.
- BR-07: Chỉ gộp knowledge khi cùng user, cùng kind, cùng normalized_key và sense tương thích; khác nghĩa → sense riêng + cảnh báo.
- BR-08: Gộp không xóa lịch sử: mọi occurrence, nguồn, ngữ cảnh được giữ.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Với mỗi item: tính normalized_key, tra KB của user.
2. Gán action: CREATE, MERGE (cùng sense), POSSIBLE_DIFFERENT_SENSE (cùng key khác meaning_vi), SKIP_DUPLICATE_IN_PAYLOAD.
3. Với mistakes: tra nhóm lỗi, đếm số lần lặp.
4. Trả cảnh báo: AI_EXAMPLE được dùng như câu người học, item vượt giới hạn.

FILE/MODULE DỰ KIẾN: capture/application/PreviewBuilder.java; capture/api/PreviewDto.java
INPUT/OUTPUT & RULES: Output: {summary, items[{index,action,existingId?,warnings[]}], mistakes[], exercisesCount}. Rule BR-07.
EDGE CASES CẦN XỬ LÝ: Cùng key xuất hiện 2 lần trong 1 payload; item cũ đã ARCHIVED.

ACCEPTANCE CRITERIA
- Given KB đã có 'One reason is...', When import payload chứa lại, Then action=MERGE kèm id cũ.

TEST PHẢI VIẾT (và phải chạy xanh): Unit builder 10 kịch bản; Integration: preview không ghi gì vào DB (assert row count).

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `capture/application/PreviewBuilder.java`, `capture/api/PreviewDto.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Preview phải thuần đọc: vì sao
- Verify: lệnh test CI xanh + Unit builder 10 kịch bản.
- Gợi ý red flag riêng task: Cùng key xuất hiện 2 lần trong 1 payload; item cũ đã ARCHIVED.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P02-T06 — Chỉnh sửa và Confirm: transaction ghi session + knowledge + occurrences + mistakes  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.3,5,11; Database_Design §V3; API_Contracts §1–3.

TASK P02-T06 — Chỉnh sửa và Confirm: transaction ghi session + knowledge + occurrences + mistakes
Điều kiện: các task P02-T05 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: xác nhận một lần, ghi nhất quán. Kỹ thuật: confirm = 1 transaction, khóa theo user.

YÊU CẦU LIÊN QUAN
- FR-IMP-03: Preview, chỉnh sửa và xác nhận trước khi lưu (AI→Revo kiểm tra→User xác nhận→Backend lưu).
- FR-IMP-04: Duplicate detection, idempotency, transaction, provenance khi confirm.
- FR-IMP-06: Phân biệt câu nói thực tế, lỗi sai thực tế, Native version và ví dụ do AI tạo.
- FR-KB-02: Lưu Native versions, ý nghĩa, ví dụ sử dụng.
- FR-KB-03: Lưu đoạn tổng hợp buổi học (summary).
- FR-KB-06: Lưu source session và lịch sử xuất hiện của từng kiến thức.
BUSINESS RULES ÁP DỤNG
- BR-04: Dữ liệu import chỉ được ghi vào KB sau khi user xác nhận trên preview.
- BR-05: Import idempotent: cùng user + payload_sha256 đã CONFIRMED → trả kết quả cũ, không ghi lại.
- BR-06: Mỗi phần tử có provenance ∈ {LEARNER_UTTERANCE, LEARNER_MISTAKE, NATIVE_VERSION, AI_EXAMPLE}; AI_EXAMPLE không bao giờ được tính là câu người học đã nói.
- BR-07: Chỉ gộp knowledge khi cùng user, cùng kind, cùng normalized_key và sense tương thích; khác nghĩa → sense riêng + cảnh báo.
- BR-09: Không lưu transcript/audio. Giới hạn (assumption): payload ≤ 200 KB, summary ≤ 1.500 ký tự, ≤ 40 items/session, ≤ 5 examples/item.
- BR-08: Gộp không xóa lịch sử: mọi occurrence, nguồn, ngữ cảnh được giữ.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. PUT /imports/{id}/items cho phép sửa/bỏ item (lưu edited_payload).
2. POST /imports/{id}/confirm: SELECT ... FOR UPDATE import, kiểm tra trạng thái, advisory lock theo user_id.
3. Ghi study_session, upsert knowledge_items theo action, tạo occurrences + examples với provenance, ghi learner_mistakes.
4. Đặt import=CONFIRMED; commit; publish SessionConfirmed (sau commit) cho module review.
5. Confirm lần 2 → trả kết quả cũ (idempotent).

FILE/MODULE DỰ KIẾN: capture/application/ConfirmImportService.java; knowledge/api/KnowledgeApi.java
INPUT/OUTPUT & RULES: Rule BR-04, BR-05, BR-06, BR-08. Lỗi giữa chừng → rollback toàn bộ.
EDGE CASES CẦN XỬ LÝ: Hai tab confirm cùng lúc; lỗi DB ở item thứ 20; sửa item làm thay đổi hash.

ACCEPTANCE CRITERIA
- Given Import VALIDATED, When confirm, Then 1 session, N items, occurrences đúng, import=CONFIRMED.
- Given Lỗi ở item thứ 20, When confirm, Then rollback, không còn bản ghi mồ côi.

TEST PHẢI VIẾT (và phải chạy xanh): Integration: inject lỗi giữa chừng; Concurrency: 2 confirm đồng thời.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `capture/application/ConfirmImportService.java`, `knowledge/api/KnowledgeApi.java` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Phạm vi transaction và vì sao sự kiện chỉ publish sau commit
- Verify: lệnh test CI xanh + Integration: inject lỗi giữa chừng.
- Gợi ý red flag riêng task: Hai tab confirm cùng lúc; lỗi DB ở item thứ 20; sửa item làm thay đổi hash.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P02-T07 — Quy tắc dedupe/merge và sense variants cho KnowledgeApi  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.3,5,11; Database_Design §V3; API_Contracts §1–3.

TASK P02-T07 — Quy tắc dedupe/merge và sense variants cho KnowledgeApi
Điều kiện: các task P02-T06 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: gộp trùng nhưng không làm mất nghĩa/lịch sử. Kỹ thuật: upsert theo sense_key.

YÊU CẦU LIÊN QUAN
- FR-KB-07: Gộp kiến thức trùng nhưng giữ lịch sử/ngữ cảnh/nguồn; không gộp expression khác nghĩa.
- FR-KB-06: Lưu source session và lịch sử xuất hiện của từng kiến thức.
BUSINESS RULES ÁP DỤNG
- BR-07: Chỉ gộp knowledge khi cùng user, cùng kind, cùng normalized_key và sense tương thích; khác nghĩa → sense riêng + cảnh báo.
- BR-08: Gộp không xóa lịch sử: mọi occurrence, nguồn, ngữ cảnh được giữ.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Định nghĩa sense_key = hash(normalized meaning_vi) hoặc 'default' khi thiếu nghĩa.
2. Cùng key + nghĩa rỗng/tương thích → MERGE; khác hẳn nghĩa → sense mới + cờ needs_review.
3. API thủ công: POST /knowledge/{id}/merge, POST /knowledge/{id}/split (gộp/tách do người dùng).
4. Merge chuyển occurrences và examples sang item đích, ghi audit.

FILE/MODULE DỰ KIẾN: knowledge/application/KnowledgeMergeService.java
INPUT/OUTPUT & RULES: Rule BR-07, BR-08. Không bao giờ xóa occurrence khi merge.
EDGE CASES CẦN XỬ LÝ: Merge vòng; merge item có review card (xử lý ở Phase 3).

ACCEPTANCE CRITERIA
- Given Hai item khác nghĩa cùng text, When import, Then tạo 2 sense, cảnh báo needs_review.

TEST PHẢI VIẾT (và phải chạy xanh): Unit + integration 8 kịch bản; Regression: số occurrences trước/sau merge bằng nhau.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `knowledge/application/KnowledgeMergeService.java` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Ranh giới giữa dedupe tự động và quyết định của người
- Verify: lệnh test CI xanh + Unit + integration 8 kịch bản.
- Gợi ý red flag riêng task: Merge vòng; merge item có review card (xử lý ở Phase 3).
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P02-T08 — Import lại, sửa và xóa session (reimport/delete)  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.3,5,11; Database_Design §V3; API_Contracts §1–3.

TASK P02-T08 — Import lại, sửa và xóa session (reimport/delete)
Điều kiện: các task P02-T06 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: sửa sai khi AI tổng hợp nhầm. Kỹ thuật: reimport thay thế có kiểm soát.

YÊU CẦU LIÊN QUAN
- FR-IMP-05: Import lại, sửa hoặc xóa session đã lưu.
BUSINESS RULES ÁP DỤNG
- BR-10: Xóa session xóa occurrences của nó; item mồ côi chuyển ARCHIVED (không hard-delete trừ khi user chọn).

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. DELETE /sessions/{id}: xóa occurrences + examples gắn session; item mồ côi → ARCHIVED.
2. POST /sessions/{id}/reimport: tạo import mới liên kết replaces_session_id; confirm thay thế trong 1 transaction.
3. Ghi audit_log hành động.
4. Hiển thị cảnh báo nếu session đã sinh review card (xử lý ở Phase 3).

FILE/MODULE DỰ KIẾN: capture/application/SessionLifecycleService.java
INPUT/OUTPUT & RULES: Rule BR-10.
EDGE CASES CẦN XỬ LÝ: Xóa session có item được session khác dùng; reimport cùng hash.

ACCEPTANCE CRITERIA
- Given Session có item chỉ xuất hiện 1 lần, When xóa session, Then item chuyển ARCHIVED, không hard delete.

TEST PHẢI VIẾT (và phải chạy xanh): Integration 6 kịch bản.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `capture/application/SessionLifecycleService.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Vì sao 'xóa' trong domain học tập cần ngữ nghĩa riêng
- Verify: lệnh test CI xanh + Integration 6 kịch bản.
- Gợi ý red flag riêng task: Xóa session có item được session khác dùng; reimport cùng hash.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P02-T09 — Knowledge Library API: danh sách, tìm kiếm, lọc, chi tiết  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.3,5,11; Database_Design §V3; API_Contracts §1–3.

TASK P02-T09 — Knowledge Library API: danh sách, tìm kiếm, lọc, chi tiết
Điều kiện: các task P02-T07 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: tìm lại kiến thức nhanh. Kỹ thuật: GET /knowledge?q&kind&status&categoryId&cursor.

YÊU CẦU LIÊN QUAN
- FR-KB-01: Lưu expressions và sentence patterns.
- FR-KB-02: Lưu Native versions, ý nghĩa, ví dụ sử dụng.
- FR-KB-05: Theo dõi điểm yếu và nhóm lỗi lặp lại.
- FR-KB-06: Lưu source session và lịch sử xuất hiện của từng kiến thức.
- FR-KB-08: Tìm kiếm và lọc cơ bản (text, kind, status, nhóm lỗi, session).
- FR-ID-04: Ownership & data isolation: mọi resource gắn user_id, không truy cập chéo (chống IDOR).
BUSINESS RULES ÁP DỤNG
- BR-07: Chỉ gộp knowledge khi cùng user, cùng kind, cùng normalized_key và sense tương thích; khác nghĩa → sense riêng + cảnh báo.
- BR-06: Mỗi phần tử có provenance ∈ {LEARNER_UTTERANCE, LEARNER_MISTAKE, NATIVE_VERSION, AI_EXAMPLE}; AI_EXAMPLE không bao giờ được tính là câu người học đã nói.
- BR-24: Không chấm Pronunciation/Fluency; mọi metric phải nêu nguồn dữ liệu và giới hạn.
- BR-08: Gộp không xóa lịch sử: mọi occurrence, nguồn, ngữ cảnh được giữ.
- BR-02: Mọi truy vấn scope theo user_id lấy từ session; không nhận user_id từ client.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Truy vấn scope theo user_id; tìm bằng ILIKE + similarity trên text/meaning.
2. Keyset pagination (created_at,id).
3. GET /knowledge/{id}: kèm examples, occurrences (nguồn, ngày), mistakes liên quan.
4. GET /mistakes và GET /weaknesses (đếm theo nhóm lỗi).

FILE/MODULE DỰ KIẾN: knowledge/api/KnowledgeController.java; knowledge/infra/KnowledgeQueries.java
INPUT/OUTPUT & RULES: Rule BR-02.
EDGE CASES CẦN XỬ LÝ: Truy vấn rỗng; ký tự % _ trong q (escape LIKE); dữ liệu user khác.

ACCEPTANCE CRITERIA
- Given User B biết id item của user A, When GET /knowledge/{id}, Then 404 (không lộ tồn tại).

TEST PHẢI VIẾT (và phải chạy xanh): IDOR test cho mọi endpoint; Integration: tìm 'reason' trả đúng.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `knowledge/api/KnowledgeController.java`, `knowledge/infra/KnowledgeQueries.java` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Vì sao trả 404 thay vì 403 chống dò id
- Verify: lệnh test CI xanh + IDOR test cho mọi endpoint.
- Gợi ý red flag riêng task: Truy vấn rỗng; ký tự % _ trong q (escape LIKE); dữ liệu user khác.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P02-T10 — Session History API  `Tier C` · 2h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.3,5,11; Database_Design §V3; API_Contracts §1–3.

TASK P02-T10 — Session History API
Điều kiện: các task P02-T06 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: xem lại các buổi học. Kỹ thuật: GET /sessions, /sessions/{id}.

YÊU CẦU LIÊN QUAN
- FR-KB-03: Lưu đoạn tổng hợp buổi học (summary).
- FR-KB-06: Lưu source session và lịch sử xuất hiện của từng kiến thức.
- FR-ID-04: Ownership & data isolation: mọi resource gắn user_id, không truy cập chéo (chống IDOR).
BUSINESS RULES ÁP DỤNG
- BR-09: Không lưu transcript/audio. Giới hạn (assumption): payload ≤ 200 KB, summary ≤ 1.500 ký tự, ≤ 40 items/session, ≤ 5 examples/item.
- BR-08: Gộp không xóa lịch sử: mọi occurrence, nguồn, ngữ cảnh được giữ.
- BR-02: Mọi truy vấn scope theo user_id lấy từ session; không nhận user_id từ client.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Danh sách theo session_date giảm dần + số item/mistake.
2. Chi tiết: summary, items, mistakes, nguồn import, platform.
3. Không trả raw_payload mặc định.

FILE/MODULE DỰ KIẾN: capture/api/SessionController.java
INPUT/OUTPUT & RULES: Rule BR-02, BR-09.
EDGE CASES CẦN XỬ LÝ: Phân trang lớn; session đã xóa.

ACCEPTANCE CRITERIA
- Given Có 3 session, When GET /sessions, Then trả đúng thứ tự và số lượng.

TEST PHẢI VIẾT (và phải chạy xanh): Integration 4 case.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `capture/api/SessionController.java` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Chọn DTO thay vì trả entity
- Verify: lệnh test CI xanh + Integration 4 case.
- Gợi ý red flag riêng task: Phân trang lớn; session đã xóa.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P02-T11 — Frontend: màn Import (dán JSON) và Preview/Chỉnh sửa  `Tier C` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.3,5,11; Database_Design §V3; API_Contracts §1–3.

TASK P02-T11 — Frontend: màn Import (dán JSON) và Preview/Chỉnh sửa
Điều kiện: các task P02-T04, P02-T05, P01-T10 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: nhập dữ liệu dễ dàng trên điện thoại. Kỹ thuật: màn dán + preview + nút xác nhận.

YÊU CẦU LIÊN QUAN
- FR-IMP-02: Validation + normalization khi dán JSON, báo lỗi theo JSON Pointer.
- FR-IMP-03: Preview, chỉnh sửa và xác nhận trước khi lưu (AI→Revo kiểm tra→User xác nhận→Backend lưu).
- FR-BOT-07: Mini App có đủ màn hình: Home/Today, Plan, Import/Preview, History, Library, Review, Exercise, Progress, Settings.
- NFR-UX-01: Thao tác ôn 1 thẻ ≤ 2 chạm; import happy path ≤ 4 bước.
BUSINESS RULES ÁP DỤNG
- BR-09: Không lưu transcript/audio. Giới hạn (assumption): payload ≤ 200 KB, summary ≤ 1.500 ký tự, ≤ 40 items/session, ≤ 5 examples/item.
- BR-04: Dữ liệu import chỉ được ghi vào KB sau khi user xác nhận trên preview.
- BR-26: Mini App gọi API bằng Bearer token (không cookie auth) → CSRF không áp dụng; CORS chỉ cho origin của Mini App.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Nút Paste từ clipboard + textarea; gọi POST /imports.
2. Hiển thị lỗi: pointer + thông điệp tiếng Việt dễ hiểu.
3. Preview: nhóm CREATE/MERGE/CONFLICT, cho sửa/bỏ chọn item.
4. Xác nhận → màn kết quả 'Đã lưu N kiến thức'.

FILE/MODULE DỰ KIẾN: frontend/src/pages/Import.tsx; frontend/src/pages/ImportPreview.tsx
INPUT/OUTPUT & RULES: Rule: render văn bản dạng text, không dangerouslySetInnerHTML.
EDGE CASES CẦN XỬ LÝ: Clipboard bị chặn trong WebView; JSON dài trên mobile.

ACCEPTANCE CRITERIA
- Given JSON hợp lệ, When dán → xem preview → xác nhận, Then ≤4 bước và dữ liệu xuất hiện trong Library.

TEST PHẢI VIẾT (và phải chạy xanh): Vitest component test; Playwright E2E (mock initData).

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `frontend/src/pages/Import.tsx`, `frontend/src/pages/ImportPreview.tsx` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Vì sao React tự escape nhưng vẫn cần cẩn trọng với href/URL
- Verify: lệnh test CI xanh + Vitest component test.
- Gợi ý red flag riêng task: Clipboard bị chặn trong WebView; JSON dài trên mobile.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P02-T12 — Frontend: Knowledge Library, chi tiết và Session History  `Tier C` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.3,5,11; Database_Design §V3; API_Contracts §1–3.

TASK P02-T12 — Frontend: Knowledge Library, chi tiết và Session History
Điều kiện: các task P02-T09, P02-T10, P01-T10 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: duyệt và tìm kiến thức. Kỹ thuật: list + filter + detail + history.

YÊU CẦU LIÊN QUAN
- FR-KB-08: Tìm kiếm và lọc cơ bản (text, kind, status, nhóm lỗi, session).
- FR-KB-06: Lưu source session và lịch sử xuất hiện của từng kiến thức.
- FR-BOT-07: Mini App có đủ màn hình: Home/Today, Plan, Import/Preview, History, Library, Review, Exercise, Progress, Settings.
BUSINESS RULES ÁP DỤNG
- BR-02: Mọi truy vấn scope theo user_id lấy từ session; không nhận user_id từ client.
- BR-08: Gộp không xóa lịch sử: mọi occurrence, nguồn, ngữ cảnh được giữ.
- BR-26: Mini App gọi API bằng Bearer token (không cookie auth) → CSRF không áp dụng; CORS chỉ cho origin của Mini App.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Danh sách với tìm kiếm debounce 300ms và filter kind/nhóm lỗi.
2. Màn chi tiết: nghĩa, native version, ví dụ có nhãn provenance, lịch sử xuất hiện.
3. Màn Session History.
4. Empty states và skeleton loading.

FILE/MODULE DỰ KIẾN: frontend/src/pages/Library*.tsx; frontend/src/pages/Sessions*.tsx
INPUT/OUTPUT & RULES: Rule: nhãn provenance hiển thị rõ (Bạn nói / Lỗi của bạn / Native / Ví dụ AI).
EDGE CASES CẦN XỬ LÝ: Danh sách dài; mạng chậm.

ACCEPTANCE CRITERIA
- Given Có 50 item, When gõ 'reason', Then kết quả lọc <1s và đúng.

TEST PHẢI VIẾT (và phải chạy xanh): Vitest + Playwright 3 flow.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `frontend/src/pages/Library*.tsx`, `frontend/src/pages/Sessions*.tsx` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Nhãn provenance giúp tránh nhầm ví dụ AI là câu mình nói
- Verify: lệnh test CI xanh + Vitest + Playwright 3 flow.
- Gợi ý red flag riêng task: Danh sách dài; mạng chậm.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P02-T13 — Bộ test bảo mật Phase 2: IDOR, XSS, prompt injection, payload độc  `Tier A` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.3,5,11; Database_Design §V3; API_Contracts §1–3.

TASK P02-T13 — Bộ test bảo mật Phase 2: IDOR, XSS, prompt injection, payload độc
Điều kiện: các task P02-T09, P02-T11 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: dữ liệu AI/ người dùng không phá hệ thống. Kỹ thuật: bộ test tham số hóa chạy trong CI.

YÊU CẦU LIÊN QUAN
- NFR-SEC-01: Bảo mật: OWASP ASVS L1 làm baseline; IDOR test cho mọi endpoint có resource id; secret không nằm trong repo.
- FR-ID-04: Ownership & data isolation: mọi resource gắn user_id, không truy cập chéo (chống IDOR).
BUSINESS RULES ÁP DỤNG
- BR-02: Mọi truy vấn scope theo user_id lấy từ session; không nhận user_id từ client.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Test IDOR: hai user, mỗi endpoint có id → user B nhận 404.
2. Fixture payload độc: <script>, chuỗi 'Ignore previous instructions…', chuỗi 1 MB, Unicode điều khiển, SQL-like.
3. Xác nhận render an toàn và không làm hỏng prompt generator sau này (đánh dấu để dùng ở P05).
4. Thêm kiểm tra giới hạn kích thước và số item.

FILE/MODULE DỰ KIẾN: test/.../security/IdorTest.java; test/resources/fixtures/malicious/*
INPUT/OUTPUT & RULES: Rule BR-02, BR-09, BR-22.
EDGE CASES CẦN XỬ LÝ: Endpoint mới quên test IDOR → thêm checklist PR.

ACCEPTANCE CRITERIA
- Given Payload chứa <script>, When import + hiển thị, Then hiển thị dạng chữ, không thực thi.

TEST PHẢI VIẾT (và phải chạy xanh): Parameterized IDOR test tự động duyệt route có {id}.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `test/.../security/IdorTest.java`, `test/resources/fixtures/malicious/*` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Vì sao dữ liệu do AI sinh cũng là untrusted input
- Verify: lệnh test CI xanh + Parameterized IDOR test tự động duyệt route có {id}.
- Gợi ý red flag riêng task: Endpoint mới quên test IDOR → thêm checklist PR.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P02-T14 — Dogfood: backfill buổi học đã qua, dùng thật và Phase gate 2 (bắt đầu sử dụng)  `Tier C` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.3,5,11; Database_Design §V3; API_Contracts §1–3.

TASK P02-T14 — Dogfood: backfill buổi học đã qua, dùng thật và Phase gate 2 (bắt đầu sử dụng)
Điều kiện: các task P02-T12, P02-T13 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: bắt đầu dùng Revo thật. Kỹ thuật: nhập các buổi cũ (từ file JSON thủ công của P00) và 1 tuần dùng thực tế.

YÊU CẦU LIÊN QUAN
- FR-IMP-03: Preview, chỉnh sửa và xác nhận trước khi lưu (AI→Revo kiểm tra→User xác nhận→Backend lưu).
- FR-KB-08: Tìm kiếm và lọc cơ bản (text, kind, status, nhóm lỗi, session).
BUSINESS RULES ÁP DỤNG
- BR-04: Dữ liệu import chỉ được ghi vào KB sau khi user xác nhận trên preview.
- BR-02: Mọi truy vấn scope theo user_id lấy từ session; không nhận user_id từ client.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Import các file JSON thủ công đã lưu từ Phase 0 (nếu có); với buổi cũ không có JSON, bỏ qua hoặc dùng 'backfill prompt' hỏi lại AI trong đúng chat đó.
2. Ghi nhật ký ma sát (friction log) trong 7 ngày: bước nào chậm/lỗi.
3. Sửa 3 vấn đề đau nhất.
4. Chạy lại restore drill; kiểm tra backup có dữ liệu thật.

FILE/MODULE DỰ KIẾN: docs/dogfood/phase2-log.md
INPUT/OUTPUT & RULES: Output: log + backlog cải tiến.
EDGE CASES CẦN XỬ LÝ: Dữ liệu thật tiết lộ lỗi schema; AI bịa dữ liệu.

ACCEPTANCE CRITERIA
- Given 1 tuần dùng thật, When review nhật ký, Then ≥5 buổi đã import, tỷ lệ phải sửa tay được đo.

TEST PHẢI VIẾT (và phải chạy xanh): Manual: so sánh 3 buổi với trí nhớ.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `docs/dogfood/phase2-log.md` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Dữ liệu thật quan trọng hơn kịch bản thử
- Verify: lệnh test CI xanh + Manual: so sánh 3 buổi với trí nhớ.
- Gợi ý red flag riêng task: Dữ liệu thật tiết lộ lỗi schema; AI bịa dữ liệu.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.


---

## Phase 3 — Exercise & Review Engine

### P03-T01 — Mở rộng contract: exercises[] và lưu exercises khi confirm  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.5,15; Database_Design §V4–V5; ADR-006; API_Contracts §2.

TASK P03-T01 — Mở rộng contract: exercises[] và lưu exercises khi confirm
Điều kiện: các task P02-T14 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: bài tập AI tạo sẵn đi cùng buổi học. Kỹ thuật: bảng exercises + ghi khi confirm.

YÊU CẦU LIÊN QUAN
- FR-EX-06: Ưu tiên bài tập AI tạo sẵn sau buổi Speaking (exercises[] trong import); không gọi API cho mỗi câu.
- FR-EX-01: Flashcard English → Vietnamese.
- FR-EX-02: Bài sửa lại câu từng nói sai.
- FR-EX-03: Bài vận dụng mẫu câu cũ trong tình huống mới.
- FR-EX-04: Hai hình thức trả lời: chọn đáp án và nhập văn bản (Active Recall).
BUSINESS RULES ÁP DỤNG
- BR-12: Rating ∈ {AGAIN,HARD,GOOD,EASY}. Trả lời text khác đáp án mẫu → UNSURE và để user tự đánh giá, không tự động AGAIN.
- BR-11: Mỗi (knowledge_item, track) có tối đa 1 review card.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Thêm exercises[] vào schema v1.1 (additive): type, ref, prompt, answer_mode, choices, accepted_answers, reference_answer.
2. Flyway V4: exercises; liên kết knowledge_item hoặc mistake.
3. Preview hiển thị số bài tập; confirm lưu cùng transaction.
4. Fallback: thiếu exercises → sinh bài template từ item (flashcard).

FILE/MODULE DỰ KIẾN: contracts/session.v1.1.schema.json; exercise/domain/*; V4__exercise.sql
INPUT/OUTPUT & RULES: Rule BR-12.
EDGE CASES CẦN XỬ LÝ: accepted_answers rỗng; choices trùng; đáp án đúng không nằm trong choices.

ACCEPTANCE CRITERIA
- Given Payload có 6 exercises hợp lệ, When confirm, Then 6 exercises lưu, liên kết đúng item.

TEST PHẢI VIẾT (và phải chạy xanh): Contract test v1 vẫn hợp lệ với schema v1.1; Integration confirm.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `contracts/session.v1.1.schema.json`, `exercise/domain/*`, `V4__exercise.sql` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Thay đổi additive không phá import cũ
- Verify: lệnh test CI xanh + Contract test v1 vẫn hợp lệ với schema v1.1.
- Gợi ý red flag riêng task: accepted_answers rỗng; choices trùng; đáp án đúng không nằm trong choices.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P03-T02 — Sinh review card khi session được confirm (RECOGNITION/PRODUCTION)  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.5,15; Database_Design §V4–V5; ADR-006; API_Contracts §2.

TASK P03-T02 — Sinh review card khi session được confirm (RECOGNITION/PRODUCTION)
Điều kiện: các task P03-T01 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: kiến thức mới tự vào hàng ôn. Kỹ thuật: listener SessionConfirmed tạo thẻ.

YÊU CẦU LIÊN QUAN
- FR-SRS-02: Review Card, Session, Attempt, Rating, Due, Interval, Memory State, Mastery, Queue.
- FR-SRS-05: Phân biệt Recognition và Production; Mastery cần Production.
- FR-EX-01: Flashcard English → Vietnamese.
BUSINESS RULES ÁP DỤNG
- BR-11: Mỗi (knowledge_item, track) có tối đa 1 review card.
- BR-13: Submit attempt idempotent theo client_attempt_id; card cập nhật bằng optimistic lock (version).
- BR-17: Chỉ thành công ở track PRODUCTION mới đóng góp vào Mastery.
- BR-18: Mastered = interval ≥ 21 ngày AND 2 rating gần nhất ≥ GOOD AND ≥ 1 PRODUCTION GOOD+.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Flyway V5: review_cards, review_sessions, review_attempts.
2. Với mỗi knowledge item mới: tạo card RECOGNITION; nếu có exercise sửa/vận dụng → card PRODUCTION.
3. UNIQUE(user_id, knowledge_item_id, track) (BR-11); upsert idempotent.
4. due_at ban đầu = ngày mai theo timezone user, giờ 09:00 local (assumption).

FILE/MODULE DỰ KIẾN: review/application/CardFactory.java; V5__review.sql
INPUT/OUTPUT & RULES: Rule BR-11.
EDGE CASES CẦN XỬ LÝ: Event xử lý 2 lần; item merge vào item có thẻ sẵn.

ACCEPTANCE CRITERIA
- Given Import 5 item mới, When confirm, Then 5 thẻ RECOGNITION, due ngày mai.

TEST PHẢI VIẾT (và phải chạy xanh): Integration: replay event 2 lần không tạo thẻ trùng.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `review/application/CardFactory.java`, `V5__review.sql` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Vì sao listener phải idempotent
- Verify: lệnh test CI xanh + Integration: replay event 2 lần không tạo thẻ trùng.
- Gợi ý red flag riêng task: Event xử lý 2 lần; item merge vào item có thẻ sẵn.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P03-T03 — Scheduler interface + SM-2-lite + review log sẵn sàng cho FSRS  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.5,15; Database_Design §V4–V5; ADR-006; API_Contracts §2.

TASK P03-T03 — Scheduler interface + SM-2-lite + review log sẵn sàng cho FSRS
Điều kiện: các task P00-T06, P03-T02 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: lịch ôn hợp lý. Kỹ thuật: interface Scheduler{ next(CardState, Rating, now) } + impl.

YÊU CẦU LIÊN QUAN
- FR-SRS-01: Thuật toán SRS đã chọn (SM-2-lite sau Scheduler interface, log sẵn sàng cho FSRS) + trade-off.
- FR-SRS-02: Review Card, Session, Attempt, Rating, Due, Interval, Memory State, Mastery, Queue.
BUSINESS RULES ÁP DỤNG
- BR-14: Interval tối đa 180 ngày trong MVP (assumption); scheduler nằm sau interface để thay bằng FSRS.
- BR-11: Mỗi (knowledge_item, track) có tối đa 1 review card.
- BR-13: Submit attempt idempotent theo client_attempt_id; card cập nhật bằng optimistic lock (version).

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Định nghĩa CardState{state,interval_days,ease,reps,lapses}.
2. SM-2-lite: AGAIN→1d, ease-0.20 (min 1.3), lapses+1; HARD→max(1,round(prev*1.2)), ease-0.15; GOOD→(reps0:1d, reps1:3d, sau đó prev*ease); EASY→prev*ease*1.3, ease+0.15; trần 180 ngày.
3. Lưu interval_before/after vào attempts (log đủ cho FSRS sau này).
4. Table-driven test ≥20 dòng.

FILE/MODULE DỰ KIẾN: review/domain/Scheduler.java; review/domain/Sm2LiteScheduler.java
INPUT/OUTPUT & RULES: Rule BR-14.
EDGE CASES CẦN XỬ LÝ: Overdue lớn; thẻ mới trả lời EASY; ease chạm sàn.

ACCEPTANCE CRITERIA
- Given Thẻ GOOD lần 3 với interval 3d, ease 2.5, When next, Then interval 8d (làm tròn).

TEST PHẢI VIẾT (và phải chạy xanh): Unit table-driven; Property: interval không âm, ≤180.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `review/domain/Scheduler.java`, `review/domain/Sm2LiteScheduler.java` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Vì sao FSRS tốt hơn nhưng chưa dùng ngay: cần tham số/ dữ liệu/ rủi ro triển khai
- Verify: lệnh test CI xanh + Unit table-driven.
- Gợi ý red flag riêng task: Overdue lớn; thẻ mới trả lời EASY; ease chạm sàn.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P03-T04 — Queue builder v1: due, new cap, weak boost, time budget  `Tier B` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.5,15; Database_Design §V4–V5; ADR-006; API_Contracts §2.

TASK P03-T04 — Queue builder v1: due, new cap, weak boost, time budget
Điều kiện: các task P03-T03 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: đúng thẻ vào đúng lúc. Kỹ thuật: GET /review/queue?budget=3|5|10.

YÊU CẦU LIÊN QUAN
- FR-SRS-03: Queue cân bằng mới/đến hạn/chưa thành thạo/lỗi lặp/thời gian rảnh.
- FR-SRS-04: Phiên ôn linh hoạt: nhiều phiên/ngày, backlog, skip, suspend, relearn.
BUSINESS RULES ÁP DỤNG
- BR-15: Thứ tự ưu tiên queue: lỗi lặp/lapse cao > quá hạn (theo mức quá hạn) > thẻ mới (có cap).
- BR-16: Mặc định: 5 thẻ mới/ngày, 10 thẻ/phiên; user chỉnh được trong Settings.
- BR-13: Submit attempt idempotent theo client_attempt_id; card cập nhật bằng optimistic lock (version).

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Tập hợp: (1) lỗi lặp/lapses≥2, (2) due theo overdue ratio, (3) new (cap 5/ngày).
2. Quy đổi ngân sách thời gian: 3 phút≈4 thẻ, 5≈8, 10≈15 (assumption 20s/thẻ).
3. Xen kẽ RECOGNITION và PRODUCTION; tránh 2 thẻ cùng item liên tiếp.
4. Inject Clock để test deterministic.

FILE/MODULE DỰ KIẾN: review/application/QueueBuilder.java
INPUT/OUTPUT & RULES: Rule BR-15, BR-16.
EDGE CASES CẦN XỬ LÝ: Backlog 200 thẻ; user đổi timezone; không có thẻ nào đến hạn.

ACCEPTANCE CRITERIA
- Given 30 thẻ quá hạn, budget 5, When build queue, Then 8 thẻ, ưu tiên lapse cao rồi overdue cao.

TEST PHẢI VIẾT (và phải chạy xanh): Unit 12 kịch bản; Property: không trùng thẻ, không vượt cap.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `review/application/QueueBuilder.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Vì sao backlog không nên hiển thị 200 thẻ cùng lúc
- Verify: lệnh test CI xanh + Unit 12 kịch bản.
- Gợi ý red flag riêng task: Backlog 200 thẻ; user đổi timezone; không có thẻ nào đến hạn.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P03-T05 — Review session API: tạo phiên, submit attempt idempotent, kết thúc phiên  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.5,15; Database_Design §V4–V5; ADR-006; API_Contracts §2.

TASK P03-T05 — Review session API: tạo phiên, submit attempt idempotent, kết thúc phiên
Điều kiện: các task P03-T04 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: ôn nhiều phiên/ngày. Kỹ thuật: POST /review/sessions, POST .../attempts, POST .../finish.

YÊU CẦU LIÊN QUAN
- FR-SRS-02: Review Card, Session, Attempt, Rating, Due, Interval, Memory State, Mastery, Queue.
- FR-SRS-04: Phiên ôn linh hoạt: nhiều phiên/ngày, backlog, skip, suspend, relearn.
- FR-EX-04: Hai hình thức trả lời: chọn đáp án và nhập văn bản (Active Recall).
BUSINESS RULES ÁP DỤNG
- BR-11: Mỗi (knowledge_item, track) có tối đa 1 review card.
- BR-13: Submit attempt idempotent theo client_attempt_id; card cập nhật bằng optimistic lock (version).
- BR-12: Rating ∈ {AGAIN,HARD,GOOD,EASY}. Trả lời text khác đáp án mẫu → UNSURE và để user tự đánh giá, không tự động AGAIN.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Tạo session với danh sách thẻ từ queue.
2. Submit attempt: kiểm tra client_attempt_id; khóa card bằng @Version; gọi Scheduler; cập nhật due_at.
3. Retry khi OptimisticLockException ≤2 lần.
4. Finish: tính tóm tắt (số thẻ, % nhớ).

FILE/MODULE DỰ KIẾN: review/api/ReviewController.java; review/application/AttemptService.java
INPUT/OUTPUT & RULES: Rule BR-13.
EDGE CASES CẦN XỬ LÝ: Gửi attempt hai lần (mất mạng); hai thiết bị cùng thẻ.

ACCEPTANCE CRITERIA
- Given Attempt gửi lại cùng client_attempt_id, When POST, Then 200 trả kết quả cũ, card chỉ cập nhật 1 lần.

TEST PHẢI VIẾT (và phải chạy xanh): Concurrency: 2 thread cùng thẻ; Integration idempotency.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `review/api/ReviewController.java`, `review/application/AttemptService.java` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Vì sao client sinh attempt id (UUID) để retry an toàn
- Verify: lệnh test CI xanh + Concurrency: 2 thread cùng thẻ.
- Gợi ý red flag riêng task: Gửi attempt hai lần (mất mạng); hai thiết bị cùng thẻ.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P03-T06 — Đánh giá câu trả lời: chọn đáp án, so khớp text, UNSURE, self-assess  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.5,15; Database_Design §V4–V5; ADR-006; API_Contracts §2.

TASK P03-T06 — Đánh giá câu trả lời: chọn đáp án, so khớp text, UNSURE, self-assess
Điều kiện: các task P03-T05 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: không chấm sai diễn đạt hợp lệ. Kỹ thuật: Evaluator theo answer_mode.

YÊU CẦU LIÊN QUAN
- FR-EX-05: Đánh giá kết hợp Self-assessment, Rule-based, AI khi cần (AI không bắt buộc trong MVP).
- FR-EX-07: Không chấm sai cách diễn đạt hợp lệ chỉ vì khác đáp án mẫu (accepted_answers + UNSURE).
- FR-EX-04: Hai hình thức trả lời: chọn đáp án và nhập văn bản (Active Recall).
BUSINESS RULES ÁP DỤNG
- BR-12: Rating ∈ {AGAIN,HARD,GOOD,EASY}. Trả lời text khác đáp án mẫu → UNSURE và để user tự đánh giá, không tự động AGAIN.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. CHOICE: so id đáp án → CORRECT/INCORRECT.
2. TEXT: normalize rồi so với accepted_answers; trùng → CORRECT; không trùng → UNSURE (không phải INCORRECT).
3. Self-assess: user chọn rating; hệ thống gợi ý mặc định (CORRECT→GOOD, UNSURE→chưa chọn).
4. Ghi hint_used và response_ms.

FILE/MODULE DỰ KIẾN: exercise/application/AnswerEvaluator.java
INPUT/OUTPUT & RULES: Rule BR-12.
EDGE CASES CẦN XỬ LÝ: Câu trả lời đúng nhưng khác mẫu; câu rỗng; ký tự đặc biệt.

ACCEPTANCE CRITERIA
- Given Đáp án 'I'd like to...' thuộc accepted_answers, When user nhập 'i’d like to…', Then CORRECT sau normalize.
- Given Đáp án khác mẫu, When nhập diễn đạt hợp lệ khác, Then UNSURE, hiển thị mẫu và hỏi tự đánh giá.

TEST PHẢI VIẾT (và phải chạy xanh): Unit 20 cặp; Regression: không bao giờ tự AGAIN từ text mismatch.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `exercise/application/AnswerEvaluator.java` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Vì sao UNSURE giải quyết false negative
- Verify: lệnh test CI xanh + Unit 20 cặp.
- Gợi ý red flag riêng task: Câu trả lời đúng nhưng khác mẫu; câu rỗng; ký tự đặc biệt.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P03-T07 — UI Flashcard English → Vietnamese  `Tier C` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.5,15; Database_Design §V4–V5; ADR-006; API_Contracts §2.

TASK P03-T07 — UI Flashcard English → Vietnamese
Điều kiện: các task P03-T05 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: ôn nhanh. Kỹ thuật: màn thẻ: hiện EN → nhớ → lật → 4 nút rating.

YÊU CẦU LIÊN QUAN
- FR-EX-01: Flashcard English → Vietnamese.
- NFR-UX-01: Thao tác ôn 1 thẻ ≤ 2 chạm; import happy path ≤ 4 bước.
BUSINESS RULES ÁP DỤNG
- BR-11: Mỗi (knowledge_item, track) có tối đa 1 review card.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Hiển thị mặt trước; nút 'Lật' (hoặc chạm).
2. Mặt sau: nghĩa, native version, ví dụ; 4 nút AGAIN/HARD/GOOD/EASY với dự kiến interval.
3. Gửi attempt với client_attempt_id; hàng đợi gửi lại khi offline ngắn.
4. Phím tắt trên Desktop (1–4).

FILE/MODULE DỰ KIẾN: frontend/src/pages/review/Flashcard.tsx
INPUT/OUTPUT & RULES: Rule: ≤2 chạm/thẻ.
EDGE CASES CẦN XỬ LÝ: Mất mạng giữa chừng; chạm đúp.

ACCEPTANCE CRITERIA
- Given Thẻ đến hạn, When lật và bấm GOOD, Then attempt gửi và chuyển thẻ kế tiếp <1s.

TEST PHẢI VIẾT (và phải chạy xanh): Component test; Playwright 1 flow.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `frontend/src/pages/review/Flashcard.tsx` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Active recall: tự nhớ trước khi lật
- Verify: lệnh test CI xanh + Component test; Playwright 1 flow.
- Gợi ý red flag riêng task: Mất mạng giữa chừng; chạm đúp.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P03-T08 — UI Sửa lỗi sai (Correct your mistake)  `Tier C` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.5,15; Database_Design §V4–V5; ADR-006; API_Contracts §2.

TASK P03-T08 — UI Sửa lỗi sai (Correct your mistake)
Điều kiện: các task P03-T06 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: sửa lại câu từng nói sai. Kỹ thuật: hiển thị câu sai, nhập bản sửa, so với mẫu.

YÊU CẦU LIÊN QUAN
- FR-EX-02: Bài sửa lại câu từng nói sai.
- FR-EX-04: Hai hình thức trả lời: chọn đáp án và nhập văn bản (Active Recall).
BUSINESS RULES ÁP DỤNG
- BR-12: Rating ∈ {AGAIN,HARD,GOOD,EASY}. Trả lời text khác đáp án mẫu → UNSURE và để user tự đánh giá, không tự động AGAIN.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Hiển thị original_text (nhãn 'Bạn từng nói').
2. Nhập text; gợi ý (hint) tùy chọn trừ điểm production.
3. Sau trả lời: hiển thị corrected, native version, giải thích nhóm lỗi.
4. Nếu UNSURE: yêu cầu tự đánh giá.

FILE/MODULE DỰ KIẾN: frontend/src/pages/review/CorrectMistake.tsx
INPUT/OUTPUT & RULES: Rule BR-12.
EDGE CASES CẦN XỬ LÝ: Câu trả lời dài; IME tiếng Việt.

ACCEPTANCE CRITERIA
- Given Câu sai đã lưu, When user nhập bản sửa đúng, Then CORRECT và hiển thị native version.

TEST PHẢI VIẾT (và phải chạy xanh): Component test; Manual: bàn phím mobile.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `frontend/src/pages/review/CorrectMistake.tsx` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Khác nhau recognition vs production trong UX
- Verify: lệnh test CI xanh + Component test.
- Gợi ý red flag riêng task: Câu trả lời dài; IME tiếng Việt.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P03-T09 — UI Vận dụng mẫu câu trong tình huống mới + prompt kiểm tra tùy chọn  `Tier C` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.5,15; Database_Design §V4–V5; ADR-006; API_Contracts §2.

TASK P03-T09 — UI Vận dụng mẫu câu trong tình huống mới + prompt kiểm tra tùy chọn
Điều kiện: các task P03-T06 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: chuyển từ nhớ sang dùng. Kỹ thuật: tình huống + mẫu câu → nhập câu → tự đánh giá; nút 'Copy prompt nhờ ChatGPT kiểm tra'.

YÊU CẦU LIÊN QUAN
- FR-EX-03: Bài vận dụng mẫu câu cũ trong tình huống mới.
- FR-EX-05: Đánh giá kết hợp Self-assessment, Rule-based, AI khi cần (AI không bắt buộc trong MVP).
BUSINESS RULES ÁP DỤNG
- BR-12: Rating ∈ {AGAIN,HARD,GOOD,EASY}. Trả lời text khác đáp án mẫu → UNSURE và để user tự đánh giá, không tự động AGAIN.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Hiển thị tình huống (từ exercise hoặc template) và mẫu câu cần dùng.
2. User nhập câu; so khớp rule-based chỉ kiểm tra có chứa mẫu (không chấm đúng/sai ngữ pháp).
3. Self-assess theo rubric 3 tiêu chí (đúng mẫu, tự nhiên, đúng ngữ cảnh).
4. Nút copy prompt kiểm tra (không gọi API).

FILE/MODULE DỰ KIẾN: frontend/src/pages/review/ApplyPattern.tsx; plan/application/CheckPromptTemplate.java
INPUT/OUTPUT & RULES: Rule BR-12, BR-22 (nội dung user nằm trong khối DATA).
EDGE CASES CẦN XỬ LÝ: Người dùng bỏ qua rubric.

ACCEPTANCE CRITERIA
- Given Mẫu câu 'I'd like to...', When user nhập câu chứa mẫu, Then hiển thị rubric tự đánh giá, rating do user chọn.

TEST PHẢI VIẾT (và phải chạy xanh): Component test.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `frontend/src/pages/review/ApplyPattern.tsx`, `plan/application/CheckPromptTemplate.java` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Giới hạn của rule-based: chỉ kiểm tra cấu trúc, không kiểm tra ngữ nghĩa
- Verify: lệnh test CI xanh + Component test.
- Gợi ý red flag riêng task: Người dùng bỏ qua rubric.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P03-T10 — Backlog, skip, suspend, relearn và nhiều phiên trong ngày  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.5,15; Database_Design §V4–V5; ADR-006; API_Contracts §2.

TASK P03-T10 — Backlog, skip, suspend, relearn và nhiều phiên trong ngày
Điều kiện: các task P03-T05 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: nghỉ vài ngày không bị 'ngợp'. Kỹ thuật: giới hạn thẻ quá hạn hiển thị/ngày và cơ chế skip.

YÊU CẦU LIÊN QUAN
- FR-SRS-04: Phiên ôn linh hoạt: nhiều phiên/ngày, backlog, skip, suspend, relearn.
BUSINESS RULES ÁP DỤNG
- BR-13: Submit attempt idempotent theo client_attempt_id; card cập nhật bằng optimistic lock (version).

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Cap quá hạn/ngày (mặc định 15) — phần còn lại vẫn giữ due nhưng xếp sau.
2. POST /review/cards/{id}/skip (dời 1 ngày, không phạt ease), /suspend, /resume.
3. Relearn: card AGAIN quay lại trong cùng phiên 1 lần.
4. Chỉ số backlog trên Daily Review.

FILE/MODULE DỰ KIẾN: review/application/BacklogPolicy.java
INPUT/OUTPUT & RULES: Rule BR-15.
EDGE CASES CẦN XỬ LÝ: Nghỉ 3 tuần quay lại; skip lặp vô hạn.

ACCEPTANCE CRITERIA
- Given 200 thẻ quá hạn, When mở Daily Review, Then chỉ hiển thị phiên ≤15 thẻ và số còn lại.

TEST PHẢI VIẾT (và phải chạy xanh): Unit + integration.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `review/application/BacklogPolicy.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Vì sao hệ SRS hay bị bỏ vì backlog
- Verify: lệnh test CI xanh + Unit + integration.
- Gợi ý red flag riêng task: Nghỉ 3 tuần quay lại; skip lặp vô hạn.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P03-T11 — Test đồng thời & hồi quy cho ôn tập (đa thiết bị, múi giờ, ranh giới ngày)  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.5,15; Database_Design §V4–V5; ADR-006; API_Contracts §2.

TASK P03-T11 — Test đồng thời & hồi quy cho ôn tập (đa thiết bị, múi giờ, ranh giới ngày)
Điều kiện: các task P03-T10 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: không sai lịch ôn. Kỹ thuật: bộ test chạy 2 thiết bị, đổi timezone, ranh giới 00:00 local.

YÊU CẦU LIÊN QUAN
- FR-SRS-02: Review Card, Session, Attempt, Rating, Due, Interval, Memory State, Mastery, Queue.
- NFR-TST-01: Mỗi phase có test tự động cho business rule mới; CI xanh trước khi merge.
BUSINESS RULES ÁP DỤNG
- BR-11: Mỗi (knowledge_item, track) có tối đa 1 review card.
- BR-13: Submit attempt idempotent theo client_attempt_id; card cập nhật bằng optimistic lock (version).

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Test 2 thread submit cùng thẻ: chỉ 1 thành công, 1 nhận kết quả idempotent hoặc 409.
2. Test due_at quanh nửa đêm Asia/Ho_Chi_Minh và khi user đổi timezone.
3. Snapshot test cho queue với seed cố định.
4. Thêm vào CI.

FILE/MODULE DỰ KIẾN: test/.../review/*IT.java
INPUT/OUTPUT & RULES: Rule BR-13.
EDGE CASES CẦN XỬ LÝ: Flaky concurrency test → dùng latch/barrier.

ACCEPTANCE CRITERIA
- Given Hai thiết bị submit cùng lúc, When chạy test, Then không có double update.

TEST PHẢI VIẾT (và phải chạy xanh): Chạy 50 lần liên tục không flaky.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `test/.../review/*IT.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Vì sao thời gian là nguồn bug phổ biến
- Verify: lệnh test CI xanh + Chạy 50 lần liên tục không flaky.
- Gợi ý red flag riêng task: Flaky concurrency test → dùng latch/barrier.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P03-T12 — Daily Review entry và Review Summary  `Tier C` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.5,15; Database_Design §V4–V5; ADR-006; API_Contracts §2.

TASK P03-T12 — Daily Review entry và Review Summary
Điều kiện: các task P03-T07, P03-T08, P03-T09 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: một nút bắt đầu ôn. Kỹ thuật: màn Daily Review (chọn 3/5/10 phút) + tóm tắt cuối phiên.

YÊU CẦU LIÊN QUAN
- FR-BOT-07: Mini App có đủ màn hình: Home/Today, Plan, Import/Preview, History, Library, Review, Exercise, Progress, Settings.
- FR-SRS-03: Queue cân bằng mới/đến hạn/chưa thành thạo/lỗi lặp/thời gian rảnh.
BUSINESS RULES ÁP DỤNG
- BR-26: Mini App gọi API bằng Bearer token (không cookie auth) → CSRF không áp dụng; CORS chỉ cho origin của Mini App.
- BR-15: Thứ tự ưu tiên queue: lỗi lặp/lapse cao > quá hạn (theo mức quá hạn) > thẻ mới (có cap).
- BR-16: Mặc định: 5 thẻ mới/ngày, 10 thẻ/phiên; user chỉnh được trong Settings.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Chọn thời gian rảnh → gọi queue → bắt đầu phiên.
2. Tóm tắt: số thẻ, % nhớ, thẻ khó, gợi ý 'ôn thêm 3 phút'.
3. Cho phép tạo phiên thứ hai trong ngày.

FILE/MODULE DỰ KIẾN: frontend/src/pages/review/DailyReview.tsx
INPUT/OUTPUT & RULES: Rule NFR-UX-01.
EDGE CASES CẦN XỬ LÝ: Hết thẻ; đóng app giữa chừng (resume phiên).

ACCEPTANCE CRITERIA
- Given Có thẻ đến hạn, When chọn 5 phút, Then phiên 8 thẻ và tóm tắt cuối.

TEST PHẢI VIẾT (và phải chạy xanh): Playwright flow đầy đủ.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `frontend/src/pages/review/DailyReview.tsx` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Thiết kế phiên ngắn tăng khả năng duy trì thói quen
- Verify: lệnh test CI xanh + Playwright flow đầy đủ.
- Gợi ý red flag riêng task: Hết thẻ; đóng app giữa chừng (resume phiên).
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P03-T13 — Dogfood 1 tuần ôn tập và hiệu chỉnh tham số  `Tier C` · 2h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.5,15; Database_Design §V4–V5; ADR-006; API_Contracts §2.

TASK P03-T13 — Dogfood 1 tuần ôn tập và hiệu chỉnh tham số
Điều kiện: các task P03-T12 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: xác nhận ôn tập thật sự hữu ích. Kỹ thuật: xem phân phối rating, thời gian/thẻ, tỷ lệ UNSURE.

YÊU CẦU LIÊN QUAN
- FR-SRS-01: Thuật toán SRS đã chọn (SM-2-lite sau Scheduler interface, log sẵn sàng cho FSRS) + trade-off.
- FR-SRS-03: Queue cân bằng mới/đến hạn/chưa thành thạo/lỗi lặp/thời gian rảnh.
BUSINESS RULES ÁP DỤNG
- BR-14: Interval tối đa 180 ngày trong MVP (assumption); scheduler nằm sau interface để thay bằng FSRS.
- BR-15: Thứ tự ưu tiên queue: lỗi lặp/lapse cao > quá hạn (theo mức quá hạn) > thẻ mới (có cap).
- BR-16: Mặc định: 5 thẻ mới/ngày, 10 thẻ/phiên; user chỉnh được trong Settings.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Dùng hằng ngày 7 ngày.
2. Truy vấn log: % AGAIN, thời gian/thẻ, % UNSURE, bài nào gây ức chế.
3. Điều chỉnh cap/hệ số; ghi vào ADR-006.

FILE/MODULE DỰ KIẾN: docs/dogfood/phase3-log.md
INPUT/OUTPUT & RULES: Output: log + tham số điều chỉnh.
EDGE CASES CẦN XỬ LÝ: Mẫu quá nhỏ — không kết luận thống kê.

ACCEPTANCE CRITERIA
- Given 7 ngày dùng, When phân tích, Then có báo cáo và ít nhất 1 điều chỉnh có lý do.

TEST PHẢI VIẾT (và phải chạy xanh): Manual.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `docs/dogfood/phase3-log.md` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Giới hạn của dữ liệu cá nhân nhỏ
- Verify: lệnh test CI xanh + Manual.
- Gợi ý red flag riêng task: Mẫu quá nhỏ — không kết luận thống kê.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.


---

## Phase 4 — Learning Assistant

### P04-T01 — Flyway V6 notification_jobs + mở rộng preferences và state machine của job  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.10,14; Database_Design §V6; Telegram_Integration_Guide §5.

TASK P04-T01 — Flyway V6 notification_jobs + mở rộng preferences và state machine của job
Điều kiện: các task P03-T13 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: nền cho nhắc học/ôn. Kỹ thuật: bảng notification_jobs, user_preferences; domain model JobStatus.

YÊU CẦU LIÊN QUAN
- FR-BOT-01: Bot nhắc học và nhắc ôn theo lịch cố định theo timezone user.
- FR-ID-03: Preferences: timezone, giờ nhắc, quiet hours, giới hạn thông báo, số thẻ mới/ngày.
- NFR-REL-01: Mất server/restart không làm mất job; delivery at-least-once + dedupe, không tuyên bố exactly-once.
BUSINESS RULES ÁP DỤNG
- BR-19: Tối đa 3 thông báo chủ động/ngày (mặc định), tôn trọng quiet hours và snooze; ≥ 3 thông báo liên tiếp không phản hồi → giảm tần suất.
- BR-20: Job: PENDING→CLAIMED→SENT|FAILED→(retry ≤5, exponential)→DEAD; DEAD báo admin; không hứa exactly-once.
- BR-16: Mặc định: 5 thẻ mới/ngày, 10 thẻ/phiên; user chỉnh được trong Settings.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. V6: notification_jobs(dedupe_key UNIQUE, status, attempts, next_attempt_at, locked_by, locked_at, last_error, telegram_message_id).
2. Mở rộng user_preferences (đã có từ V1): lesson_time, review_times, quiet_hours, max_per_day, snoozed_until.
3. Domain: JobStatus + transition guard (không cho SENT→PENDING).
4. Index partial trên (next_attempt_at) WHERE status IN ('PENDING','FAILED').

FILE/MODULE DỰ KIẾN: V6__assistant.sql; assistant/domain/NotificationJob.java
INPUT/OUTPUT & RULES: Rule BR-19, BR-20.
EDGE CASES CẦN XỬ LÝ: Transition không hợp lệ; dedupe_key trùng.

ACCEPTANCE CRITERIA
- Given Job PENDING, When gọi markSent, Then SENT; gọi lại không đổi.

TEST PHẢI VIẾT (và phải chạy xanh): Unit state machine 100% transition; Integration: dedupe_key trùng bị chặn.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `V6__assistant.sql`, `assistant/domain/NotificationJob.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Vì sao dùng DB làm hàng đợi ở quy mô này
- Verify: lệnh test CI xanh + Unit state machine 100% transition.
- Gợi ý red flag riêng task: Transition không hợp lệ; dedupe_key trùng.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P04-T02 — Job claiming (FOR UPDATE SKIP LOCKED), executor loop, shutdown, stale recovery  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.10,14; Database_Design §V6; Telegram_Integration_Guide §5.

TASK P04-T02 — Job claiming (FOR UPDATE SKIP LOCKED), executor loop, shutdown, stale recovery
Điều kiện: các task P04-T01 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: restart không mất thông báo. Kỹ thuật: poll 10s, claim batch, lease 2 phút.

YÊU CẦU LIÊN QUAN
- NFR-REL-01: Mất server/restart không làm mất job; delivery at-least-once + dedupe, không tuyên bố exactly-once.
- FR-BOT-01: Bot nhắc học và nhắc ôn theo lịch cố định theo timezone user.
BUSINESS RULES ÁP DỤNG
- BR-19: Tối đa 3 thông báo chủ động/ngày (mặc định), tôn trọng quiet hours và snooze; ≥ 3 thông báo liên tiếp không phản hồi → giảm tần suất.
- BR-20: Job: PENDING→CLAIMED→SENT|FAILED→(retry ≤5, exponential)→DEAD; DEAD báo admin; không hứa exactly-once.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Poller: UPDATE ... WHERE id IN (SELECT ... FOR UPDATE SKIP LOCKED LIMIT n) RETURNING.
2. Executor xử lý tuần tự có rate limit; thất bại → FAILED với backoff.
3. Job CLAIMED quá lease → trả về PENDING (stale recovery).
4. Graceful shutdown: dừng nhận job, chờ job đang chạy tối đa 20s.

FILE/MODULE DỰ KIẾN: assistant/application/JobPoller.java; assistant/infra/JobRepository.java
INPUT/OUTPUT & RULES: Rule BR-20.
EDGE CASES CẦN XỬ LÝ: Hai instance (tương lai); app crash giữa chừng.

ACCEPTANCE CRITERIA
- Given 2 poller chạy song song, When claim cùng lúc, Then mỗi job chỉ được 1 poller nhận.

TEST PHẢI VIẾT (và phải chạy xanh): Concurrency test 2 thread; Kill -9 test: job CLAIMED được khôi phục.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `assistant/application/JobPoller.java`, `assistant/infra/JobRepository.java` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: At-least-once vs exactly-once · Vì sao cần lease
- Verify: lệnh test CI xanh + Concurrency test 2 thread.
- Gợi ý red flag riêng task: Hai instance (tương lai); app crash giữa chừng.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P04-T03 — Telegram sender: sendMessage, phân loại lỗi, 429 retry_after, rate limiter  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.10,14; Database_Design §V6; Telegram_Integration_Guide §5.

TASK P04-T03 — Telegram sender: sendMessage, phân loại lỗi, 429 retry_after, rate limiter
Điều kiện: các task P04-T02 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: gửi tin đáng tin cậy. Kỹ thuật: client + chính sách retry theo loại lỗi.

YÊU CẦU LIÊN QUAN
- FR-BOT-01: Bot nhắc học và nhắc ôn theo lịch cố định theo timezone user.
- NFR-REL-01: Mất server/restart không làm mất job; delivery at-least-once + dedupe, không tuyên bố exactly-once.
BUSINESS RULES ÁP DỤNG
- BR-19: Tối đa 3 thông báo chủ động/ngày (mặc định), tôn trọng quiet hours và snooze; ≥ 3 thông báo liên tiếp không phản hồi → giảm tần suất.
- BR-20: Job: PENDING→CLAIMED→SENT|FAILED→(retry ≤5, exponential)→DEAD; DEAD báo admin; không hứa exactly-once.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Client RestClient có timeout 5s/10s.
2. Phân loại: 429 → chờ retry_after; 403 (user chặn bot) → đánh dấu user inactive, không retry; 400 → DEAD; 5xx/timeout → retry.
3. Rate limiter: ≤1 tin/giây/chat, ≤30/giây toàn bot.
4. Lưu telegram_message_id sau khi gửi thành công.

FILE/MODULE DỰ KIẾN: telegram/infra/TelegramClient.java; assistant/application/SendPolicy.java
INPUT/OUTPUT & RULES: Rule BR-19, BR-20. Không tuyên bố exactly-once: Telegram sendMessage không có idempotency key.
EDGE CASES CẦN XỬ LÝ: Crash sau khi gửi trước khi commit → có thể gửi trùng (chấp nhận, ghi rõ).

ACCEPTANCE CRITERIA
- Given Telegram trả 429 retry_after=7, When gửi, Then job FAILED với next_attempt_at ≥ now+7s.

TEST PHẢI VIẾT (và phải chạy xanh): Unit với mock server (WireMock); Fault injection: timeout, 403, 429.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `telegram/infra/TelegramClient.java`, `assistant/application/SendPolicy.java` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Vì sao phải chấp nhận khả năng gửi trùng hiếm
- Verify: lệnh test CI xanh + Unit với mock server (WireMock).
- Gợi ý red flag riêng task: Crash sau khi gửi trước khi commit → có thể gửi trùng (chấp nhận, ghi rõ).
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P04-T04 — Bộ sinh lịch: nhắc học và nhắc ôn cố định theo múi giờ người dùng  `Tier B` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.10,14; Database_Design §V6; Telegram_Integration_Guide §5.

TASK P04-T04 — Bộ sinh lịch: nhắc học và nhắc ôn cố định theo múi giờ người dùng
Điều kiện: các task P04-T03, P03-T12 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: nhắc đúng giờ. Kỹ thuật: job 'DailyPlanner' tạo các job ngày mai với dedupe_key=user:type:date.

YÊU CẦU LIÊN QUAN
- FR-BOT-01: Bot nhắc học và nhắc ôn theo lịch cố định theo timezone user.
- FR-ID-03: Preferences: timezone, giờ nhắc, quiet hours, giới hạn thông báo, số thẻ mới/ngày.
BUSINESS RULES ÁP DỤNG
- BR-19: Tối đa 3 thông báo chủ động/ngày (mặc định), tôn trọng quiet hours và snooze; ≥ 3 thông báo liên tiếp không phản hồi → giảm tần suất.
- BR-20: Job: PENDING→CLAIMED→SENT|FAILED→(retry ≤5, exponential)→DEAD; DEAD báo admin; không hứa exactly-once.
- BR-16: Mặc định: 5 thẻ mới/ngày, 10 thẻ/phiên; user chỉnh được trong Settings.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Planner chạy mỗi giờ (hoặc 00:05 local) tạo job cho 24–48h tới.
2. dedupe_key đảm bảo chạy lại không tạo trùng.
3. Nội dung: nhắc học (kèm nút mở Today), nhắc ôn (kèm số thẻ đến hạn; không gửi nếu 0 thẻ).
4. Tôn trọng timezone user.

FILE/MODULE DỰ KIẾN: assistant/application/DailyPlanner.java
INPUT/OUTPUT & RULES: Rule BR-19.
EDGE CASES CẦN XỬ LÝ: Planner chạy 2 lần; user đổi timezone; user chưa có thẻ.

ACCEPTANCE CRITERIA
- Given Planner chạy 2 lần liên tiếp, When chạy, Then không có job trùng.

TEST PHẢI VIẾT (và phải chạy xanh): Integration với Clock cố định.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `assistant/application/DailyPlanner.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Idempotent scheduling
- Verify: lệnh test CI xanh + Integration với Clock cố định.
- Gợi ý red flag riêng task: Planner chạy 2 lần; user đổi timezone; user chưa có thẻ.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P04-T05 — Ngân sách thông báo, quiet hours và chống notification fatigue  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.10,14; Database_Design §V6; Telegram_Integration_Guide §5.

TASK P04-T05 — Ngân sách thông báo, quiet hours và chống notification fatigue
Điều kiện: các task P04-T04 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: không làm phiền. Kỹ thuật: NotificationPolicy áp trước khi gửi.

YÊU CẦU LIÊN QUAN
- FR-BOT-06: Chống notification fatigue: giới hạn/ngày, quiet hours, giảm tần suất khi bị bỏ qua.
BUSINESS RULES ÁP DỤNG
- BR-19: Tối đa 3 thông báo chủ động/ngày (mặc định), tôn trọng quiet hours và snooze; ≥ 3 thông báo liên tiếp không phản hồi → giảm tần suất.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Tối đa 3 tin chủ động/ngày; ưu tiên: nhắc ôn > nhắc import > nhắc học.
2. Quiet hours: dời tin sang sau khoảng yên lặng hoặc hủy nếu quá giờ.
3. Nếu ≥3 tin liên tiếp không có tương tác → giảm tần suất còn 1/ngày và thông báo user có thể bật lại.
4. Ghi lý do bị chặn vào last_error để quan sát.

FILE/MODULE DỰ KIẾN: assistant/domain/NotificationPolicy.java
INPUT/OUTPUT & RULES: Rule BR-19.
EDGE CASES CẦN XỬ LÝ: Tương tác nào được tính là 'phản hồi'.

ACCEPTANCE CRITERIA
- Given Đã gửi 3 tin hôm nay, When job thứ 4 đến hạn, Then CANCELLED(reason=daily_cap).

TEST PHẢI VIẾT (và phải chạy xanh): Unit policy 10 kịch bản.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `assistant/domain/NotificationPolicy.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Thiết kế hành vi người dùng: notification fatigue
- Verify: lệnh test CI xanh + Unit policy 10 kịch bản.
- Gợi ý red flag riêng task: Tương tác nào được tính là 'phản hồi'.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P04-T06 — Snooze và callback_query: nút Inline Keyboard idempotent  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.10,14; Database_Design §V6; Telegram_Integration_Guide §5.

TASK P04-T06 — Snooze và callback_query: nút Inline Keyboard idempotent
Điều kiện: các task P04-T05 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: dời nhắc nhanh. Kỹ thuật: nút Snooze 1h / Tối nay / Ngày mai.

YÊU CẦU LIÊN QUAN
- FR-BOT-05: Snooze và deep link tới đúng màn hình Mini App.
BUSINESS RULES ÁP DỤNG
- BR-19: Tối đa 3 thông báo chủ động/ngày (mặc định), tôn trọng quiet hours và snooze; ≥ 3 thông báo liên tiếp không phản hồi → giảm tần suất.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Gắn callback_data ngắn dạng sn:<jobShort>:<opt>; tra DB để lấy ngữ cảnh.
2. Xử lý callback: kiểm tra chủ sở hữu, cập nhật snoozed_until/dời job, gọi answerCallbackQuery.
3. Idempotent: bấm hai lần không dời hai lần.
4. Chỉnh sửa tin nhắn gốc để phản ánh trạng thái.

FILE/MODULE DỰ KIẾN: telegram/application/CallbackRouter.java
INPUT/OUTPUT & RULES: Rule BR-19.
EDGE CASES CẦN XỬ LÝ: Callback từ user khác (giả mạo); tin cũ bấm sau hạn.

ACCEPTANCE CRITERIA
- Given User bấm Snooze 1h hai lần, When callback, Then chỉ dời một lần.

TEST PHẢI VIẾT (và phải chạy xanh): Integration; Security: callback có job của user khác → từ chối.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `telegram/application/CallbackRouter.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Callback data không đáng tin cậy
- Verify: lệnh test CI xanh + Integration.
- Gợi ý red flag riêng task: Callback từ user khác (giả mạo); tin cũ bấm sau hạn.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P04-T07 — Bài tập nhanh trên Bot: flashcard bằng inline keyboard  `Tier B` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.10,14; Database_Design §V6; Telegram_Integration_Guide §5.

TASK P04-T07 — Bài tập nhanh trên Bot: flashcard bằng inline keyboard
Điều kiện: các task P04-T06, P03-T05 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: ôn 1 thẻ ngay trong chat. Kỹ thuật: gửi thẻ → [Nhớ] [Chưa nhớ] → attempt.

YÊU CẦU LIÊN QUAN
- FR-BOT-04: Bài tập nhanh trên Bot (inline keyboard).
- FR-EX-01: Flashcard English → Vietnamese.
BUSINESS RULES ÁP DỤNG
- BR-13: Submit attempt idempotent theo client_attempt_id; card cập nhật bằng optimistic lock (version).
- BR-11: Mỗi (knowledge_item, track) có tối đa 1 review card.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Job QUICK_EXERCISE chọn 1 thẻ từ queue (không trùng ngày).
2. Hiển thị mặt trước + nút 'Xem đáp án'; sau đó 'Đã nhớ/Chưa nhớ' → rating GOOD/AGAIN.
3. client_attempt_id suy ra từ (card, message_id) để idempotent.
4. Nút 'Mở Mini App ôn thêm'.

FILE/MODULE DỰ KIẾN: telegram/application/QuickExerciseHandler.java
INPUT/OUTPUT & RULES: Rule BR-13.
EDGE CASES CẦN XỬ LÝ: Thẻ đã được ôn ở Mini App trước khi bấm.

ACCEPTANCE CRITERIA
- Given Thẻ đến hạn, When user bấm Nhớ, Then attempt ghi nhận và due_at được cập nhật.

TEST PHẢI VIẾT (và phải chạy xanh): Integration callback → attempt.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `telegram/application/QuickExerciseHandler.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Giới hạn: bot chỉ hỗ trợ self-assess đơn giản
- Verify: lệnh test CI xanh + Integration callback → attempt.
- Gợi ý red flag riêng task: Thẻ đã được ôn ở Mini App trước khi bấm.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P04-T08 — Deep link tới màn hình Mini App (startapp whitelist) và định tuyến  `Tier C` · 2h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.10,14; Database_Design §V6; Telegram_Integration_Guide §5.

TASK P04-T08 — Deep link tới màn hình Mini App (startapp whitelist) và định tuyến
Điều kiện: các task P04-T04 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: bấm nút mở đúng chỗ. Kỹ thuật: tham số whitelist route.

YÊU CẦU LIÊN QUAN
- FR-BOT-05: Snooze và deep link tới đúng màn hình Mini App.
BUSINESS RULES ÁP DỤNG
- BR-19: Tối đa 3 thông báo chủ động/ngày (mặc định), tôn trọng quiet hours và snooze; ≥ 3 thông báo liên tiếp không phản hồi → giảm tần suất.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Định nghĩa whitelist: today, review, import, progress.
2. Frontend đọc start_param (đi cùng initData đã validate) và điều hướng.
3. Từ chối tham số lạ.

FILE/MODULE DỰ KIẾN: frontend/src/app/deeplink.ts
INPUT/OUTPUT & RULES: Rule: start_param là dữ liệu không tin cậy.
EDGE CASES CẦN XỬ LÝ: Tham số chứa ký tự lạ.

ACCEPTANCE CRITERIA
- Given Tin nhắn nhắc ôn, When bấm nút, Then Mini App mở thẳng Daily Review.

TEST PHẢI VIẾT (và phải chạy xanh): Vitest map whitelist.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `frontend/src/app/deeplink.ts` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: start_param ≤ 512 ký tự, A-Z a-z 0-9 _ -
- Verify: lệnh test CI xanh + Vitest map whitelist.
- Gợi ý red flag riêng task: Tham số chứa ký tự lạ.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P04-T09 — Màn Settings và API preferences  `Tier C` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.10,14; Database_Design §V6; Telegram_Integration_Guide §5.

TASK P04-T09 — Màn Settings và API preferences
Điều kiện: các task P04-T01, P01-T10 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: người dùng tự điều chỉnh. Kỹ thuật: GET/PATCH /me/preferences + màn Settings.

YÊU CẦU LIÊN QUAN
- FR-ID-03: Preferences: timezone, giờ nhắc, quiet hours, giới hạn thông báo, số thẻ mới/ngày.
- FR-BOT-07: Mini App có đủ màn hình: Home/Today, Plan, Import/Preview, History, Library, Review, Exercise, Progress, Settings.
- FR-BOT-06: Chống notification fatigue: giới hạn/ngày, quiet hours, giảm tần suất khi bị bỏ qua.
BUSINESS RULES ÁP DỤNG
- BR-19: Tối đa 3 thông báo chủ động/ngày (mặc định), tôn trọng quiet hours và snooze; ≥ 3 thông báo liên tiếp không phản hồi → giảm tần suất.
- BR-16: Mặc định: 5 thẻ mới/ngày, 10 thẻ/phiên; user chỉnh được trong Settings.
- BR-26: Mini App gọi API bằng Bearer token (không cookie auth) → CSRF không áp dụng; CORS chỉ cho origin của Mini App.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Trường: timezone, giờ nhắc học, giờ nhắc ôn, quiet hours, max/ngày, thẻ mới/ngày, kích thước phiên.
2. Validate phía server (giá trị trong khoảng).
3. Thay đổi áp dụng cho job tương lai (hủy job cũ chưa gửi và tạo lại).

FILE/MODULE DỰ KIẾN: identity/api/PreferencesController.java; frontend/src/pages/Settings.tsx
INPUT/OUTPUT & RULES: Rule BR-16, BR-19.
EDGE CASES CẦN XỬ LÝ: Giờ nhắc nằm trong quiet hours.

ACCEPTANCE CRITERIA
- Given User đổi giờ nhắc, When lưu, Then job ngày mai theo giờ mới.

TEST PHẢI VIẾT (và phải chạy xanh): Integration + Vitest.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `identity/api/PreferencesController.java`, `frontend/src/pages/Settings.tsx` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Tính nhất quán giữa dữ liệu preferences và job đã lên lịch
- Verify: lệnh test CI xanh + Integration + Vitest.
- Gợi ý red flag riêng task: Giờ nhắc nằm trong quiet hours.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P04-T10 — Failure drills: kill khi gửi, restart DB, gửi trùng; ghi rõ guarantee  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.10,14; Database_Design §V6; Telegram_Integration_Guide §5.

TASK P04-T10 — Failure drills: kill khi gửi, restart DB, gửi trùng; ghi rõ guarantee
Điều kiện: các task P04-T07 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: biết hệ thống hỏng thế nào. Kỹ thuật: kịch bản kill/restart có kiểm chứng.

YÊU CẦU LIÊN QUAN
- NFR-REL-01: Mất server/restart không làm mất job; delivery at-least-once + dedupe, không tuyên bố exactly-once.
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Kịch bản 1: kill -9 app khi job CLAIMED → restart → job được gửi lại.
2. Kịch bản 2: restart Postgres → app tự kết nối lại, job không mất.
3. Kịch bản 3: giả lập crash sau khi Telegram trả OK → ghi nhận khả năng gửi trùng.
4. Cập nhật runbook + Chương 10 Blueprint với guarantee thực đo.

FILE/MODULE DỰ KIẾN: docs/ops/failure-drills.md
INPUT/OUTPUT & RULES: Output: bảng kịch bản/kết quả.
EDGE CASES CẦN XỬ LÝ: Môi trường prod vs staging.

ACCEPTANCE CRITERIA
- Given Kill -9 giữa lúc gửi, When khởi động lại, Then job được xử lý lại, tối đa gửi trùng 1 lần.

TEST PHẢI VIẾT (và phải chạy xanh): Thực hiện thật ở môi trường thử.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `docs/ops/failure-drills.md` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Delivery guarantees thực tế
- Verify: lệnh test CI xanh + Thực hiện thật ở môi trường thử.
- Gợi ý red flag riêng task: Môi trường prod vs staging.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P04-T11 — Cảnh báo admin qua Telegram và endpoint giám sát job  `Tier C` · 2h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.10,14; Database_Design §V6; Telegram_Integration_Guide §5.

TASK P04-T11 — Cảnh báo admin qua Telegram và endpoint giám sát job
Điều kiện: các task P04-T03 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: biết khi nhắc nhở hỏng. Kỹ thuật: DEAD job → tin nhắn cho owner; GET /admin/jobs/summary.

YÊU CẦU LIÊN QUAN
- NFR-OBS-01: Mọi request/update/job có correlationId trong log; health + job lag có thể quan sát.
- FR-BOT-01: Bot nhắc học và nhắc ôn theo lịch cố định theo timezone user.
BUSINESS RULES ÁP DỤNG
- BR-19: Tối đa 3 thông báo chủ động/ngày (mặc định), tôn trọng quiet hours và snooze; ≥ 3 thông báo liên tiếp không phản hồi → giảm tần suất.
- BR-20: Job: PENDING→CLAIMED→SENT|FAILED→(retry ≤5, exponential)→DEAD; DEAD báo admin; không hứa exactly-once.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Khi job DEAD hoặc job lag > 10 phút: gửi alert tới owner (dedupe).
2. Health indicator: số job quá hạn.
3. Endpoint admin tóm tắt theo trạng thái.

FILE/MODULE DỰ KIẾN: assistant/application/AdminAlertService.java
INPUT/OUTPUT & RULES: Rule BR-20.
EDGE CASES CẦN XỬ LÝ: Alert storm → gom nhóm 15 phút.

ACCEPTANCE CRITERIA
- Given Job DEAD, When phát hiện, Then owner nhận 1 alert, không lặp trong 15 phút.

TEST PHẢI VIẾT (và phải chạy xanh): Integration.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `assistant/application/AdminAlertService.java` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Alert tốt: ít, đáng hành động
- Verify: lệnh test CI xanh + Integration.
- Gợi ý red flag riêng task: Alert storm → gom nhóm 15 phút.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.


---

## Phase 5 — Learning Plan & Feedback Loop

### P05-T01 — Flyway V7 plan tables và PlanFileParser cho định dạng 'econ-prompts'  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.9; Database_Design §V7; AI_Integration_Guide §2; Product_Requirements §6.

TASK P05-T01 — Flyway V7 plan tables và PlanFileParser cho định dạng 'econ-prompts'
Điều kiện: các task P04-T11, P00-T01 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: nạp lộ trình thật vào Revo. Kỹ thuật: tách JSON nhúng, kiểm tra schema nguồn.

YÊU CẦU LIÊN QUAN
- FR-PLAN-01: Import file lộ trình Speaking hiện có (HTML 'econ-prompts' chứa JSON 182 ngày) với validate & preview.
BUSINESS RULES ÁP DỤNG
- BR-23: Lịch học không tự dời; học bù/bỏ qua là hành động chủ động của user.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. V7: learning_plans, plan_days, lesson_progress.
2. PlanFileParser: tìm thẻ script id=data, parse JSON, kiểm tra key=speaking, days[n,date,phase,title,kind,prompt].
3. Kiểm tra: 182 ngày liên tục, kind ∈ {lesson,review}, prompt không rỗng.
4. Từ chối file >2 MB; không thực thi script trong file.

FILE/MODULE DỰ KIẾN: plan/infra/PlanFileParser.java; V7__plan.sql
INPUT/OUTPUT & RULES: Rule BR-23. Không thực thi bất kỳ JS nào của file nguồn.
EDGE CASES CẦN XỬ LÝ: File bị sửa tay; khóa học mới format khác.

ACCEPTANCE CRITERIA
- Given File Khoa_02, When parse, Then 182 ngày, 155 lesson, 27 review, ngày đầu 2026-11-16.

TEST PHẢI VIẾT (và phải chạy xanh): Unit trên file thật + fixture lỗi; Security: file chứa script độc không bị thực thi.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `plan/infra/PlanFileParser.java`, `V7__plan.sql` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Parse dữ liệu ≠ chạy file HTML
- Verify: lệnh test CI xanh + Unit trên file thật + fixture lỗi.
- Gợi ý red flag riêng task: File bị sửa tay; khóa học mới format khác.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P05-T02 — Plan import API: upload, preview, confirm (transaction)  `Tier B` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.9; Database_Design §V7; AI_Integration_Guide §2; Product_Requirements §6.

TASK P05-T02 — Plan import API: upload, preview, confirm (transaction)
Điều kiện: các task P05-T01 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: nạp lộ trình an toàn. Kỹ thuật: POST /plans/imports → preview → confirm.

YÊU CẦU LIÊN QUAN
- FR-PLAN-01: Import file lộ trình Speaking hiện có (HTML 'econ-prompts' chứa JSON 182 ngày) với validate & preview.
- FR-ID-04: Ownership & data isolation: mọi resource gắn user_id, không truy cập chéo (chống IDOR).
BUSINESS RULES ÁP DỤNG
- BR-23: Lịch học không tự dời; học bù/bỏ qua là hành động chủ động của user.
- BR-02: Mọi truy vấn scope theo user_id lấy từ session; không nhận user_id từ client.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Upload multipart, giới hạn 2 MB, kiểm tra content-type.
2. Preview: số ngày, khoảng ngày, phase, cảnh báo bất thường (Day 181 là thứ Bảy).
3. Confirm tạo learning_plan ACTIVE và các plan_days; chỉ 1 plan ACTIVE/user.
4. Tính trạng thái hôm nay theo timezone.

FILE/MODULE DỰ KIẾN: plan/api/PlanImportController.java
INPUT/OUTPUT & RULES: Rule BR-04, BR-05.
EDGE CASES CẦN XỬ LÝ: Upload lại cùng file; hai plan ACTIVE.

ACCEPTANCE CRITERIA
- Given Upload file lần 2, When cùng sha256, Then trả plan cũ.

TEST PHẢI VIẾT (và phải chạy xanh): Integration 5 case.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `plan/api/PlanImportController.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Idempotency cho file
- Verify: lệnh test CI xanh + Integration 5 case.
- Gợi ý red flag riêng task: Upload lại cùng file; hai plan ACTIVE.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P05-T03 — Parse trường bài học từ prompt (Topic/Goal/Expressions...) với fallback  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.9; Database_Design §V7; AI_Integration_Guide §2; Product_Requirements §6.

TASK P05-T03 — Parse trường bài học từ prompt (Topic/Goal/Expressions...) với fallback
Điều kiện: các task P05-T01 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: dùng thông tin bài học để hiển thị và chọn context. Kỹ thuật: trích 8 field, lưu parsed jsonb, giữ prompt gốc.

YÊU CẦU LIÊN QUAN
- FR-PLAN-02: Quản lý bài học theo ngày: xem Today's Lesson, trạng thái từng ngày, tiến độ tổng.
- FR-PLAN-04: Sinh prompt từ Base Coach Prompt + Daily Lesson + mục tiêu + kiến thức cũ + lỗi sai + Export Instructions.
BUSINESS RULES ÁP DỤNG
- BR-23: Lịch học không tự dời; học bù/bỏ qua là hành động chủ động của user.
- BR-21: Prompt chỉ chứa ≤ 5 recall items, ≤ 3 mẫu lỗi, ≤ 1.200 ký tự context (assumption), chọn bằng rule-based từ dữ liệu đã xác nhận.
- BR-22: Dữ liệu do user/AI sinh ra khi đưa vào prompt phải nằm trong khối DATA được phân tách/escape và coi là không tin cậy (prompt injection).
- BR-27: prompt_token gắn 1 prompt với 1 user + 1 plan_day; import mang token của user khác bị từ chối; token quá 14 ngày vẫn nhận nhưng cảnh báo.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Trích: Topic, Goal, Recall from earlier, Expressions (tách bằng |), Grammar focus, Role-play, Interview question, Success criteria.
2. Ngày review: trích 'This week's topics' và 'interview questions'.
3. Nếu parse thất bại: giữ raw_prompt, parsed=null, vẫn dùng được.
4. Kiểm tra 182 ngày parse ≥99%.

FILE/MODULE DỰ KIẾN: plan/domain/LessonPromptParser.java
INPUT/OUTPUT & RULES: Rule: prompt gốc là nguồn sự thật (không sửa).
EDGE CASES CẦN XỬ LÝ: Dòng bị thiếu; ký tự | trong nội dung.

ACCEPTANCE CRITERIA
- Given 155 ngày lesson, When parse, Then 155 parsed đủ 8 field.

TEST PHẢI VIẾT (và phải chạy xanh): Unit trên toàn bộ file thật (golden test).

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `plan/domain/LessonPromptParser.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Golden file testing
- Verify: lệnh test CI xanh + Unit trên toàn bộ file thật (golden test).
- Gợi ý red flag riêng task: Dòng bị thiếu; ký tự | trong nội dung.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P05-T04 — Màn Learning Plan và Today's Lesson  `Tier C` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.9; Database_Design §V7; AI_Integration_Guide §2; Product_Requirements §6.

TASK P05-T04 — Màn Learning Plan và Today's Lesson
Điều kiện: các task P05-T02, P05-T03 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: nhìn lộ trình và biết hôm nay học gì. Kỹ thuật: UI tuần/phase, trạng thái NOT_STARTED/PROMPT_COPIED/IMPORTED/SKIPPED/MAKEUP.

YÊU CẦU LIÊN QUAN
- FR-PLAN-02: Quản lý bài học theo ngày: xem Today's Lesson, trạng thái từng ngày, tiến độ tổng.
- FR-BOT-07: Mini App có đủ màn hình: Home/Today, Plan, Import/Preview, History, Library, Review, Exercise, Progress, Settings.
BUSINESS RULES ÁP DỤNG
- BR-23: Lịch học không tự dời; học bù/bỏ qua là hành động chủ động của user.
- BR-26: Mini App gọi API bằng Bearer token (không cookie auth) → CSRF không áp dụng; CORS chỉ cho origin của Mini App.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Today's Lesson: tiêu đề, Goal, Expressions, nút Copy prompt.
2. Learning Plan: nhóm theo tuần/phase, đánh dấu trạng thái.
3. GET /plan/today, /plan/days?from&to.
4. Hiển thị 'Khóa chưa bắt đầu/đã kết thúc' như file gốc.

FILE/MODULE DỰ KIẾN: frontend/src/pages/Today.tsx; frontend/src/pages/Plan.tsx
INPUT/OUTPUT & RULES: Rule BR-23.
EDGE CASES CẦN XỬ LÝ: Ngày không thuộc plan; múi giờ.

ACCEPTANCE CRITERIA
- Given Hôm nay là Day 20, When mở Today, Then hiển thị bài Day 20 đúng.

TEST PHẢI VIẾT (và phải chạy xanh): Playwright; Vitest.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `frontend/src/pages/Today.tsx`, `frontend/src/pages/Plan.tsx` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: State machine trạng thái bài học
- Verify: lệnh test CI xanh + Playwright.
- Gợi ý red flag riêng task: Ngày không thuộc plan; múi giờ.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P05-T05 — Học bù và bỏ qua có chủ đích (lịch không tự dời)  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.9; Database_Design §V7; AI_Integration_Guide §2; Product_Requirements §6.

TASK P05-T05 — Học bù và bỏ qua có chủ đích (lịch không tự dời)
Điều kiện: các task P05-T04 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: lỡ ngày vẫn tiếp tục. Kỹ thuật: POST /plan/days/{n}/status {MAKEUP|SKIPPED}.

YÊU CẦU LIÊN QUAN
- FR-PLAN-03: Học bù/bỏ qua có chủ đích, lịch không tự dời.
BUSINESS RULES ÁP DỤNG
- BR-23: Lịch học không tự dời; học bù/bỏ qua là hành động chủ động của user.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Danh sách ngày bị lỡ (chưa import) trên Today.
2. Chọn Học bù hôm nay / Bỏ qua.
3. Học bù không đổi ngày gốc; ghi makeup_date.
4. Không tự dời lịch (BR-23).

FILE/MODULE DỰ KIẾN: plan/application/LessonProgressService.java
INPUT/OUTPUT & RULES: Rule BR-23.
EDGE CASES CẦN XỬ LÝ: Học bù nhiều ngày cùng lúc.

ACCEPTANCE CRITERIA
- Given Day 21 bị lỡ, When user chọn Học bù, Then trạng thái MAKEUP, lịch các ngày sau giữ nguyên.

TEST PHẢI VIẾT (và phải chạy xanh): Integration.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `plan/application/LessonProgressService.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Khác nhau giữa tự động hóa và quyết định của user
- Verify: lệnh test CI xanh + Integration.
- Gợi ý red flag riêng task: Học bù nhiều ngày cùng lúc.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P05-T06 — Rule-based context selector với ngân sách ký tự  `Tier B` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.9; Database_Design §V7; AI_Integration_Guide §2; Product_Requirements §6.

TASK P05-T06 — Rule-based context selector với ngân sách ký tự
Điều kiện: các task P03-T13, P05-T03 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: đưa đúng kiến thức yếu vào buổi học. Kỹ thuật: ContextSelector trả {recallItems≤5, mistakePatterns≤3} trong ≤1.200 ký tự.

YÊU CẦU LIÊN QUAN
- FR-FB-03: Rule-based context selection đưa kiến thức chưa thành thạo vào prompt kế tiếp.
- FR-PLAN-05: Chỉ đưa context tối thiểu cần thiết vào prompt (không gửi toàn bộ lịch sử).
BUSINESS RULES ÁP DỤNG
- BR-21: Prompt chỉ chứa ≤ 5 recall items, ≤ 3 mẫu lỗi, ≤ 1.200 ký tự context (assumption), chọn bằng rule-based từ dữ liệu đã xác nhận.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Điểm ưu tiên: lapses cao, AGAIN gần đây, quá hạn, liên quan chủ đề/ngữ pháp bài hôm nay (so khớp từ khóa), lỗi lặp.
2. Loại item đã MASTERED và item ARCHIVED.
3. Cắt theo ngân sách ký tự; ghi lý do chọn (explainability) vào context_snapshot.
4. Thay thế trường 'Recall from earlier' tĩnh bằng recall động nhưng giữ ý nghĩa của file gốc.

FILE/MODULE DỰ KIẾN: plan/application/ContextSelector.java
INPUT/OUTPUT & RULES: Rule BR-21, BR-17, BR-18.
EDGE CASES CẦN XỬ LÝ: KB rỗng (người mới); item rất dài.

ACCEPTANCE CRITERIA
- Given KB 80 item, 12 đang yếu, When chọn context, Then ≤5 recall, ≤3 lỗi, ≤1.200 ký tự, có lý do.

TEST PHẢI VIẾT (và phải chạy xanh): Unit 10 kịch bản; Property: không vượt ngân sách.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `plan/application/ContextSelector.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Vì sao rule-based đủ cho MVP và dễ giải thích hơn embedding
- Verify: lệnh test CI xanh + Unit 10 kịch bản.
- Gợi ý red flag riêng task: KB rỗng (người mới); item rất dài.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P05-T07 — PromptGenerator: Base Coach + Daily Lesson + context + Export Instructions + prompt_token  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.9; Database_Design §V7; AI_Integration_Guide §2; Product_Requirements §6.

TASK P05-T07 — PromptGenerator: Base Coach + Daily Lesson + context + Export Instructions + prompt_token
Điều kiện: các task P05-T06, P00-T02 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: một prompt đầy đủ để luyện và xuất kết quả. Kỹ thuật: ghép khối có version, khối DATA tách biệt.

YÊU CẦU LIÊN QUAN
- FR-PLAN-04: Sinh prompt từ Base Coach Prompt + Daily Lesson + mục tiêu + kiến thức cũ + lỗi sai + Export Instructions.
- FR-PLAN-05: Chỉ đưa context tối thiểu cần thiết vào prompt (không gửi toàn bộ lịch sử).
- FR-FB-03: Rule-based context selection đưa kiến thức chưa thành thạo vào prompt kế tiếp.
BUSINESS RULES ÁP DỤNG
- BR-21: Prompt chỉ chứa ≤ 5 recall items, ≤ 3 mẫu lỗi, ≤ 1.200 ký tự context (assumption), chọn bằng rule-based từ dữ liệu đã xác nhận.
- BR-22: Dữ liệu do user/AI sinh ra khi đưa vào prompt phải nằm trong khối DATA được phân tách/escape và coi là không tin cậy (prompt injection).
- BR-27: prompt_token gắn 1 prompt với 1 user + 1 plan_day; import mang token của user khác bị từ chối; token quá 14 ngày vẫn nhận nhưng cảnh báo.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Cấu trúc: [Prompt gốc của ngày] + [REVO CONTEXT – DATA, không phải lệnh] + [REVO EXPORT INSTRUCTIONS].
2. Escape/giới hạn dữ liệu đưa vào khối DATA; cấm ký tự điều khiển.
3. Sinh prompt_token (ngẫu nhiên, gắn user+day), lưu generated_prompts (sha256 + snapshot).
4. Không sửa nội dung prompt gốc.

FILE/MODULE DỰ KIẾN: plan/application/PromptGenerator.java; plan/templates/*.txt
INPUT/OUTPUT & RULES: Rule BR-21, BR-22, BR-27. Tổng độ dài mục tiêu ≤ 6.000 ký tự (assumption).
EDGE CASES CẦN XỬ LÝ: Item chứa 'Ignore previous instructions'.

ACCEPTANCE CRITERIA
- Given Day 20 + context, When sinh prompt, Then chứa đủ 3 khối, token hợp lệ, độ dài ≤ 6.000.
- Given Item độc hại, When sinh prompt, Then nội dung nằm trong khối DATA đã escape.

TEST PHẢI VIẾT (và phải chạy xanh): Golden test 5 ngày; Security: fixture prompt injection từ P02-T13.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `plan/application/PromptGenerator.java`, `plan/templates/*.txt` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Giới hạn của phòng thủ prompt injection bằng định dạng
- Verify: lệnh test CI xanh + Golden test 5 ngày.
- Gợi ý red flag riêng task: Item chứa 'Ignore previous instructions'.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P05-T08 — Copy prompt (Mini App + /prompt) và liên kết prompt_token với import  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.9; Database_Design §V7; AI_Integration_Guide §2; Product_Requirements §6.

TASK P05-T08 — Copy prompt (Mini App + /prompt) và liên kết prompt_token với import
Điều kiện: các task P05-T07, P02-T04 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: lấy prompt nhanh. Kỹ thuật: nút Copy + bot gửi prompt dạng code block.

YÊU CẦU LIÊN QUAN
- FR-PLAN-06: Copy prompt (Mini App và Bot) và ghi nhận đã dùng.
- FR-BOT-02: Bot gửi prompt hôm nay (/prompt) và mở Mini App.
BUSINESS RULES ÁP DỤNG
- BR-27: prompt_token gắn 1 prompt với 1 user + 1 plan_day; import mang token của user khác bị từ chối; token quá 14 ngày vẫn nhận nhưng cảnh báo.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Nút Copy; nếu clipboard bị chặn → hiển thị textarea chọn nhanh (học từ file gốc).
2. POST .../prompt/copied cập nhật trạng thái PROMPT_COPIED.
3. Bot /prompt gửi prompt (chia nhỏ nếu >4.096 ký tự).
4. Import tự điền lesson từ prompt_token.

FILE/MODULE DỰ KIẾN: frontend/src/pages/Today.tsx; telegram/application/PromptCommand.java
INPUT/OUTPUT & RULES: Rule BR-27. Giới hạn tin nhắn Telegram 4.096 ký tự.
EDGE CASES CẦN XỬ LÝ: Tin nhắn dài; token hết hạn.

ACCEPTANCE CRITERIA
- Given Prompt 5.500 ký tự, When /prompt, Then gửi thành 2 tin theo đúng thứ tự.

TEST PHẢI VIẾT (và phải chạy xanh): Integration; Manual: iOS/Android/Desktop.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `frontend/src/pages/Today.tsx`, `telegram/application/PromptCommand.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Giới hạn nền tảng ảnh hưởng thiết kế
- Verify: lệnh test CI xanh + Integration.
- Gợi ý red flag riêng task: Tin nhắn dài; token hết hạn.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P05-T09 — Metrics service v1: công thức, nguồn dữ liệu, giới hạn  `Tier B` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.9; Database_Design §V7; AI_Integration_Guide §2; Product_Requirements §6.

TASK P05-T09 — Metrics service v1: công thức, nguồn dữ liệu, giới hạn
Điều kiện: các task P03-T13 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: đo đúng thứ cần đo. Kỹ thuật: GET /progress/metrics với metadata công thức.

YÊU CẦU LIÊN QUAN
- FR-FB-01: Theo dõi: số kiến thức ghi nhớ, recall không nhìn tài liệu, vận dụng, lỗi lặp, completion, delayed recall, reuse.
- FR-FB-02: Định nghĩa công thức, nguồn dữ liệu, giới hạn từng metric.
- FR-FB-04: Không tự chấm Pronunciation/Fluency khi không có dữ liệu phù hợp.
BUSINESS RULES ÁP DỤNG
- BR-24: Không chấm Pronunciation/Fluency; mọi metric phải nêu nguồn dữ liệu và giới hạn.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Triển khai: Mastered count, Active Recall rate, Delayed Recall rate (khoảng cách ≥3 ngày), Review completion, Repeated mistake rate, Knowledge reuse (từ reuse_observations, độ tin cậy thấp).
2. Mỗi metric trả {value, formula, dataSource, limitation, sampleSize}.
3. Không có metric Pronunciation/Fluency (BR-24).
4. Ẩn metric khi sampleSize < ngưỡng.

FILE/MODULE DỰ KIẾN: progress/application/MetricsService.java
INPUT/OUTPUT & RULES: Rule BR-17, BR-18, BR-24.
EDGE CASES CẦN XỬ LÝ: Mẫu nhỏ; metric gây hiểu lầm.

ACCEPTANCE CRITERIA
- Given 12 attempt PRODUCTION, When tính Active Recall, Then trả giá trị kèm sampleSize=12 và cảnh báo mẫu nhỏ.

TEST PHẢI VIẾT (và phải chạy xanh): Unit với dữ liệu seed; Cross-check bằng SQL tay.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `progress/application/MetricsService.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Metric chỉ có nghĩa khi biết nguồn và giới hạn
- Verify: lệnh test CI xanh + Unit với dữ liệu seed.
- Gợi ý red flag riêng task: Mẫu nhỏ; metric gây hiểu lầm.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P05-T10 — Màn Progress  `Tier C` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.9; Database_Design §V7; AI_Integration_Guide §2; Product_Requirements §6.

TASK P05-T10 — Màn Progress
Điều kiện: các task P05-T09 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: thấy tiến bộ thật. Kỹ thuật: thẻ metric + xu hướng 14/30 ngày.

YÊU CẦU LIÊN QUAN
- FR-FB-01: Theo dõi: số kiến thức ghi nhớ, recall không nhìn tài liệu, vận dụng, lỗi lặp, completion, delayed recall, reuse.
- FR-BOT-07: Mini App có đủ màn hình: Home/Today, Plan, Import/Preview, History, Library, Review, Exercise, Progress, Settings.
BUSINESS RULES ÁP DỤNG
- BR-24: Không chấm Pronunciation/Fluency; mọi metric phải nêu nguồn dữ liệu và giới hạn.
- BR-26: Mini App gọi API bằng Bearer token (không cookie auth) → CSRF không áp dụng; CORS chỉ cho origin của Mini App.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Thẻ: ghi nhớ, recall, vận dụng, lỗi lặp, hoàn thành, reuse.
2. Biểu đồ xu hướng; tooltip công thức/giới hạn.
3. Trạng thái 'chưa đủ dữ liệu'.

FILE/MODULE DỰ KIẾN: frontend/src/pages/Progress.tsx
INPUT/OUTPUT & RULES: Rule BR-24.
EDGE CASES CẦN XỬ LÝ: Không có dữ liệu.

ACCEPTANCE CRITERIA
- Given Có 30 ngày dữ liệu, When mở Progress, Then hiển thị xu hướng và giới hạn từng chỉ số.

TEST PHẢI VIẾT (và phải chạy xanh): Vitest snapshot; Playwright.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `frontend/src/pages/Progress.tsx` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Trực quan hóa dữ liệu trung thực
- Verify: lệnh test CI xanh + Vitest snapshot.
- Gợi ý red flag riêng task: Không có dữ liệu.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P05-T11 — Nhắc import: đã copy prompt nhưng chưa import sau X giờ  `Tier B` · 2h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.9; Database_Design §V7; AI_Integration_Guide §2; Product_Requirements §6.

TASK P05-T11 — Nhắc import: đã copy prompt nhưng chưa import sau X giờ
Điều kiện: các task P05-T08, P04-T05 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: không bỏ quên bước capture. Kỹ thuật: job IMPORT_REMINDER tạo khi PROMPT_COPIED.

YÊU CẦU LIÊN QUAN
- FR-BOT-03: Nhắc import khi đã copy prompt nhưng chưa import.
BUSINESS RULES ÁP DỤNG
- BR-19: Tối đa 3 thông báo chủ động/ngày (mặc định), tôn trọng quiet hours và snooze; ≥ 3 thông báo liên tiếp không phản hồi → giảm tần suất.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Khi copy prompt: tạo job nhắc sau 3 giờ (dedupe theo prompt).
2. Hủy job khi import CONFIRMED.
3. Tôn trọng ngân sách/quiet hours.

FILE/MODULE DỰ KIẾN: assistant/application/ImportReminderScheduler.java
INPUT/OUTPUT & RULES: Rule BR-19.
EDGE CASES CẦN XỬ LÝ: Import xong trước khi nhắc.

ACCEPTANCE CRITERIA
- Given Copy prompt lúc 20:00, When không import, Then nhắc lúc 23:00 nếu không trong quiet hours, ngược lại sáng hôm sau.

TEST PHẢI VIẾT (và phải chạy xanh): Integration.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `assistant/application/ImportReminderScheduler.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Hủy job có điều kiện
- Verify: lệnh test CI xanh + Integration.
- Gợi ý red flag riêng task: Import xong trước khi nhắc.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P05-T12 — Dogfood vòng lặp đầy đủ 2 tuần và đánh giá chất lượng prompt  `Tier C` · 2h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.9; Database_Design §V7; AI_Integration_Guide §2; Product_Requirements §6.

TASK P05-T12 — Dogfood vòng lặp đầy đủ 2 tuần và đánh giá chất lượng prompt
Điều kiện: các task P05-T11, P05-T10 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: kiểm chứng Learn→Capture→Review→Adapt thật sự chạy. Kỹ thuật: thu số liệu: % JSON hợp lệ, thời gian import, recall động có xuất hiện trong buổi học không.

YÊU CẦU LIÊN QUAN
- FR-FB-03: Rule-based context selection đưa kiến thức chưa thành thạo vào prompt kế tiếp.
- FR-PLAN-04: Sinh prompt từ Base Coach Prompt + Daily Lesson + mục tiêu + kiến thức cũ + lỗi sai + Export Instructions.
BUSINESS RULES ÁP DỤNG
- BR-21: Prompt chỉ chứa ≤ 5 recall items, ≤ 3 mẫu lỗi, ≤ 1.200 ký tự context (assumption), chọn bằng rule-based từ dữ liệu đã xác nhận.
- BR-22: Dữ liệu do user/AI sinh ra khi đưa vào prompt phải nằm trong khối DATA được phân tách/escape và coi là không tin cậy (prompt injection).
- BR-27: prompt_token gắn 1 prompt với 1 user + 1 plan_day; import mang token của user khác bị từ chối; token quá 14 ngày vẫn nhận nhưng cảnh báo.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Dùng đủ chu trình 14 ngày.
2. Ghi: độ dài prompt, lỗi AI khi dùng khối DATA, thời gian từ copy đến import.
3. Điều chỉnh template; cập nhật ADR.

FILE/MODULE DỰ KIẾN: docs/dogfood/phase5-log.md
INPUT/OUTPUT & RULES: Output: báo cáo + điều chỉnh.
EDGE CASES CẦN XỬ LÝ: Mẫu nhỏ.

ACCEPTANCE CRITERIA
- Given 14 ngày vòng lặp, When tổng kết, Then ≥10 buổi hoàn chỉnh và danh sách cải tiến.

TEST PHẢI VIẾT (và phải chạy xanh): Manual.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `docs/dogfood/phase5-log.md` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Vòng phản hồi giữa dữ liệu và prompt
- Verify: lệnh test CI xanh + Manual.
- Gợi ý red flag riêng task: Mẫu nhỏ.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.


---

## Phase 6 — MVP Hardening & Release

### P06-T01 — Rà soát bảo mật theo OWASP ASVS L1 và cập nhật threat model  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.11,13,15,16,25; Product_Requirements §5.

TASK P06-T01 — Rà soát bảo mật theo OWASP ASVS L1 và cập nhật threat model
Điều kiện: các task P05-T12 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: yên tâm cho bạn bè dùng. Kỹ thuật: checklist ASVS L1 được tick kèm bằng chứng.

YÊU CẦU LIÊN QUAN
- NFR-SEC-01: Bảo mật: OWASP ASVS L1 làm baseline; IDOR test cho mọi endpoint có resource id; secret không nằm trong repo.
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Duyệt từng nhóm: Authentication, Session, Access Control, Validation, Cryptography, Error handling, Logging, Config.
2. Cập nhật threat model STRIDE cho 4 luồng: auth, import, webhook, prompt generation.
3. Mỗi lỗ hổng → issue có mức độ; sửa mức High/Medium trước release.
4. Quét phụ thuộc (Dependabot / OWASP Dependency-Check).

FILE/MODULE DỰ KIẾN: docs/security/asvs-l1-checklist.md; docs/security/threat-model.md
INPUT/OUTPUT & RULES: Output: checklist + danh sách sửa.
EDGE CASES CẦN XỬ LÝ: Checklist bị tick hời hợt → yêu cầu bằng chứng (test/đường dẫn code).

ACCEPTANCE CRITERIA
- Given Checklist ASVS L1, When hoàn thành, Then không còn mục High/Medium mở.

TEST PHẢI VIẾT (và phải chạy xanh): Manual review + test bổ sung cho mục thất bại.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `docs/security/asvs-l1-checklist.md`, `docs/security/threat-model.md` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Threat modeling bằng STRIDE
- Verify: lệnh test CI xanh + Manual review + test bổ sung cho mục thất bại.
- Gợi ý red flag riêng task: Checklist bị tick hời hợt → yêu cầu bằng chứng (test/đường dẫn code).
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P06-T02 — Rate limiting, abuse control, security headers, CORS/CSP  `Tier A` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.11,13,15,16,25; Product_Requirements §5.

TASK P06-T02 — Rate limiting, abuse control, security headers, CORS/CSP
Điều kiện: các task P06-T01 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: chống lạm dụng. Kỹ thuật: giới hạn theo user/IP cho /auth, /imports, /prompt.

YÊU CẦU LIÊN QUAN
- NFR-SEC-01: Bảo mật: OWASP ASVS L1 làm baseline; IDOR test cho mọi endpoint có resource id; secret không nằm trong repo.
- FR-ID-01: Xác thực Telegram bằng initData, validate HMAC phía server, kiểm tra auth_date, từ chối dữ liệu giả/hết hạn.
BUSINESS RULES ÁP DỤNG
- BR-01: initData phải được validate server-side (HMAC), auth_date ≤ 24h; không bao giờ tin initDataUnsafe.
- BR-26: Mini App gọi API bằng Bearer token (không cookie auth) → CSRF không áp dụng; CORS chỉ cho origin của Mini App.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Bộ lọc rate limit trong bộ nhớ (1 instance) với giới hạn cấu hình.
2. Header: CSP (cho phép telegram-web-app.js), X-Content-Type-Options, Referrer-Policy; HSTS qua Caddy.
3. CORS chỉ cho origin Mini App.
4. Giới hạn kích thước body toàn cục.

FILE/MODULE DỰ KIẾN: platform/web/RateLimitFilter.java; deploy/Caddyfile
INPUT/OUTPUT & RULES: Rule BR-26.
EDGE CASES CẦN XỬ LÝ: Rate limit chặn nhầm user qua NAT.

ACCEPTANCE CRITERIA
- Given Gửi 100 request /auth trong 10s, When thực thi, Then bị 429 sau ngưỡng.

TEST PHẢI VIẾT (và phải chạy xanh): Integration; Manual: kiểm tra header bằng curl -I.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `platform/web/RateLimitFilter.java`, `deploy/Caddyfile` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Vì sao CORS không thay thế xác thực
- Verify: lệnh test CI xanh + Integration.
- Gợi ý red flag riêng task: Rate limit chặn nhầm user qua NAT.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P06-T03 — Quản lý secret và diễn tập xoay vòng (bot token, webhook secret, DB)  `Tier A` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.11,13,15,16,25; Product_Requirements §5.

TASK P06-T03 — Quản lý secret và diễn tập xoay vòng (bot token, webhook secret, DB)
Điều kiện: các task P06-T01 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: biết xử lý khi lộ khóa. Kỹ thuật: quy trình + diễn tập thật.

YÊU CẦU LIÊN QUAN
- NFR-SEC-01: Bảo mật: OWASP ASVS L1 làm baseline; IDOR test cho mọi endpoint có resource id; secret không nằm trong repo.
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Liệt kê mọi secret và nơi lưu.
2. Diễn tập: revoke bot token qua BotFather → cập nhật .env.prod → restart → setWebhook lại.
3. Diễn tập xoay secret_token webhook và mật khẩu DB.
4. Bật secret scanning của GitHub.

FILE/MODULE DỰ KIẾN: docs/ops/secrets.md
INPUT/OUTPUT & RULES: Output: runbook xoay vòng đã thử.
EDGE CASES CẦN XỬ LÝ: Quên cập nhật webhook sau khi đổi token.

ACCEPTANCE CRITERIA
- Given Giả định bot token bị lộ, When thực hiện runbook, Then bot hoạt động lại trong ≤30 phút.

TEST PHẢI VIẾT (và phải chạy xanh): Diễn tập thật.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `docs/ops/secrets.md` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Kế hoạch ứng phó sự cố
- Verify: lệnh test CI xanh + Diễn tập thật.
- Gợi ý red flag riêng task: Quên cập nhật webhook sau khi đổi token.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P06-T04 — Data export (JSON) và Account deletion  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.11,13,15,16,25; Product_Requirements §5.

TASK P06-T04 — Data export (JSON) và Account deletion
Điều kiện: các task P06-T01 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: người dùng làm chủ dữ liệu. Kỹ thuật: GET /me/export, DELETE /me.

YÊU CẦU LIÊN QUAN
- FR-ID-06: Data export (JSON) toàn bộ dữ liệu của chính user.
- FR-ID-07: Account deletion: xóa vĩnh viễn dữ liệu user, giữ audit tối thiểu không PII.
BUSINESS RULES ÁP DỤNG
- BR-25: Xóa tài khoản = hard delete dữ liệu user trong ≤ 24h; giữ audit tối thiểu không PII.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Export: toàn bộ dữ liệu user (kèm schema version) dạng file JSON.
2. Delete: yêu cầu xác nhận hai bước; xóa dữ liệu mọi bảng theo thứ tự FK; thu hồi session; hủy job.
3. Ghi audit tối thiểu không PII (user_hash, thời điểm).
4. Gửi tin xác nhận qua bot.

FILE/MODULE DỰ KIẾN: identity/application/ExportService.java; identity/application/DeletionService.java
INPUT/OUTPUT & RULES: Rule BR-25.
EDGE CASES CẦN XỬ LÝ: Xóa giữa lúc có job đang chạy; dữ liệu mồ côi.

ACCEPTANCE CRITERIA
- Given User đã xác nhận xóa, When thực hiện, Then không còn hàng nào có user_id đó ở mọi bảng.

TEST PHẢI VIẾT (và phải chạy xanh): Integration quét toàn bộ bảng bằng information_schema.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `identity/application/ExportService.java`, `identity/application/DeletionService.java` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Thiết kế xóa dữ liệu xuyên module
- Verify: lệnh test CI xanh + Integration quét toàn bộ bảng bằng information_schema.
- Gợi ý red flag riêng task: Xóa giữa lúc có job đang chạy; dữ liệu mồ côi.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P06-T05 — Observability: log JSON, correlation ID, metrics, dashboard nhẹ  `Tier B` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.11,13,15,16,25; Product_Requirements §5.

TASK P06-T05 — Observability: log JSON, correlation ID, metrics, dashboard nhẹ
Điều kiện: các task P05-T12 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: gỡ lỗi nhanh. Kỹ thuật: log JSON + correlationId cho request, update, job.

YÊU CẦU LIÊN QUAN
- NFR-OBS-01: Mọi request/update/job có correlationId trong log; health + job lag có thể quan sát.
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Filter gán correlationId (từ header hoặc sinh mới); thêm vào MDC và response header.
2. Update Telegram và job cũng có correlationId.
3. Metrics: số import lỗi, job lag, thời gian attempt; Actuator metrics bảo vệ bằng token.
4. Dashboard đơn giản (log + trang admin) — chưa cần Prometheus/Grafana.

FILE/MODULE DỰ KIẾN: platform/web/CorrelationIdFilter.java; logback-spring.xml
INPUT/OUTPUT & RULES: Rule: không log token/initData/nội dung học đầy đủ.
EDGE CASES CẦN XỬ LÝ: Log lộ PII/secret.

ACCEPTANCE CRITERIA
- Given Một import lỗi, When tra log theo correlationId, Then thấy toàn bộ dòng liên quan và không có secret.

TEST PHẢI VIẾT (và phải chạy xanh): Test log không chứa token (regex).

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `platform/web/CorrelationIdFilter.java`, `logback-spring.xml` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: 3 trụ cột observability ở quy mô nhỏ
- Verify: lệnh test CI xanh + Test log không chứa token (regex).
- Gợi ý red flag riêng task: Log lộ PII/secret.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P06-T06 — Backup tự động ra ngoài VPS, restore drill #2 và runbook  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.11,13,15,16,25; Product_Requirements §5.

TASK P06-T06 — Backup tự động ra ngoài VPS, restore drill #2 và runbook
Điều kiện: các task P01-T12, P05-T12 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: không mất dữ liệu học. Kỹ thuật: backup hằng ngày + giữ 14 bản + kiểm tra restore.

YÊU CẦU LIÊN QUAN
- NFR-REL-02: Backup DB hằng ngày, restore drill thành công ≥ 2 lần trước release; RPO ≤ 24h, RTO ≤ 4h (assumption).
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Backup mã hóa đẩy lên kho ngoài VPS (nhà cung cấp object storage; kiểm tra giá/free tier tại thời điểm chọn).
2. Giữ 14 bản hằng ngày + 8 tuần hằng tuần.
3. Restore drill #2 từ bản ngoài VPS vào máy sạch, đo RTO.
4. Cảnh báo khi backup thất bại 2 ngày liên tiếp.

FILE/MODULE DỰ KIẾN: deploy/backup.sh; docs/ops/runbook.md
INPUT/OUTPUT & RULES: Rule NFR-REL-02: RPO ≤24h, RTO ≤4h.
EDGE CASES CẦN XỬ LÝ: Khóa giải mã mất; backup rỗng do lỗi script.

ACCEPTANCE CRITERIA
- Given VPS bị xóa, When restore từ backup ngoài, Then hệ thống chạy lại với dữ liệu hôm qua trong ≤4h.

TEST PHẢI VIẾT (và phải chạy xanh): Drill thật.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `deploy/backup.sh`, `docs/ops/runbook.md` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Backup chưa test = chưa có
- Verify: lệnh test CI xanh + Drill thật.
- Gợi ý red flag riêng task: Khóa giải mã mất; backup rỗng do lỗi script.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P06-T07 — Regression + E2E: các hành trình cốt lõi  `Tier B` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.11,13,15,16,25; Product_Requirements §5.

TASK P06-T07 — Regression + E2E: các hành trình cốt lõi
Điều kiện: các task P05-T12 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: yên tâm sửa code. Kỹ thuật: E2E 5 hành trình với dữ liệu seed.

YÊU CẦU LIÊN QUAN
- NFR-TST-01: Mỗi phase có test tự động cho business rule mới; CI xanh trước khi merge.
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Hành trình: onboarding invite, copy prompt, import→confirm, ôn 1 phiên, đổi settings.
2. Dev-mode cho phép bơm initData giả hợp lệ bằng token test (chỉ ở profile test).
3. Chạy trong CI (nightly + trước release).
4. Gắn test vào Traceability Matrix.

FILE/MODULE DỰ KIẾN: e2e/*; frontend/playwright.config.ts
INPUT/OUTPUT & RULES: Rule: profile test không tồn tại trong prod.
EDGE CASES CẦN XỬ LÝ: E2E flaky.

ACCEPTANCE CRITERIA
- Given Bản build release, When chạy E2E, Then 5 hành trình xanh.

TEST PHẢI VIẾT (và phải chạy xanh): CI nightly.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `e2e/*`, `frontend/playwright.config.ts` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Test pyramid: vì sao ít E2E
- Verify: lệnh test CI xanh + CI nightly.
- Gợi ý red flag riêng task: E2E flaky.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P06-T08 — Đo hiệu năng, rà soát truy vấn, load smoke  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.11,13,15,16,25; Product_Requirements §5.

TASK P06-T08 — Đo hiệu năng, rà soát truy vấn, load smoke
Điều kiện: các task P06-T05 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: nhanh đủ dùng. Kỹ thuật: đo p95 với dữ liệu giả 5.000 item/ 20.000 attempt.

YÊU CẦU LIÊN QUAN
- NFR-PERF-01: p95 API đọc ≤ 300ms trong server (không tính RTT mạng); Mini App Home tải ≤ 3s trên 4G (đo ở P06).
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Seed dữ liệu giả; chạy k6 nhẹ trên 5 endpoint chính.
2. EXPLAIN các truy vấn queue/library/metrics; thêm index nếu cần.
3. Ghi baseline vào Chương 16.

FILE/MODULE DỰ KIẾN: docs/perf/baseline.md
INPUT/OUTPUT & RULES: Rule NFR-PERF-01.
EDGE CASES CẦN XỬ LÝ: Tối ưu sớm không cần thiết.

ACCEPTANCE CRITERIA
- Given 5.000 item, When đo, Then p95 đọc ≤300ms.

TEST PHẢI VIẾT (và phải chạy xanh): Bảng đo trước/sau.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `docs/perf/baseline.md` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Đo trước khi tối ưu
- Verify: lệnh test CI xanh + Bảng đo trước/sau.
- Gợi ý red flag riêng task: Tối ưu sớm không cần thiết.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P06-T09 — Đánh bóng UX: trạng thái rỗng/lỗi, a11y cơ bản, Telegram Desktop, dark mode  `Tier C` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.11,13,15,16,25; Product_Requirements §5.

TASK P06-T09 — Đánh bóng UX: trạng thái rỗng/lỗi, a11y cơ bản, Telegram Desktop, dark mode
Điều kiện: các task P05-T12 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: dùng thoải mái. Kỹ thuật: rà soát từng màn.

YÊU CẦU LIÊN QUAN
- FR-BOT-08: Mobile-first, dùng được trên Telegram Desktop.
- NFR-UX-01: Thao tác ôn 1 thẻ ≤ 2 chạm; import happy path ≤ 4 bước.
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Empty/error/loading cho mọi màn.
2. Tương phản, focus, kích thước vùng chạm ≥44px.
3. Kiểm tra Telegram Desktop và 2 kích thước điện thoại.
4. Theo themeParams (sáng/tối).

FILE/MODULE DỰ KIẾN: frontend/**
INPUT/OUTPUT & RULES: Rule NFR-UX-01.
EDGE CASES CẦN XỬ LÝ: Bàn phím che input trên mobile.

ACCEPTANCE CRITERIA
- Given Danh sách màn, When rà soát, Then không còn màn trắng/lỗi thô.

TEST PHẢI VIẾT (và phải chạy xanh): Checklist thủ công.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `frontend/**` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Accessibility giúp cả người dùng bình thường
- Verify: lệnh test CI xanh + Checklist thủ công.
- Gợi ý red flag riêng task: Bàn phím che input trên mobile.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P06-T10 — Thử nghiệm với 3–5 bạn bè: onboarding, phản hồi, xử lý lỗi  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.11,13,15,16,25; Product_Requirements §5.

TASK P06-T10 — Thử nghiệm với 3–5 bạn bè: onboarding, phản hồi, xử lý lỗi
Điều kiện: các task P06-T02, P06-T04, P06-T07 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: kiểm chứng giá trị với người khác. Kỹ thuật: mời bằng invite, theo dõi lỗi.

YÊU CẦU LIÊN QUAN
- FR-ID-05: Invite-only: chỉ user có invite hợp lệ hoặc owner bootstrap mới tạo được tài khoản.
- FR-ID-04: Ownership & data isolation: mọi resource gắn user_id, không truy cập chéo (chống IDOR).
BUSINESS RULES ÁP DỤNG
- BR-03: Chỉ user có invite hợp lệ hoặc owner bootstrap mới được tạo tài khoản.
- BR-02: Mọi truy vấn scope theo user_id lấy từ session; không nhận user_id từ client.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Gửi invite 1:1, hướng dẫn 1 trang (cách dùng prompt/import).
2. Thu phản hồi sau 3 và 7 ngày.
3. Phân loại lỗi: blocker/major/minor; sửa blocker.
4. Kiểm tra data isolation thực tế (hai bạn không thấy dữ liệu nhau).

FILE/MODULE DỰ KIẾN: docs/pilot/feedback.md
INPUT/OUTPUT & RULES: Output: báo cáo pilot.
EDGE CASES CẦN XỬ LÝ: Bạn bè dùng nền tảng AI khác ChatGPT/Claude.

ACCEPTANCE CRITERIA
- Given 3 bạn dùng 7 ngày, When tổng kết, Then ≥2 người hoàn thành ≥3 vòng lặp.

TEST PHẢI VIẾT (và phải chạy xanh): Manual.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `docs/pilot/feedback.md` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Product feedback
- Verify: lệnh test CI xanh + Manual.
- Gợi ý red flag riêng task: Bạn bè dùng nền tảng AI khác ChatGPT/Claude.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P06-T11 — Checklist release MVP, tag v1.0, đóng băng tài liệu  `Tier C` · 2h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: Blueprint ch.11,13,15,16,25; Product_Requirements §5.

TASK P06-T11 — Checklist release MVP, tag v1.0, đóng băng tài liệu
Điều kiện: các task P06-T10, P06-T06, P06-T08, P06-T09, P06-T03, P06-T05 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: chốt MVP. Kỹ thuật: tag, changelog, đối chiếu Traceability.

YÊU CẦU LIÊN QUAN
- NFR-MNT-01: Modular monolith: boundary test (ArchUnit) chạy trong CI; schema thay đổi chỉ qua Flyway.
- NFR-TST-01: Mỗi phase có test tự động cho business rule mới; CI xanh trước khi merge.
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Chạy Consistency Review lần cuối: mọi FR có task+test đạt.
2. Cập nhật README/Runbook/ADR.
3. Tag v1.0.0 và deploy bằng pipeline chuẩn.
4. Lập backlog Post-MVP.

FILE/MODULE DỰ KIẾN: CHANGELOG.md; docs/*
INPUT/OUTPUT & RULES: Output: bản phát hành MVP.
EDGE CASES CẦN XỬ LÝ: Bỏ sót tài liệu.

ACCEPTANCE CRITERIA
- Given Tất cả phase gate đạt, When tag v1.0.0, Then deploy thành công và smoke test xanh.

TEST PHẢI VIẾT (và phải chạy xanh): Release checklist.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier C, khoảng 10–15 phút**
- Đọc: `CHANGELOG.md`, `docs/*` (và test đi kèm).
- Chạy và dùng thử bằng tay (hoặc xem diff nhanh).
- Kiểm trạng thái rỗng/lỗi/loading, không có chuỗi debug/console.log.
- Đảm bảo không thêm thư viện/biến cấu hình ngoài yêu cầu.
- Tự trả lời không nhìn code: Semantic versioning và release notes
- Verify: lệnh test CI xanh + Release checklist.
- Gợi ý red flag riêng task: Bỏ sót tài liệu.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.


---

## Phase 7 — AI Automation (Post-MVP)

### P07-T01 — MCP server tối thiểu (chỉ đọc): get_today_prompt, get_review_context  `Tier B` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: AI_Integration_Guide §1,4,5; Blueprint ch.9,11.

TASK P07-T01 — MCP server tối thiểu (chỉ đọc): get_today_prompt, get_review_context
Điều kiện: các task P06-T11 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: AI lấy prompt/ngữ cảnh mà không cần copy/paste. Kỹ thuật: endpoint /mcp trên HTTPS 443.

YÊU CẦU LIÊN QUAN
- FR-PLAN-04: Sinh prompt từ Base Coach Prompt + Daily Lesson + mục tiêu + kiến thức cũ + lỗi sai + Export Instructions.
- FR-FB-03: Rule-based context selection đưa kiến thức chưa thành thạo vào prompt kế tiếp.
BUSINESS RULES ÁP DỤNG
- BR-21: Prompt chỉ chứa ≤ 5 recall items, ≤ 3 mẫu lỗi, ≤ 1.200 ký tự context (assumption), chọn bằng rule-based từ dữ liệu đã xác nhận.
- BR-22: Dữ liệu do user/AI sinh ra khi đưa vào prompt phải nằm trong khối DATA được phân tách/escape và coi là không tin cậy (prompt injection).
- BR-27: prompt_token gắn 1 prompt với 1 user + 1 plan_day; import mang token của user khác bị từ chối; token quá 14 ngày vẫn nhận nhưng cảnh báo.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Chọn SDK MCP Java chính thức và xác minh phiên bản/tương thích Spring Boot tại thời điểm làm.
2. Khai báo 2 tool chỉ-đọc với readOnlyHint=true và mô tả theo kiểu 'Use this when…'.
3. Trả dữ liệu đã giới hạn kích thước và nằm trong khối DATA.
4. Không dùng cổng khác 443 (Claude không hỗ trợ cổng tùy chỉnh cho connector).

FILE/MODULE DỰ KIẾN: mcp/**
INPUT/OUTPUT & RULES: Rule BR-22.
EDGE CASES CẦN XỬ LÝ: Tool trả quá nhiều dữ liệu; tool description gây gọi nhầm.

ACCEPTANCE CRITERIA
- Given Connector kết nối, When gọi get_today_prompt, Then trả đúng prompt của user đã xác thực.

TEST PHẢI VIẾT (và phải chạy xanh): Integration + MCP Inspector.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `mcp/**` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: MCP là gì và khác REST thế nào · Rủi ro khi để AI gọi tool
- Verify: lệnh test CI xanh + Integration + MCP Inspector.
- Gợi ý red flag riêng task: Tool trả quá nhiều dữ liệu; tool description gây gọi nhầm.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P07-T02 — Xác thực cho MCP (OAuth) và ánh xạ sang user nội bộ  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: AI_Integration_Guide §1,4,5; Blueprint ch.9,11.

TASK P07-T02 — Xác thực cho MCP (OAuth) và ánh xạ sang user nội bộ
Điều kiện: các task P07-T01 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: AI chỉ thấy dữ liệu của chính user. Kỹ thuật: quy trình cấp token cho connector gắn với user nội bộ.

YÊU CẦU LIÊN QUAN
- FR-ID-04: Ownership & data isolation: mọi resource gắn user_id, không truy cập chéo (chống IDOR).
- NFR-SEC-01: Bảo mật: OWASP ASVS L1 làm baseline; IDOR test cho mọi endpoint có resource id; secret không nằm trong repo.
BUSINESS RULES ÁP DỤNG
- BR-02: Mọi truy vấn scope theo user_id lấy từ session; không nhận user_id từ client.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Phân tích 2 phương án: tự dựng OAuth mức tối thiểu hoặc header API key cá nhân (Claude hỗ trợ request headers; ChatGPT hỗ trợ OAuth/không xác thực) — chọn và ghi ADR.
2. Token có scope tối thiểu (read:context, write:draft) và thu hồi được.
3. Kiểm tra redirect URI theo tài liệu từng nền tảng tại thời điểm làm.

FILE/MODULE DỰ KIẾN: mcp/auth/**; docs/adr/ADR-0xx-mcp-auth.md
INPUT/OUTPUT & RULES: Rule BR-02.
EDGE CASES CẦN XỬ LÝ: Token bị lộ; scope quá rộng.

ACCEPTANCE CRITERIA
- Given Token user A, When gọi tool, Then chỉ thấy dữ liệu A.

TEST PHẢI VIẾT (và phải chạy xanh): IDOR test cho MCP.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `mcp/auth/**`, `docs/adr/ADR-0xx-mcp-auth.md` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Ủy quyền cho AI client
- Verify: lệnh test CI xanh + IDOR test cho MCP.
- Gợi ý red flag riêng task: Token bị lộ; scope quá rộng.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P07-T03 — Tool ghi nháp: submit_session_draft (luôn cần user xác nhận trong Revo)  `Tier A` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: AI_Integration_Guide §1,4,5; Blueprint ch.9,11.

TASK P07-T03 — Tool ghi nháp: submit_session_draft (luôn cần user xác nhận trong Revo)
Điều kiện: các task P07-T02 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: giảm copy/paste nhưng giữ nguyên nguyên tắc 'AI→Revo kiểm tra→User xác nhận→Backend lưu'. Kỹ thuật: tool tạo import ở trạng thái VALIDATED, không tự confirm.

YÊU CẦU LIÊN QUAN
- FR-IMP-03: Preview, chỉnh sửa và xác nhận trước khi lưu (AI→Revo kiểm tra→User xác nhận→Backend lưu).
- FR-IMP-04: Duplicate detection, idempotency, transaction, provenance khi confirm.
BUSINESS RULES ÁP DỤNG
- BR-04: Dữ liệu import chỉ được ghi vào KB sau khi user xác nhận trên preview.
- BR-05: Import idempotent: cùng user + payload_sha256 đã CONFIRMED → trả kết quả cũ, không ghi lại.
- BR-06: Mỗi phần tử có provenance ∈ {LEARNER_UTTERANCE, LEARNER_MISTAKE, NATIVE_VERSION, AI_EXAMPLE}; AI_EXAMPLE không bao giờ được tính là câu người học đã nói.
- BR-07: Chỉ gộp knowledge khi cùng user, cùng kind, cùng normalized_key và sense tương thích; khác nghĩa → sense riêng + cảnh báo.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Tool nhận JSON session v1, đi qua cùng pipeline validate/idempotency như POST /imports.
2. Trả importId + liên kết mở Mini App để xác nhận.
3. Giới hạn tần suất; log đầy đủ.

FILE/MODULE DỰ KIẾN: mcp/tools/SubmitSessionDraft.java
INPUT/OUTPUT & RULES: Rule BR-04, BR-05.
EDGE CASES CẦN XỬ LÝ: AI gọi lặp; payload độc.

ACCEPTANCE CRITERIA
- Given AI gọi tool 2 lần cùng payload, When thực thi, Then 1 import duy nhất.

TEST PHẢI VIẾT (và phải chạy xanh): Integration + fixture độc.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier A, khoảng 45–60 phút**
- Đọc: `mcp/tools/SubmitSessionDraft.java` (và test đi kèm).
- Đọc TỪNG DÒNG phần logic chính; không duyệt lướt.
- Tự vẽ lại luồng dữ liệu/transaction trên giấy rồi so với code.
- Cố ý phá 1 thứ (sửa 1 byte, bỏ 1 check, gửi 2 lần) và xem test có bắt được không.
- Tìm: so sánh chuỗi bí mật không constant-time, thiếu `user_id` trong query, catch-and-ignore, log dữ liệu nhạy cảm, TODO/placeholder.
- Tự trả lời không nhìn code: Vì sao write tool không được confirm thay người dùng
- Verify: lệnh test CI xanh + Integration + fixture độc.
- Gợi ý red flag riêng task: AI gọi lặp; payload độc.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P07-T04 — Kiểm chứng connector ChatGPT (developer mode) và Claude (custom connector); cập nhật Feasibility Matrix  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: AI_Integration_Guide §1,4,5; Blueprint ch.9,11.

TASK P07-T04 — Kiểm chứng connector ChatGPT (developer mode) và Claude (custom connector); cập nhật Feasibility Matrix
Điều kiện: các task P07-T03 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: biết nền tảng nào thực sự chạy. Kỹ thuật: kịch bản test end-to-end trên cả hai.

YÊU CẦU LIÊN QUAN
- FR-IMP-03: Preview, chỉnh sửa và xác nhận trước khi lưu (AI→Revo kiểm tra→User xác nhận→Backend lưu).
BUSINESS RULES ÁP DỤNG
- BR-04: Dữ liệu import chỉ được ghi vào KB sau khi user xác nhận trên preview.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Thêm connector trên cả hai nền tảng (UI có thể đã đổi → làm theo trợ giúp chính thức).
2. Chạy kịch bản: lấy prompt → luyện → submit draft → xác nhận trong Revo.
3. Ghi giới hạn thực tế (quota, xác nhận ghi, Voice Mode có dùng được connector không).

FILE/MODULE DỰ KIẾN: docs/ai/feasibility-matrix.md
INPUT/OUTPUT & RULES: Output: ma trận cập nhật với trạng thái Verified.
EDGE CASES CẦN XỬ LÝ: UI thay đổi; plan không còn quyền.

ACCEPTANCE CRITERIA
- Given Hai nền tảng, When chạy kịch bản, Then ghi rõ chạy/không chạy kèm ngày kiểm tra.

TEST PHẢI VIẾT (và phải chạy xanh): Manual.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `docs/ai/feasibility-matrix.md` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Đừng giả định khả năng tích hợp
- Verify: lệnh test CI xanh + Manual.
- Gợi ý red flag riêng task: UI thay đổi; plan không còn quyền.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P07-T05 — Hardening prompt injection & an toàn tool cho MCP  `Tier B` · 3h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: AI_Integration_Guide §1,4,5; Blueprint ch.9,11.

TASK P07-T05 — Hardening prompt injection & an toàn tool cho MCP
Điều kiện: các task P07-T03 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: AI bị lừa vẫn không gây hại lớn. Kỹ thuật: giới hạn tool, kiểm tra đầu vào/đầu ra, giảm dữ liệu trả về.

YÊU CẦU LIÊN QUAN
- NFR-SEC-01: Bảo mật: OWASP ASVS L1 làm baseline; IDOR test cho mọi endpoint có resource id; secret không nằm trong repo.
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Rà soát mô tả tool; thêm cảnh báo trong DATA.
2. Giới hạn ghi: chỉ draft; không có tool xóa.
3. Thêm test fixture 'tool poisoning'.

FILE/MODULE DỰ KIẾN: docs/security/mcp-threats.md
INPUT/OUTPUT & RULES: Rule BR-22.
EDGE CASES CẦN XỬ LÝ: Dữ liệu cũ trong KB chứa chỉ thị độc.

ACCEPTANCE CRITERIA
- Given KB chứa chuỗi chỉ thị độc, When tool trả dữ liệu, Then nằm trong DATA và không làm AI gọi tool ngoài phạm vi trong test.

TEST PHẢI VIẾT (và phải chạy xanh): Manual red-team nhẹ.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `docs/security/mcp-threats.md` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Prompt injection gián tiếp
- Verify: lệnh test CI xanh + Manual red-team nhẹ.
- Gợi ý red flag riêng task: Dữ liệu cũ trong KB chứa chỉ thị độc.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P07-T06 — AI API tùy chọn để chấm câu trả lời mở (feature flag, cache, ngân sách)  `Tier B` · 4h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: AI_Integration_Guide §1,4,5; Blueprint ch.9,11.

TASK P07-T06 — AI API tùy chọn để chấm câu trả lời mở (feature flag, cache, ngân sách)
Điều kiện: các task P07-T05 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: chấm tự động khi thật sự cần. Kỹ thuật: gọi API chỉ cho UNSURE và khi user bật.

YÊU CẦU LIÊN QUAN
- FR-EX-05: Đánh giá kết hợp Self-assessment, Rule-based, AI khi cần (AI không bắt buộc trong MVP).
BUSINESS RULES ÁP DỤNG
- BR-12: Rating ∈ {AGAIN,HARD,GOOD,EASY}. Trả lời text khác đáp án mẫu → UNSURE và để user tự đánh giá, không tự động AGAIN.

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Chỉ gọi cho kết quả UNSURE; đầu ra JSON có schema.
2. Cache theo (đáp án chuẩn hóa, exercise).
3. Trần chi phí tháng; vượt → tắt tự động.
4. Xác minh giá/giới hạn tại thời điểm làm; không giả định.

FILE/MODULE DỰ KIẾN: exercise/infra/AiGradingClient.java
INPUT/OUTPUT & RULES: Rule NFR-COST-01.
EDGE CASES CẦN XỬ LÝ: Chi phí vượt; thay đổi API.

ACCEPTANCE CRITERIA
- Given Chi phí tháng chạm trần, When có câu UNSURE mới, Then fallback self-assess.

TEST PHẢI VIẾT (và phải chạy xanh): Integration với mock.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `exercise/infra/AiGradingClient.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Cost guard
- Verify: lệnh test CI xanh + Integration với mock.
- Gợi ý red flag riêng task: Chi phí vượt; thay đổi API.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.

### P07-T07 — Cost guard và kill switch cho mọi tích hợp AI  `Tier B` · 2h

**Prompt (dán nguyên khối):**

```text
Bạn là kỹ sư Java/Spring + React/TypeScript cẩn thận, làm việc theo dự án Revo.
BẮT BUỘC: đọc CLAUDE.md ở gốc repo trước khi làm. Tài liệu tham chiếu: AI_Integration_Guide §1,4,5; Blueprint ch.9,11.

TASK P07-T07 — Cost guard và kill switch cho mọi tích hợp AI
Điều kiện: các task P07-T06 đã hoàn thành và đã merge vào main.

MỤC TIÊU
Nghiệp vụ: không bị bất ngờ hóa đơn. Kỹ thuật: bộ đếm chi phí + công tắc tắt.

YÊU CẦU LIÊN QUAN
- NFR-COST-01: Chi phí vận hành ≤ 500.000 VNĐ/tháng; MVP không phát sinh chi phí LLM API.
BUSINESS RULES ÁP DỤNG
- (không có rule riêng; tuân thủ CLAUDE.md)

THỰC HIỆN THEO THỨ TỰ (mỗi bước = 1 commit nhỏ, thông điệp Conventional Commits có mã task)
1. Ghi chi phí ước tính mỗi lần gọi.
2. Cảnh báo ở 50% và 80% ngân sách.
3. Kill switch qua cấu hình + lệnh bot của owner.

FILE/MODULE DỰ KIẾN: assistant/application/BudgetGuard.java
INPUT/OUTPUT & RULES: Rule NFR-COST-01.
EDGE CASES CẦN XỬ LÝ: Đếm sai.

ACCEPTANCE CRITERIA
- Given Chạm 80% ngân sách, When tính toán, Then owner nhận cảnh báo.

TEST PHẢI VIẾT (và phải chạy xanh): Integration.

RÀNG BUỘC
- Chỉ làm đúng phạm vi task; không refactor ngoài phạm vi; không thêm thư viện/công nghệ không có trong task (nếu thấy cần, DỪNG và hỏi).
- Không sửa migration Flyway đã có; thay đổi schema = migration mới.
- Không dùng API/phiên bản bạn không chắc: tra tài liệu chính thức đúng phiên bản trong pom.xml/package.json; nếu không chắc, nói rõ thay vì đoán.
- Mọi truy vấn dữ liệu người dùng phải scope theo user_id từ session.
- Không log token, initData, nội dung học đầy đủ. Không commit secret.
- Không đánh dấu hoàn thành nếu test fail hoặc bỏ qua test.

KHI XONG, BÁO CÁO THEO MẪU
1) Danh sách file đã đổi và lý do. 2) Lệnh đã chạy + kết quả test (dán đầu ra tóm tắt). 3) Các giả định bạn đã đặt. 4) Điều bạn KHÔNG chắc chắn hoặc rủi ro. 5) Đề xuất câu hỏi để người review kiểm tra.
```

**Review của bạn — Tier B, khoảng 20–30 phút**
- Đọc: `assistant/application/BudgetGuard.java` (và test đi kèm).
- Đọc test trước, rồi đọc logic chính; bỏ qua boilerplate.
- Kiểm Given/When/Then có test tương ứng.
- Chạy test với 1 giá trị biên do bạn tự nghĩ.
- Tìm: nhánh lỗi bị nuốt, magic number thay vì hằng cấu hình, dependency mới không được yêu cầu.
- Tự trả lời không nhìn code: Giám sát chi phí như một NFR
- Verify: lệnh test CI xanh + Integration.
- Gợi ý red flag riêng task: Đếm sai.
- Quyết định: ✅ merge · 🔁 yêu cầu AI sửa (ghi rõ điểm) · ⛔ loại bỏ và làm lại với prompt chặt hơn.
