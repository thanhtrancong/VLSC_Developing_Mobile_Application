import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
}

// Đọc local.properties (không được commit lên GitHub)
val localProperties = Properties().apply {
    val file = rootProject.file("local.properties")
    if (file.exists()) {
        file.inputStream().use { load(it) }
    }
}
val geminiApiKey: String = localProperties
    .getProperty("GEMINI_API_KEY", "")
    .trim()
    .replace("\\", "\\\\")
    .replace("\"", "\\\"")

android {
    namespace = "vn.edu.vlsc.lab8a"
    compileSdk = 36

    defaultConfig {
        applicationId = "vn.edu.vlsc.lab8a"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        // Đưa key vào BuildConfig.GEMINI_API_KEY (không hardcode trong mã nguồn)
        buildConfigField("String", "GEMINI_API_KEY", "\"$geminiApiKey\"")
        // Tên model tập trung ở một chỗ; lưu ý key vẫn nằm trong APK bản build trực tiếp
        buildConfigField("String", "GEMINI_MODEL", "\"gemini-2.5-flash\"")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        viewBinding = true
        buildConfig = true
    }
}


dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.material)
    implementation(libs.androidx.recyclerview)

    // MVVM: ViewModel và lifecycle
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    // Coroutines
    implementation(libs.kotlinx.coroutines.android)

    // Mạng: Retrofit + Gson + OkHttp (đồng bộ alias với các Lab trước)
    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.gson)
    implementation(libs.okhttp)
    // Chỉ bật logging-interceptor khi debug cục bộ; tránh Level.BODY để không lộ header key
    implementation(libs.okhttp.logging)

    // Google Gemini API (Generative AI SDK for Android)
    implementation(libs.google.generativeai)

    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}