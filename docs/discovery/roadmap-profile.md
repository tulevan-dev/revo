# Roadmap Source Profile

Nguồn được kiểm tra tại chỗ là `Khoa_02_English_Speaking_182_Ngay.html` (431.871 byte), đọc bằng UTF-8. JSON nằm trong `<script type="application/json" id="data">`.

| Cấp | Trường |
|---|---|
| Gốc | `key` (giá trị `speaking`), `headline`, `desc`, `days` |
| Mỗi ngày | `n`, `date` (ISO `YYYY-MM-DD`), `phase`, `title`, `kind`, `prompt` |

Spike nhận diện cấu trúc này bằng `source_format = "econ-prompts-v1"`.
