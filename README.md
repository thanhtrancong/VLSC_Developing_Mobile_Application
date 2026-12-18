# 📱 Lập Trình Ứng Dụng Di Động Tích Hợp AI

Repository lưu trữ các bài thực hành (Lab) môn **Lập trình Ứng dụng Di động Tích hợp AI**.

---

## 🏫 Thông Tin Học Phần

- **Trường:** Cao đẳng Văn Lang Sài Gòn (VLSC)
- **Khoa:** Công nghệ Sáng tạo
- **Chuyên ngành:** Ứng dụng Phần mềm
- **Môn học:** Lập trình Ứng dụng Di động Tích hợp AI

---

## 🌿 Quy Tắc Quản Lý Nhánh (Branch Strategy)

Dự án được quản lý theo quy định: **Mỗi bài Lab được phát triển và lưu trữ trên 1 nhánh (branch) riêng biệt.**

- `main`: Nhánh chính chứa dự án mẫu / mã nguồn tổng hợp.
- `lab-01`: Bài thực hành Lab 01.
- `lab-02`: Bài thực hành Lab 02.
- `lab-...`: Các bài thực hành tiếp theo.

### 🛠️ Hướng Dẫn Thao Tác Với Nhánh

```bash
# Xem danh sách các nhánh
git branch -a

# Tạo và chuyển sang nhánh bài lab mới (Ví dụ: lab-01)
git checkout -b lab-01

# Chuyển đổi giữa các nhánh bài lab
git checkout <tên-nhánh>

# Đẩy nhánh lab lên GitHub
git push origin <tên-nhánh>
```

---

## 🛠️ Công Nghệ & Công Cụ

- **Ngôn ngữ:** Kotlin
- **Framework & UI:** Android SDK, Jetpack Compose / Material 3
- **IDE:** Android Studio
- **Tích hợp AI:** ML Kit, Firebase AI Logic, LiteRT / Gemini API

---

## 📋 Danh Sách Bài Thực Hành (Labs)

| Nhánh (Branch) | Bài Thực Hành | Trạng Thái |
| :--- | :--- | :--- |
| `main` | Cấu trúc dự án ban đầu | 🟢 Completed |
| `lab-01` | Lab 01 - Làm quen Android Studio, Kotlin & Jetpack Compose cơ bản | ⏳ Pending |
| `lab-02` | Lab 02 - Xây dựng giao diện Material 3 & Quản lý State | ⏳ Pending |
| `lab-03` | Lab 03 - Điều hướng (Navigation) & Danh sách dữ liệu | ⏳ Pending |
| `lab-04` | Lab 04 - Kết nối API & Xử lý bất đồng bộ (Coroutines / Retrofit) | ⏳ Pending |
| `lab-05` | Lab 05 - Tích hợp ML Kit (Nhận diện văn bản / Hình ảnh) | ⏳ Pending |
| `lab-06` | Lab 06 - Tích hợp Firebase AI Logic / Gemini API cơ bản | ⏳ Pending |
| `lab-07` | Lab 07 - Lưu trữ dữ liệu cục bộ (Room / DataStore) & Lịch sử hội thoại | ⏳ Pending |
| `feature/lab08-ai-chatbot` | Lab 08 - Xây dựng ứng dụng AI Chatbot hoàn chỉnh | 🟢 Completed |
