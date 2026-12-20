// MainActivity.kt
package com.ute.helloword

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MiApp()
            }
        }
    }
}

@Composable
fun MiApp() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            HeaderVeterinaria()
            SeccionBienvenida()
            SeccionServicios()
            SeccionLayoutsVeterinaria()
        }
    }
}

@Composable
fun HeaderVeterinaria() {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "🐾 Consultorio Veterinario 🐾",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Dra. María José Taco",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun SeccionBienvenida() {
    var mensaje by remember { mutableStateOf("¡Bienvenido al Consultorio Veterinario de María José Taco!") }
    var contadorMascotas by remember { mutableIntStateOf(0) }

    ElevatedCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = mensaje,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "Mascotas atendidas hoy: $contadorMascotas",
                style = MaterialTheme.typography.bodyLarge,
                fontSize = 18.sp
            )

            Spacer(Modifier.height(20.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = {
                        contadorMascotas++
                        mensaje = "¡Mascota #$contadorMascotas registrada con éxito por María José Taco!"
                    }
                ) {
                    Text("Registrar Atención 🐶")
                }

                OutlinedButton(
                    onClick = {
                        contadorMascotas = 0
                        mensaje = "¡Bienvenido al Consultorio Veterinario de María José Taco!"
                    }
                ) {
                    Text("Reiniciar 🔄")
                }
            }
        }
    }
}

@Composable
fun SeccionServicios() {
    Text(
        text = "Servicios Veterinarios Disponibles",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color.LightGray, RoundedCornerShape(12.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TarjetasServicio("🩺 Consulta Médica General", Color(0xFFE3F2FD))
        TarjetasServicio("🔬 Exámenes de Laboratorio", Color(0xFFE8F5E9))
        TarjetasServicio("💉 Vacunación y Desparasitación", Color(0xFFFFF3E0))
        TarjetasServicio("🩻 Radiología e Imagenología", Color(0xFFF3E5F5))
    }
}

@Composable
private fun TarjetasServicio(titulo: String, colorFondo: Color) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(44.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(colorFondo),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            text = titulo,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 12.dp)
        )
    }
}

@Composable
fun SeccionLayoutsVeterinaria() {
    Text(
        text = "Gestión de Pacientes y Capas (Row & Box)",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary
    )

    // Ejemplo de Row con proporciones de espacio para urgencias/prioridad
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .clip(RoundedCornerShape(8.dp))
    ) {
        Box(
            Modifier
                .weight(1f)
                .fillMaxHeight()
                .background(Color(0xFF81C784)),
            contentAlignment = Alignment.Center
        ) {
            Text("General", fontWeight = FontWeight.Bold, color = Color.White)
        }
        Box(
            Modifier
                .weight(1f)
                .fillMaxHeight()
                .background(Color(0xFFFFB74D)),
            contentAlignment = Alignment.Center
        ) {
            Text("Prioritario", fontWeight = FontWeight.Bold, color = Color.White)
        }
        Box(
            Modifier
                .weight(1f)
                .fillMaxHeight()
                .background(Color(0xE5E57373)),
            contentAlignment = Alignment.Center
        ) {
            Text("Urgencia", fontWeight = FontWeight.Bold, color = Color.White)
        }
    }

    // Ejemplo de Box con superposición de capas
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF0D47A1)),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(45.dp)
                .background(Color(0xFF42A5F5))
                .align(Alignment.TopStart)
        )
        Text(
            text = "📍 Dra. María José Taco - Atención 24/7",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MiAppPreview() {
    MaterialTheme {
        MiApp()
    }
}
