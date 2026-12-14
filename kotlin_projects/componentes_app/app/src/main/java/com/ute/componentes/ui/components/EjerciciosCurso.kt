package com.ute.componentes.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun E01_ContadorHistorial() {
    var valor by remember { mutableIntStateOf(0) }
    var historial by remember { mutableStateOf(listOf<Int>()) }
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Contador: $valor", style = MaterialTheme.typography.headlineMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { valor++; historial = (historial + valor).takeLast(5) }) { Text("+") }
            Button(onClick = { valor--; historial = (historial + valor).takeLast(5) }) { Text("−") }
            TextButton(onClick = { valor = 0; historial = emptyList() }) { Text("Reset") }
        }
        Text(if (historial.isEmpty()) "Historial vacío" else historial.joinToString(" → "))
    }
}

private enum class EstadoSemaforo { ROJO, AMARILLO, VERDE }

@Composable
fun E02_Semaforo() {
    var estado by remember { mutableStateOf(EstadoSemaforo.ROJO) }
    val estados = EstadoSemaforo.entries
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        estados.forEach { color ->
            val activo = color == estado
            androidx.compose.foundation.layout.Box(
                Modifier.height(64.dp).fillMaxWidth(0.35f)
                    .background(color.color(), CircleShape).alpha(if (activo) 1f else 0.3f)
            )
        }
        Text(estado.name)
        Button(onClick = { estado = estados[(estado.ordinal + 1) % estados.size] }) {
            Text("Cambiar")
        }
    }
}

private fun EstadoSemaforo.color(): Color = when (this) {
    EstadoSemaforo.ROJO -> Color.Red
    EstadoSemaforo.AMARILLO -> Color.Yellow
    EstadoSemaforo.VERDE -> Color.Green
}

@Composable
fun E03_Votacion() {
    val opciones = remember { listOf("Compose", "Kotlin", "Android", "Multiplatform") }
    val votos = remember { mutableStateMapOf<String, Int>().apply { opciones.forEach { put(it, 0) } } }
    val total = votos.values.sum()
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        opciones.forEach { opcion ->
            OpcionVotacion(opcion, votos[opcion] ?: 0, total) {
                votos[opcion] = (votos[opcion] ?: 0) + 1
            }
        }
    }
}

@Composable
private fun OpcionVotacion(texto: String, votos: Int, total: Int, onVotar: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("$texto: $votos")
            Button(onClick = onVotar) { Text("Votar") }
        }
        LinearProgressIndicator(
            progress = { if (total == 0) 0f else votos.toFloat() / total },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun E04_Onboarding() {
    var paso by remember { mutableIntStateOf(0) }
    var idioma by remember { mutableStateOf("Español") }
    val notificaciones = remember { mutableStateMapOf("Marketing" to false, "Novedades" to false, "Alertas" to true) }
    val nombres = listOf("Bienvenida", "Perfil", "Idioma", "Notificaciones", "Listo")
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Paso ${paso + 1} de ${nombres.size}: ${nombres[paso]}", style = MaterialTheme.typography.titleLarge)
        when (paso) {
            0 -> Text("Te damos la bienvenida.")
            1 -> Text("Configura tus preferencias.")
            2 -> Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Español", "English", "Português").forEach { opcion ->
                    FilterChip(selected = idioma == opcion, onClick = { idioma = opcion }, label = { Text(opcion) })
                }
            }
            3 -> notificaciones.keys.toList().forEach { nombre ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = notificaciones[nombre] == true, onCheckedChange = { notificaciones[nombre] = it })
                    Text(nombre)
                }
            }
            else -> Text("Idioma: $idioma. Preferencias guardadas.")
        }
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            nombres.indices.forEach { indice -> Text(if (indice == paso) "●" else "○") }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            TextButton(onClick = { paso = (paso - 1).coerceAtLeast(0) }, enabled = paso > 0) { Text("Anterior") }
            Button(onClick = { paso = (paso + 1).coerceAtMost(nombres.lastIndex) }) {
                Text(if (paso == nombres.lastIndex) "Finalizar" else "Siguiente")
            }
        }
    }
}

private data class TareaDemo(val id: Int, val texto: String, val completada: Boolean, val prioridad: Int)
private enum class FiltroTarea { TODAS, PENDIENTES, COMPLETADAS }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun E05_Tareas() {
    val tareas = remember { mutableStateListOf<TareaDemo>() }
    var siguienteId by remember { mutableIntStateOf(1) }
    var mostrarDialogo by remember { mutableStateOf(false) }
    var texto by remember { mutableStateOf("") }
    var prioridad by remember { mutableIntStateOf(1) }
    var filtro by remember { mutableStateOf(FiltroTarea.TODAS) }
    val visibles = tareas.filter {
        when (filtro) {
            FiltroTarea.TODAS -> true
            FiltroTarea.PENDIENTES -> !it.completada
            FiltroTarea.COMPLETADAS -> it.completada
        }
    }
    Scaffold(
        topBar = { TopAppBar(title = { Text("Tareas") }) },
        floatingActionButton = { FloatingActionButton(onClick = { mostrarDialogo = true }) { Text("+") } }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                FiltroTarea.entries.forEach { opcion ->
                    FilterChip(selected = filtro == opcion, onClick = { filtro = opcion }, label = { Text(opcion.name) })
                }
            }
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(visibles, key = { it.id }) { tarea ->
                    Card(Modifier.fillMaxWidth()) {
                        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(tarea.completada, onCheckedChange = { completada ->
                                val index = tareas.indexOfFirst { it.id == tarea.id }
                                if (index >= 0) tareas[index] = tarea.copy(completada = completada)
                            })
                            Text("${tarea.texto} · prioridad ${tarea.prioridad}")
                        }
                    }
                }
            }
        }
    }
    if (mostrarDialogo) {
        AlertDialog(
            onDismissRequest = { mostrarDialogo = false },
            title = { Text("Nueva tarea") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(texto, { texto = it }, label = { Text("Tarea") }, singleLine = true)
                    Text("Prioridad: $prioridad")
                    Slider(value = prioridad.toFloat(), onValueChange = { prioridad = it.toInt().coerceIn(1, 3) }, valueRange = 1f..3f, steps = 1)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    if (texto.isNotBlank()) tareas.add(TareaDemo(siguienteId++, texto.trim(), false, prioridad))
                    texto = ""
                    mostrarDialogo = false
                }) { Text("Agregar") }
            },
            dismissButton = { TextButton(onClick = { mostrarDialogo = false }) { Text("Cancelar") } }
        )
    }
}

@Composable
fun E06_Perfil() {
    var nombre by remember { mutableStateOf("") }
    var bio by remember { mutableStateOf("") }
    var website by remember { mutableStateOf("") }
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val valido = nombre.isNotBlank() && (website.isBlank() || website.startsWith("https://"))
    Scaffold(snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(nombre, { nombre = it }, label = { Text("Nombre") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(bio, { bio = it.take(500) }, label = { Text("Biografía") }, maxLines = 4, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(
                website, { website = it }, label = { Text("Sitio web (https://)") },
                isError = website.isNotBlank() && !website.startsWith("https://"),
                supportingText = { if (website.isNotBlank() && !website.startsWith("https://")) Text("La URL debe comenzar con https://") },
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                enabled = valido,
                onClick = { scope.launch { snackbar.showSnackbar("Perfil guardado") } }
            ) { Text("Guardar") }
        }
    }
}

private data class ProductoDemo(val id: Int, val nombre: String, val precio: Double)
private data class ItemCarrito(val producto: ProductoDemo, val cantidad: Int)

@Composable
fun E07_Carrito() {
    val productos = remember { listOf(ProductoDemo(1, "Cuaderno", 3.5), ProductoDemo(2, "Lápiz", 0.75), ProductoDemo(3, "Mochila", 24.0)) }
    val carrito = remember { mutableStateListOf<ItemCarrito>() }
    var pestana by remember { mutableIntStateOf(0) }
    val total = carrito.sumOf { it.producto.precio * it.cantidad }
    Scaffold(bottomBar = {
        NavigationBar {
            NavigationBarItem(selected = pestana == 0, onClick = { pestana = 0 }, icon = { Icon(Icons.Default.ShoppingCart, null) }, label = { Text("Catálogo") })
            NavigationBarItem(selected = pestana == 1, onClick = { pestana = 1 }, icon = { Icon(Icons.Default.ShoppingCart, null) }, label = { Text("Carrito (${carrito.sumOf { it.cantidad }})") })
        }
    }) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            if (pestana == 0) {
                items(productos, key = { it.id }) { producto ->
                    Card(Modifier.fillMaxWidth()) {
                        Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("${producto.nombre} · $${"%.2f".format(producto.precio)}")
                            Button(onClick = {
                                val existente = carrito.firstOrNull { it.producto.id == producto.id }
                                if (existente == null) carrito.add(ItemCarrito(producto, 1))
                                else {
                                    val index = carrito.indexOf(existente)
                                    carrito[index] = existente.copy(cantidad = existente.cantidad + 1)
                                }
                            }) { Text("Agregar") }
                        }
                    }
                }
            } else {
                items(carrito, key = { it.producto.id }) { item ->
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("${item.producto.nombre} × ${item.cantidad}")
                        TextButton(onClick = {
                            if (item.cantidad > 1) {
                                val index = carrito.indexOf(item)
                                carrito[index] = item.copy(cantidad = item.cantidad - 1)
                            } else carrito.remove(item)
                        }) { Text("−") }
                    }
                }
                item { Text("Total: $${"%.2f".format(total)}", style = MaterialTheme.typography.titleLarge) }
            }
        }
    }
}

private data class ElementoMultimediaDemo(val id: Int, val nombre: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun E08_SwipeToDismiss() {
    val elementos = remember { mutableStateListOf(ElementoMultimediaDemo(1, "Imagen 1"), ElementoMultimediaDemo(2, "Video 1"), ElementoMultimediaDemo(3, "Imagen 2")) }
    var pendiente by remember { mutableStateOf<ElementoMultimediaDemo?>(null) }
    LazyColumn(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(elementos, key = { it.id }) { elemento ->
            val estado = rememberSwipeToDismissBoxState(
                confirmValueChange = { valor ->
                    if (valor == SwipeToDismissBoxValue.EndToStart) pendiente = elemento
                    false
                }
            )
            SwipeToDismissBox(
                state = estado,
                backgroundContent = {
                    androidx.compose.foundation.layout.Box(
                        Modifier.fillMaxSize().background(MaterialTheme.colorScheme.errorContainer).padding(16.dp),
                        contentAlignment = Alignment.CenterEnd
                    ) {
                        Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = MaterialTheme.colorScheme.error)
                    }
                },
                content = {
                    Card(Modifier.fillMaxWidth()) {
                        Text(elemento.nombre, Modifier.padding(20.dp))
                    }
                }
            )
        }
    }
    pendiente?.let { elemento ->
        AlertDialog(
            onDismissRequest = { pendiente = null },
            title = { Text("Eliminar elemento") },
            text = { Text("¿Deseas eliminar ${elemento.nombre}?") },
            confirmButton = {
                TextButton(onClick = { elementos.remove(elemento); pendiente = null }) { Text("Eliminar") }
            },
            dismissButton = { TextButton(onClick = { pendiente = null }) { Text("Cancelar") } }
        )
    }
}
