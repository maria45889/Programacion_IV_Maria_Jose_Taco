package com.ute.techdash.ui.notificaciones

import android.content.ClipData
import android.content.ClipboardManager
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.google.firebase.FirebaseApp
import com.ute.techdash.notificaciones.TokenFcmRepository
import kotlinx.coroutines.launch

private val topics = listOf(
    "noticias" to "Noticias generales",
    "ofertas" to "Ofertas y descuentos",
    "actualizaciones" to "Actualizaciones de la app"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaConfigFCM() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val firebaseConfigurado = remember(context) { FirebaseApp.getApps(context).isNotEmpty() }
    var token by remember { mutableStateOf("") }
    var suscripciones by remember { mutableStateOf(emptySet<String>()) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(firebaseConfigurado) {
        if (firebaseConfigurado) {
            try {
                token = TokenFcmRepository().obtenerToken()
            } catch (e: Exception) {
                error = e.message ?: "No se pudo obtener el token FCM."
            }
        }
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Push Notifications") }) }) { padding ->
        if (!firebaseConfigurado) {
            Column(
                Modifier.padding(padding).fillMaxSize().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Firebase no está configurado.", fontWeight = FontWeight.Bold)
                Text(
                    "Registra el paquete com.ute.techdash en Firebase y coloca " +
                        "google-services.json dentro de app/. Consulta FCM_SETUP.md."
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.padding(padding).fillMaxSize(),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    ElevatedCard(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text("Token del dispositivo", fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.height(8.dp))
                            Text(
                                token.ifEmpty { "Obteniendo token..." },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (token.isNotEmpty()) {
                                OutlinedButton(
                                    onClick = {
                                        val clipboard =
                                            context.getSystemService(ClipboardManager::class.java)
                                        clipboard.setPrimaryClip(ClipData.newPlainText("FCM token", token))
                                    },
                                    modifier = Modifier.align(Alignment.End)
                                ) { Text("Copiar token") }
                            }
                            error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
                        }
                    }
                }
                item {
                    Text(
                        "Topics",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                items(topics.size) { index ->
                    val (topic, nombre) = topics[index]
                    val suscrito = topic in suscripciones
                    ElevatedCard(Modifier.fillMaxWidth()) {
                        Row(
                            Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text(nombre, fontWeight = FontWeight.Medium)
                                Text(
                                    if (suscrito) "Suscrito" else "No suscrito",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                            Switch(
                                checked = suscrito,
                                onCheckedChange = { activar ->
                                    scope.launch {
                                        try {
                                            val repo = TokenFcmRepository()
                                            if (activar) repo.suscribirA(topic)
                                            else repo.desuscribirDe(topic)
                                            suscripciones = if (activar) {
                                                suscripciones + topic
                                            } else {
                                                suscripciones - topic
                                            }
                                            error = null
                                        } catch (e: Exception) {
                                            error = e.message ?: "No se pudo actualizar el topic."
                                        }
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
