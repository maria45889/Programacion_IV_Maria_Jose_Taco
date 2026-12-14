package com.ute.techdash.notificaciones

import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.tasks.await

class TokenFcmRepository(
    private val firebaseMessaging: FirebaseMessaging = FirebaseMessaging.getInstance()
) {
    suspend fun obtenerToken(): String = firebaseMessaging.token.await()

    suspend fun suscribirA(topic: String) {
        require(topic.isNotBlank()) { "El topic no puede estar vacío." }
        firebaseMessaging.subscribeToTopic(topic).await()
    }

    suspend fun desuscribirDe(topic: String) {
        require(topic.isNotBlank()) { "El topic no puede estar vacío." }
        firebaseMessaging.unsubscribeFromTopic(topic).await()
    }
}
