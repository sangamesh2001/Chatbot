package com.girmiti.geminichatbot

data class GeminiRequest(
    val contents: List<Content>
)

data class Content(
    val parts: List<Part>,
    val role: String = "User"
)

data class Part(
    val text:String
)
