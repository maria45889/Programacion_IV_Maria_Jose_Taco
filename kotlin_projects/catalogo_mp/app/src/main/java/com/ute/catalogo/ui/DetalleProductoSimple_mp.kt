package com.ute.catalogo.ui

// ui/DetalleProductoSimple_mp.kt

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun DetalleProductoSimple_mp(productoId: Int, onVolver: () -> Unit) {
    val producto = com.ute.catalogo.model.productosDeMuestra_mp
        .find { it.id == productoId }

    Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
        if (producto == null) {
            Text("Producto veterinario #$productoId no encontrado")
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    producto.nombre,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text("Categoría veterinaria: ${producto.categoria}")
                Text(
                    "Precio: $${"%.2f".format(producto.precio)}",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text("Stock disponible: ${producto.stock}")
                OutlinedButton(onClick = onVolver, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.ArrowBack, null)
                    Spacer(Modifier.width(8.dp))
                    Text("Volver al catálogo veterinario")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetalleProductoSimple_Preview_mp() {
    MaterialTheme { Paso03_NavigationScreenTaco_mp() }
}
