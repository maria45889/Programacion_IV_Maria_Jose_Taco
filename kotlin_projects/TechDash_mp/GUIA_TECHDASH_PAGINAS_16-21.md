# Curso Kotlin — páginas 16–21

Guía de los módulos de hardware, sistema, almacenamiento, notificaciones y
multimedia de TechDash. Se incluyen conceptos y ejemplos; se omiten los retos y
ejercicios propuestos.

## 16. Ciclo de vida y permisos

Una `Activity` pasa por eventos de ciclo de vida; las tareas que usan recursos
del sistema deben iniciarse y detenerse en el momento adecuado. Solicita los
permisos peligrosos en tiempo de ejecución y explica al usuario por qué se
necesitan. Comprueba el resultado antes de acceder a cámara o ubicación.

```kotlin
val permisoCamara = rememberLauncherForActivityResult(
    ActivityResultContracts.RequestPermission()
) { concedido ->
    if (concedido) abrirCamara()
}
```

Los permisos declarados en `AndroidManifest.xml` no sustituyen el diálogo de
runtime. Respeta las diferencias de versión de Android y libera observadores o
sensores cuando la pantalla deja de estar activa.

## 17. Cámara y selección de medios

CameraX vincula un caso de uso (`Preview`, `ImageCapture` o `VideoCapture`) al
ciclo de vida. Photo Picker permite seleccionar imágenes o videos sin solicitar
acceso general a toda la galería.

En TechDash, `ui/multimedia/PantallaCamara.kt` contiene la pantalla de cámara,
`SelectorGaleria.kt` selecciona medios y `VisorImagen.kt` presenta una imagen.
Revisa el permiso de cámara y libera los casos de uso al salir.

## 18. GPS, sensores y conectividad

La ubicación se obtiene con los permisos adecuados y se expone como un flujo de
actualizaciones. Aísla el proveedor en un repositorio y presenta los cambios
desde un ViewModel. Los sensores se registran con `SensorManager` y deben
desregistrarse al detener la observación. La conectividad puede observarse con
`ConnectivityManager` para actualizar un banner reactivo.

Ejemplos del proyecto:

- `ui/hardware/gps/LocationRepository.kt`,
  `UbicacionViewModel.kt` y `PantallaGPS.kt`.
- `ui/hardware/sensores/SensoresRepository.kt`,
  `SensoresViewModel.kt` y `PantallaSensores.kt`.
- `ui/hardware/red/ConectividadRepository.kt` y `BannerConectividad.kt`.

## 19. DataStore, Room y offline-first

Usa DataStore para preferencias simples y Room para datos estructurados.
DataStore expone valores como `Flow`; Room combina entidades, DAO y base de datos
para consultar datos de forma tipada. Las consultas que devuelven `Flow` permiten
que la UI reaccione a escrituras locales.

```kotlin
@Entity(tableName = "tareas")
data class TareaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titulo: String,
    val completada: Boolean = false
)

@Dao
interface TareasDao {
    @Query("SELECT * FROM tareas ORDER BY id DESC")
    fun observarTodas(): Flow<List<TareaEntity>>
}
```

El repositorio unifica el acceso a datos; la estrategia offline-first muestra
primero la información local y sincroniza con la red cuando está disponible.
TechDash persiste ajustes con `PreferenciasRepository` y tareas con los archivos
de `data/db/`. La pantalla de tareas permite buscar y filtrar registros.

## 20. Notificaciones locales y push

Android 8+ requiere canales de notificación; Android 13+ requiere el permiso
`POST_NOTIFICATIONS`. `NotificationCompat.Builder` construye notificaciones
compatibles; `PendingIntent` y un `BroadcastReceiver` permiten ofrecer acciones.

TechDash incluye notificaciones simples, expandibles, con botones y progreso en
`notificaciones/NotificacionesHelper.kt`; los canales están en
`CanalNotificacion.kt`. `PantallaNotificacionesLocales.kt` solicita el permiso
y permite probarlas.

Firebase Cloud Messaging (FCM) entrega mensajes push. `MiFirebaseMessagingService`
recibe mensajes y `TokenFcmRepository` obtiene el token y gestiona topics. Para
habilitar FCM, registra el paquete `com.ute.techdash` en Firebase, configura el
plugin y coloca `google-services.json` en `app/`. Este archivo no se incluye en
el repositorio; consulta `FCM_SETUP.md`.

## 21. Video, audio y reproducción en segundo plano

Media3 ofrece ExoPlayer y MediaSession. Un `MediaItem` identifica el contenido;
`setMediaItems` carga una playlist. Libera el reproductor al terminar su ciclo
de vida. `MediaSessionService` mantiene la sesión de reproducción en segundo
plano y `MediaController` conecta la UI con el servicio.

```kotlin
val item = MediaItem.Builder()
    .setUri(url)
    .setMediaMetadata(
        MediaMetadata.Builder().setTitle(titulo).setArtist(artista).build()
    )
    .build()
```

En el proyecto, `ReproductorVideo.kt` reproduce video, `ReproductorAudio.kt`
muestra playlist y controles, `ReproduccionService.kt` crea la sesión y
`PantallaStreaming.kt` integra los modos. El manifest declara el servicio de
reproducción multimedia y los permisos de foreground service.
