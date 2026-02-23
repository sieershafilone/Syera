package com.syera.quranai.domain

import com.syera.quranai.BuildConfig
import com.syera.quranai.data.AiService
import com.syera.quranai.data.BookmarkDao
import com.syera.quranai.data.BookmarkEntity
import com.syera.quranai.data.Content
import com.syera.quranai.data.GeminiRequest
import com.syera.quranai.data.Part
import com.syera.quranai.data.SampleQuranData
import com.syera.quranai.data.Surah
import kotlinx.coroutines.flow.Flow

class QuranRepository(
    private val bookmarkDao: BookmarkDao,
    private val aiService: AiService
) {
    fun allSurahs(): List<Surah> = SampleQuranData.surahs

    fun bookmarks(): Flow<List<BookmarkEntity>> = bookmarkDao.observeAll()

    suspend fun addBookmark(surah: Int, ayah: Int, note: String = "") {
        bookmarkDao.insert(BookmarkEntity(surahNumber = surah, ayahNumber = ayah, note = note))
    }

    suspend fun askAi(question: String, ayahContext: String): String {
        if (BuildConfig.AI_API_KEY.isBlank() || BuildConfig.AI_ENDPOINT.isBlank()) {
            return "Offline mode: Reflect on this verse with sincerity, study tafsir from trusted scholars, and ask your local imam for deeper understanding."
        }

        return runCatching {
            val prompt = "Question: $question\nAyah context: $ayahContext\nGive a concise and respectful educational answer."
            val response = aiService.ask(
                GeminiRequest(
                    contents = listOf(
                        Content(parts = listOf(Part(text = prompt)))
                    )
                )
            )
            response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                ?: "No AI response available."
        }.getOrElse { "AI request failed: ${it.message}" }
    }
}
