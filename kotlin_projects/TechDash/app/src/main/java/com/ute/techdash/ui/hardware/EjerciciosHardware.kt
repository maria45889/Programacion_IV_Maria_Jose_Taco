package com.ute.techdash.ui.hardware

import android.content.Context
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ute.techdash.ui.hardware.gps.UbicacionDato
import com.ute.techdash.ui.hardware.sensores.SensoresRepository
import com.ute.techdash.ui.hardware.sensores.DatoAcelerometro
import com.ute.techdash.ui.hardware.sensores.DatoGiroscopio
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class CronometroViewModel : ViewModel() {
    private val _segundos = MutableStateFlow(0)
    val segundos: StateFlow<Int> = _segundos.asStateFlow()

    init {
        viewModelScope.launch {
            while (isActive) {
                delay(1_000)
                _segundos.update { it + 1 }
            }
        }
    }
}

@Composable
fun PantallaCronometro(vm: CronometroViewModel = viewModel()) {
    val segundos by vm.segundos.collectAsStateWithLifecycle()
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Tiempo activo: $segundos s", style = MaterialTheme.typography.headlineMedium)
        Text("El ViewModel conserva el estado al rotar y cancela el contador al destruirse.")
    }
}

@Composable
fun PantallaEstadoRotacion() {
    var valorRecordado by remember { mutableStateOf("") }
    var valorGuardado by rememberSaveable { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        TextField(valorRecordado, { valorRecordado = it }, label = { Text("remember: se pierde al recrear") })
        TextField(valorGuardado, { valorGuardado = it }, label = { Text("rememberSaveable: se restaura") })
    }
}

@OptIn(FlowPreview::class)
fun SensoresRepository.contadorSacudidas(): Flow<Unit> = flow {
    var inicio: Long? = null
    var yaContada = false
    acelerometroFlow().collect { lectura ->
        val ahora = android.os.SystemClock.elapsedRealtime()
        if (lectura.magnitud > 25f) {
            val desde = inicio ?: ahora.also { inicio = it }
            if (!yaContada && ahora - desde >= 100L) {
                emit(Unit)
                yaContada = true
            }
        } else {
            inicio = null
            yaContada = false
        }
    }
}.debounce(300)

@Composable
fun PantallaSacudidas(context: Context) {
    var conteo by remember { mutableIntStateOf(0) }
    LaunchedEffect(context) {
        SensoresRepository(context).contadorSacudidas().collect { conteo++ }
    }
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Sacudidas detectadas: $conteo", style = MaterialTheme.typography.headlineSmall)
        Text("La lectura supera 25 m/s² y debounce evita contar varias muestras juntas.")
    }
}

@Composable
fun PantallaBrujula(context: Context) {
    var angulo by remember { mutableFloatStateOf(0f) }
    LaunchedEffect(context) {
        SensoresRepository(context).giroscopioFlow().collect { lectura: DatoGiroscopio ->
            angulo = (angulo + Math.toDegrees(lectura.z.toDouble() * 0.06).toFloat()) % 360f
        }
    }
    Canvas(Modifier.fillMaxSize().padding(32.dp)) {
        rotate(-angulo) {
            drawLine(
                color = Color.Red,
                start = Offset(size.width / 2f, size.height * 0.2f),
                end = Offset(size.width / 2f, size.height * 0.8f),
                strokeWidth = 8f
            )
        }
    }
}

@Composable
fun MapaHistorialUbicaciones(historial: List<UbicacionDato>, actual: UbicacionDato?) {
    val puntos = historial.map { com.google.android.gms.maps.model.LatLng(it.latitud, it.longitud) }
    com.google.maps.android.compose.GoogleMap(Modifier.fillMaxSize()) {
        if (puntos.size > 1) com.google.maps.android.compose.Polyline(points = puntos, color = Color.Blue, width = 8f)
        actual?.let {
            com.google.maps.android.compose.Marker(
                state = com.google.maps.android.compose.MarkerState(
                    position = com.google.android.gms.maps.model.LatLng(it.latitud, it.longitud)
                ),
                title = "Ubicación actual"
            )
        }
    }
}
