package com.girmiti.geminichatbot

import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query

interface GeminiService{

    @POST("v1beta/models/gemini-pro:generateContent")
    suspend fun generateContent(
        @Body geminiRequest: GeminiRequest,
        @Query("key") apikey: String = BuildConfig.GEMINI_API_KEY
    ): GeminiResponse
}