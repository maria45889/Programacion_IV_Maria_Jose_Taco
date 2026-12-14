package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

// Ejercicio básico _mp: Scaffold mínimo veterinario
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EjercicioBasicoScaffold_mp() {
    var peso1 by remember { mutableStateOf("") }
    var peso2 by remember { mutableStateOf("") }
    val promedio = ((peso1.toDoubleOrNull() ?: 0.0) + (peso2.toDoubleOrNull() ?: 0.0)) / 2.0

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Control de peso · Veterinaria") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                peso1,
                { peso1 = it },
                label = { Text("Peso inicial (kg)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            OutlinedTextField(
                peso2,
                { peso2 = it },
                label = { Text("Peso actual (kg)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            Text(
                if (promedio >= 5.0) "Estado estable ✓ (${"%.2f".format(promedio)} kg)"
                else "Seguimiento recomendado (${"%.2f".format(promedio)} kg)"
            )
        }
    }
}
