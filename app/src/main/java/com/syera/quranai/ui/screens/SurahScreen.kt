package com.syera.quranai.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.syera.quranai.data.Surah

@Composable
fun SurahScreen(
    surah: Surah,
    aiAnswer: String,
    aiLoading: Boolean,
    onBack: () -> Unit,
    onBookmark: (Int, Int) -> Unit,
    onAskAi: (String, String) -> Unit
) {
    var question by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onBack) { Text("Back") }
            Text("${surah.nameEnglish} (${surah.nameArabic})", style = MaterialTheme.typography.titleLarge)
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(surah.ayahs, key = { it.number }) { ayah ->
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text("${surah.number}:${ayah.number}", style = MaterialTheme.typography.labelMedium)
                    Text(ayah.arabic, style = MaterialTheme.typography.bodyLarge)
                    Text(ayah.translation, style = MaterialTheme.typography.bodyMedium)
                    Button(onClick = { onBookmark(surah.number, ayah.number) }) {
                        Text("Bookmark")
                    }
                }
            }
        }

        OutlinedTextField(
            value = question,
            onValueChange = { question = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Ask AI about this Surah") }
        )

        Button(
            onClick = {
                onAskAi(question, "Surah ${surah.nameEnglish}")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ask")
        }

        if (aiLoading) {
            CircularProgressIndicator()
        }

        if (aiAnswer.isNotBlank()) {
            Text("AI: $aiAnswer")
        }
    }
}
