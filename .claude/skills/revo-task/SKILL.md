---
name: revo-task
description: Implement one Revo roadmap task end to end (P00-T01, P02-T06, ...). Use when asked to do, start, continue or finish a task by its ID. Finds the spec and prompt in docs/, checks dependencies, works in small commits, verifies, and writes the report required by CLAUDE.md §10.
---

# Revo task

Rules live in `CLAUDE.md` (mirrored to `AGENTS.md` / `GEMINI.md`). Read it first; it wins over this skill.

## 1. Load the task (do not read the big docs whole)

Given a task ID such as `P00-T01`:

1. Spec: in `docs/Revo_Implementation_Roadmap.md` find the heading `#### <ID> —` and read up to the next `####`. Also read the `## Phase N` table above it (Goal, Scope, Phase Gate).
2. Prompt + review checklist: in `docs/Revo_AI_Task_Prompts.md` find `### <ID> —` and read up to the next `### `. The fenced `text` block is the original task prompt; the block after it is the human review checklist (note the Tier).
3. Requirements: for each `FR-*`, `NFR-*`, `BR-*` the spec cites, read its line in `docs/Revo_Product_Requirements.md`.
4. Only then open the docs the prompt names (API_Contracts, Database_Design, Telegram/AI guides, ADR) and only the relevant sections.

Use search (`rg`/`grep -n`) to locate headings; these files are thousands of lines.

## 2. Preconditions — stop and ask if any fails

- Every task in "Depends on" is merged into `main` (check `git log main --oneline` for its ID, or ask the user).
- Current branch is `feat/<ID>-<slug>`, not `main`. If on `main`, propose the branch name and create it only if the user agrees.
- Working tree has no unrelated changes.
- Required inputs exist (files, secrets the user must supply, decisions such as pending CR/ADR). Never ask for real secrets; ask the user to put them in `.env`.
- Docs and code disagree → stop and ask (CLAUDE.md §1).

## 3. Plan before code

Write a short plan back to the user: steps (one commit each), files you will touch, tests that prove each AC, and assumptions. For Tier A tasks wait for the user's OK before coding. For Tier B/C continue unless something is unclear.

## 4. Implement

- Follow the task's numbered steps in order; one small commit per step: `feat(<module>): <ID> <what>` (use `docs`, `test`, `chore`, `spike` scopes as fitting).
- Tests first or together with code. Each AC has at least one test whose name reads as the AC. No tautology tests. Fixed `Clock` for time; latch/barrier for concurrency.
- Touch only files the task needs. Out-of-scope findings go into the report's "Đề xuất" section, not into code.
- No new dependency unless the task names it. Spring Boot 4 / Jackson 3 / React versions: check the resolved version (`backend/pom.xml`, `frontend/package.json`, the jar in `~/.m2`) and official docs; say "không chắc" instead of guessing.

### Phase 0 spikes

- Code lives in `spikes/<name>/` as a standalone project; it is throwaway and must not be imported by `backend/` or `frontend/`.
- A Java spike reuses `spring-boot-starter-parent` at the version in `backend/pom.xml` to get managed versions, and runs with `backend/mvnw(.cmd) -f spikes/<name>/pom.xml test`.
- Private source files (the learner's roadmap HTML, real session exports) are read by path argument, never copied into the repo or printed in full. Tests use small synthetic fixtures.
- If real data contradicts numbers in the docs, report the real numbers; never bend code to match the docs.

## 5. Verify (paste real output, never claim without running)

- Backend: from `backend/`, `./mvnw -q verify` (Windows: `.\mvnw.cmd -q verify`; needs Docker).
- Frontend: from `frontend/`, `npm run lint && npm test && npm run build`.
- Spike: its own test command plus a run on the real input if the AC requires it.
- `git diff --stat main...HEAD` contains only task files; `git diff main...HEAD -- backend/pom.xml frontend/package.json` shows no unexpected dependency.
- If a command cannot run (no Docker, no network, sandbox), say so and give the user the exact command to run.

## 6. Report (CLAUDE.md §10, in Vietnamese)

1. File đã đổi + lý do
2. Lệnh đã chạy + kết quả (tóm tắt output thật)
3. Giả định
4. Điều không chắc / rủi ro
5. Câu hỏi gợi ý cho người review (lấy từ "Sau khi AI triển khai, bạn phải hiểu" và red flags trong checklist)

Add an "Đề xuất" section for out-of-scope findings and a handoff note if the task is not finished:

```
Task: <ID>   Trạng thái: xong / dở
Đã làm: …  Chưa làm: …
Quyết định đã đặt (và vì sao): …
Rủi ro/không chắc: …
Lệnh verify + kết quả: …
```

Do not push, open a PR, or write `docs/learning-log.md` (that log is the user's own learning) unless asked. You may append a draft row for `docs/vibe-log.csv` in the report for the user to copy.
