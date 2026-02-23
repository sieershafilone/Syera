package com.syera.quranai.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.syera.quranai.data.AppContainer
import com.syera.quranai.ui.screens.HomeScreen
import com.syera.quranai.ui.screens.SurahScreen

@Composable
fun QuranAiApp(container: AppContainer) {
    val navController = rememberNavController()
    val viewModel: QuranViewModel = viewModel(
        factory = QuranViewModelFactory(container.repository)
    )

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            val state by viewModel.uiState.collectAsState()
            val bookmarks by viewModel.bookmarks.collectAsState()
            HomeScreen(
                state = state,
                bookmarksCount = bookmarks.size,
                onQuery = viewModel::setQuery,
                onSurahClick = {
                    viewModel.selectSurah(it)
                    navController.navigate("surah")
                }
            )
        }
        composable("surah") {
            val state by viewModel.uiState.collectAsState()
            state.selectedSurah?.let { surah ->
                SurahScreen(
                    surah = surah,
                    aiAnswer = state.aiAnswer,
                    aiLoading = state.aiLoading,
                    onBack = { navController.popBackStack() },
                    onBookmark = viewModel::addBookmark,
                    onAskAi = viewModel::askAi
                )
            }
        }
    }
}
