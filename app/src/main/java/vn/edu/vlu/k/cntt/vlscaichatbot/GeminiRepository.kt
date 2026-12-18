package vn.edu.vlu.k.cntt.vlscaichatbot
import android.util.Log
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import vn.edu.vlsc.lab8a.BuildConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class GeminiRepository(
    apiKey: String = BuildConfig.GEMINI_API_KEY
) {

    // System Instruction: chỉ dẫn áp dụng cho mọi câu hỏi (Prompt Engineering — Vai trò + Ràng buộc)
    // Đây là prompt gửi cho AI, không phải chuỗi hiển thị trên giao diện nên đặt trong code.
    private val model = GenerativeModel(
        modelName = "gemini-3.5-flash-lite",
        apiKey = apiKey,
        systemInstruction = content {
            text(
                "Bạn là trợ lý học tập cho sinh viên Cao đẳng Văn Lang Sài Gòn, khoa Công nghệ Thiết Kế, chuyên ngành Công nghệ Thông tin. " +
                        "Luôn trả lời bằng tiếng Việt, ngắn gọn tối đa 6 câu, " +
                        "không dùng bảng biểu, phù hợp để đọc trên màn hình điện thoại."
            )
        }
    )

    suspend fun ask(prompt: String): Result<String> = withContext(Dispatchers.IO) {
        try {
            val response = model.generateContent(prompt)
            val text = response.text
            if (text.isNullOrBlank()) {
                Result.failure(IllegalStateException("Gemini trả về nội dung rỗng"))
            } else {
                Result.success(text)
            }
        } catch (e: CancellationException) {
            // Không nuốt CancellationException, để Coroutines hủy đúng cách
            throw e
        } catch (e: Exception) {
            Log.e("GeminiRepository", "Gemini API error: ${e.message}", e)
            Result.failure(e)
        }
    }
}
