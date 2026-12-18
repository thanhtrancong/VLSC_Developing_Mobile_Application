package vn.edu.vlu.k.cntt.vlscaichatbot

data class ChatMessage(
    val id: Long = System.nanoTime(),
    val text: String,
    val isUser: Boolean
)
