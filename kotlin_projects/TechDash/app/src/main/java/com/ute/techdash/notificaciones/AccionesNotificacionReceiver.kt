package com.ute.techdash.notificaciones

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class AccionesNotificacionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val id = intent.getIntExtra(EXTRA_ID, NotificacionesHelper.ID_ACCIONES)
        when (intent.action) {
            ACCION_COMPLETAR -> {
                NotificacionesHelper.cancelar(context, id)
                NotificacionesHelper.mostrarAccion(context, "Tarea completada")
            }
            ACCION_ELIMINAR -> {
                NotificacionesHelper.cancelar(context, id)
                NotificacionesHelper.mostrarAccion(context, "Tarea eliminada")
            }
        }
    }

    companion object {
        const val EXTRA_ID = "notification_id"
        const val ACCION_COMPLETAR = "com.ute.techdash.ACCION_COMPLETAR"
        const val ACCION_ELIMINAR = "com.ute.techdash.ACCION_ELIMINAR"
    }
}
