package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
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

// Ejercicio básico _mp: conteo de turnos pares (consultorio A) e impares (consultorio B)
@Composable
fun EjercicioBasicoTextFieldConteo_mp() {
    var limiteTexto by remember { mutableStateOf("") }
    val limite = limiteTexto.toIntOrNull() ?: 0

    var consultorioA = 0
    var consultorioB = 0
    for (turno in 1..limite) {
        if (turno % 2 == 0) consultorioA++ else consultorioB++
    }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Turnos de atención veterinaria", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            value = limiteTexto,
            onValueChange = { limiteTexto = it },
            label = { Text("Cantidad de turnos del día...") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        if (limite <= 0) {
            Text(
                text = "Escribe una cantidad de turnos mayor a 0",
                color = MaterialTheme.colorScheme.error
            )
        } else {
            Text("Turnos 1..$limite → Consultorio A (pares): $consultorioA, Consultorio B (impares): $consultorioB")
        }
    }
}
