package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

// Función _mp: cálculo de compra de productos/servicios veterinarios
fun calcularCompra_mp(
    precio: Double,
    cantidad: Int,
    tipoCliente: Int
): Double {
    val subtotal = precio * cantidad

    // 1 = Particular, 2 = Plan Huellitas (5%), 3 = VIP Veterinaria (15%)
    val porcentajeCliente = when (tipoCliente) {
        1 -> 0.0
        2 -> 0.05
        3 -> 0.15
        else -> 0.0
    }

    // Descuento adicional del 5% si el total supera $200 en farmacia/petshop
    val porcentajeAdicional = if (subtotal > 200.0) 0.05 else 0.0
    val montoDescuento = subtotal * (porcentajeCliente + porcentajeAdicional)
    return subtotal - montoDescuento
}

@Composable
fun CalculadoraCompra_mp() {
    var precioTexto by remember { mutableStateOf("") }
    var cantidadTexto by remember { mutableStateOf("") }
    var tipoClienteTexto by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }
    var esError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Caja · Veterinaria Huellitas", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            value = precioTexto,
            onValueChange = { precioTexto = it },
            label = { Text("Precio del servicio o producto ($)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = cantidadTexto,
            onValueChange = { cantidadTexto = it },
            label = { Text("Cantidad") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = tipoClienteTexto,
            onValueChange = { tipoClienteTexto = it },
            label = { Text("Tipo tutor (1=Particular, 2=Plan, 3=VIP)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(4.dp))

        Button(
            onClick = {
                val precio = precioTexto.toDoubleOrNull()
                val cantidad = cantidadTexto.toIntOrNull()
                val tipoCliente = tipoClienteTexto.toIntOrNull()

                if (precio == null || precio <= 0 || cantidad == null || cantidad <= 0 || tipoCliente == null || tipoCliente !in 1..3) {
                    esError = true
                    resultado = "Ingresa valores válidos (tipo tutor 1, 2 o 3)"
                } else {
                    esError = false
                    val total = calcularCompra_mp(precio, cantidad, tipoCliente)
                    resultado = "Total veterinaria a pagar: $%.2f".format(total)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular total")
        }

        if (resultado.isNotEmpty()) {
            Text(
                text = resultado,
                style = MaterialTheme.typography.titleMedium,
                color = if (esError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
            )
        }
    }
}
