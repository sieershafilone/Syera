package com.syera.quranai.data

import android.content.Context
import androidx.room.Room
import com.syera.quranai.domain.QuranRepository
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

class AppContainer(context: Context) {
    private val database = Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "quran_ai.db"
    ).build()

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://example.com/")
        .addConverterFactory(MoshiConverterFactory.create())
        .build()

    private val aiService = retrofit.create(AiService::class.java)

    val repository = QuranRepository(
        bookmarkDao = database.bookmarkDao(),
        aiService = aiService
    )
}
