# Revo Export Instructions (revo.session, P00-T02)

Khối dưới đây được dán vào cuối prompt buổi học, hoặc đặt sẵn trong ChatGPT Custom Instructions / Claude Project Instructions. Cuối buổi gõ `export`, AI trả về một khối JSON theo `contracts/session.v0.schema.json`.

## Khối Export Instructions

````text
=== REVO EXPORT (run ONLY after I type "export") ===
Output exactly ONE JSON object in one ```json block, no text before or after.
schema="revo.session", schema_version="1.0". Add prompt_token ONLY if I gave you one.
session{platform: chatgpt|claude|gemini|other, lesson{day_no, title} from the lesson prompt, session_date "YYYY-MM-DD" (the date I gave, else today), duration_min, summary (<=1500 chars, your words, no transcript), success_criteria_met: yes|partial|no|unknown}
items[] (<=12) {kind: expression|pattern, text, meaning_vi, native_version, usage_note, role: taught|practiced|used_spontaneously, examples[<=3]{text, provenance}}
mistakes[] (<=6) {original, corrected, native_version, category, explanation_vi} ONLY mistakes I really made. category: tense|article|preposition|word_choice|word_order|subject_verb_agreement|collocation|plural_countable|pronoun|other
weaknesses[] (<=5) {category, note}
exercises[] (<=10) {type: flashcard_en_vi|correct_mistake|apply_pattern, ref{item_index or mistake_index, 0-based, must exist}, answer_mode: choice|text, prompt, choices, accepted_answers, reference_answer}. choice: 3-4 distinct choices, reference_answer equals one of them. text: give accepted_answers.
reuse_observations[] {item_text, evidence} ONLY if I really reused an earlier expression.
Example provenance: LEARNER_UTTERANCE = words I really said; NATIVE_VERSION = your better version of my sentence; AI_EXAMPLE = a sentence you invented. Never label an invented sentence as mine. If unsure, omit optional fields; never invent.
No transcript, no audio, no fields not listed. Every string <=300 chars. Keep it short so it is not cut off.
````

## Ghi chú vận hành

- **Độ dài khối:** 1.656 ký tự (Unicode code point, tính cả xuống dòng; không tính dòng mở/đóng fence). Giới hạn: ≤ 1.800.
- **Giới hạn mềm trong khối** (items ≤ 12, examples ≤ 3, mistakes ≤ 6, weaknesses ≤ 5, exercises ≤ 10) nhỏ hơn trần của schema để AI không bị cắt giữa chừng. P00-T03 đo lại và chỉnh nếu cần.
- **Manual Capture Kit (CR-001):** lưu mỗi buổi thành một file `YYYY-MM-DD_dayNN.json` (ví dụ `2026-12-14_day029.json`) trong thư mục riêng, **ngoài repo này** (đây là dữ liệu học cá nhân). Chỉ lưu phần JSON, bỏ fence ```` ```json ````. Các file này được backfill ở P02-T14.
- **Không có `prompt_token`** cho tới khi Revo sinh prompt (Phase 5): bỏ hẳn field, không ghi `null`.
- **Validate một file** (cần Node; lần đầu npx tải `ajv-cli@5` và `ajv-formats@3`, không ghi vào `package.json`):

  ```powershell
  npx --yes -p ajv-cli@5 -p ajv-formats@3 ajv validate --spec=draft2020 --all-errors -c ajv-formats -s contracts/session.v0.schema.json -d <đường-dẫn-file.json>
  ```

  `-c ajv-formats` là bắt buộc để kiểm `format: date`; schema có thêm `pattern` làm lớp chặn thứ hai.
- **Schema không kiểm được** (P02-T01 kiểm bằng code): `ref` trỏ đúng phần tử, `reference_answer` nằm trong `choices`, `answer_mode=text` có đáp án, transcript bị dán vào `summary`.
