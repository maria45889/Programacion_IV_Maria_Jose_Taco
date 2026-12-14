package com.ute.techdash.ui.tareas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ute.techdash.data.db.TareaEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaTareas() {
    val context = LocalContext.current
    val vm: TareasViewModel = viewModel(factory = TareasViewModel.factory(context))
    val uiState by vm.uiState.collectAsStateWithLifecycle()
    var mostrarFormulario by remember { mutableStateOf(false) }
    var titulo by remember { mutableStateOf("") }
    var etiqueta by remember { mutableStateOf("") }
    var prioridad by remember { mutableIntStateOf(1) }
    var tareaEliminada by remember { mutableStateOf<TareaEntity?>(null) }
    val snackbar = remember { SnackbarHostState() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Mis tareas", fontWeight = FontWeight.Bold)
                        Text("${uiState.pendientes} pendiente(s)",
                            style = MaterialTheme.typography.labelSmall)
                    }
                },
                actions = {
                    IconButton(onClick = vm::eliminarCompletadas) {
                        Icon(Icons.Default.Delete, contentDescription = "Eliminar completadas")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { mostrarFormulario = true }) {
                Icon(Icons.Default.Add, contentDescription = "Nueva tarea")
            }
        },
        snackbarHost = { SnackbarHost(snackbar) }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            OutlinedTextField(
                value = uiState.busqueda,
                onValueChange = vm::setBusqueda,
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                placeholder = { Text("Buscar tarea...") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
            )
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                items(FiltroTareas.entries.toList()) { filtro ->
                    FilterChip(
                        selected = uiState.filtro == filtro,
                        onClick = { vm.setFiltro(filtro) },
                        label = {
                            Text(
                                when (filtro) {
                                    FiltroTareas.TODAS -> "Todas"
                                    FiltroTareas.PENDIENTES -> "Pendientes"
                                    FiltroTareas.COMPLETADAS -> "Completadas"
                                }
                            )
                        }
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 16.dp)
            ) {
                items(uiState.tareas, key = { it.id }) { tarea ->
                    Card(Modifier.fillMaxWidth()) {
                        Row(
                            Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = tarea.completada,
                                onCheckedChange = { vm.toggleCompletada(tarea) }
                            )
                            Column(Modifier.weight(1f)) {
                                Text(
                                    tarea.titulo,
                                    fontWeight = FontWeight.SemiBold,
                                    textDecoration = if (tarea.completada) {
                                        TextDecoration.LineThrough
                                    } else {
                                        TextDecoration.None
                                    }
                                )
                                Text(
                                    "Prioridad ${tarea.prioridad} · ${tarea.etiqueta.ifBlank { "Sin etiqueta" }}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            IconButton(onClick = { tareaEliminada = tarea; vm.eliminar(tarea) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Eliminar tarea")
                            }
                        }
                    }
                }
            }
        }
    }

    LaunchedEffect(tareaEliminada) {
        tareaEliminada?.let { tarea ->
            val result = snackbar.showSnackbar(
                message = "\"${tarea.titulo}\" eliminada",
                actionLabel = "Deshacer"
            )
            if (result == androidx.compose.material3.SnackbarResult.ActionPerformed) {
                vm.restaurar(tarea)
            }
            tareaEliminada = null
        }
    }

    if (mostrarFormulario) {
        AlertDialog(
            onDismissRequest = { mostrarFormulario = false },
            title = { Text("Nueva tarea") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = titulo,
                        onValueChange = { titulo = it },
                        label = { Text("Título") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = etiqueta,
                        onValueChange = { etiqueta = it },
                        label = { Text("Etiqueta (opcional)") },
                        singleLine = true
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        (1..3).forEach { valor ->
                            FilterChip(
                                selected = prioridad == valor,
                                onClick = { prioridad = valor },
                                label = { Text(valor.toString()) }
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        vm.agregar(titulo, prioridad, etiqueta)
                        titulo = ""
                        etiqueta = ""
                        prioridad = 1
                        mostrarFormulario = false
                    },
                    enabled = titulo.isNotBlank()
                ) { Text("Agregar") }
            },
            dismissButton = {
                TextButton(onClick = { mostrarFormulario = false }) { Text("Cancelar") }
            }
        )
    }
}
