# AI Disclosure – Lab 07

## Công cụ AI đã dùng
- Android Studio AI Assistant / Claude

## Phạm vi sử dụng
| STT | Nội dung | Prompt tóm tắt | Mức độ AI hỗ trợ |
|-----|----------|----------------|------------------|
| 1 | Cấu hình KSP & Room Database dependencies | "Thêm KSP và Room dependencies vào libs.versions.toml & build.gradle.kts" | Gợi ý & hoàn thiện cấu hình |
| 2 | Sinh các Annotation và Interface Room (`NoteEntity`, `NoteDao`, `AppDatabase`) | "Định nghĩa Entity, DAO với Flow và RoomDatabase Singleton" | Gợi ý mã nguồn |
| 3 | Xây dựng Clean MVVM Architecture | "Kết nối Room DAO qua Repository, StateFlow ViewModel và ViewBinding Activity" | Sinh mã nguồn mẫu & chỉnh sửa |
| 4 | Xây dựng RecyclerView Adapter & Layout | "Tạo RecyclerView.ListAdapter với DiffUtil và layout item_note" | Sinh mã nguồn |

## Phần sinh viên tự kiểm tra & điều chỉnh
- Cấu hình Gradle tương thích với AGP 9.5 & KSP.
- Toàn bộ lớp `NoteEntity`, `NoteDao`, `AppDatabase`, `NoteRepository`, `NoteViewModel`, `NoteAdapter`, `MainActivity`.
- Layout XML `activity_main.xml` và `item_note.xml`.

## Cam kết
Tôi cam kết đã hiểu và giải thích được toàn bộ code trong bài nộp.
