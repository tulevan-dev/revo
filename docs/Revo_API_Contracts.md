# Revo — API Contracts

Gồm: (1) REST API; (2) quy ước lỗi/idempotency; (3) **AI Import Contract `revo.session` v1** (JSON Schema + ví dụ); (4) Telegram contracts (webhook, callback_data, deep link); (5) quy tắc phiên bản hóa.

## 1. Quy ước chung
- Base path `/api/v1`; JSON UTF-8; thời gian ISO-8601 UTC; id là UUID.
- Xác thực: `Authorization: Bearer <accessToken>` (BR-26). Chỉ `/auth/telegram` và `/telegram/webhook` không cần Bearer.
- `user_id` **không bao giờ** xuất hiện trong request; lấy từ session (BR-02). Resource của user khác trả **404**.
- Lỗi theo **RFC 9457 Problem Details** + trường `code`, `correlationId`, `errors[]` (khi validation).
- Idempotency: `POST /imports` (theo payload_sha256), `POST .../attempts` (`clientAttemptId` trong body), `POST .../confirm` (theo trạng thái import). Header `Idempotency-Key` dành cho các POST tạo tài nguyên khác (tùy chọn).
- Phân trang keyset: `?limit=50&cursor=<opaque>` → `{items, nextCursor}`.
- Giới hạn: body ≤ 200 KB (import), ≤ 2 MB (plan upload); rate limit theo user/IP (P06-T02).

```json
{
  "type": "https://revo.app/problems/validation",
  "title": "Payload không hợp lệ",
  "status": 422,
  "code": "IMPORT_SCHEMA_INVALID",
  "correlationId": "5b0c…",
  "errors": [{"pointer": "/items/2/provenance", "code": "REQUIRED", "message": "Thiếu provenance"}]
}
```

### Mã lỗi
| code | HTTP | Ý nghĩa |
|---|---|---|
| AUTH_INVALID_INITDATA | 401 | initData sai chữ ký/định dạng |
| AUTH_INITDATA_EXPIRED | 401 | `auth_date` quá hạn |
| AUTH_TOKEN_INVALID / AUTH_TOKEN_EXPIRED | 401 | Bearer sai/hết hạn/đã revoke |
| AUTH_NOT_INVITED | 403 | chưa có invite |
| RESOURCE_NOT_FOUND | 404 | không tồn tại **hoặc** không thuộc user |
| IMPORT_PAYLOAD_TOO_LARGE | 413 | >200 KB |
| IMPORT_NOT_JSON | 422 | không parse được |
| IMPORT_SCHEMA_INVALID | 422 | sai schema (kèm pointer) |
| IMPORT_PROMPT_TOKEN_MISMATCH | 422 | token thuộc user/ngày khác |
| IMPORT_STATE_CONFLICT | 409 | confirm khi trạng thái không hợp lệ |
| REVIEW_ATTEMPT_CONFLICT | 409 | card đã bị cập nhật ở thiết bị khác (client nên tải lại) |
| PLAN_FILE_INVALID | 422 | file lộ trình sai định dạng |
| RATE_LIMITED | 429 | kèm `Retry-After` |
| INTERNAL | 500 | lỗi không dự kiến (không lộ chi tiết) |

## 2. Endpoint Catalog
| Nhóm | Method & Path | Mô tả | Req |
|---|---|---|---|
| Auth | POST `/auth/telegram` | Body `{initData}` → `{accessToken, expiresAt, user}` | FR-ID-01/02 |
| Auth | POST `/auth/logout` | Revoke session hiện tại | FR-ID-02 |
| Me | GET `/me` · GET/PATCH `/me/preferences` · GET `/me/export` · DELETE `/me` | Hồ sơ, cài đặt, export, xóa | FR-ID-03/06/07 |
| Admin | POST `/admin/invites` · GET `/admin/jobs/summary` | Chỉ OWNER | FR-ID-05 |
| Plan | POST `/plans/imports` (multipart) · POST `/plans/imports/{id}/confirm` | Nạp lộ trình | FR-PLAN-01 |
| Plan | GET `/plan/today` · GET `/plan/days?from&to` · GET `/plan/days/{n}` | Xem lộ trình | FR-PLAN-02 |
| Plan | POST `/plan/days/{n}/status` | `{status: SKIPPED\|MAKEUP}` | FR-PLAN-03 |
| Plan | POST `/plan/days/{n}/prompt` · POST `/plan/days/{n}/prompt/copied` | Sinh prompt; ghi đã copy | FR-PLAN-04/05/06 |
| Import | POST `/imports` | Dán JSON → `{importId,status,errors[]}` | FR-IMP-02 |
| Import | GET `/imports/{id}` (preview) · PUT `/imports/{id}/items` · POST `/imports/{id}/confirm` · DELETE `/imports/{id}` | Preview/sửa/xác nhận/hủy | FR-IMP-03/04 |
| Session | GET `/sessions` · GET `/sessions/{id}` · DELETE `/sessions/{id}` · POST `/sessions/{id}/reimport` | Lịch sử, xóa, import lại | FR-IMP-05, FR-KB-03 |
| Knowledge | GET `/knowledge?q&kind&status&categoryId&cursor` · GET `/knowledge/{id}` · PATCH `/knowledge/{id}` · POST `/knowledge/{id}/merge` · POST `/knowledge/{id}/split` | Thư viện | FR-KB-* |
| Knowledge | GET `/mistakes` · GET `/weaknesses` | Lỗi & nhóm lỗi | FR-KB-04/05 |
| Review | GET `/review/queue?budget=3\|5\|10` | Dựng queue (không ghi) | FR-SRS-03 |
| Review | POST `/review/sessions` · POST `/review/sessions/{id}/attempts` · POST `/review/sessions/{id}/finish` | Phiên ôn | FR-SRS-02, FR-EX-04 |
| Review | POST `/review/cards/{id}/skip` · `/suspend` · `/resume` | Backlog | FR-SRS-04 |
| Progress | GET `/progress/overview` · GET `/progress/metrics?window=14d` | Metric kèm công thức | FR-FB-* |
| Schema | GET `/schemas/session/v1` | Trả JSON Schema | FR-IMP-01 |
| Telegram | POST `/telegram/webhook` | Header `X-Telegram-Bot-Api-Secret-Token` | NFR-SEC-02 |
| Ops | GET `/actuator/health` (public, tối giản) | Health | NFR-OBS-01 |

### Ví dụ chính
`POST /auth/telegram` → 200
```json
{"accessToken":"rvs_…","expiresAt":"2026-12-06T04:00:00Z","user":{"id":"…","displayName":"Minh","timezone":"Asia/Ho_Chi_Minh"}}
```
`POST /imports` (text/plain hoặc `{"payload":"…"}`) → 201 hoặc 200 nếu trùng hash
```json
{"importId":"…","status":"VALIDATED","errors":[],"duplicateOf":null}
```
`GET /imports/{id}` (preview)
```json
{"summary":{"items":6,"mistakes":3,"exercises":8},
 "items":[{"index":0,"text":"One reason is...","action":"MERGE","existingId":"…","warnings":[]},
          {"index":3,"text":"I'd like to...","action":"POSSIBLE_DIFFERENT_SENSE","existingId":"…","warnings":["Nghĩa khác bản đã lưu"]}]}
```
`POST /review/sessions/{id}/attempts`
```json
// request
{"clientAttemptId":"0a6f…","cardId":"…","exerciseId":"…","answerMode":"TEXT","answerText":"I'd like to learn…","hintUsed":false,"responseMs":8200,"rating":null}
// response — UNSURE: chưa có rating, client hỏi người dùng
{"autoResult":"UNSURE","reference":"I'd like to learn more about…","accepted":["I would like to …"],"needsSelfRating":true}
// gửi lại với rating
{"clientAttemptId":"0a6f…","rating":"GOOD"} → {"nextDueAt":"2026-12-09T02:00:00Z","intervalDays":3,"cardVersion":4}
```
Lưu ý: attempt gồm 2 bước khi `UNSURE`; cùng `clientAttemptId` được dùng cho cả hai và chỉ ghi nhận **một** lần cập nhật thẻ khi có rating.

## 3. AI Import Contract — `revo.session` v1
### 3.1 Nguyên tắc
- Một khối JSON duy nhất; không có transcript/audio; mỗi phần tử có `provenance` trung thực.
- Revo chấp nhận payload được bọc trong ```json … ``` (tự tách), nhưng **không** chấp nhận văn bản lẫn ngoài JSON.
- `additionalProperties:false` ở mọi object để bắt lỗi sớm.
- Thêm field tùy chọn = minor (1.1, 1.2…); đổi/bỏ field bắt buộc = major (2.0).

### 3.2 Ví dụ hợp lệ (Day 20, rút gọn)
```json
{
  "schema": "revo.session",
  "schema_version": "1.0",
  "prompt_token": "rvp_9fK2xQmA",
  "session": {
    "platform": "chatgpt",
    "lesson": {"day_no": 20, "title": "Describing steps in your study process"},
    "session_date": "2026-12-05",
    "duration_min": 28,
    "summary": "Mô tả 3 bước học: lên kế hoạch, luyện nói, ôn lại. Hay quên giới từ sau 'focus'. Đạt tiêu chí nói ≥45 giây.",
    "success_criteria_met": "partial"
  },
  "items": [
    {"kind": "expression", "text": "One reason is...", "meaning_vi": "Một lý do là...",
     "native_version": null, "usage_note": "Mở đầu khi nêu lý do.",
     "role": "practiced",
     "examples": [
       {"text": "One reason is that I want to work with international teams.", "provenance": "LEARNER_UTTERANCE"},
       {"text": "One reason is the lack of clear requirements.", "provenance": "AI_EXAMPLE"}]}
  ],
  "mistakes": [
    {"original": "I focus on improve my speaking.", "corrected": "I focus on improving my speaking.",
     "native_version": "I'm focusing on improving my speaking.", "category": "word_choice",
     "explanation_vi": "Sau 'focus on' dùng V-ing."}
  ],
  "weaknesses": [{"category": "preposition", "note": "Nhầm giới từ sau động từ 2 buổi liên tiếp."}],
  "exercises": [
    {"type": "correct_mistake", "ref": {"mistake_index": 0}, "answer_mode": "text",
     "prompt": "Sửa câu: I focus on improve my speaking.",
     "accepted_answers": ["I focus on improving my speaking.", "I'm focusing on improving my speaking."],
     "reference_answer": "I focus on improving my speaking."},
    {"type": "flashcard_en_vi", "ref": {"item_index": 0}, "answer_mode": "choice",
     "prompt": "One reason is...",
     "choices": ["Một lý do là...", "Ví dụ như...", "Còn bạn thì sao?"], "reference_answer": "Một lý do là..."}
  ],
  "reuse_observations": [{"item_text": "For example,...", "evidence": "Người học tự dùng 'For example,' khi giải thích bước 2."}]
}
```
### 3.3 JSON Schema (draft 2020-12, rút gọn nhưng đầy đủ ràng buộc chính)
```json
{
  "$schema": "https://json-schema.org/draft/2020-12/schema",
  "$id": "https://revo.app/schemas/session.v1.json",
  "type": "object",
  "required": ["schema", "schema_version", "session", "items"],
  "additionalProperties": false,
  "properties": {
    "schema": {"const": "revo.session"},
    "schema_version": {"type": "string", "pattern": "^1\\.[0-9]+$"},
    "prompt_token": {"type": "string", "pattern": "^rvp_[A-Za-z0-9]{8,32}$"},
    "session": {
      "type": "object", "additionalProperties": false,
      "required": ["platform", "session_date", "summary"],
      "properties": {
        "platform": {"enum": ["chatgpt", "claude", "gemini", "other"]},
        "lesson": {"type": "object", "additionalProperties": false,
                   "properties": {"day_no": {"type": "integer", "minimum": 1}, "title": {"type": "string", "maxLength": 200}}},
        "session_date": {"type": "string", "format": "date"},
        "duration_min": {"type": "integer", "minimum": 1, "maximum": 240},
        "summary": {"type": "string", "maxLength": 1500},
        "success_criteria_met": {"enum": ["yes", "partial", "no", "unknown"]}
      }
    },
    "items": {"type": "array", "maxItems": 40, "items": {"$ref": "#/$defs/item"}},
    "mistakes": {"type": "array", "maxItems": 20, "items": {"$ref": "#/$defs/mistake"}},
    "weaknesses": {"type": "array", "maxItems": 10, "items": {"$ref": "#/$defs/weakness"}},
    "exercises": {"type": "array", "maxItems": 40, "items": {"$ref": "#/$defs/exercise"}},
    "reuse_observations": {"type": "array", "maxItems": 20, "items": {"$ref": "#/$defs/reuse"}}
  },
  "$defs": {
    "provenance": {"enum": ["LEARNER_UTTERANCE", "NATIVE_VERSION", "AI_EXAMPLE"]},
    "example": {"type": "object", "additionalProperties": false, "required": ["text", "provenance"],
                "properties": {"text": {"type": "string", "maxLength": 300}, "provenance": {"$ref": "#/$defs/provenance"}}},
    "item": {"type": "object", "additionalProperties": false, "required": ["kind", "text"],
      "properties": {
        "kind": {"enum": ["expression", "pattern"]},
        "text": {"type": "string", "minLength": 2, "maxLength": 200},
        "meaning_vi": {"type": ["string", "null"], "maxLength": 300},
        "native_version": {"type": ["string", "null"], "maxLength": 300},
        "usage_note": {"type": ["string", "null"], "maxLength": 300},
        "role": {"enum": ["taught", "practiced", "used_spontaneously"]},
        "examples": {"type": "array", "maxItems": 5, "items": {"$ref": "#/$defs/example"}}}},
    "mistake": {"type": "object", "additionalProperties": false, "required": ["original", "corrected", "category"],
      "properties": {
        "original": {"type": "string", "maxLength": 300}, "corrected": {"type": "string", "maxLength": 300},
        "native_version": {"type": ["string", "null"], "maxLength": 300},
        "category": {"enum": ["tense", "article", "preposition", "word_choice", "word_order", "subject_verb_agreement", "collocation", "plural_countable", "pronoun", "other"]},
        "explanation_vi": {"type": ["string", "null"], "maxLength": 300}}},
    "weakness": {"type": "object", "additionalProperties": false, "required": ["category"],
      "properties": {"category": {"type": "string"}, "note": {"type": "string", "maxLength": 300}}},
    "exercise": {"type": "object", "additionalProperties": false, "required": ["type", "ref", "answer_mode", "prompt"],
      "properties": {
        "type": {"enum": ["flashcard_en_vi", "correct_mistake", "apply_pattern"]},
        "ref": {"type": "object", "minProperties": 1, "additionalProperties": false,
                "properties": {"item_index": {"type": "integer", "minimum": 0}, "mistake_index": {"type": "integer", "minimum": 0}}},
        "answer_mode": {"enum": ["choice", "text"]},
        "prompt": {"type": "string", "maxLength": 400},
        "choices": {"type": "array", "minItems": 2, "maxItems": 5, "items": {"type": "string", "maxLength": 200}},
        "accepted_answers": {"type": "array", "maxItems": 6, "items": {"type": "string", "maxLength": 300}},
        "reference_answer": {"type": "string", "maxLength": 300}}},
    "reuse": {"type": "object", "additionalProperties": false, "required": ["item_text"],
      "properties": {"item_text": {"type": "string"}, "evidence": {"type": "string", "maxLength": 300}}}
  }
}
```
`exercises[]` là phần bổ sung additive ở v1.1 (P03-T01); schema trên đã gồm nó để tránh tách đôi tài liệu. Ở P02, backend chấp nhận nhưng bỏ qua `exercises` cho tới khi có P03-T01.

### 3.4 Ràng buộc nghiệp vụ ngoài schema (validate bằng code)
1. `exercises[*].ref.item_index/mistake_index` phải trỏ tới phần tử tồn tại.
2. `choices` có đúng một phần tử bằng `reference_answer`; không trùng nhau.
3. `answer_mode=text` ⇒ có `accepted_answers` hoặc `reference_answer`.
4. Item có `examples` provenance `AI_EXAMPLE` không được hiển thị như câu của người học (BR-06).
5. Tổng kích thước ≤ 200 KB; nếu `prompt_token` có mặt, phải thuộc user hiện tại (BR-27).
6. Chuỗi bị loại ký tự điều khiển/zero-width trước khi lưu.

## 4. Telegram contracts
### 4.1 Webhook
`POST /telegram/webhook` với header `X-Telegram-Bot-Api-Secret-Token: <secret>`; body là `Update` JSON. Trả `200` nhanh. `allowed_updates = ["message","callback_query","my_chat_member"]`. Dedupe `update_id`. Cổng công khai 443.

### 4.2 Lệnh Bot
| Lệnh | Hành vi |
|---|---|
| `/start` · `/start inv_<code>` | Chào, onboarding bằng invite, nút mở Mini App |
| `/today` | Hiển thị bài hôm nay + nút mở Today |
| `/prompt` | Gửi prompt hôm nay (chia tin nếu >4096 ký tự) |
| `/review` | Mở Daily Review hoặc gửi 1 thẻ nhanh |
| `/import` | Nút mở màn Import |
| `/snooze` | Chọn 1h / Tối nay / Ngày mai |
| `/settings` · `/help` | Mở Settings / hướng dẫn |

### 4.3 callback_data (≤ 64 byte, không đáng tin cậy)
`sn:<jobShort>:<1h|ton|tom>` — snooze · `qx:<cardShort>:<show|ok|no>` — bài tập nhanh · `op:<screen>` — mở màn. `<…Short>` là id ngắn tra DB, kiểm tra chủ sở hữu.

### 4.4 Deep link
Bot: `https://t.me/<bot>?start=inv_<code>` (payload ≤ 64, `[A-Za-z0-9_-]`). Mini App: `https://t.me/<bot>/<app>?startapp=<route>` với `route ∈ {today, review, import, progress}`; tham số lạ bị bỏ qua.

## 5. Phiên bản hóa & tương thích
| Thay đổi | Phiên bản | Hành vi backend |
|---|---|---|
| Thêm field tùy chọn | 1.x | Chấp nhận cả 1.0 và 1.x |
| Đổi enum/bắt buộc | 2.0 | Hỗ trợ song song 1 phiên bản major cũ ≥ 90 ngày |
| Phiên bản không biết | — | 422 `IMPORT_SCHEMA_INVALID` kèm danh sách phiên bản hỗ trợ |

REST API dùng `/api/v1`; breaking change → `/api/v2`. OpenAPI do SpringDoc sinh và được kiểm bằng contract test trong CI (P02+).
