package com.syera.quranai.data

data class Ayah(
    val number: Int,
    val arabic: String,
    val translation: String
)

data class Surah(
    val number: Int,
    val nameArabic: String,
    val nameEnglish: String,
    val ayahs: List<Ayah>
)
