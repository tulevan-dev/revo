# Revo — Product Backlog, Out of Scope & Change Requests

## 1. Change Requests
### CR-001 — Lệch thời gian giữa lộ trình 182 ngày và mốc bắt đầu dùng Revo  *(Pending Approval)*
**Vấn đề:** Lộ trình trong file kết thúc **16/05/2027** (Day 182). Theo ước tính (Roadmap): M2 "bắt đầu dùng thực tế" cần **111h** lũy kế → 11/05/2027 (5h/tuần), 19/06/2027 (4h/tuần), 23/08/2027 (3h/tuần). Ở 4h/tuần, Revo chưa dùng được khi khóa học này kết thúc.
**Phân tích tác động:** Không đổi Product Scope hay thứ tự phase; chỉ ảnh hưởng *giá trị thu được cho khóa hiện tại*.
**Lựa chọn:**
| Lựa chọn | Nội dung | Tác động |
|---|---|---|
| A (khuyến nghị) | Giữ nguyên scope/phase. Từ P00-T02 dùng **Manual Capture Kit**: Export Instructions + lưu mỗi buổi 1 file JSON (`YYYY-MM-DD_dayNN.json`) trong thư mục/Git riêng; backfill ở P02-T14 | Không mất dữ liệu; kiến thức chưa được ôn tự động cho tới M3 |
| B | Giữ phase, **cắt hẹp Phase 1** (hoãn P01-T12 CD/backup tự động sang P02, dùng triển khai thủ công) | Tiết kiệm khoảng 3–6h; rủi ro vận hành |
| C | Đổi thứ tự phase (Review trước Capture đầy đủ) | **Vi phạm thứ tự đã chốt** → cần phê duyệt riêng |
**Đề xuất:** A. Ngay cả khi không rút ngắn, Revo vẫn phục vụ các khóa sau.

### CR-002 — Đưa `exercises[]` vào schema v1 (thay vì v1.1)  *(Pending Approval, rủi ro thấp)*
Lý do: tránh hai lần đổi contract với AI instructions. Hiện tài liệu xử lý bằng cách schema v1 đã gồm `exercises`, backend bỏ qua tới P03-T01.

## 2. Future Backlog
| ID | Hạng mục | Điều kiện kích hoạt |
|---|---|---|
| FB-01 | MCP automation (đã lập kế hoạch Phase 7) | MVP ổn định, import copy/paste gây ma sát rõ |
| FB-02 | AI API chấm câu mở | >30% câu UNSURE gây khó chịu; có ngân sách |
| FB-03 | FSRS thay SM-2-lite | ≥1.000 lượt ôn; có tập kiểm chứng offline |
| FB-04 | Semantic Search/gợi ý nhóm nghĩa | Thư viện >2.000 item và tìm kiếm trigram không đủ |
| FB-05 | Browser Extension thu nội dung chat | Có cơ chế chính thức được nền tảng cho phép |
| FB-06 | Adaptive learning nâng cao | Có đủ dữ liệu nhiều người dùng |
| FB-07 | Form nhập thủ công khi AI không xuất được JSON | Pilot cho thấy nhu cầu |
| FB-08 | Hỗ trợ khóa học thứ hai (plan format khác) | Khi có file khóa mới |
| FB-09 | Prometheus/Grafana | >1 instance hoặc cần cảnh báo phức tạp |
| FB-10 | UI tiếng Anh/đa ngôn ngữ | Người dùng không nói tiếng Việt |

## 3. Out of Scope (đã chốt)
AI Speaking Coach riêng, Voice Chat, Speech-to-text, Text-to-speech, Pronunciation Scoring, Fine-tuning, mạng xã hội, thanh toán SaaS, Native Mobile App.

## 4. Do Not Build Yet
Microservices, Kafka, Redis, Kubernetes, Vector DB, Elasticsearch, API Gateway, AI Agent Framework, multi-tenant SaaS, i18n đầy đủ.
