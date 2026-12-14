package com.ute.techdash.ui.multimedia

import android.net.Uri
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private const val VIDEO_EJEMPLO =
    "https://storage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaStreaming() {
    var pestana by remember { mutableIntStateOf(0) }
    val playlist = remember {
        listOf(
            PistaAudio(
                1, "Song 1", "SoundHelix",
                "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3"
            ),
            PistaAudio(
                2, "Song 2", "SoundHelix",
                "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3"
            ),
            PistaAudio(
                3, "Song 3", "SoundHelix",
                "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-3.mp3"
            )
        )
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Streaming Media", fontWeight = FontWeight.Bold) }) }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            PrimaryTabRow(selectedTabIndex = pestana) {
                Tab(
                    selected = pestana == 0,
                    onClick = { pestana = 0 },
                    text = { Text("Video") },
                    icon = { androidx.compose.material3.Icon(Icons.Default.VideoLibrary, null) }
                )
                Tab(
                    selected = pestana == 1,
                    onClick = { pestana = 1 },
                    text = { Text("Audio") },
                    icon = { androidx.compose.material3.Icon(Icons.Default.LibraryMusic, null) }
                )
            }
            when (pestana) {
                0 -> Column(Modifier.fillMaxWidth()) {
                    ReproductorVideo(
                        uri = Uri.parse(VIDEO_EJEMPLO),
                        modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f)
                    )
                    Text(
                        "Big Buck Bunny",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
                else -> Column(
                    Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                ) {
                    ReproductorAudio(playlist)
                }
            }
        }
    }
}
