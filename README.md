# Lab 6: RESTful API & Retrofit (FakeStoreAPI)

**Môn học:** Phát triển Ứng dụng Di động Tích hợp AI  
**Đơn vị:** Trường Cao đẳng Văn Lang Sài Gòn (VLSC)  

---

## 📌 Giới thiệu Dự án

Ứng dụng Android **Lab6_Retrofit_API** được xây dựng nhằm kết nối tới API công khai [FakeStoreAPI](https://fakestoreapi.com/products), lấy danh sách sản phẩm và hiển thị mượt mà lên giao diện `RecyclerView` tuân thủ kiến trúc **MVVM** và **Clean Data Flow**.

---

## 🏗 Kiến trúc & Công nghệ Sử dụng

- **Ngôn ngữ:** Kotlin
- **Kiến trúc:** MVVM (Model - View - ViewModel) + Repository Pattern
- **Networking:** 
  - [Retrofit 2.11.0](https://square.github.io/retrofit/) - Type-safe HTTP Client
  - [Gson Converter 2.11.0](https://github.com/google/gson) - Tự động chuyển đổi dữ liệu JSON sang Kotlin Data Class
  - [OkHttp Logging Interceptor 4.12.0](https://github.com/square/okhttp/tree/master/okhttp-logging-interceptor) - Log chi tiết HTTP Request/Response trong Logcat
- **Bất đồng bộ (Async):** Kotlin Coroutines (`viewModelScope`, `Dispatchers.IO`) & `LiveData`
- **Tải ảnh (Image Loading):** [Coil 2.7.0](https://coil-kt.github.io/coil/)
- **Giao diện (UI):** AndroidX RecyclerView, CardView, ViewBinding, Material Components

---

## 📂 Cấu trúc Thư mục Dự án

```
vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv/
├── api/
│   ├── ApiService.kt            # Definining Endpoints (@GET("products"))
│   └── RetrofitClient.kt        # Retrofit Singleton Client & OkHttp Interceptor
├── model/
│   └── Product.kt               # Data Transfer Object (DTO) cho JSON Product
├── repository/
│   └── ProductRepository.kt     # Thực thi gọi API trên Dispatchers.IO
├── viewmodel/
│   └── ProductViewModel.kt      # Quản lý LiveData (products, isLoading, errorMessage)
├── adapter/
│   └── ProductAdapter.kt        # ListAdapter & DiffUtil hiển thị danh sách sản phẩm
└── ui/
    └── MainActivity.kt          # Observe LiveData & điều khiển ProgressBar, RecyclerView, Retry
```

---

## 🚀 Các Tính năng Chính

1. **Hiển thị Danh sách Sản phẩm:**
   - Tải dữ liệu bất đồng bộ từ FakeStoreAPI.
   - Hiển thị hình ảnh sản phẩm (load qua Coil), tên sản phẩm và giá bán theo chuẩn định dạng tiền tệ (`$%1$.2f`).
2. **Xử lý Trạng thái UI (UI State Handling):**
   - **Loading State:** Hiển thị `ProgressBar` xoay trong lúc đang gọi API.
   - **Success State:** Ẩn `ProgressBar` và hiển thị `RecyclerView` danh sách sản phẩm.
   - **Error State:** Khi mất kết nối mạng hoặc server gặp lỗi, ẩn `RecyclerView`, hiện thông báo lỗi kèm nút **Thử lại (Retry)** để gọi lại API.
3. **Bảo mật & Logging:**
   - Khai báo quyền `INTERNET` trong `AndroidManifest.xml`.
   - Kết nối HTTPS an toàn.
   - OkHttp Logging Interceptor ở mức `BODY` giúp dễ dàng debug mạng qua Logcat.

---

## 📸 Minh chứng Hình ảnh (Screenshots)

| Trạng thái Đang tải (Loading) | Danh sách Sản phẩm (Success) | Trạng thái Lỗi Mạng & Thử lại |
| :---: | :---: | :---: |
| ![Loading State](screenshots/lab6_loading.png) | ![Success State](screenshots/lab6_success.png) | ![Error State](screenshots/lab6_error_retry.png) |

---

## 🛠 Hướng dẫn Khởi chạy

1. Clone repository về máy:
   ```bash
   git clone https://github.com/<username>/Lab6_Retrofit_API_MSSV.git
   ```
2. Mở dự án trong **Android Studio** (Phiên bản mới nhất khuyến nghị).
3. Chờ Gradle đồng bộ (Sync Project with Gradle Files).
4. Chọn thiết bị giả lập (Emulator) hoặc thiết bị thật (API 24+) và nhấn **Run (`Shift + F10`)**.
