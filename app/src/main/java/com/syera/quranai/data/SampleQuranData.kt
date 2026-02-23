package com.syera.quranai.data

object SampleQuranData {
    val surahs = listOf(
        Surah(
            number = 1,
            nameArabic = "الفاتحة",
            nameEnglish = "Al-Fatihah",
            ayahs = listOf(
                Ayah(1, "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ", "In the name of Allah, the Most Compassionate, Most Merciful."),
                Ayah(2, "الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ", "All praise is for Allah—Lord of all worlds."),
                Ayah(3, "الرَّحْمَٰنِ الرَّحِيمِ", "The Most Compassionate, Most Merciful."),
                Ayah(4, "مَالِكِ يَوْمِ الدِّينِ", "Master of the Day of Judgment."),
                Ayah(5, "إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ", "You alone we worship and You alone we ask for help."),
                Ayah(6, "اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ", "Guide us to the straight path."),
                Ayah(7, "صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ", "The path of those You have blessed.")
            )
        ),
        Surah(
            number = 112,
            nameArabic = "الإخلاص",
            nameEnglish = "Al-Ikhlas",
            ayahs = listOf(
                Ayah(1, "قُلْ هُوَ ٱللَّهُ أَحَدٌ", "Say, He is Allah, One."),
                Ayah(2, "ٱللَّهُ ٱلصَّمَدُ", "Allah, the Eternal Refuge."),
                Ayah(3, "لَمْ يَلِدْ وَلَمْ يُولَدْ", "He neither begets nor is born."),
                Ayah(4, "وَلَمْ يَكُن لَّهُۥ كُفُوًا أَحَدٌ", "And there is none comparable to Him.")
            )
        )
    )
}
