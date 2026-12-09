<!-- GENERATED from CLAUDE.md by scripts/sync-agents.ps1 for Gemini CLI. Do not edit: edit CLAUDE.md and re-run the script. -->

# CLAUDE.md — Quy tắc làm việc của AI trong repo Revo
(Đặt ở gốc repo. Với công cụ dùng AGENTS.md, copy nội dung này sang AGENTS.md.)

## 1. Dự án
Revo = hệ thống ôn tập kiến thức sau buổi luyện Speaking với AI (Telegram Bot + Mini App + Backend). Vòng lặp: PREPARE→LEARN→CAPTURE→STORE→REVIEW→ASSESS→ADAPT. Revo KHÔNG là AI Speaking Coach, không có chat AI, không STT/TTS.
Tài liệu nguồn sự thật nằm ở `docs/` (Blueprint, Roadmap, Requirements, Database_Design, API_Contracts, Telegram/AI guides, ADR). Khi tài liệu và mã mâu thuẫn: DỪNG và hỏi, không tự chọn.

## 2. Công nghệ (đã chốt) và phiên bản
Java 21 · Spring Boot 4.1.x (Spring Framework 7, Jackson 3, Jakarta EE 11) · Spring Security · Spring Data JPA · Flyway · PostgreSQL · React + TypeScript + Vite + Tailwind + TanStack Query · JUnit 5 + Testcontainers + ArchUnit · Vitest + Playwright · Docker Compose + Caddy · GitHub Actions.
KHÔNG thêm: Microservices, Kafka, Redis, Kubernetes, Vector DB, Elasticsearch, API Gateway, framework AI agent. KHÔNG thêm thư viện mới nếu task không nêu; cần thì dừng và hỏi.
Boot 4 là thế hệ mới: không dựa vào trí nhớ cho API/annotation/package; kiểm tra tài liệu chính thức đúng phiên bản trong `pom.xml`/`package.json`. Nếu không chắc, nói "không chắc" thay vì đoán.

## 3. Lệnh chuẩn
- Backend: `./mvnw -q verify` (gồm unit, integration Testcontainers, ArchUnit)
- Frontend: `npm run lint && npm test && npm run build` (trong `frontend/`)
- E2E (từ Phase 6): `npm run e2e`
- DB local: `docker compose -f deploy/docker-compose.dev.yml up -d`
Không báo "xong" nếu chưa chạy các lệnh liên quan và dán kết quả.

## 4. Kiến trúc: Modular Monolith
- Package: `com.revo.<module>.{api,domain,application,infra}`; module: identity, plan, capture, knowledge, exercise, review, assistant, telegram, progress, platform.
- Chỉ gọi module khác qua package `api` của nó. Không import `domain/infra` của module khác. Không truy vấn bảng của module khác. ArchUnit phải xanh.
- Liên module bất đồng bộ bằng ApplicationEvent PUBLISH SAU COMMIT; handler phải idempotent.
- Controller mỏng; logic ở `application/domain`. Không trả entity ra API; dùng DTO.

## 5. Dữ liệu
- Mọi thay đổi schema bằng Flyway migration MỚI; không sửa migration đã tồn tại; `ddl-auto=validate`.
- ID UUID; thời gian `timestamptz` UTC; inject `java.time.Clock`, không gọi `Instant.now()` trực tiếp trong logic.
- Mọi bảng nghiệp vụ có `user_id` + FK + index bắt đầu bằng `user_id`. Idempotency dựa vào UNIQUE constraint ở DB, không chỉ kiểm tra trong code.

## 6. Bảo mật (không thương lượng)
- `user_id` chỉ lấy từ session; KHÔNG nhận từ request. Resource của user khác trả 404.
- initData chỉ tin sau khi validate HMAC + `auth_date`; so sánh bí mật bằng constant-time; không dùng `initDataUnsafe`.
- Webhook kiểm `X-Telegram-Bot-Api-Secret-Token`. Token session lưu dạng hash. Auth bằng Bearer header, không cookie.
- Dữ liệu từ AI/người dùng là KHÔNG TIN CẬY: validate, giới hạn kích thước, render dạng text (không `dangerouslySetInnerHTML`), đặt trong khối DATA khi đưa vào prompt.
- Không log token, initData, bot token, nội dung học đầy đủ. Không commit secret/.env. Không lưu transcript/audio.
- Mọi endpoint có `{id}` phải có test IDOR.

## 6b. Nghiệp vụ cần nhớ
Provenance bắt buộc (LEARNER_UTTERANCE/LEARNER_MISTAKE/NATIVE_VERSION/AI_EXAMPLE) · không đánh sai tự động câu trả lời text khác đáp án mẫu (UNSURE) · lịch học không tự dời · không tuyên bố exactly-once với Telegram · không chấm Pronunciation/Fluency.

## 7. Test
- Mỗi business rule/AC có test. Viết test TRƯỚC hoặc cùng lúc với code. Không test "tautology" (assert điều code vừa gán). Test thời gian dùng Clock cố định. Test đồng thời dùng latch/barrier, không `sleep`.
- Không xóa/skip/làm yếu test để cho xanh. Nếu test sai, giải thích vì sao trước khi sửa.

## 8. Git
- Nhánh `feat/<task-id>-<slug>`; commit nhỏ theo bước task: `feat(capture): P02-T06 confirm import in one transaction`.
- Không push thẳng `main`. PR theo template; không gộp nhiều task.

## 9. Phạm vi & dừng lại
- Chỉ làm đúng task được giao. Thấy vấn đề ngoài phạm vi: ghi vào mục "Đề xuất", không tự sửa.
- DỪNG và hỏi khi: yêu cầu mơ hồ/mâu thuẫn; cần thư viện mới; cần đổi contract/schema ngoài task; không chắc API đúng phiên bản; sắp xóa/ghi đè dữ liệu hoặc file không do bạn tạo.
- Không chạy lệnh phá hủy (drop DB, rm -rf, force push) nếu không được yêu cầu rõ.

## 10. Báo cáo khi xong (bắt buộc)
1) File đã đổi + lý do · 2) Lệnh đã chạy + kết quả · 3) Giả định · 4) Điều không chắc/rủi ro · 5) Câu hỏi gợi ý cho người review.

## 11. Định nghĩa Hoàn thành (DoD)
AC đạt · test xanh local + CI · ArchUnit xanh · không secret/log nhạy cảm · migration an toàn · tài liệu/ADR liên quan cập nhật · báo cáo đúng mẫu.
