# QuranAI Android App

A full-featured starter Android app built with Kotlin + Jetpack Compose for reading the Quran and using AI assistance for tafsir-like explanations, recitation coaching prompts, and study planning.

## Features

- **Quran Browser**
  - List all Surahs
  - Search by Surah name
  - Open Surah details and read Ayahs
- **Bookmarks**
  - Save favorite verses locally using Room
- **AI Assistant**
  - Ask questions about a selected Ayah or Surah
  - Uses pluggable AI service (Gemini/OpenAI-compatible REST)
  - Includes offline fallback responses when API key is not configured
- **Clean Architecture-ish layers**
  - `data`, `domain`, `ui`
- **Material 3 + Compose** UI

## Setup

1. Open in Android Studio (Hedgehog+)
2. Let Gradle sync.
3. (Optional) Configure AI API key in `local.properties`:
   ```properties
   AI_API_KEY=your_api_key_here
   AI_ENDPOINT=https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent
   ```
4. Run on an emulator/device.

## Notes

- Quran content included here is a concise sample dataset to keep repository lightweight.
- Replace with full authenticated Quran dataset source for production usage.
- AI answers are informational and should not be treated as authoritative religious rulings.
