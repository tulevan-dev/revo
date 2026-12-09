# Revo — Database Design

> PostgreSQL. Quy ước: khóa chính `uuid` (sinh ở ứng dụng, UUIDv7 nếu thư viện hỗ trợ; nếu không dùng `gen_random_uuid()`), thời gian `timestamptz` lưu UTC, mọi bảng nghiệp vụ có `user_id NOT NULL` + FK + index bắt đầu bằng `user_id` (BR-02). Schema chỉ đổi bằng Flyway; `spring.jpa.hibernate.ddl-auto=validate`.

## 1. ERD (Mermaid)
```mermaid
erDiagram
  users ||--|| user_preferences : has
  users ||--o{ auth_sessions : opens
  users ||--o{ invites : creates
  users ||--o{ learning_plans : owns
  learning_plans ||--o{ plan_days : contains
  plan_days ||--o| lesson_progress : tracks
  plan_days ||--o{ generated_prompts : generates
  users ||--o{ session_imports : submits
  session_imports ||--o| study_sessions : confirms_into
  study_sessions ||--o{ knowledge_occurrences : records
  knowledge_items ||--o{ knowledge_occurrences : appears_in
  knowledge_items ||--o{ knowledge_examples : has
  study_sessions ||--o{ learner_mistakes : contains
  mistake_categories ||--o{ learner_mistakes : classifies
  knowledge_items ||--o{ exercises : seeds
  learner_mistakes ||--o{ exercises : seeds
  knowledge_items ||--o{ review_cards : scheduled_by
  review_cards ||--o{ review_attempts : reviewed_in
  review_sessions ||--o{ review_attempts : groups
  users ||--o{ notification_jobs : receives
  users ||--o{ telegram_updates : sends
```

## 2. Migration plan (Flyway)
| Version | Task | Nội dung |
|---|---|---|
| V1 | P01-T03 | users, user_preferences, auth_sessions, invites, audit_log |
| V2 | P01-T09 | telegram_updates |
| V3 | P02-T02 | session_imports, study_sessions, knowledge_items, knowledge_examples, knowledge_occurrences, mistake_categories (+seed), learner_mistakes, `pg_trgm` |
| V4 | P03-T01 | exercises |
| V5 | P03-T02 | review_cards, review_sessions, review_attempts |
| V6 | P04-T01 | notification_jobs, mở rộng user_preferences |
| V7 | P05-T01 | learning_plans, plan_days, lesson_progress, generated_prompts |
| V8+ | P06/P07 | chỉnh index theo EXPLAIN; bảng MCP/API token (Post-MVP) |

Quy tắc: không sửa migration đã áp dụng; sửa bằng migration mới. Migration phá vỡ (drop/rename) phải theo kiểu expand → migrate → contract qua 2 release.

## 3. DDL tham chiếu

### V1 — Identity
```sql
CREATE TABLE users (
  id uuid PRIMARY KEY,
  telegram_user_id bigint NOT NULL UNIQUE,
  display_name text NOT NULL,
  username text,
  language_code text,
  role text NOT NULL DEFAULT 'MEMBER' CHECK (role IN ('OWNER','MEMBER')),
  status text NOT NULL DEFAULT 'ACTIVE' CHECK (status IN ('ACTIVE','BLOCKED_BOT','DELETED')),
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now()
);
CREATE TABLE user_preferences (
  user_id uuid PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE,
  timezone text NOT NULL DEFAULT 'Asia/Ho_Chi_Minh',
  new_cards_per_day int NOT NULL DEFAULT 5 CHECK (new_cards_per_day BETWEEN 0 AND 30),
  session_size int NOT NULL DEFAULT 10 CHECK (session_size BETWEEN 3 AND 30),
  updated_at timestamptz NOT NULL DEFAULT now()
);
CREATE TABLE auth_sessions (
  id uuid PRIMARY KEY,
  user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  token_hash bytea NOT NULL UNIQUE,            -- SHA-256 của token ngẫu nhiên 256-bit
  created_at timestamptz NOT NULL DEFAULT now(),
  last_seen_at timestamptz NOT NULL DEFAULT now(),
  expires_at timestamptz NOT NULL,             -- sliding 8h
  absolute_expires_at timestamptz NOT NULL,    -- 24h
  revoked_at timestamptz
);
CREATE INDEX ix_auth_sessions_user ON auth_sessions(user_id);
CREATE TABLE invites (
  id uuid PRIMARY KEY,
  code_hash bytea NOT NULL UNIQUE,
  created_by uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  expires_at timestamptz NOT NULL,
  used_by uuid REFERENCES users(id) ON DELETE SET NULL,
  used_at timestamptz
);
CREATE TABLE audit_log (
  id bigserial PRIMARY KEY,
  user_hash bytea,                              -- không lưu PII thô
  action text NOT NULL,
  detail jsonb,
  at timestamptz NOT NULL DEFAULT now()
);
```
Consume invite nguyên tử: `UPDATE invites SET used_by=?, used_at=now() WHERE code_hash=? AND used_at IS NULL AND expires_at>now()` → số dòng cập nhật = 1 mới tạo user.

### V2 — Telegram updates (idempotent consumer)
```sql
CREATE TABLE telegram_updates (
  update_id bigint PRIMARY KEY,
  received_at timestamptz NOT NULL DEFAULT now(),
  status text NOT NULL DEFAULT 'RECEIVED' CHECK (status IN ('RECEIVED','PROCESSED','FAILED'))
);
-- dọn bản ghi cũ hơn 30 ngày bằng job
```

### V3 — Capture & Knowledge
```sql
CREATE TABLE session_imports (
  id uuid PRIMARY KEY,
  user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  payload_sha256 bytea NOT NULL,
  schema_version text NOT NULL,
  raw_payload jsonb NOT NULL,
  edited_payload jsonb,
  status text NOT NULL CHECK (status IN ('VALIDATED','REJECTED','CONFIRMED','DISCARDED')),
  errors jsonb,
  prompt_id uuid,                                -- liên kết generated_prompts (P05)
  replaces_session_id uuid,
  created_at timestamptz NOT NULL DEFAULT now(),
  confirmed_at timestamptz,
  UNIQUE (user_id, payload_sha256)               -- chốt chặn idempotency (BR-05)
);
CREATE TABLE study_sessions (
  id uuid PRIMARY KEY,
  user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  import_id uuid NOT NULL REFERENCES session_imports(id),
  plan_day_no int,
  platform text NOT NULL CHECK (platform IN ('chatgpt','claude','gemini','other')),
  session_date date NOT NULL,
  duration_min int CHECK (duration_min BETWEEN 1 AND 240),
  summary text CHECK (char_length(summary) <= 1500),
  success_criteria_met text CHECK (success_criteria_met IN ('yes','partial','no','unknown')),
  created_at timestamptz NOT NULL DEFAULT now()
);
CREATE INDEX ix_sessions_user_date ON study_sessions(user_id, session_date DESC);

CREATE TABLE knowledge_items (
  id uuid PRIMARY KEY,
  user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  kind text NOT NULL CHECK (kind IN ('EXPRESSION','PATTERN')),
  text text NOT NULL,
  normalized_key text NOT NULL,
  sense_key text NOT NULL DEFAULT 'default',
  meaning_vi text,
  native_version text,
  usage_note text,
  status text NOT NULL DEFAULT 'ACTIVE' CHECK (status IN ('ACTIVE','ARCHIVED')),
  needs_review boolean NOT NULL DEFAULT false,
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now(),
  UNIQUE (user_id, kind, normalized_key, sense_key)
);
CREATE INDEX ix_ki_trgm ON knowledge_items USING gin (text gin_trgm_ops);
CREATE INDEX ix_ki_user_status ON knowledge_items(user_id, status);

CREATE TABLE knowledge_examples (
  id uuid PRIMARY KEY,
  user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  item_id uuid NOT NULL REFERENCES knowledge_items(id) ON DELETE CASCADE,
  session_id uuid REFERENCES study_sessions(id) ON DELETE CASCADE,
  text text NOT NULL,
  provenance text NOT NULL CHECK (provenance IN ('LEARNER_UTTERANCE','NATIVE_VERSION','AI_EXAMPLE'))
);
CREATE TABLE knowledge_occurrences (       -- lịch sử xuất hiện (append-only)
  id uuid PRIMARY KEY,
  user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  item_id uuid NOT NULL REFERENCES knowledge_items(id) ON DELETE CASCADE,
  session_id uuid NOT NULL REFERENCES study_sessions(id) ON DELETE CASCADE,
  role text NOT NULL CHECK (role IN ('TAUGHT','PRACTICED','USED_SPONTANEOUSLY')),
  context text,
  occurred_at timestamptz NOT NULL DEFAULT now(),
  UNIQUE (item_id, session_id, role)
);
CREATE TABLE mistake_categories (
  id smallint PRIMARY KEY, code text NOT NULL UNIQUE, label_vi text NOT NULL
);
-- seed: tense, article, preposition, word_choice, word_order, subject_verb_agreement,
--       collocation, plural_countable, pronoun, other
CREATE TABLE learner_mistakes (
  id uuid PRIMARY KEY,
  user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  session_id uuid NOT NULL REFERENCES study_sessions(id) ON DELETE CASCADE,
  category_id smallint NOT NULL REFERENCES mistake_categories(id),
  original_text text NOT NULL,                  -- provenance cố định: LEARNER_MISTAKE
  corrected_text text NOT NULL,
  native_version text,
  explanation_vi text,
  linked_item_id uuid REFERENCES knowledge_items(id) ON DELETE SET NULL
);
CREATE INDEX ix_mistakes_user_cat ON learner_mistakes(user_id, category_id);
```
Không có cột transcript/audio (BR-09).

### V4 — Exercises
```sql
CREATE TABLE exercises (
  id uuid PRIMARY KEY,
  user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  type text NOT NULL CHECK (type IN ('FLASHCARD_EN_VI','CORRECT_MISTAKE','APPLY_PATTERN')),
  item_id uuid REFERENCES knowledge_items(id) ON DELETE CASCADE,
  mistake_id uuid REFERENCES learner_mistakes(id) ON DELETE CASCADE,
  answer_mode text NOT NULL CHECK (answer_mode IN ('CHOICE','TEXT')),
  prompt_text text NOT NULL,
  choices jsonb,
  accepted_answers jsonb,
  reference_answer text,
  origin text NOT NULL CHECK (origin IN ('AI_PRE_GENERATED','TEMPLATE')),
  source_session_id uuid REFERENCES study_sessions(id) ON DELETE SET NULL,
  CHECK (item_id IS NOT NULL OR mistake_id IS NOT NULL)
);
```

### V5 — Spaced Repetition
```sql
CREATE TABLE review_cards (
  id uuid PRIMARY KEY,
  user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  item_id uuid NOT NULL REFERENCES knowledge_items(id) ON DELETE CASCADE,
  track text NOT NULL CHECK (track IN ('RECOGNITION','PRODUCTION')),
  state text NOT NULL DEFAULT 'NEW' CHECK (state IN ('NEW','LEARNING','REVIEW','SUSPENDED')),
  due_at timestamptz NOT NULL,
  interval_days int NOT NULL DEFAULT 0 CHECK (interval_days BETWEEN 0 AND 180),
  ease_factor numeric(3,2) NOT NULL DEFAULT 2.50 CHECK (ease_factor >= 1.30),
  reps int NOT NULL DEFAULT 0,
  lapses int NOT NULL DEFAULT 0,
  last_reviewed_at timestamptz,
  version bigint NOT NULL DEFAULT 0,             -- optimistic lock
  UNIQUE (user_id, item_id, track)               -- BR-11
);
CREATE INDEX ix_cards_due ON review_cards(user_id, due_at) WHERE state <> 'SUSPENDED';
CREATE TABLE review_sessions (
  id uuid PRIMARY KEY,
  user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  source text NOT NULL CHECK (source IN ('MINI_APP','BOT_QUICK')),
  time_budget_min int, planned_size int NOT NULL,
  started_at timestamptz NOT NULL DEFAULT now(), ended_at timestamptz
);
CREATE TABLE review_attempts (
  id uuid PRIMARY KEY,
  user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  session_id uuid NOT NULL REFERENCES review_sessions(id) ON DELETE CASCADE,
  card_id uuid NOT NULL REFERENCES review_cards(id) ON DELETE CASCADE,
  exercise_id uuid REFERENCES exercises(id) ON DELETE SET NULL,
  client_attempt_id uuid NOT NULL,
  answer_mode text, answer_text text, selected_choice text,
  auto_result text CHECK (auto_result IN ('CORRECT','INCORRECT','UNSURE')),
  rating text NOT NULL CHECK (rating IN ('AGAIN','HARD','GOOD','EASY')),
  hint_used boolean NOT NULL DEFAULT false,
  response_ms int,
  interval_before int NOT NULL, interval_after int NOT NULL, ease_before numeric(3,2), ease_after numeric(3,2),
  answered_at timestamptz NOT NULL DEFAULT now(),
  UNIQUE (user_id, client_attempt_id)            -- BR-13
);
CREATE INDEX ix_attempts_user_time ON review_attempts(user_id, answered_at DESC);
```
`interval_*` và `ease_*` được lưu để có thể **tối ưu FSRS offline** sau này mà không mất dữ liệu.

### V6 — Notification jobs
```sql
CREATE TABLE notification_jobs (
  id uuid PRIMARY KEY,
  user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  type text NOT NULL CHECK (type IN ('LESSON_REMINDER','REVIEW_REMINDER','IMPORT_REMINDER','QUICK_EXERCISE','ADMIN_ALERT')),
  dedupe_key text NOT NULL UNIQUE,               -- vd: u:<id>:REVIEW:2026-12-08
  payload jsonb NOT NULL DEFAULT '{}',
  status text NOT NULL DEFAULT 'PENDING' CHECK (status IN ('PENDING','CLAIMED','SENT','FAILED','CANCELLED','DEAD')),
  scheduled_at timestamptz NOT NULL,
  next_attempt_at timestamptz NOT NULL,
  attempts int NOT NULL DEFAULT 0,
  locked_by text, locked_at timestamptz,
  last_error text, telegram_message_id bigint,
  created_at timestamptz NOT NULL DEFAULT now(), sent_at timestamptz
);
CREATE INDEX ix_jobs_ready ON notification_jobs(next_attempt_at) WHERE status IN ('PENDING','FAILED');
ALTER TABLE user_preferences
  ADD COLUMN lesson_time time, ADD COLUMN review_times time[],
  ADD COLUMN quiet_start time, ADD COLUMN quiet_end time,
  ADD COLUMN max_notifications_per_day int NOT NULL DEFAULT 3,
  ADD COLUMN snoozed_until timestamptz;
```
Claim: 
```sql
UPDATE notification_jobs j SET status='CLAIMED', locked_by=:node, locked_at=now(), attempts=attempts+1
WHERE j.id IN (SELECT id FROM notification_jobs
               WHERE status IN ('PENDING','FAILED') AND next_attempt_at <= now()
               ORDER BY next_attempt_at FOR UPDATE SKIP LOCKED LIMIT :n)
RETURNING j.*;
```
Recovery: `UPDATE ... SET status='PENDING' WHERE status='CLAIMED' AND locked_at < now() - interval '2 minutes'`.

### V7 — Learning plan
```sql
CREATE TABLE learning_plans (
  id uuid PRIMARY KEY,
  user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  name text NOT NULL, source_format text NOT NULL,      -- 'econ-prompts-v1'
  source_sha256 bytea NOT NULL, start_date date NOT NULL, end_date date NOT NULL,
  status text NOT NULL CHECK (status IN ('ACTIVE','ARCHIVED')),
  UNIQUE (user_id, source_sha256)
);
CREATE UNIQUE INDEX ux_one_active_plan ON learning_plans(user_id) WHERE status='ACTIVE';
CREATE TABLE plan_days (
  id uuid PRIMARY KEY,
  user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  plan_id uuid NOT NULL REFERENCES learning_plans(id) ON DELETE CASCADE,
  day_no int NOT NULL, scheduled_date date NOT NULL,
  phase_label text NOT NULL, kind text NOT NULL CHECK (kind IN ('lesson','review')),
  title text NOT NULL, raw_prompt text NOT NULL, parsed jsonb,
  UNIQUE (plan_id, day_no)
);
CREATE TABLE lesson_progress (
  user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  plan_day_id uuid NOT NULL REFERENCES plan_days(id) ON DELETE CASCADE,
  status text NOT NULL CHECK (status IN ('NOT_STARTED','PROMPT_COPIED','IMPORTED','SKIPPED','MAKEUP')),
  makeup_date date, updated_at timestamptz NOT NULL DEFAULT now(),
  PRIMARY KEY (user_id, plan_day_id)
);
CREATE TABLE generated_prompts (
  id uuid PRIMARY KEY,
  user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  plan_day_id uuid NOT NULL REFERENCES plan_days(id) ON DELETE CASCADE,
  prompt_token text NOT NULL UNIQUE,                    -- gắn user + ngày (BR-27)
  template_version text NOT NULL,
  context_snapshot jsonb NOT NULL, prompt_sha256 bytea NOT NULL,
  created_at timestamptz NOT NULL DEFAULT now(), copied_at timestamptz
);
```
Giá trị lấy từ file thật: 182 ngày, 155 `lesson` + 27 `review`, 2026-11-16 → 2027-05-16.

## 4. Cardinality & ownership
| Quan hệ | Cardinality | Ghi chú |
|---|---|---|
| user → learning_plan | 1 : N (1 ACTIVE) | partial unique index |
| study_session ← session_import | 1 : 1 | import CONFIRMED sinh đúng 1 session |
| knowledge_item ↔ session | N : M qua knowledge_occurrences | giữ lịch sử khi merge |
| knowledge_item → review_card | 1 : 2 | RECOGNITION + PRODUCTION |
| review_card → attempt | 1 : N | log bất biến |

**Data ownership theo module:** identity(users, prefs, sessions, invites), plan(plan_*, lesson_progress, generated_prompts), capture(session_imports, study_sessions), knowledge(knowledge_*, learner_mistakes, mistake_categories), exercise(exercises), review(review_*), assistant(notification_jobs), telegram(telegram_updates). Module khác **không** truy vấn trực tiếp bảng không thuộc mình; đi qua `api` facade (NFR-MNT-01).

## 5. Transactions
| Use case | Ranh giới transaction | Cơ chế |
|---|---|---|
| Confirm import | 1 transaction: session + items + occurrences + mistakes + exercises + status | advisory lock theo user + `SELECT FOR UPDATE` import; event sau commit |
| Submit attempt | 1 transaction: insert attempt + update card | UNIQUE client_attempt_id + @Version |
| Claim job | 1 câu lệnh UPDATE…RETURNING | SKIP LOCKED |
| Consume invite | 1 transaction | UPDATE có điều kiện |
| Delete account | 1 transaction theo thứ tự FK | kiểm tra bằng quét information_schema |

## 6. Index checklist
`ix_cards_due` (queue), `ix_ki_trgm` (tìm kiếm), `ix_attempts_user_time` (metrics), `ix_jobs_ready` (poller), `ix_sessions_user_date` (history), UNIQUE cho mọi khóa idempotency. Đo bằng `EXPLAIN ANALYZE` ở P06-T08 trước khi thêm index mới.

## 7. Backup & retention
`pg_dump` hằng ngày, giữ 14 bản + 8 bản hằng tuần, mã hóa, lưu ngoài VPS; restore drill #1 (P01-T12) và #2 (P06-T06). `telegram_updates` dọn >30 ngày; `notification_jobs` SENT/CANCELLED >90 ngày; `session_imports.raw_payload` có thể xóa sau 90 ngày nếu session đã CONFIRMED (Assumption, nhằm giảm dữ liệu lưu giữ).
