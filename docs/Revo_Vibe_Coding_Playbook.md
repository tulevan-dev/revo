# Revo — Vibe Coding Playbook (mô hình 90% AI / 10% bạn)

> Dùng cùng: `Revo_AI_Task_Prompts.md` (prompt từng task + checklist review), `Revo_Weekly_Plan.md` (lịch tuần), `CLAUDE.md` (quy tắc AI), `Revo_Implementation_Roadmap.md` (đặc tả task).

## 1. Mô hình vận hành
| Vai trò | AI coding tool | Bạn |
|---|---|---|
| Viết code, test, migration, tài liệu kỹ thuật | ✅ ~90% | — |
| Quyết định sản phẩm/scope, phê duyệt CR/ADR | đề xuất | ✅ |
| Review, verify, chạy thử, quyết định merge | — | ✅ ~10% |
| Học lại kiến thức | — | ✅ (bắt buộc: mục tiêu 50% học) |

**10% không phải "bấm merge".** 10% là các việc AI không thể tự bảo đảm: (1) đúng nghiệp vụ, (2) an toàn, (3) test thật sự có nghĩa, (4) bạn hiểu hệ thống mình sở hữu. Vì thế review được phân tầng theo rủi ro (mục 4) thay vì đọc đều.

**Ý nghĩa của "giờ" trong Roadmap:** là thời gian **của bạn** (review, verify, debug cùng AI, học); thời gian AI chạy không tính. Ước tính 266h MVP đã dựa trên giả định này, nên vibe code không làm giảm số giờ bạn ngồi review/học — nó chỉ giúp bạn không phải gõ code. Nếu thực tế nhanh hơn, mốc sẽ tới sớm hơn; hãy đo (mục 9) rồi mới điều chỉnh lịch.

## 2. Chuẩn bị một lần (trước P00-T04/P01-T01)
1. Tạo repo `revo`, copy 10 tài liệu vào `docs/`, đặt `CLAUDE.md` (và `AGENTS.md` nếu cần) ở gốc.
2. Tạo `docs/learning-log.md`, `docs/vibe-log.csv` (cột: task, tier, lần chạy, kết quả lần 1, phút review, vấn đề).
3. Chọn công cụ AI coding (ví dụ Claude Code với Claude Pro, hoặc công cụ khác bạn có); xác minh giới hạn dùng của gói bạn đang có trước khi lên kế hoạch số phiên/ngày `[To verify]`.
4. PR template + CI sớm (P01-T01, P01-T04) để mọi code AI viết bị chặn bởi test từ ngày đầu.
5. Quy ước lệnh verify chuẩn (CLAUDE.md §3) — cùng một lệnh chạy local và CI.

## 3. Vòng lặp một task (≈ 6 bước)
| Bước | Việc | Ai | Ghi chú |
|---|---|---|---|
| 1 | Chọn task kế tiếp theo Weekly Plan; kiểm dependency đã merge | Bạn | Không mở 2 task song song |
| 2 | `git switch -c feat/<task-id>-<slug>` | Bạn | từ `main` mới nhất |
| 3 | **Phiên AI mới**, dán prompt task | Bạn→AI | Context sạch giảm lỗi trôi; đừng tái dùng phiên task cũ |
| 4 | AI làm theo các bước, commit nhỏ, tự chạy test, báo cáo | AI | Nếu AI hỏi, trả lời ngắn và rõ |
| 5 | Review theo Tier + chạy thử + "break it" | Bạn | Mục 4–5 |
| 6 | PR → CI xanh → squash merge → ghi learning-log (3 dòng) | Bạn | Ghi cả điều AI làm sai |

**Ngân sách thời gian bạn mỗi task:** Tier A 45–60′, B 20–30′, C 10–15′ (cộng học lại theo "Sau khi AI triển khai, bạn phải hiểu"). Quá gấp đôi → dừng, siết prompt, làm lại.

## 4. Review phân tầng
| Tier | Tiêu chí | Cách review | Task (số lượng) |
|---|---|---|---|
| **A** | Auth/crypto, transaction, idempotency, đồng thời, khóa job, parsing file không tin cậy, xóa dữ liệu, secret, deploy/backup, rate limit, prompt generation | Đọc **từng dòng** + vẽ lại luồng + "break it" + test vector tự nghĩ | P00-T05, P01-T06..T09, T11, T12, P02-T04, T06, T07, T09, T13, P03-T03, T05, T06, P04-T02, T03, P05-T01, T07, P06-T01..T04, T06, P07-T02, T03 (26) |
| **B** | Logic nghiệp vụ có test, API, scheduler, metric | Đọc test trước, rồi logic chính; kiểm AC↔test; thử 1 giá trị biên | 38 task |
| **C** | UI, tài liệu, cấu hình, dogfood | Chạy thử + xem diff nhanh | 24 task |
Quy tắc nâng bậc: nếu AI báo "không chắc", hoặc test lần đầu fail, hoặc diff >400 dòng → nâng lên một Tier.

## 5. Kỹ thuật phát hiện "xanh giả"
1. **Break it:** cố ý làm hỏng một điều kiện (bỏ `user_id` khỏi query, bỏ kiểm tra hash, bỏ `@Version`) → test phải **đỏ**. Test không đỏ = test yếu → yêu cầu AI viết lại.
2. **Đọc test trước:** mỗi AC có test có tên đọc hiểu được; assert kiểm kết quả quan sát được, không chỉ "không ném exception".
3. **Test vector/dữ liệu do bạn nghĩ:** với initData, normalizer, scheduler: tự soạn 3 ca (bình thường, biên, độc) rồi chạy.
4. **Kiểm phụ thuộc mới:** `git diff pom.xml package.json` trước mỗi merge.
5. **Kiểm API ảo:** Spring Boot 4/Jackson 3 mới — nếu AI dùng annotation/package lạ, yêu cầu dẫn nguồn tài liệu đúng phiên bản.
6. **Chạy thật:** từ P01 trở đi, mỗi phase demo bằng Telegram thật, không chỉ test.
7. **Kiểm phạm vi:** diff chỉ chứa file thuộc task; có thay đổi ngoài phạm vi → yêu cầu hoàn tác.

## 6. Khi AI sai
| Tình huống | Hành động |
|---|---|
| Sai nhỏ, rõ vị trí | Nhắn đúng điểm sai + AC liên quan, yêu cầu sửa và thêm test tái hiện |
| Sai 2 lần liên tiếp | **Bỏ nhánh**, thêm ràng buộc/ví dụ vào prompt, làm lại (đừng vá chồng) |
| AI phình phạm vi | Yêu cầu `git restore` phần ngoài phạm vi; nhắc CLAUDE.md §9 |
| Mâu thuẫn giữa tài liệu và mã | Dừng; quyết định bạn; cập nhật tài liệu hoặc mã rồi tiếp tục |
| Bug khó (đồng thời, thời gian) | Dùng Debugging Lab: Observe→Reproduce→Investigate→Root Cause→Fix→Test→Prevent; yêu cầu AI **viết test tái hiện trước** |
| Bạn không hiểu code AI viết | Chưa merge. Yêu cầu giải thích từng bước kèm ví dụ số; nếu vẫn không hiểu → đơn giản hóa |

## 7. Quản lý ngữ cảnh
- Mỗi task một phiên mới; prompt đã tự đủ ngữ cảnh + trỏ tới `CLAUDE.md` và tài liệu.
- Cuối phiên dài, yêu cầu AI viết **handoff note** (mẫu dưới) vào PR description, không dựa vào lịch sử chat.
- Tài liệu trong `docs/` là bộ nhớ dài hạn; quyết định mới → ADR hoặc cập nhật tài liệu cùng PR.

**Handoff note mẫu**
```
Task: P02-T06   Trạng thái: xong / dở
Đã làm: …  Chưa làm: …
Quyết định đã đặt (và vì sao): …
Rủi ro/không chắc: …
Lệnh verify + kết quả: …
```

## 8. Thói quen theo ngày/tuần
- **Mỗi phiên làm việc (1–2h):** 1 task (hoặc 1 phần) → merge; không để PR treo qua đêm.
- **Cuối tuần (15′):** cập nhật `vibe-log.csv`, đọc lại learning-log, kiểm Weekly Plan, quyết định tuần sau.
- **Cuối phase:** phase gate + demo thật + trả lời Interview Checkpoint không nhìn tài liệu + cập nhật Traceability/ADR.

## 9. Đo quá trình (để điều chỉnh lịch bằng dữ liệu)
| Chỉ số | Cách tính | Ngưỡng cần chú ý |
|---|---|---|
| First-pass acceptance | task merge không cần chạy lại prompt / tổng task | <60% → siết prompt/CLAUDE.md |
| Phút review thực tế vs ngân sách Tier | từ vibe-log | >2× → task quá lớn, tách nhỏ |
| Số lần "break it" bị lọt | test không đỏ khi phá | >0 ở Tier A → viết lại test |
| Rework sau merge (bug phát hiện sau) | issue gắn task | tăng → nâng Tier hoặc review kỹ hơn |
Chỉ điều chỉnh ước tính sau ≥10 task có dữ liệu.

## 10. Khi nào KHÔNG nên giao hoàn toàn cho AI
- **Bạn viết (hoặc viết trước) test vector** cho: initData validator, normalizer, scheduler SM-2-lite — AI viết code sau để tránh "test theo code".
- **Bạn tự thực hiện thủ công** (AI hướng dẫn): thiết lập VPS/DNS/BotFather, xoay secret, restore drill, thao tác trên tài khoản — việc cần danh tính/khóa của bạn; không đưa bot token/secret thật vào phiên AI.
- **Bạn quyết định** mọi thay đổi scope/contract (CR/ADR).

## 11. Rủi ro đặc thù của vibe code và biện pháp
| Rủi ro | Biện pháp |
|---|---|
| Code đúng với test nhưng sai nghiệp vụ | AC lấy từ requirement; review đối chiếu BR; demo thật |
| Mất hiểu biết hệ thống | "Sau khi AI triển khai, bạn phải hiểu" + learning-log + Interview Checkpoint |
| Phụ thuộc/phiên bản ảo | Cấm thư viện mới; kiểm diff dependency; dẫn nguồn đúng phiên bản |
| Lộ secret vào phiên AI/repo | Không dán secret thật; `.env` ignored; secret scanning (P06-T03) |
| Kiến trúc trôi dạt | ArchUnit + review Tier |
| Dồn việc/bỏ giữa chừng | Lịch tuần, task ≤4h, mỗi phase có demo dùng được |
| Hết quota AI giữa chừng | Chia task nhỏ; handoff note; có sẵn phương án làm review/học khi hết quota |

## 12. Checklist bắt đầu (làm ngay)
- [ ] Repo + `docs/` + `CLAUDE.md` + `learning-log.md` + `vibe-log.csv`
- [ ] Mở `Revo_AI_Task_Prompts.md` → bắt đầu **P00-T01** (Tier C): dán prompt, cho AI viết parser spike trên file `Khoa_02_English_Speaking_182_Ngay.html`
- [ ] Làm P00-T02/T03 sớm để bắt đầu lưu JSON từng buổi (Manual Capture Kit, CR-001) — việc này không cần phần mềm Revo
