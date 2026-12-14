package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ute.componentes.models.contactosDeMuestra_mp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Paso04_ScaffoldScreen_mp() {
    var contactos by remember { mutableStateOf(contactosDeMuestra_mp) }
    var busqueda by remember { mutableStateOf("") }
    var filtro by remember { mutableStateOf("Todos") }
    var mostrarFab by remember { mutableStateOf(false) }

    val contactosFiltrados = contactos
        .filter { c -> if (filtro == "Frecuentes") c.favorito else true }
        .filter { c ->
            busqueda.isBlank() ||
                c.nombre.contains(busqueda, ignoreCase = true) ||
                c.mascota.contains(busqueda, ignoreCase = true)
        }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Pacientes Huellitas (${contactos.size})",
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(onClick = {
                        filtro = if (filtro == "Frecuentes") "Todos" else "Frecuentes"
                    }) {
                        Icon(
                            imageVector = if (filtro == "Frecuentes") Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Filtrar frecuentes",
                            tint = if (filtro == "Frecuentes") MaterialTheme.colorScheme.error
                            else MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { mostrarFab = true }) {
                Icon(Icons.Default.Pets, contentDescription = "Nuevo paciente")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier.padding(paddingValues).fillMaxSize()
        ) {
            OutlinedTextField(
                value = busqueda,
                onValueChange = { busqueda = it },
                placeholder = { Text("Buscar tutor o mascota...") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                trailingIcon = {
                    if (busqueda.isNotEmpty())
                        IconButton(onClick = { busqueda = "" }) {
                            Icon(Icons.Default.Clear, "Limpiar")
                        }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                items(listOf("Todos", "Frecuentes")) { opcion ->
                    FilterChip(
                        selected = filtro == opcion,
                        onClick = { filtro = opcion },
                        label = { Text(opcion) },
                        leadingIcon = if (filtro == opcion) {
                            {
                                Icon(
                                    Icons.Default.Check, null,
                                    Modifier.size(FilterChipDefaults.IconSize)
                                )
                            }
                        } else null
                    )
                }
            }

            Spacer(Modifier.height(4.dp))

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    Text(
                        "${contactosFiltrados.size} resultado(s)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }
                items(contactosFiltrados, key = { it.id }) { contacto ->
                    TarjetaContacto_mp(
                        contacto = contacto,
                        onFavorito = {
                            contactos = contactos.map { c ->
                                if (c.id == contacto.id) c.copy(favorito = !c.favorito) else c
                            }
                        }
                    )
                }
                item { Spacer(Modifier.height(80.dp)) }
            }
        }
    }

    if (mostrarFab) {
        AlertDialog(
            onDismissRequest = { mostrarFab = false },
            title = { Text("Nuevo paciente veterinario") },
            text = { Text("Esta función se conectará con el formulario de registro en el Paso 6.") },
            confirmButton = {
                TextButton(onClick = { mostrarFab = false }) { Text("OK") }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun Paso04_Preview_mp() {
    MaterialTheme { Paso04_ScaffoldScreen_mp() }
}
