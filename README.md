# Lab 6: RESTful API & Retrofit (FakeStoreAPI)

**Môn học:** Phát triển Ứng dụng Di động Tích hợp AI  
**Đơn vị:** Trường Cao đẳng Văn Lang Sài Gòn (VLSC)  

---

## 📌 Giới thiệu Dự án

Ứng dụng Android **Lab6_Retrofit_API** được xây dựng nhằm kết nối tới API công khai [FakeStoreAPI](https://fakestoreapi.com/products), lấy danh sách sản phẩm và hiển thị mượt mà lên giao diện `RecyclerView` tuân thủ kiến trúc **MVVM** và **Clean Data Flow**.

Dự án đã được mở rộng hoàn chỉnh với các tính năng: Xem chi tiết sản phẩm (`DetailActivity`), Vuốt làm mới danh sách (`SwipeRefreshLayout`), Tìm kiếm theo tên sản phẩm (`SearchView`) và Sắp xếp theo giá (`Spinner`).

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
- **Giao diện (UI):** AndroidX RecyclerView, CardView, ViewBinding, SwipeRefreshLayout, Material Components

---

## 📂 Cấu trúc Thư mục Dự án

```
vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv/
├── api/
│   ├── ApiService.kt            # Định nghĩa Endpoints (@GET("products"), @GET("products/{id}"))
│   └── RetrofitClient.kt        # Retrofit Singleton Client & OkHttp Interceptor
├── model/
│   └── Product.kt               # Data Transfer Object (DTO) cho JSON Product & Rating
├── repository/
│   └── ProductRepository.kt     # Thực thi gọi API fetchProducts() & fetchProductById() trên Dispatchers.IO
├── viewmodel/
│   ├── ProductViewModel.kt      # Quản lý LiveData danh sách, Lọc tìm kiếm & Sắp xếp giá
│   └── DetailViewModel.kt       # Quản lý LiveData chi tiết sản phẩm
├── adapter/
│   └── ProductAdapter.kt        # ListAdapter & DiffUtil hiển thị danh sách sản phẩm
└── ui/
    ├── MainActivity.kt          # Màn hình chính (Observe LiveData, Search, Sort, SwipeRefresh)
    └── DetailActivity.kt        # Màn hình chi tiết sản phẩm (Gọi API @Path("id"), hiển thị Rating, Description)
```

---

## 🚀 Các Tính năng Chính

1. **Hiển thị Danh sách Sản phẩm:**
   - Tải dữ liệu bất đồng bộ từ FakeStoreAPI (`https://fakestoreapi.com/products`).
   - Hiển thị hình ảnh sản phẩm (load qua Coil), tên sản phẩm và giá bán theo chuẩn định dạng tiền tệ (`$%1$.2f`).

2. **Màn hình Chi tiết Sản phẩm (`DetailActivity`):**
   - Chuyển `product.id` qua Intent khi bấm vào sản phẩm.
   - Gọi API `@GET("products/{id}")` lấy chi tiết: Ảnh lớn, Danh mục sản phẩm, Tiêu đề, Giá, Đánh giá (Số sao ★ & Lượt vote), Mô tả chi tiết.

3. **Tìm kiếm & Sắp xếp Sản phẩm:**
   - Thanh `SearchView` lọc nhanh sản phẩm theo từ khóa tên không phân biệt hoa/thường.
   - `Spinner` cho phép sắp xếp theo giá: **Mặc định**, **Giá: Thấp -> Cao**, **Giá: Cao -> Thấp**.

4. **Vuốt làm mới (`SwipeRefreshLayout`):**
   - Kéo vuốt từ trên xuống để gọi lại API và cập nhật danh sách sản phẩm mới nhất.

5. **Xử lý Trạng thái UI (UI State Handling) & Error Retry:**
   - **Loading State:** Hiển thị `ProgressBar` xoay trong lúc đang gọi API.
   - **Success State:** Hiển thị `RecyclerView` / `ScrollView` chi tiết.
   - **Error State:** Hiện thông báo lỗi mạng kèm nút **Thử lại (Retry)** để thực hiện kết nối lại khi mất mạng hoặc server lỗi.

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
2. Mở dự án trong **Android Studio**.
3. Chờ Gradle đồng bộ (Sync Project with Gradle Files).
4. Chọn thiết bị giả lập (Emulator) hoặc thiết bị thật (API 24+) và nhấn **Run (`Shift + F10`)**.
