package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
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

fun contarParesImpares_mp(limiteTexto: String): String {
    val limite = limiteTexto.toIntOrNull()
    if (limite == null || limite <= 0) {
        return "Escribe un número de fichas veterinarias mayor a 0"
    }
    var perros = 0
    var gatos = 0
    for (ficha in 1..limite) {
        if (ficha % 2 == 0) perros++ else gatos++
    }
    return "De $limite fichas: $perros sala canina (pares) y $gatos sala felina (impares)"
}

@Composable
fun ConteoConBoton_mp() {
    var limiteTexto by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Distribución de fichas veterinarias", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            value = limiteTexto,
            onValueChange = { limiteTexto = it },
            label = { Text("Total de fichas desde 1 hasta...") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { resultado = contarParesImpares_mp(limiteTexto) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Distribuir fichas")
        }

        if (resultado.isNotEmpty()) {
            Text(
                text = resultado,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
