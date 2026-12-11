# Ripe: app Pomodoro Android (dự án học)

## Người học
- Dev JavaScript, mới học Kotlin và Jetpack Compose. Trả lời bằng **tiếng Việt**.
- Học kiểu "vibe coding": Claude viết code cho từng tính năng và giải thích khái niệm mới (so sánh với JS khi có ích), sau đó người học đọc và tự sửa nhỏ để hiểu.
- Hay mang thói quen JS sang Kotlin (ví dụ `a ? b : c`, `name: value` trong named args). Khi gặp thì chỉ ra nhẹ nhàng.
- Thích hiểu *tại sao*, không chỉ cần đáp án.

## Công cụ
- Code và chạy app trong **Android Studio** (có plugin Claude Code). Chạy app trên emulator hoặc xem Compose Preview.
- Project: package `com.cqminh.ripe`, min SDK 26, Kotlin DSL, mẫu Empty Activity (Compose).

## Lộ trình (8 giai đoạn)
0. ✅ Kotlin cơ bản: bài tập trong `phase0-kotlin/` (đã xong bài 1–7, đã đọc bài 8 về coroutines)
1. ⏭️ **Giao diện tĩnh**: màn hình timer (vòng tròn tiến độ, "25:00", nút Start/Reset); `@Composable`, `Column`/`Row`, `Modifier`, Preview
2. State và đếm ngược: `remember`, `mutableStateOf`, `LaunchedEffect`
3. ViewModel và chu kỳ Pomodoro (focus → nghỉ ngắn → … → nghỉ dài)
4. Trau chuốt UI: theme, màu, animation
5. Cài đặt: Navigation và DataStore
6. Foreground service và notification (timer chạy khi tắt màn hình)
7. Room: lịch sử và thống kê

## Quy ước kỹ thuật
- Logic timer dựa trên **thời điểm kết thúc (end timestamp)**, không trừ dần mỗi tick (để không bị lệch giờ).
- Mỗi giai đoạn: code chạy được, giải thích ngắn gọn, rồi gợi ý 1–2 chỗ để người học tự sửa thử.
- Không làm vượt giai đoạn: chỉ dùng những khái niệm của giai đoạn hiện tại.
