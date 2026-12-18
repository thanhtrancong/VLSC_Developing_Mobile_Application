# 🤖 Lab 08: VLSC AI Chatbot (Gemini API)

Ứng dụng Android **VLSC AI Chatbot** tích hợp **Google Gemini API**, thuộc môn học **Lập trình Ứng dụng Di động Tích hợp AI** tại Trường Cao đẳng Văn Lang Sài Gòn (VLSC).

---

## 🏫 Thông Tin Học Phần

- **Trường:** Cao đẳng Văn Lang Sài Gòn (VLSC)
- **Khoa:** Công nghệ Thiết Kế
- **Chuyên ngành:** Công nghệ Thông tin
- **Môn học:** Lập trình Ứng dụng Di động Tích hợp AI
- **Nhánh (Branch):** `feature/lab08-ai-chatbot`

---

## ✨ Tính Năng Chính

- **Giao diện hội thoại Material 3:** Hiển thị danh sách tin nhắn giữa người dùng và Gemini AI bằng `RecyclerView` (`ChatAdapter`).
- **Tích hợp Gemini API:** Sử dụng `GenerativeModel` (`gemini-3.5-flash-lite`) kèm `systemInstruction` đóng vai trợ lý học tập cho sinh viên VLSC (trả lời tiếng Việt, ngắn gọn, phù hợp màn hình điện thoại).
- **Xử lý bất đồng bộ & Quản lý State:** Sử dụng `ChatViewModel` kết hợp Kotlin Coroutines (`Dispatchers.IO`) và hiển thị trạng thái đang xử lý khi AI phản hồi.
- **Xử lý lỗi thân thiện:** Phân loại và thông báo rõ ràng các lỗi phổ biến (quá hạn mức 429, mất kết nối mạng, lỗi API Key/hệ thống).

---

## 📁 Cấu Trúc Mã Nguồn Chính

```text
app/src/main/java/vn/edu/vlu/k/cntt/vlscaichatbot/
├── MainActivity.kt         # Khởi tạo UI, lắng nghe ChatViewModel và gửi câu hỏi
├── ChatViewModel.kt        # Quản lý danh sách tin nhắn, trạng thái loading và gọi repository
├── GeminiRepository.kt     # Kết nối Gemini API và cấu hình systemInstruction
├── ChatAdapter.kt          # Adapter hiển thị danh sách tin nhắn trên RecyclerView
└── ChatMessage.kt          # Data class đại diện cho một tin nhắn (người dùng / AI)
```

---

## 🛠️ Công Nghệ & Thư Viện

- **Ngôn ngữ:** Kotlin
- **Giao diện:** Android Views, Material 3, ConstraintLayout, RecyclerView
- **Kiến trúc & Bất đồng bộ:** ViewModel, Kotlin Coroutines
- **AI SDK:** Google Generative AI SDK (`com.google.ai.client.generativeai:generativeai:0.9.0`)

---

## 🚀 Hướng Dẫn Cài Đặt & Chạy Ứng Dụng

1. **Lấy Gemini API Key:**
   - Truy cập [Google AI Studio](https://aistudio.google.com/) và tạo API Key.

2. **Cấu hình API Key:**
   - Mở (hoặc tạo mới) file `local.properties` ở thư mục gốc dự án.
   - Thêm dòng sau:
     ```properties
     GEMINI_API_KEY=your_api_key_here
     ```
   - *(Lưu ý: `local.properties` đã được thêm vào `.gitignore` để không bị đẩy lên GitHub).*

3. **Build & Run:**
   - Mở dự án bằng **Android Studio**.
   - Nhấn **Sync Project with Gradle Files**.
   - Chọn Emulator hoặc thiết bị thật có kết nối Internet và nhấn **Run**.
