package com.ute.componentes.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ute.componentes.models.Contacto_mp
import com.ute.componentes.models.contactosDeMuestra_mp

@Composable
fun TarjetaContacto_mp(
    contacto: Contacto_mp,
    onClick: () -> Unit = {},
    onLlamar: () -> Unit = {},
    onFavorito: () -> Unit = {}
) {
    ElevatedCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = contacto.nombre.first().uppercase(),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (contacto.mascota.isNotBlank()) "${contacto.nombre} · ${contacto.mascota}" else contacto.nombre,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = contacto.email,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(4.dp))
                AssistChip(
                    onClick = {},
                    label = {
                        Text(
                            contacto.telefono,
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                IconButton(onClick = onFavorito) {
                    Icon(
                        imageVector = if (contacto.favorito) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = if (contacto.favorito) "Quitar frecuente" else "Marcar frecuente",
                        tint = if (contacto.favorito) MaterialTheme.colorScheme.error
                        else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onLlamar) {
                    Icon(
                        imageVector = Icons.Default.Phone,
                        contentDescription = "Llamar al tutor",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Composable
fun Paso02_CardScreen_mp() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Paso 2 · Fichas de Pacientes Veterinarios",
            style = MaterialTheme.typography.titleMedium
        )
        HorizontalDivider()

        Text(
            "ElevatedCard — paciente interactivo",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary
        )

        contactosDeMuestra_mp.take(2).forEach { contacto ->
            TarjetaContacto_mp(
                contacto = contacto,
                onClick = {},
                onLlamar = {},
                onFavorito = {}
            )
        }

        HorizontalDivider()
        Text(
            "Comparación de variantes",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Card(modifier = Modifier.fillMaxWidth()) {
            Text("Card — ficha básica de consulta", Modifier.padding(16.dp))
        }
        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Text("ElevatedCard — tarjeta destacada de mascota", Modifier.padding(16.dp))
        }
        OutlinedCard(modifier = Modifier.fillMaxWidth()) {
            Text("OutlinedCard — recordatorio de vacuna", Modifier.padding(16.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Paso02_Preview_mp() {
    MaterialTheme { Paso02_CardScreen_mp() }
}
