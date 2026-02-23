package com.syera.quranai.data

import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface AiService {
    @Headers("Content-Type: application/json")
    @POST("")
    suspend fun ask(@Body request: GeminiRequest): GeminiResponse
}

data class GeminiRequest(
    val contents: List<Content>
)

data class Content(
    val parts: List<Part>
)

data class Part(
    val text: String
)

data class GeminiResponse(
    val candidates: List<Candidate>?
)

data class Candidate(
    val content: Content?
)
