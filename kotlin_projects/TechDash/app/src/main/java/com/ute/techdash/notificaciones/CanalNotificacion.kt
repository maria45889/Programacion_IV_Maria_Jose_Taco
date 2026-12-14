package com.ute.techdash.notificaciones

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

object CanalNotificacion {
    const val GENERAL = "canal_general"
    const val RECORDATORIOS = "canal_recordatorios"
    const val DESCARGAS = "canal_descargas"
}

fun crearCanalesNotificacion(context: Context) {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return

    val manager = context.getSystemService(NotificationManager::class.java)
    manager.createNotificationChannels(
        listOf(
            NotificationChannel(
                CanalNotificacion.GENERAL,
                "General",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply { description = "Notificaciones generales de TechDash" },
            NotificationChannel(
                CanalNotificacion.RECORDATORIOS,
                "Recordatorios",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Recordatorios de tareas"
                enableVibration(true)
            },
            NotificationChannel(
                CanalNotificacion.DESCARGAS,
                "Descargas",
                NotificationManager.IMPORTANCE_LOW
            ).apply { description = "Progreso de descargas" }
        )
    )
}
