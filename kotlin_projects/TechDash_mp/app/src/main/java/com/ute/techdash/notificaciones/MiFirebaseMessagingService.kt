package com.ute.techdash.notificaciones

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.core.content.ContextCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class MiFirebaseMessagingService : FirebaseMessagingService() {
    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) !=
            PackageManager.PERMISSION_GRANTED
        ) {
            Log.w(TAG, "FCM llegó, pero falta el permiso para mostrar notificaciones.")
            return
        }
        val titulo = message.notification?.title
            ?: message.data["titulo"]
            ?: "Notificación"
        val cuerpo = message.notification?.body
            ?: message.data["cuerpo"]
            ?: ""
        NotificacionesHelper.push(this, titulo, cuerpo)
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        // El backend de la aplicación debe registrar aquí el token renovado.
    }

    private companion object {
        const val TAG = "TechDashFCM"
    }
}
