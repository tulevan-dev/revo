# Roadmap Source Profile

Nguồn được kiểm tra tại chỗ là `Khoa_02_English_Speaking_182_Ngay.html` (431.871 byte), đọc bằng UTF-8. JSON nằm trong `<script type="application/json" id="data">`.

| Cấp | Trường |
|---|---|
| Gốc | `key` (giá trị `speaking`), `headline`, `desc`, `days` |
| Mỗi ngày | `n`, `date` (ISO `YYYY-MM-DD`), `phase`, `title`, `kind`, `prompt` |

Spike nhận diện cấu trúc này bằng `source_format = "econ-prompts-v1"`.

Parser lấy dữ liệu từ JSON nhúng, nên bố cục và các nhãn hiển thị có thể đổi mà không ảnh hưởng đến việc đọc lịch. Spike đọc HTML như văn bản và chỉ đưa nội dung thẻ dữ liệu vào Jackson. Regex được viết cho cấu trúc nguồn đã quan sát. Các biến thể HTML ngoài cấu trúc đó cần fixture riêng.

## Kết quả chạy trên file thật

```text
source_format=econ-prompts-v1
days=182 lessons=155 reviews=27
first_date=2026-11-16 last_date=2027-05-16 consecutive=true
prompt_chars_min=1522 prompt_chars_max=2342
complete_lessons=155/155
topic=155/155
goal=155/155
recall_from_earlier=155/155
expressions=155/155
grammar_focus=155/155
role_play=155/155
interview_question=155/155
success_criteria=155/155
```

Số thứ tự 1–182 và ngày lịch đều liên tục theo thứ tự trong JSON. Độ dài prompt được tính trên cả lesson và review bằng `String.length()`. File này không có cặp surrogate trong prompt, nên kết quả cũng bằng số Unicode code point.

## Độ tin cậy của các trường lesson

Mỗi nhãn chiếm một dòng và có dấu hai chấm. Tỷ lệ dưới đây đo số lesson trích được giá trị khác rỗng từ 155 lesson.

| Trường | Độ phủ | Phạm vi tin cậy và giới hạn |
|---|---:|---|
| Topic | 155/155 | Nhãn ổn định trong nguồn. Giá trị là văn bản trên dòng nhãn. |
| Goal | 155/155 | Nhãn ổn định trong nguồn. Giá trị mô tả mục tiêu dưới dạng văn bản tự do. |
| Recall from earlier | 155/155 | Trích được văn bản gợi nhắc. Các tham chiếu ngày vẫn ở dạng văn bản nguồn. |
| Expressions | 155/155 | Nguồn dùng `Expressions (max 3):`. Tách bằng `\|` cho 30 lesson có hai mục và 125 lesson có ba mục. Dấu `\|` bên trong một biểu đạt sẽ bị hiểu là dấu phân cách. |
| Grammar focus | 155/155 | Nhãn ổn định trong nguồn. Giá trị có thể chứa mô tả tự do về ngữ pháp. |
| Role-play | 155/155 | Trích được mô tả tình huống trên cùng dòng. Dòng nối tiếp nằm trong prompt gốc. |
| Interview question | 155/155 | Nhãn ổn định trong nguồn. Parser giữ nguyên văn bản câu hỏi trên dòng nhãn. |
| Success criteria | 155/155 | Trích được mô tả tiêu chí. Giá trị vẫn là văn bản tự do. |

Khi thiếu nhãn, giá trị trả về là chuỗi rỗng hoặc danh sách rỗng với Expressions. Spike lấy lần xuất hiện đầu tiên của mỗi nhãn và giới hạn Expressions ở ba mục khác rỗng. Các quy tắc dựa trên nhãn và bố cục một dòng quan sát được ở file này.

## Lịch và các tuần đổi phase

Day 181 là `review` vào **thứ Bảy, 2027-05-15**. Day 182 là `review` vào Chủ nhật, 2027-05-16. Tổng cộng có 26 review vào Chủ nhật và một review vào thứ Bảy.

Tuần được tính từ thứ Hai đến Chủ nhật, với Day 1 là ngày đầu tuần 1. Trường `phase` ghép số tuần với nhóm nội dung.

| Tuần | Phase trước | Phase sau |
|---|---|---|
| 5 (Day 29–35) | Day 29–30 · Giao tiếp cơ bản | Day 31–35 · Giao tiếp công việc |
| 9 (Day 57–63) | Day 57–60 · Giao tiếp công việc | Day 61–63 · Java / Backend |
| 14 (Day 92–98) | Day 92 · Java / Backend | Day 93–98 · Inventory & Debug |
| 18 (Day 120–126) | Day 120 · Inventory & Debug | Day 121–126 · Thiết kế hệ thống |
| 22 (Day 148–154) | Day 148–151 · Thiết kế hệ thống | Day 152–154 · Phỏng vấn thực chiến |

## Xác minh

- `backend\mvnw.cmd -f spikes/roadmap-parser/pom.xml test` chạy 13 test trên fixture UTF-8 tổng hợp 5 ngày. Kết quả Maven là `Tests run: 13, Failures: 0, Errors: 0, Skipped: 0` và `BUILD SUCCESS`.
- Classpath runtime được tạo bằng Maven. Để chạy lại tại gốc repo trong PowerShell, đặt đường dẫn file thật vào `$roadmapHtml` trước khi chạy lệnh Java.

  ```powershell
  .\backend\mvnw.cmd -f spikes/roadmap-parser/pom.xml test dependency:build-classpath '-Dmdep.outputFile=target/classpath.txt' '-DincludeScope=runtime'
  $spike = 'spikes/roadmap-parser'
  $cp = (Get-Content -Raw "$spike/target/classpath.txt").Trim()
  java -cp "$spike/target/classes;$cp" com.revo.spike.roadmap.RoadmapProfile $roadmapHtml
  ```

- Playwright đối chiếu mẫu Day 5, 49 và 158 với DOM của giao diện HTML trong phiên Edge riêng. Mẫu gồm hai lesson và một review. SHA-256 của số ngày, ngày lịch ISO, loại buổi, tiêu đề và prompt (sau khi chuẩn hóa xuống dòng) khớp cả ba mục. Phần đối chiếu chỉ xuất mã băm và số ngày.
- Spring Boot parent là 4.1.3, cùng phiên bản backend. JAR `jackson-databind-3.1.8.jar` đã resolve chứa các lớp `tools.jackson.databind.JsonNode` và `tools.jackson.databind.json.JsonMapper`.

## Đề xuất

- **P05-T01** nên giữ nguyên `n`, `date`, `kind` và `phase` từ nguồn khi nhập lịch. Xác thực schema, tính liên tục, giới hạn 2 MiB và các giá trị `kind` ở biên import. Hiển thị Day 181 như một cảnh báo lịch hợp lệ. File 155 mục với `id="course-data"` có schema riêng và cần quyết định định dạng riêng nếu được hỗ trợ.
- **P05-T03** nên giữ `raw_prompt` và chỉ dùng trường trích được để hiển thị hoặc chọn context khi có giá trị. Thêm fixture cho nhãn lệch, dòng nối và dấu phân cách. Phân tích review bằng quy tắc riêng. Kiểm tra sơ bộ cho thấy nhãn đầu dòng `This week's topics` xuất hiện ở 26/27 review, còn `interview questions` không xuất hiện ở đầu dòng theo đúng cụm từ đó.

## Câu hỏi review

- Nếu bố cục HTML đổi, phần nào của parser vẫn dùng được và phần nào phụ thuộc vào thẻ dữ liệu?
- Khi nhãn hoặc dấu phân cách trong prompt đổi, Revo nên dùng trường đã trích đến mức nào và khi nào nên dùng prompt gốc?
