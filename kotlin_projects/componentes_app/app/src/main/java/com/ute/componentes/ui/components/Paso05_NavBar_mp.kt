package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ute.componentes.models.Contacto_mp
import com.ute.componentes.models.contactosDeMuestra_mp

data class DestinoNav_mp(
    val ruta: String,
    val etiqueta: String,
    val iconoActivo: ImageVector,
    val iconoInactivo: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Paso05_NavBarScreen_mp() {
    var destinoActual by remember { mutableStateOf("pacientes") }
    var contactos by remember { mutableStateOf(contactosDeMuestra_mp) }

    val destinos = listOf(
        DestinoNav_mp("pacientes", "Pacientes", Icons.Filled.Pets, Icons.Outlined.Pets),
        DestinoNav_mp("frecuentes", "Frecuentes", Icons.Filled.Favorite, Icons.Outlined.FavoriteBorder),
        DestinoNav_mp("clinica", "Clínica", Icons.Filled.LocalHospital, Icons.Outlined.LocalHospital),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Veterinaria Huellitas", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            NavigationBar {
                destinos.forEach { destino ->
                    val seleccionado = destinoActual == destino.ruta
                    NavigationBarItem(
                        selected = seleccionado,
                        onClick = { destinoActual = destino.ruta },
                        icon = {
                            Icon(
                                imageVector = if (seleccionado) destino.iconoActivo else destino.iconoInactivo,
                                contentDescription = destino.etiqueta
                            )
                        },
                        label = { Text(destino.etiqueta) }
                    )
                }
            }
        },
        floatingActionButton = {
            if (destinoActual == "pacientes") {
                FloatingActionButton(onClick = { }) {
                    Icon(Icons.Default.Pets, "Nuevo paciente")
                }
            }
        }
    ) { paddingValues ->
        when (destinoActual) {
            "pacientes" -> PantallaPacientesContent_mp(
                contactos = contactos,
                onFavorito = { id ->
                    contactos = contactos.map { c ->
                        if (c.id == id) c.copy(favorito = !c.favorito) else c
                    }
                },
                modifier = Modifier.padding(paddingValues)
            )
            "frecuentes" -> PantallaFrecuentesContent_mp(
                favoritos = contactos.filter { it.favorito },
                modifier = Modifier.padding(paddingValues)
            )
            "clinica" -> PantallaClinicaContent_mp(
                modifier = Modifier.padding(paddingValues)
            )
        }
    }
}

@Composable
private fun PantallaPacientesContent_mp(
    contactos: List<Contacto_mp>,
    onFavorito: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(contactos, key = { it.id }) { contacto ->
            TarjetaContacto_mp(
                contacto = contacto,
                onFavorito = { onFavorito(contacto.id) }
            )
        }
        item { Spacer(Modifier.height(80.dp)) }
    }
}

@Composable
fun PantallaFrecuentesContent_mp(
    favoritos: List<Contacto_mp>,
    modifier: Modifier = Modifier
) {
    if (favoritos.isEmpty()) {
        Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    Icons.Default.FavoriteBorder, null,
                    Modifier.size(56.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    "Sin pacientes frecuentes",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    "Toca el corazón en una ficha veterinaria",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    } else {
        LazyColumn(
            modifier = modifier,
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(favoritos, key = { it.id }) { contacto ->
                TarjetaContacto_mp(contacto = contacto)
            }
        }
    }
}

@Composable
fun PantallaClinicaContent_mp(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                Icons.Default.LocalHospital, null, Modifier.size(80.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(12.dp))
            Text(
                "Clínica Veterinaria Huellitas",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Atención 24 horas · Emergencias y Vacunación",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Paso05_Preview_mp() {
    MaterialTheme { Paso05_NavBarScreen_mp() }
}
