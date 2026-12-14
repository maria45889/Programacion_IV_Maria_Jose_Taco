package com.ute.catalogo.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import coil.compose.AsyncImage
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ute.catalogo.model.ProductoApi
import com.ute.catalogo.viewmodel.DetalleApiViewModel
import com.ute.catalogo.viewmodel.ProductosApiViewModel
import com.ute.catalogo.viewmodel.TemaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaEjerciciosCatalogo(
    onAbrirDetalle: (Int) -> Unit = {},
    vm: ProductosApiViewModel = viewModel()
) {
    val estado by vm.estado.collectAsStateWithLifecycle()
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = estado.busqueda,
            onValueChange = vm::actualizarQuery,
            label = { Text("Buscar productos") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        estado.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        PullToRefreshBox(
            isRefreshing = estado.cargando,
            onRefresh = vm::recargar,
            modifier = Modifier.weight(1f)
        ) {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(estado.productos, key = { it.id }) { producto ->
                    TarjetaProductoApiEjercicio(producto) { onAbrirDetalle(producto.id) }
                }
                if (estado.cargando && estado.productos.isEmpty()) {
                    items(6) { SkeletonBox(Modifier.fillMaxWidth()) }
                }
            }
        }
    }
}

@Composable
private fun TarjetaProductoApiEjercicio(producto: ProductoApi, onClick: () -> Unit) {
    Card(Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(producto.name, style = MaterialTheme.typography.titleMedium)
            Text(producto.category_name)
            Text("$${producto.price} · stock ${producto.stock}")
        }
    }
}

@Composable
fun PantallaDetalleApi(vm: DetalleApiViewModel = viewModel()) {
    val estado by vm.estado.collectAsStateWithLifecycle()
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        when {
            estado.cargando -> Text("Cargando detalle…")
            estado.error != null -> Text(estado.error.orEmpty(), color = MaterialTheme.colorScheme.error)
            else -> estado.producto?.let { producto ->
                Text(producto.name, style = MaterialTheme.typography.headlineSmall)
                Text(producto.category_name)
                Text("Precio: $${producto.price}")
                Text("Stock: ${producto.stock}")
            }
        }
    }
}

@Composable
fun PreferenciaTemaScreen(vm: TemaViewModel = viewModel()) {
    val modoOscuro by vm.modoOscuro.collectAsStateWithLifecycle()
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Modo oscuro")
        Switch(checked = modoOscuro, onCheckedChange = { vm.toggleTema() })
        Text(if (modoOscuro) "Preferencia oscura guardada" else "Preferencia clara guardada")
    }
}

@Composable
fun SkeletonBox(modifier: Modifier = Modifier) {
    val transicion = rememberInfiniteTransition(label = "skeleton")
    val opacidad by transicion.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.8f,
        animationSpec = infiniteRepeatable(tween(700), repeatMode = RepeatMode.Reverse),
        label = "skeleton-alpha"
    )
    Box(modifier.height(96.dp).alpha(opacidad).background(Color.LightGray))
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun DemoSharedElement(imageUrl: String, productName: String) {
    var detalle by remember { mutableStateOf(false) }
    SharedTransitionLayout {
        AnimatedContent(targetState = detalle, label = "detalle-producto") { mostrarDetalle ->
            val scope = this
            Column(
                Modifier.fillMaxSize().padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                AsyncImage(
                    model = imageUrl,
                    contentDescription = productName,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(if (mostrarDetalle) 260.dp else 120.dp)
                        .sharedElement(
                            rememberSharedContentState(key = "producto-imagen-1"),
                            animatedVisibilityScope = scope
                        )
                )
                Text(if (mostrarDetalle) "Detalle del producto" else productName)
                Button(onClick = { detalle = !detalle }) {
                    Text(if (mostrarDetalle) "Volver al catálogo" else "Ver detalle")
                }
            }
        }
    }
}
