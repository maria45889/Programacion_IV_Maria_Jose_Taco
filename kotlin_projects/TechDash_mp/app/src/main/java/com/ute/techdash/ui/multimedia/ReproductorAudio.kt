package com.ute.techdash.ui.multimedia

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Equalizer
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import coil.compose.AsyncImage
import kotlinx.coroutines.delay

@Composable
fun ReproductorAudio(
    playlist: List<PistaAudio>,
    modifier: Modifier = Modifier
) {
    val controlador = rememberMediaController()
    var indiceActual by remember { mutableIntStateOf(0) }
    var reproduciendo by remember { mutableStateOf(false) }
    var progreso by remember { mutableFloatStateOf(0f) }
    var duracion by remember { mutableLongStateOf(0L) }
    var mezclado by remember { mutableStateOf(false) }

    LaunchedEffect(controlador, playlist) {
        controlador ?: return@LaunchedEffect
        val elementos = playlist.map { pista ->
            MediaItem.Builder()
                .setUri(pista.urlAudio)
                .setMediaMetadata(
                    MediaMetadata.Builder()
                        .setTitle(pista.titulo)
                        .setArtist(pista.artista)
                        .setArtworkUri(pista.urlPortada?.let(Uri::parse))
                        .build()
                )
                .build()
        }
        controlador.setMediaItems(elementos)
        controlador.prepare()
    }

    LaunchedEffect(controlador) {
        while (true) {
            controlador?.let { player ->
                reproduciendo = player.isPlaying
                duracion = player.duration.coerceAtLeast(0L)
                progreso = if (duracion > 0) {
                    player.currentPosition.toFloat() / duracion
                } else {
                    0f
                }
                indiceActual = player.currentMediaItemIndex.coerceAtLeast(0)
            }
            delay(500)
        }
    }

    val pistaActual = playlist.getOrNull(indiceActual)
    Column(modifier.fillMaxWidth().padding(16.dp)) {
        Box(
            Modifier
                .fillMaxWidth()
                .height(240.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center
        ) {
            if (pistaActual?.urlPortada != null) {
                AsyncImage(
                    model = pistaActual.urlPortada,
                    contentDescription = "Portada de ${pistaActual.titulo}",
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Icon(
                    Icons.Default.MusicNote,
                    contentDescription = null,
                    modifier = Modifier.size(80.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Spacer(Modifier.height(20.dp))
        Text(
            pistaActual?.titulo ?: "Sin título",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            pistaActual?.artista ?: "Artista desconocido",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Slider(
            value = progreso.coerceIn(0f, 1f),
            onValueChange = { fraccion ->
                if (duracion > 0) controlador?.seekTo((fraccion * duracion).toLong())
            },
            modifier = Modifier.fillMaxWidth()
        )
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(
                formatearTiempo(controlador?.currentPosition ?: 0L),
                style = MaterialTheme.typography.labelSmall
            )
            Text(formatearTiempo(duracion), style = MaterialTheme.typography.labelSmall)
        }
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = {
                mezclado = !mezclado
                controlador?.shuffleModeEnabled = mezclado
            }) {
                Icon(
                    Icons.Default.Shuffle,
                    contentDescription = "Mezclar",
                    tint = if (mezclado) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(
                onClick = { controlador?.seekToPreviousMediaItem() },
                enabled = controlador?.hasPreviousMediaItem() == true
            ) {
                Icon(Icons.Default.SkipPrevious, contentDescription = "Pista anterior")
            }
            FilledIconButton(
                onClick = {
                    controlador?.let { player ->
                        if (player.isPlaying) player.pause() else player.play()
                    }
                },
                enabled = controlador != null,
                modifier = Modifier.size(64.dp)
            ) {
                Icon(
                    if (reproduciendo) Icons.Default.Pause else Icons.Default.PlayArrow,
                    contentDescription = if (reproduciendo) "Pausar" else "Reproducir",
                    modifier = Modifier.size(36.dp)
                )
            }
            IconButton(
                onClick = { controlador?.seekToNextMediaItem() },
                enabled = controlador?.hasNextMediaItem() == true
            ) {
                Icon(Icons.Default.SkipNext, contentDescription = "Siguiente pista")
            }
            IconButton(onClick = {
                val player = controlador ?: return@IconButton
                player.repeatMode = when (player.repeatMode) {
                    Player.REPEAT_MODE_OFF -> Player.REPEAT_MODE_ONE
                    Player.REPEAT_MODE_ONE -> Player.REPEAT_MODE_ALL
                    else -> Player.REPEAT_MODE_OFF
                }
            }) {
                Icon(Icons.Default.Repeat, contentDescription = "Cambiar repetición")
            }
        }
        Spacer(Modifier.height(12.dp))
        Text("Lista de reproducción", fontWeight = FontWeight.Bold)
        playlist.forEachIndexed { index, pista ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(
                        if (index == indiceActual) MaterialTheme.colorScheme.primaryContainer
                        else Color.Transparent
                    )
                    .clickable { controlador?.seekTo(index, 0L) }
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (index == indiceActual && reproduciendo) {
                    Icon(
                        Icons.Default.Equalizer,
                        contentDescription = "Reproduciendo",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                } else {
                    Text("${index + 1}", modifier = Modifier.width(20.dp))
                }
                Column(Modifier.weight(1f)) {
                    Text(
                        pista.titulo,
                        fontWeight = if (index == indiceActual) FontWeight.Bold else FontWeight.Normal,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(pista.artista, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}
