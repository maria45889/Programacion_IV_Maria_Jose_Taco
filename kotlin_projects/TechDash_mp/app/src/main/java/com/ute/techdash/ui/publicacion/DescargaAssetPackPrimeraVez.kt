package com.ute.techdash.ui.publicacion

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.android.play.core.assetpacks.AssetPackManagerFactory
import com.google.android.play.core.assetpacks.AssetPackStateUpdateListener
import com.google.android.play.core.assetpacks.model.AssetPackStatus
import com.ute.techdash.ui.utils.PreferenciasRepository
import kotlinx.coroutines.launch

private const val DEMO_PACK_NAME = "demo_assets"

@Composable
fun DescargaAssetPackPrimeraVez(content: @Composable () -> Unit) {
    val context = LocalContext.current
    val manager = remember(context) {
        AssetPackManagerFactory.getInstance(context.applicationContext)
    }
    val preferencias = remember(context) { PreferenciasRepository(context) }
    val descargado by preferencias.assetPackDemoDescargado.collectAsState(initial = false)
    val scope = rememberCoroutineScope()
    var mostrarDialogo by remember { mutableStateOf(false) }
    var descargando by remember { mutableStateOf(false) }
    var progreso by remember { mutableFloatStateOf(0f) }
    var mensaje by remember { mutableStateOf("Descarga un recurso de ejemplo para probar Play Asset Delivery.") }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(manager) {
        if (manager.getPackLocation(DEMO_PACK_NAME) != null) {
            preferencias.marcarAssetPackDemoDescargado()
        }
    }
    LaunchedEffect(descargado) {
        if (!descargado) mostrarDialogo = true
    }

    DisposableEffect(manager) {
        val listener = AssetPackStateUpdateListener { state ->
            if (state.name() == DEMO_PACK_NAME) {
                when (state.status()) {
                    AssetPackStatus.DOWNLOADING, AssetPackStatus.TRANSFERRING -> {
                        scope.launch {
                            descargando = true
                            progreso = state.transferProgressPercentage() / 100f
                            mensaje = "Descargando recurso de ejemplo..."
                        }
                    }
                    AssetPackStatus.COMPLETED -> {
                        scope.launch {
                            descargando = false
                            progreso = 1f
                            mensaje = "Recurso instalado y disponible para la app."
                            preferencias.marcarAssetPackDemoDescargado()
                        }
                    }
                    AssetPackStatus.FAILED -> {
                        scope.launch {
                            descargando = false
                            error = "Falló la descarga (código ${state.errorCode()}). Prueba desde Google Play."
                        }
                    }
                }
            }
        }
        manager.registerListener(listener)
        onDispose { manager.unregisterListener(listener) }
    }

    content()

    if (mostrarDialogo && !descargado) {
        AlertDialog(
            onDismissRequest = { if (!descargando) mostrarDialogo = false },
            title = { Text("Descargar recursos de ejemplo") },
            text = {
                Column {
                    Text(mensaje)
                    if (descargando) {
                        Spacer(Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { progreso },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    error?.let { Text(it) }
                }
            },
            confirmButton = {
                Button(
                    enabled = !descargando,
                    onClick = {
                        error = null
                        descargando = true
                        mensaje = "Solicitando descarga..."
                        manager.fetch(listOf(DEMO_PACK_NAME))
                            .addOnFailureListener { exception ->
                                descargando = false
                                error = exception.localizedMessage ?: "No se pudo iniciar la descarga."
                            }
                    }
                ) {
                    Text(if (descargando) "Descargando" else "Descargar")
                }
            },
            dismissButton = {
                TextButton(
                    enabled = !descargando,
                    onClick = { mostrarDialogo = false }
                ) {
                    Text("Más tarde")
                }
            }
        )
    }
}
