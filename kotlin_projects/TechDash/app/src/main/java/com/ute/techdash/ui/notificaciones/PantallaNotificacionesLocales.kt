package com.ute.techdash.ui.notificaciones

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Slider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.ute.techdash.notificaciones.NotificacionesHelper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaNotificacionesLocales() {
    val context = LocalContext.current
    var permisoConcedido by remember {
        mutableStateOf(
            Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
        )
    }
    var progreso by remember { mutableFloatStateOf(0f) }
    val permisoLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { permisoConcedido = it }

    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !permisoConcedido) {
            permisoLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Notificaciones locales") }) }) { padding ->
        Column(
            Modifier.padding(padding).fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (!permisoConcedido) {
                Text("Concede el permiso para mostrar notificaciones.")
            }
            Button(
                onClick = { NotificacionesHelper.simple(context) },
                enabled = permisoConcedido,
                modifier = Modifier.fillMaxWidth()
            ) { Text("Notificación simple") }
            Button(
                onClick = { NotificacionesHelper.expandible(context) },
                enabled = permisoConcedido,
                modifier = Modifier.fillMaxWidth()
            ) { Text("Notificación expandible") }
            Button(
                onClick = { NotificacionesHelper.conBotones(context) },
                enabled = permisoConcedido,
                modifier = Modifier.fillMaxWidth()
            ) { Text("Notificación con botones") }
            Text("Progreso de descarga: ${progreso.toInt()}%")
            Slider(
                value = progreso,
                onValueChange = {
                    progreso = it
                    if (permisoConcedido) {
                        NotificacionesHelper.progreso(context, it.toInt())
                    }
                },
                valueRange = 0f..100f,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
