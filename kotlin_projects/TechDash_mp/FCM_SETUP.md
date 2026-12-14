# Configuración de Firebase Cloud Messaging

Las notificaciones locales de TechDash funcionan sin Firebase. Para usar las clases
`MiFirebaseMessagingService` y `TokenFcmRepository`, primero configura un proyecto
Firebase; este repositorio no incluye credenciales ni `google-services.json`.

1. Registra en Firebase la app Android con el identificador `com.ute.techdash`.
2. Descarga el archivo correspondiente y colócalo en `app/google-services.json`.
3. Aplica el plugin `com.google.gms.google-services` en el proyecto raíz y en el
   módulo `app`, siguiendo las instrucciones actuales de Firebase.
4. Mantén el archivo de configuración fuera del repositorio y ejecuta la app en un
   emulador con Google Play o en un dispositivo compatible.
5. Obtén el token con `TokenFcmRepository.obtenerToken()` y registra el token nuevo
   en tu backend dentro de `MiFirebaseMessagingService.onNewToken()`.

La app muestra un aviso en la pantalla de configuración mientras Firebase no esté
inicializado. Los errores al obtener el token o suscribirse a topics deben mostrarse
en la UI; no se deben reemplazar por un token o una suscripción ficticios.
