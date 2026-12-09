# Revo — Telegram Integration Guide

Nguồn chính: tài liệu Telegram (core.telegram.org/bots/api, /bots/webapps, /bots/webhooks, /bots/faq). Các điểm đã kiểm chứng ngày 07/12/2026: webhook chỉ qua HTTPS cổng **443, 80, 88, 8443**; `secret_token` 1–256 ký tự `[A-Za-z0-9_-]` được gửi trong header `X-Telegram-Bot-Api-Secret-Token`; giới hạn gửi ≈ 1 tin/giây/chat, ≈ 20 tin/phút trong group, ≈ 30 tin/giây toàn bot (vượt → 429 `retry_after`); webhook và `getUpdates` loại trừ nhau; webhook cần IPv4. Phiên bản Bot API hiện hành cần kiểm tra lại khi bắt đầu P00-T04 (một nguồn thứ cấp nêu Bot API 10.1, 11/06/2026 — **chưa xác minh từ trang chính thức**).

## 1. Khái niệm cần nắm
| Khái niệm | Ý nghĩa với Revo |
|---|---|
| Bot Token | Bí mật gốc; cũng là khóa tạo chữ ký initData. Không commit, xoay vòng được (BotFather `/revoke`) |
| Update | Gói sự kiện Telegram gửi tới; có `update_id` tăng dần → dùng để dedupe |
| Webhook (push) vs getUpdates (pull) | Production dùng webhook; dev có thể dùng tunnel hoặc polling tạm |
| Callback Query | Khi bấm nút inline; phải gọi `answerCallbackQuery`; `callback_data` ≤ 64 byte |
| Inline Keyboard / web_app button | Nút trong tin nhắn; nút `web_app` mở Mini App |
| Deep link | `t.me/<bot>?start=<payload>` và `t.me/<bot>/<app>?startapp=<param>` |
| initData | Chuỗi ký tự ký số do Telegram cấp cho Mini App; **chỉ tin sau khi validate server-side** |

## 2. Từ BotFather đến local development
1. Chat `@BotFather` → `/newbot` → đặt tên + username (kết thúc bằng `bot`). Lưu token vào `.env` (đã `.gitignore`).
2. Tạo **hai bot**: `revo_dev_bot` (dev) và bot production — tránh trộn token và webhook.
3. `/setdescription`, `/setabouttext`, `/setcommands` (start, today, prompt, review, import, snooze, settings, help).
4. Dev HTTPS: dùng Cloudflare Tunnel hoặc ngrok trỏ về `localhost:8080`. URL tunnel đổi mỗi lần → script `scripts/set-webhook.sh` gọi lại `setWebhook`.
5. `setWebhook`:
```bash
curl -sS "https://api.telegram.org/bot$TOKEN/setWebhook" \
  -d url="https://<host>/telegram/webhook" \
  -d secret_token="$WEBHOOK_SECRET" \
  -d 'allowed_updates=["message","callback_query","my_chat_member"]'
curl -sS "https://api.telegram.org/bot$TOKEN/getWebhookInfo"   # xem last_error_message, pending_update_count
```
6. Tùy chọn: **Test Environment** của Telegram cho bot thử nghiệm (không phải môi trường production); lưu ý flood limit có thể chặt hơn.

## 3. Luồng xử lý webhook (backend)
```mermaid
sequenceDiagram
  participant T as Telegram
  participant C as Caddy
  participant W as WebhookController
  participant DB as PostgreSQL
  T->>C: POST /telegram/webhook (+secret header)
  C->>W: proxy
  W->>W: so sánh secret (constant-time)
  W->>DB: INSERT telegram_updates ON CONFLICT DO NOTHING
  alt update mới
    W->>W: UpdateRouter → handler
    W-->>T: 200
  else đã xử lý
    W-->>T: 200 (bỏ qua)
  end
```
Quy tắc: luôn trả 2xx nhanh; handler nặng đưa vào job; lỗi nội bộ ghi log + `status=FAILED` chứ không trả 5xx lặp (tránh Telegram retry vô hạn).

## 4. Mini App
1. Trong BotFather: tạo Mini App (`/newapp`) hoặc đặt **Menu Button** trỏ URL HTTPS của frontend. Nút trong tin nhắn dùng `web_app`.
2. Frontend nạp `telegram-web-app.js`, gọi `Telegram.WebApp.ready()`, đọc `themeParams`, `initData` (chuỗi thô), `startParam`.
3. Gửi `initData` thô tới `POST /auth/telegram`. **Không** dùng `initDataUnsafe.user.id` để quyết định gì.
4. Thuật toán validate (P01-T06):
   - Parse query string; tách `hash`; xếp các cặp `key=value` còn lại theo alphabet, nối bằng `\n` → `data_check_string`.
   - `secret_key = HMAC_SHA256(key="WebAppData", message=bot_token)`.
   - `expected = hex(HMAC_SHA256(key=secret_key, message=data_check_string))`; so sánh constant-time với `hash`.
   - Kiểm `auth_date` (≤ 24h theo BR-01); từ chối key trùng.
   - (Phương án thay thế: kiểm chữ ký Ed25519 bằng public key của Telegram, không cần bot token — chỉ cân nhắc sau MVP.)
5. Sau validate: tra `users.telegram_user_id`; chưa có → cần invite (BR-03).
6. Dev ngoài Telegram: `lib/telegram.ts` có chế độ mock (profile `local`), **không bao giờ bật ở production**.

## 5. Notification & Bot UX
- Loại tin: nhắc học, nhắc ôn, nhắc import, bài tập nhanh (xem Chương 10 Blueprint).
- Gửi qua `sendMessage` (≤ 4096 ký tự; prompt dài chia tin). Phân loại lỗi: `429` → chờ `retry_after`; `403` → user chặn bot, đánh dấu `BLOCKED_BOT`, không retry; `400` → DEAD; `5xx`/timeout → retry exponential (tối đa 5).
- Tối đa 3 tin chủ động/ngày; quiet hours; snooze; giảm tần suất khi không phản hồi (BR-19).
- **Không tuyên bố exactly-once**: `sendMessage` không có idempotency key; nếu app crash sau khi Telegram nhận nhưng trước khi ghi `SENT`, có thể gửi lại một lần. Giảm thiểu bằng state machine + dedupe_key + lease; chấp nhận rủi ro hiếm này.

## 6. Production checklist
| Hạng mục | Cách làm |
|---|---|
| Domain + HTTPS | Caddy tự cấp Let's Encrypt; cổng 443 |
| Webhook | `setWebhook` trỏ domain thật, `secret_token` ≥ 32 ký tự ngẫu nhiên |
| Firewall | Chỉ mở 22/80/443; tùy chọn giới hạn nguồn tới dải IP Telegram (149.154.160.0/20, 91.108.4.0/22 — kiểm tra lại tài liệu khi triển khai) |
| Secrets | `.env.prod` quyền 600; xoay vòng theo P06-T03 |
| Giám sát | `getWebhookInfo` trong job kiểm tra `last_error_date` và `pending_update_count`; alert owner |
| Rollback | Giữ 2 image tag; `setWebhook` không cần đổi nếu domain giữ nguyên |
| Quyền riêng tư | Chỉ lưu `telegram_user_id`, tên hiển thị, username; không lưu nội dung chat khác |

## 7. Lỗi thường gặp
| Triệu chứng | Nguyên nhân | Cách xử lý |
|---|---|---|
| Không nhận update | Đang có webhook/polling chồng nhau; URL sai; cổng sai | `getWebhookInfo`, `deleteWebhook`, đặt lại |
| 401 initData | Dùng token bot khác môi trường; initData cũ | Mở lại Mini App từ bot; kiểm tra token |
| Nút `web_app` không hiện | URL không phải HTTPS | Dùng domain/tunnel HTTPS |
| 429 liên tục | Gửi vượt 1 tin/giây/chat | Bộ giới hạn theo chat (P04-T03) |
| Tin nhắn trùng | Retry sau crash | Chấp nhận/giảm bằng lease & dedupe |
