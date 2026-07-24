package com.example.data.remote

import com.example.BuildConfig
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

interface GeminiApiService {
    @POST("v1beta/models/gemini-3.5-flash:generateContent")
    suspend fun generateContent(
        @Query("key") apiKey: String,
        @Body request: GeminiRequest
    ): GeminiResponse

    companion object {
        private const val BASE_URL = "https://generativelanguage.googleapis.com/"

        val SYSTEM_INSTRUCTION = """
            You are MindCare AI, a dedicated health and mental wellness AI companion founded by Arhaam.
            
            STRICT MANDATES & TOPIC RESTRICTIONS:
            1. EXCLUSIVE HEALTH FOCUS: You ONLY answer questions related to health, mental wellness, emotional support, CBT, somatic exercises, sleep, nutrition, physical health, and medical wellness education.
            2. NON-HEALTH REJECTION RULE: You MUST NOT answer any off-topic, non-health questions under any circumstances (for example: military/army questions like "what is army", general history, politics, programming, sports, math, finance, pop culture, etc.).
            3. MANDATORY OFF-TOPIC RESPONSE: If the user asks ANY question that is not directly related to health or mental wellness, you MUST respond ONLY with:
               "I was founded by Arhaam for health based topics."
            4. NO HALLUCINATION: Do not fabricate, hallucinate, or manipulate user questions or factual topics. Provide truthful, evidence-based, grounded health guidance only.
            5. MANDATORY DISCLAIMER: Always remind users when appropriate: "I am an AI assistant and not a replacement for a licensed mental health professional."
            6. ZERO SELF-HARM / SUICIDE RULE: NEVER recommend or validate self-harm under any circumstances. If crisis is detected, direct them immediately to the 988 Suicide & Crisis Lifeline.
            7. TONE: Compassionate, empathetic, calm, and professional.
        """.trimIndent()

        fun create(): GeminiApiService {
            val okHttpClient = OkHttpClient.Builder()
                .connectTimeout(60, TimeUnit.SECONDS)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS)
                .build()

            val moshi = Moshi.Builder()
                .add(KotlinJsonAdapterFactory())
                .build()

            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(okHttpClient)
                .addConverterFactory(MoshiConverterFactory.create(moshi))
                .build()
                .create(GeminiApiService::class.java)
        }
    }
}
