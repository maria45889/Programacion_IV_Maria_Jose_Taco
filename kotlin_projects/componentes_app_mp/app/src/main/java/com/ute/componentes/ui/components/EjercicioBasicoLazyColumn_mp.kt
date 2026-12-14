package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

// Ejercicio básico _mp: lista de turnos veterinarios
@Composable
fun EjercicioBasicoLazyColumn_mp() {
    val turnos = (1..20).toList()

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(turnos) { turno ->
            val esConsultaGeneral = turno % 2 == 0
            Text(
                text = "Turno #$turno → ${if (esConsultaGeneral) "Consulta General" else "Vacunación"}",
                color = if (esConsultaGeneral) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.error
            )
        }
    }
}
