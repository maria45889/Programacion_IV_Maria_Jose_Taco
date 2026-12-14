package com.ute.componentes.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.ute.componentes.models.Contacto_mp
import com.ute.componentes.models.contactosDeMuestra_mp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Paso06_DialogosScreen_mp() {
    var contactos by remember { mutableStateOf(contactosDeMuestra_mp) }
    var busqueda by remember { mutableStateOf("") }
    var filtro by remember { mutableStateOf("Todos") }
    var destinoActual by remember { mutableStateOf("pacientes") }

    var mostrarNuevo by remember { mutableStateOf(false) }
    var pacienteAEliminar by remember { mutableStateOf<Contacto_mp?>(null) }

    var mensajeSnack by remember { mutableStateOf<String?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(mensajeSnack) {
        mensajeSnack?.let {
            snackbarHostState.showSnackbar(it)
            mensajeSnack = null
        }
    }

    val contactosFiltrados = contactos
        .filter { c -> if (filtro == "Frecuentes") c.favorito else true }
        .filter { c ->
            busqueda.isBlank() ||
                c.nombre.contains(busqueda, ignoreCase = true) ||
                c.mascota.contains(busqueda, ignoreCase = true)
        }

    val destinos = listOf(
        DestinoNav_mp("pacientes", "Pacientes", Icons.Filled.Pets, Icons.Outlined.Pets),
        DestinoNav_mp("frecuentes", "Frecuentes", Icons.Filled.Favorite, Icons.Outlined.FavoriteBorder),
        DestinoNav_mp("clinica", "Clínica", Icons.Filled.LocalHospital, Icons.Outlined.LocalHospital),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Veterinaria (${contactos.size})", fontWeight = FontWeight.Bold)
                },
                actions = {
                    IconButton(onClick = {
                        filtro = if (filtro == "Frecuentes") "Todos" else "Frecuentes"
                    }) {
                        Icon(
                            imageVector = if (filtro == "Frecuentes") Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Filtrar frecuentes",
                            tint = if (filtro == "Frecuentes") MaterialTheme.colorScheme.error
                            else MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            NavigationBar {
                destinos.forEach { destino ->
                    val sel = destinoActual == destino.ruta
                    NavigationBarItem(
                        selected = sel,
                        onClick = { destinoActual = destino.ruta },
                        icon = {
                            Icon(
                                if (sel) destino.iconoActivo else destino.iconoInactivo,
                                destino.etiqueta
                            )
                        },
                        label = { Text(destino.etiqueta) }
                    )
                }
            }
        },
        floatingActionButton = {
            if (destinoActual == "pacientes") {
                FloatingActionButton(onClick = { mostrarNuevo = true }) {
                    Icon(Icons.Default.Pets, "Nuevo paciente")
                }
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        when (destinoActual) {
            "pacientes" -> ContenidoPacientes_mp(
                contactos = contactosFiltrados,
                busqueda = busqueda,
                filtro = filtro,
                onBusqueda = { busqueda = it },
                onFiltro = { filtro = it },
                onFavorito = { id ->
                    contactos = contactos.map { c ->
                        if (c.id == id) c.copy(favorito = !c.favorito) else c
                    }
                },
                onLlamar = { nombre -> mensajeSnack = "📞 Llamando a tutor $nombre..." },
                onEliminar = { contacto -> pacienteAEliminar = contacto },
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

    if (mostrarNuevo) {
        DialogNuevoPaciente_mp(
            onDismiss = { mostrarNuevo = false },
            onGuardar = { nuevo ->
                contactos = contactos + nuevo
                mostrarNuevo = false
                mensajeSnack = "✅ ${nuevo.mascota} (${nuevo.nombre}) registrado"
            }
        )
    }

    pacienteAEliminar?.let { contacto ->
        AlertDialog(
            onDismissRequest = { pacienteAEliminar = null },
            icon = {
                Icon(Icons.Default.Warning, null, tint = MaterialTheme.colorScheme.error)
            },
            title = { Text("Eliminar ficha veterinaria") },
            text = {
                Text("¿Seguro que deseas eliminar a ${contacto.nombre} (${contacto.mascota})? Esta acción no se puede deshacer.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        contactos = contactos.filter { it.id != contacto.id }
                        mensajeSnack = "🗑 Ficha de ${contacto.nombre} eliminada"
                        pacienteAEliminar = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) { Text("Eliminar") }
            },
            dismissButton = {
                OutlinedButton(onClick = { pacienteAEliminar = null }) { Text("Cancelar") }
            }
        )
    }
}

@Composable
private fun ContenidoPacientes_mp(
    contactos: List<Contacto_mp>,
    busqueda: String,
    filtro: String,
    onBusqueda: (String) -> Unit,
    onFiltro: (String) -> Unit,
    onFavorito: (Int) -> Unit,
    onLlamar: (String) -> Unit,
    onEliminar: (Contacto_mp) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        OutlinedTextField(
            value = busqueda,
            onValueChange = onBusqueda,
            placeholder = { Text("Buscar tutor o mascota...") },
            leadingIcon = { Icon(Icons.Default.Search, null) },
            trailingIcon = {
                if (busqueda.isNotEmpty())
                    IconButton(onClick = { onBusqueda("") }) {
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
                    onClick = { onFiltro(opcion) },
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

        if (contactos.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Default.SearchOff, null, Modifier.size(56.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Sin pacientes encontrados",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    Text(
                        "${contactos.size} paciente(s)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }
                items(contactos, key = { it.id }) { contacto ->
                    TarjetaPacienteCompleta_mp(
                        contacto = contacto,
                        onFavorito = { onFavorito(contacto.id) },
                        onLlamar = { onLlamar(contacto.nombre) },
                        onEliminar = { onEliminar(contacto) }
                    )
                }
                item { Spacer(Modifier.height(100.dp)) }
            }
        }
    }
}

@Composable
private fun TarjetaPacienteCompleta_mp(
    contacto: Contacto_mp,
    onFavorito: () -> Unit,
    onLlamar: () -> Unit,
    onEliminar: () -> Unit
) {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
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
                    contacto.nombre.first().uppercase(),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    if (contacto.mascota.isNotBlank()) "${contacto.nombre} · ${contacto.mascota}" else contacto.nombre,
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    contacto.email,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    contacto.telefono,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onFavorito) {
                Icon(
                    if (contacto.favorito) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    null,
                    tint = if (contacto.favorito) MaterialTheme.colorScheme.error
                    else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onLlamar) {
                Icon(Icons.Default.Phone, null, tint = MaterialTheme.colorScheme.primary)
            }
            IconButton(onClick = onEliminar) {
                Icon(Icons.Default.Delete, null, tint = MaterialTheme.colorScheme.error)
            }
        }
    }
}

@Composable
private fun DialogNuevoPaciente_mp(
    onDismiss: () -> Unit,
    onGuardar: (Contacto_mp) -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var mascota by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }

    val nombreValido = nombre.trim().length >= 2
    val mascotaValida = mascota.trim().length >= 2
    val emailValido = email.contains("@") && email.contains(".")
    val telefonoValido = telefono.length >= 7
    val valido = nombreValido && mascotaValida && emailValido && telefonoValido

    Dialog(onDismissRequest = onDismiss) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    "Nuevo paciente veterinario",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre del tutor") },
                    leadingIcon = { Icon(Icons.Default.Person, null) },
                    isError = nombre.isNotEmpty() && !nombreValido,
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )

                OutlinedTextField(
                    value = mascota,
                    onValueChange = { mascota = it },
                    label = { Text("Mascota y especie") },
                    placeholder = { Text("Ej. Luna (Perro)") },
                    leadingIcon = { Icon(Icons.Default.Pets, null) },
                    isError = mascota.isNotEmpty() && !mascotaValida,
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Correo electrónico") },
                    leadingIcon = { Icon(Icons.Default.Email, null) },
                    isError = email.isNotEmpty() && !emailValido,
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next
                    )
                )

                OutlinedTextField(
                    value = telefono,
                    onValueChange = { telefono = it },
                    label = { Text("Teléfono") },
                    leadingIcon = { Icon(Icons.Default.Phone, null) },
                    isError = telefono.isNotEmpty() && !telefonoValido,
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Phone,
                        imeAction = ImeAction.Done
                    )
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onDismiss) { Text("Cancelar") }
                    Spacer(Modifier.width(8.dp))
                    Button(
                        onClick = {
                            onGuardar(
                                Contacto_mp(
                                    id = System.currentTimeMillis().toInt(),
                                    nombre = nombre.trim(),
                                    email = email.trim(),
                                    telefono = telefono.trim(),
                                    mascota = mascota.trim()
                                )
                            )
                        },
                        enabled = valido
                    ) { Text("Guardar") }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Paso06_Preview_mp() {
    MaterialTheme { Paso06_DialogosScreen_mp() }
}
