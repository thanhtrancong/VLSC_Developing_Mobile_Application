# AI Usage Disclosure (Khai báo sử dụng AI)

**Dự án:** Lab6_Retrofit_API_MSSV  
**Môn học:** Phát triển Ứng dụng Di động Tích hợp AI  
**Biên soạn:** Trường Cao đẳng Văn Lang Sài Gòn (VLSC)  

---

## 🤖 Khai báo Công cụ AI
Trong quá trình thực hiện Bài tập Lab 6: RESTful API & Retrofit, sinh viên đã sử dụng sự hỗ trợ của trợ lý AI (Android Studio AI Agent).

---

## 📝 Danh sách Prompt / Nhắc lệnh chính:

1. **Khởi tạo và cấu hình thư viện:**
   - *"Cấu hình gradle/libs.versions.toml và app/build.gradle.kts để bổ sung các thư viện Retrofit 2.11.0, Gson Converter, OkHttp Logging Interceptor, Coroutines, LiveData, và Coil 2.7.0."*
   - *"Khai báo quyền INTERNET trong AndroidManifest.xml."*

2. **Xây dựng Data Layer & Retrofit:**
   - *"Tạo data class Product trong package model với các trường id, title, price, imageUrl sử dụng annotation @SerializedName."*
   - *"Tạo interface ApiService khai báo suspend fun getProducts(): List<Product> với annotation @GET("products")."*
   - *"Tạo RetrofitClient Singleton với BASE_URL là https://fakestoreapi.com/, tích hợp HttpLoggingInterceptor mức BODY."*

3. **Xây dựng Repository & ViewModel:**
   - *"Tạo ProductRepository thực thi fetchProducts() trên Dispatchers.IO."*
   - *"Tạo ProductViewModel quản lý các trạng thái LiveData: products, isLoading, errorMessage."*

4. **Xây dựng UI & Adapter:**
   - *"Tạo layout item_product.xml và activity_main.xml chứa RecyclerView, ProgressBar, layoutError."*
   - *"Viết ProductAdapter kế thừa ListAdapter với DiffUtil và Coil image loading."*
   - *"Cấu hình MainActivity trong package ui để observe ViewModel và xử lý sự kiện Thử lại (btnRetry)."*
