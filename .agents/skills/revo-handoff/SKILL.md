---
name: revo-handoff
description: Write a self-contained prompt that hands a Revo task (or the rest of one) to another coding agent such as Codex, Gemini CLI, Claude Code or Cursor. Use when the user asks for a prompt, plan or brief for a task ID, or wants to switch agents mid-task.
---

# Revo handoff prompt

Goal: a prompt the user can paste into a fresh session of another agent and get the same quality of work. Write it in Vietnamese unless asked otherwise.

## 1. Gather

- Load the task as in the `revo-task` skill §1 (Roadmap spec, Task_Prompts block, cited FR/NFR/BR).
- Inspect the repo as it is now, not as the docs assume: what already exists (skeleton, migrations, modules), branch, uncommitted work, missing inputs.
- If handing off mid-task: `git log main..HEAD --oneline`, `git status`, what is done/left, decisions made.

## 2. Adapt to the target agent

| Agent | Reads automatically | Skills | Notes for the prompt |
|---|---|---|---|
| Codex | `AGENTS.md` | `.agents/skills/` | Sandbox may block network: say "xin quyền khi bị chặn mạng, không lách". |
| Gemini CLI | `GEMINI.md` | `.agents/skills/` (alias of `.gemini/skills/`) | Same network note if sandbox is on. |
| Claude Code | `CLAUDE.md` | `.claude/skills/` (synced copy) | — |
| Other (Cursor, chat UI) | none | none | Inline the key rules from `CLAUDE.md` instead of pointing to skills. |

If the target agent supports skills, the prompt can be short: "Dùng skill `revo-task` cho <ID>" plus only what the repo state or the user's decisions add. Otherwise inline the full brief below.

## 3. Prompt shape

```
Bối cảnh: repo Revo, đọc <file quy tắc> trước. Môi trường: <OS/shell>.
TASK <ID> — <tên> (Tier <X>)
Nhánh: feat/<ID>-<slug>. Chỉ được sửa: <đường dẫn>.
Input: <file/đường dẫn; private thì chỉ đọc, không commit>.
Mục tiêu: …
Các bước (mỗi bước 1 commit): …
Test phải viết: … (mỗi AC ≥ 1 test)
Kỳ vọng theo tài liệu: … — nếu thực tế khác, báo số thật, không sửa code cho khớp.
Ràng buộc: không thư viện mới; không skip test; không log nội dung nhạy cảm; không push; không chắc API thì nói rõ.
Hoàn thành khi: <lệnh> xanh + <điều kiện AC>.
Báo cáo cuối theo CLAUDE.md §10.
```

Fill decisions the docs leave open (build layout, where fixtures live, how private inputs are passed) explicitly in the prompt and tell the user which ones you chose. Keep placeholders such as `<ĐƯỜNG_DẪN_FILE>` for values only the user knows, and point them out.

Return the prompt in one fenced `text` block, followed by the human review steps from the task's "Review của bạn" block.
