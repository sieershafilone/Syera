package com.syera.quranai.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.syera.quranai.data.BookmarkEntity
import com.syera.quranai.data.Surah
import com.syera.quranai.domain.QuranRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class QuranUiState(
    val surahs: List<Surah> = emptyList(),
    val selectedSurah: Surah? = null,
    val query: String = "",
    val aiAnswer: String = "",
    val aiLoading: Boolean = false
)

class QuranViewModel(private val repository: QuranRepository) : ViewModel() {
    private val allSurahs = repository.allSurahs()

    private val _uiState = MutableStateFlow(QuranUiState(surahs = allSurahs))
    val uiState: StateFlow<QuranUiState> = _uiState

    val bookmarks: StateFlow<List<BookmarkEntity>> = repository.bookmarks().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun selectSurah(surah: Surah) {
        _uiState.value = _uiState.value.copy(selectedSurah = surah, aiAnswer = "")
    }

    fun setQuery(query: String) {
        _uiState.value = _uiState.value.copy(
            query = query,
            surahs = allSurahs.filter {
                it.nameEnglish.contains(query, ignoreCase = true) ||
                    it.nameArabic.contains(query)
            }
        )
    }

    fun addBookmark(surah: Int, ayah: Int) {
        viewModelScope.launch {
            repository.addBookmark(surah, ayah)
        }
    }

    fun askAi(question: String, ayahContext: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(aiLoading = true)
            val answer = repository.askAi(question, ayahContext)
            _uiState.value = _uiState.value.copy(aiLoading = false, aiAnswer = answer)
        }
    }
}

class QuranViewModelFactory(private val repository: QuranRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return QuranViewModel(repository) as T
    }
}
