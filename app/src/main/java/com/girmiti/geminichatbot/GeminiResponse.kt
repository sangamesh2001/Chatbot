package com.girmiti.geminichatbot

data class GeminiResponse(
    val candiates: List<GemeniCandiate>
)

data class GemeniCandiate(
    val content: Content
)
