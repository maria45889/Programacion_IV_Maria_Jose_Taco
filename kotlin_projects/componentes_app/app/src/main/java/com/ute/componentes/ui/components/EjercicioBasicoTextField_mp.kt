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

// Ejercicio básico _mp: promedio de dos controles de peso de mascota (kg)
@Composable
fun EjercicioBasicoTextField_mp() {
    var peso1 by remember { mutableStateOf("") }
    var peso2 by remember { mutableStateOf("") }

    val p1 = peso1.toDoubleOrNull() ?: 0.0
    val p2 = peso2.toDoubleOrNull() ?: 0.0
    val promedio = (p1 + p2) / 2.0

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Control veterinario de peso (kg)", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            value = peso1,
            onValueChange = { peso1 = it },
            label = { Text("Peso consulta 1 (kg)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = peso2,
            onValueChange = { peso2 = it },
            label = { Text("Peso consulta 2 (kg)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Text("Peso promedio: %.2f kg".format(promedio))

        Text(
            text = if (promedio >= 5.0) "Peso en rango saludable ✓" else "Requiere seguimiento nutricional",
            color = if (promedio >= 5.0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
        )
    }
}
