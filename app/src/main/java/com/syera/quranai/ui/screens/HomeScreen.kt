package com.syera.quranai.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.syera.quranai.data.Surah
import com.syera.quranai.ui.QuranUiState

@Composable
fun HomeScreen(
    state: QuranUiState,
    bookmarksCount: Int,
    onQuery: (String) -> Unit,
    onSurahClick: (Surah) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("QuranAI", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(
            value = state.query,
            onValueChange = onQuery,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Search Surah") }
        )

        Text("Surahs", style = MaterialTheme.typography.titleMedium)
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(state.surahs, key = { it.number }) { surah ->
                Card(modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSurahClick(surah) }) {
                    Row(modifier = Modifier.padding(12.dp)) {
                        Text("${surah.number}. ${surah.nameEnglish} (${surah.nameArabic})")
                    }
                }
            }
        }

        Text("Bookmarks: $bookmarksCount")
    }
}
