# Cấu hình agent dùng chung (Codex · Gemini CLI · Claude Code)

Một nguồn sự thật, ba agent dùng được như nhau.

| Agent | File quy tắc tự đọc | Skill tự đọc |
|---|---|---|
| Codex | `AGENTS.md` | `.agents/skills/` |
| Gemini CLI | `GEMINI.md` | `.agents/skills/` (alias của `.gemini/skills/`) |
| Claude Code | `CLAUDE.md` | `.claude/skills/` (bản copy) |

**Chỉ sửa:** `CLAUDE.md` và `.agents/skills/<tên>/`.
**Không sửa tay:** `AGENTS.md`, `GEMINI.md`, `.claude/skills/` — sinh bằng script:

```powershell
powershell -File scripts/sync-agents.ps1          # đồng bộ
powershell -File scripts/sync-agents.ps1 -Check   # kiểm tra lệch (exit 1 nếu lệch)
```

## Skill của Revo

| Skill | Khi nào dùng | Câu gọi ví dụ |
|---|---|---|
| `revo-task` | Làm một task trong Roadmap từ đầu tới báo cáo | "Dùng skill revo-task làm P00-T01" |
| `revo-review` | Review nhánh/PR của một task theo Tier, có "break it" | "Dùng skill revo-review review nhánh feat/P00-T01-roadmap-profile" |
| `revo-handoff` | Viết prompt giao task (hoặc phần còn dở) cho agent khác | "Dùng skill revo-handoff viết prompt P00-T02 cho Codex" |
| `revo-spring-boot` | Sửa backend: module, API, migration, transaction | tự kích hoạt khi làm backend |

Cách làm gợi ý: một agent làm (`revo-task`), một agent **khác** review (`revo-review`) — hai model khác nhau bắt lỗi của nhau tốt hơn tự review.
