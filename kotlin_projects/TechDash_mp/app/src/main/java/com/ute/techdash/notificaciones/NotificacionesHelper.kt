package com.ute.techdash.notificaciones

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import android.widget.Toast

object NotificacionesHelper {
    const val ID_SIMPLE = 2001
    const val ID_EXPANDIBLE = 2002
    const val ID_ACCIONES = 2003
    const val ID_DESCARGA = 2004

    fun simple(context: Context) {
        publicar(
            context,
            ID_SIMPLE,
            NotificationCompat.Builder(context, CanalNotificacion.GENERAL)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("TechDash")
                .setContentText("Notificación local de ejemplo")
                .setAutoCancel(true)
        )
    }

    fun expandible(context: Context) {
        publicar(
            context,
            ID_EXPANDIBLE,
            NotificationCompat.Builder(context, CanalNotificacion.GENERAL)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Resumen del sistema")
                .setContentText("TechDash está listo")
                .setStyle(
                    NotificationCompat.BigTextStyle()
                        .bigText("Esta notificación puede mostrar más información al expandirla.")
                )
                .setAutoCancel(true)
        )
    }

    fun push(context: Context, titulo: String, mensaje: String) {
        publicar(
            context,
            System.currentTimeMillis().toInt(),
            NotificationCompat.Builder(context, CanalNotificacion.GENERAL)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(titulo)
                .setContentText(mensaje)
                .setAutoCancel(true)
        )
    }

    fun conBotones(context: Context) {
        val completar = accionPendingIntent(context, AccionesNotificacionReceiver.ACCION_COMPLETAR, 1)
        val eliminar = accionPendingIntent(context, AccionesNotificacionReceiver.ACCION_ELIMINAR, 2)

        publicar(
            context,
            ID_ACCIONES,
            NotificationCompat.Builder(context, CanalNotificacion.RECORDATORIOS)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Recordatorio")
                .setContentText("Tienes una tarea pendiente")
                .addAction(android.R.drawable.checkbox_on_background, "Completar", completar)
                .addAction(android.R.drawable.ic_menu_delete, "Eliminar", eliminar)
                .setAutoCancel(true)
        )
    }

    fun progreso(context: Context, porcentaje: Int) {
        val valor = porcentaje.coerceIn(0, 100)
        val notificacion = NotificationCompat.Builder(context, CanalNotificacion.DESCARGAS)
            .setSmallIcon(android.R.drawable.stat_sys_download)
            .setContentTitle("Descargando archivo")
            .setContentText("$valor%")
            .setProgress(100, valor, false)
            .setOngoing(valor < 100)
            .setOnlyAlertOnce(true)

        if (valor == 100) {
            notificacion.setContentText("Descarga completada").setProgress(0, 0, false)
        }
        publicar(context, ID_DESCARGA, notificacion)
    }

    fun cancelar(context: Context, id: Int) {
        NotificationManagerCompat.from(context).cancel(id)
    }

    fun mostrarAccion(context: Context, mensaje: String) {
        Toast.makeText(context, mensaje, Toast.LENGTH_SHORT).show()
    }

    private fun publicar(
        context: Context,
        id: Int,
        notificacion: NotificationCompat.Builder
    ) {
        NotificationManagerCompat.from(context).notify(id, notificacion.build())
    }

    private fun accionPendingIntent(context: Context, accion: String, requestCode: Int): PendingIntent {
        val intent = Intent(context, AccionesNotificacionReceiver::class.java)
            .setAction(accion)
            .putExtra(AccionesNotificacionReceiver.EXTRA_ID, ID_ACCIONES)
        return PendingIntent.getBroadcast(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }
}
