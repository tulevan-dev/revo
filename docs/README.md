# Revo — Bộ tài liệu dự án (docs/)

**Revo = Review + Evolution — Learn. Recall. Evolve.**
Hệ thống ôn tập kiến thức sau các buổi luyện Speaking với AI (Telegram Bot + Mini App + Backend). Phát triển theo mô hình vibe code: ~90% AI viết, ~10% bạn review. Phiên bản tài liệu 1.0 — 07/12/2026 — trạng thái: Planning.

## Cài đặt vào dự án
```
<repo-root>/
├── CLAUDE.md          ← quy tắc cho AI (copy thêm thành AGENTS.md nếu công cụ cần)
└── docs/              ← thư mục này
```
Thư mục con rỗng (`adr/ ops/ discovery/ ai/ dogfood/ security/ debugging/ pilot/ perf/ telegram/`) là nơi các task sẽ ghi tài liệu của chúng. Bắt buộc giữ file lộ trình gốc `Khoa_02_English_Speaking_182_Ngay.html` ở nơi bạn quản lý (không nằm trong bộ này; nếu commit vào repo, đặt vào `docs/discovery/`, repo private).

## Thứ tự đọc
| # | File | Dùng để |
|---|---|---|
| 1 | `Revo_Project_Blueprint.md` | Tổng thể 31 chương: sản phẩm, kiến trúc, bảo mật, vận hành, chi phí |
| 2 | `Revo_Product_Requirements.md` | FR/NFR/Business Rules/AC + Traceability Matrix |
| 3 | `Revo_Implementation_Roadmap.md` | 88 task (P00–P07) đầy đủ đặc tả |
| 4 | `Revo_Weekly_Plan.md` | Lịch theo tuần (5/4/3 giờ/tuần) |
| 5 | `Revo_Vibe_Coding_Playbook.md` | Quy trình 90/10, review phân tầng |
| 6 | `Revo_AI_Task_Prompts.md` | Prompt dán thẳng cho từng task + checklist review |
| 7 | `Revo_Database_Design.md` | ERD, DDL, Flyway V1–V7 |
| 8 | `Revo_API_Contracts.md` | REST, lỗi, JSON Schema `revo.session` v1, contract Telegram |
| 9 | `Revo_Telegram_Integration_Guide.md` | BotFather → webhook → Mini App → production |
| 10 | `Revo_AI_Integration_Guide.md` | Feasibility Matrix, prompt, MCP, fallback |
| 11 | `Revo_ADR_Catalog.md` | Quyết định kiến trúc + trade-offs |
| 12 | `Revo_Skill_Checklist.md` | Knowledge Map + kỹ năng cần đạt |
| 13 | `Revo_Product_Backlog.md` | Change Request, Future Backlog, Out of Scope |

## Bắt đầu
1. Tạo repo, đặt `CLAUDE.md` ở gốc và thư mục `docs/` này.
2. Đọc Playbook (§1–4), mở `Revo_AI_Task_Prompts.md` → **P00-T01**.
3. Làm P00-T02/T03 sớm để lưu JSON từng buổi học ngay từ bây giờ (Manual Capture Kit, CR-001).
4. Theo `Revo_Weekly_Plan.md`; mỗi task: nhánh riêng → phiên AI mới → review theo Tier → PR → ghi `learning-log.md`.

## Quy ước phân loại thông tin
`[CR]` Confirmed Requirement · `[CD]` Confirmed Decision · `[TR]` Technical Recommendation · `[AS]` Assumption · `[OQ]` Open Question · `[DEP]` Dependency · `[FB]` Future Backlog · `[OOS]` Out of Scope.

## Quyết định đang chờ bạn
- **CR-001** (lệch thời gian với khóa 182 ngày): chọn A/B/C — khuyến nghị A.
- **CR-002**: đưa `exercises[]` vào schema v1.
- ADR-005, 006, 009 đang *Proposed*, chờ PoC Phase 0.

## Con số chính (ước tính, giả định AI viết phần lớn mã)
88 task · MVP (P00–P06) 266 giờ của bạn · M2 "bắt đầu dùng thực tế" 111h · MVP v1.0 ≈ 14/12/2027 (5h/tuần), 16/03/2028 (4h/tuần), 18/08/2028 (3h/tuần).

## Điều chưa xác minh (xử lý ở PoC/khi bắt đầu task)
Tỷ lệ JSON hợp lệ khi AI xuất; Voice Mode; quota ChatGPT Plus/Claude Pro; phiên bản Bot API hiện hành; Spring Boot 4.2 GA; giá hosting 2026; `QFlow_Project_Blueprint.md` không có trong nguồn khi lập tài liệu.

## Bảo trì
Tài liệu chuyên biệt là nguồn sự thật cho phần của nó; đổi scope → Change Request trong Backlog; đổi requirement → cập nhật Traceability cùng PR; công nghệ/ranh giới mới → ADR.
