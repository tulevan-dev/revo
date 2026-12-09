---
name: revo-review
description: Review a Revo task branch or PR against its roadmap spec, Tier checklist and CLAUDE.md rules, including "break it" checks for false-green tests. Use when asked to review, check or verify a task (by ID, branch or PR) before merge, especially work written by another agent.
---

# Revo review

Read `CLAUDE.md` first. You are the reviewer, not the author: do not fix code unless the user asks; report findings.

## 1. Scope the review

- Task ID from the branch name `feat/<ID>-<slug>` or ask.
- Load the spec and the "Review của bạn" checklist exactly as in the `revo-task` skill §1 (Roadmap `#### <ID>`, Task_Prompts `### <ID>`).
- Diff: `git diff --stat main...HEAD`, then the full diff. Note the Tier (A/B/C).
- Raise one Tier if: the author said "không chắc", first test run failed, or the diff is > 400 lines.

## 2. Check by Tier (docs/Revo_Vibe_Coding_Playbook.md §4)

- **C** (UI, docs, config, dogfood): run it, skim the diff, empty/error/loading states, no debug strings or `console.log`.
- **B** (business logic, API, scheduler, metric): read tests first, map every AC to a named test, try one boundary value.
- **A** (auth/crypto, transactions, idempotency, concurrency, job locks, untrusted parsing, deletion, secrets, deploy/backup, rate limits, prompt generation): read every line, redraw the flow, do the break-it checks below, add your own test vectors (normal, boundary, malicious).

## 3. Always check

1. **Scope:** only files the task needs; anything else listed for `git restore`.
2. **Dependencies:** `git diff main...HEAD -- backend/pom.xml frontend/package.json` and any spike `pom.xml`/`package.json`. New library not named by the task = blocker.
3. **Phantom APIs:** Spring Boot 4 / Jackson 3 annotations, packages or methods you cannot confirm in the resolved jar or official docs for that version = blocker until sourced.
4. **Architecture:** cross-module calls only via `com.revo.<module>.api`; no entity returned from controllers; ArchUnit green.
5. **Data:** new Flyway migration only (no edits to existing ones), UUID ids, `timestamptz`, `user_id` + FK + index, idempotency backed by a UNIQUE constraint, injected `Clock`.
6. **Security:** `user_id` from session only; other user's resource → 404 with an IDOR test for every `{id}` endpoint; initData HMAC + `auth_date`, constant-time compare; webhook secret header; no secrets, tokens, initData or full learning content in logs or commits; untrusted text rendered as text.
7. **Business rules (CLAUDE.md §6b):** provenance present; text answers that differ from the model answer are UNSURE, not wrong; schedule never auto-shifts; no exactly-once claim for Telegram; no pronunciation/fluency scoring.
8. **Tests are real:** names read as ACs; asserts check observable results; no tautologies; no skipped/weakened tests.

## 4. Break it (Tier A always, Tier B for the core rule)

Temporarily break one condition (drop `user_id` from a query, skip the hash check, remove `@Version`, remove a UNIQUE constraint, feed a non-contiguous day) → run the tests → they must go red. Revert with `git restore` (or `git stash`) afterwards and confirm the tree is clean. A test that stays green is a finding.

## 5. Run

Run the commands from `CLAUDE.md` §3 that the change touches and paste the real results. If you cannot run them, say which and why.

## 6. Verdict (in Vietnamese)

```
Task: <ID>  Tier: <A/B/C> (nâng bậc? vì sao)
Kết luận: ✅ merge | 🔁 yêu cầu sửa | ⛔ bỏ nhánh, làm lại với prompt chặt hơn
Blocker: … (file:dòng, vì sao, cách tái hiện)
Nên sửa: …
Nhỏ/nit: …
AC ↔ test: <AC> → <tên test> (✔/✘)
Break-it: <điều kiện phá> → <đỏ/xanh>
Lệnh đã chạy + kết quả: …
Câu hỏi để người học tự trả lời (không nhìn code): …
```

If the same task failed review twice, recommend ⛔ (drop the branch, tighten the prompt) instead of more patches.
