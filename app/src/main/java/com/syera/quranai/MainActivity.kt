package com.syera.quranai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import com.syera.quranai.data.AppContainer
import com.syera.quranai.ui.QuranAiApp
import com.syera.quranai.ui.theme.QuranAITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val container = AppContainer(applicationContext)

        setContent {
            QuranAITheme {
                Surface {
                    QuranAiApp(container)
                }
            }
        }
    }
}
