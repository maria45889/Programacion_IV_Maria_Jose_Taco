# Curso Kotlin — página 22: publicación

Del código a Google Play: compila una variante `release`, fírma el artefacto con
un keystore, verifica el paquete y publícalo progresivamente. Esta guía incluye
los conceptos y ejemplos de publicación; omite los ejercicios propuestos.

## 1. Preparar la aplicación

Revisa `namespace`, `applicationId`, `minSdk`, `targetSdk`, permisos y las URL de
producción en `app/build.gradle.kts` y `AndroidManifest.xml`. El `applicationId`
debe ser único en Google Play.

```kotlin
android {
    defaultConfig {
        applicationId = "com.ejemplo.app"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0.0"
    }
}
```

`versionCode` es un entero que siempre aumenta entre releases. `versionName` es
la versión visible y suele seguir `MAJOR.MINOR.PATCH`: cambios incompatibles
incrementan MAJOR, nuevas funciones MINOR y correcciones PATCH. Protege los logs
de depuración con `BuildConfig.DEBUG` y conserva solo los permisos necesarios.

R8 puede reducir y ofuscar el código en `release`; las reglas de ProGuard deben
mantener los tipos que se serializan por reflexión, como modelos Gson, y los
componentes que Android instancia por nombre. Prueba la variante ofuscada antes
de distribuirla.

## 2. Keystore y firma

El keystore contiene la clave privada de firma. Créalo desde Android Studio
(`Build > Generate Signed Bundle / APK`) o con `keytool`; conserva copias seguras
fuera del repositorio. Si se pierde, la publicación de actualizaciones puede
quedar bloqueada.

Lee ruta, alias y contraseñas desde propiedades locales no versionadas o desde
un gestor de secretos. Nunca las escribas en archivos Kotlin, Gradle, YAML ni
en este documento. El `.gitignore` de los proyectos excluye `local.properties`
y archivos `*.jks`/`*.keystore`; verifica el estado de Git antes de publicar.

```kotlin
android {
    signingConfigs {
        create("release") {
            storeFile = file(requiredProperty("KEYSTORE_PATH"))
            storePassword = requiredProperty("KEYSTORE_PASSWORD")
            keyAlias = requiredProperty("KEY_ALIAS")
            keyPassword = requiredProperty("KEY_PASSWORD")
        }
    }
    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
        }
    }
}
```

`requiredProperty` representa una lectura validada de la configuración local;
no pongas valores reales en el código. Adapta la sintaxis de optimización de R8
a la versión de Android Gradle Plugin del proyecto.

## 3. Generar y comprobar APK/AAB

Desde la carpeta del proyecto, en Windows:

```powershell
.\gradlew.bat assembleRelease
.\gradlew.bat bundleRelease
```

El APK queda en `app/build/outputs/apk/release/`; el AAB, en
`app/build/outputs/bundle/release/`. El APK sirve para instalación directa y
pruebas; Google Play recibe el AAB y genera paquetes optimizados para cada
dispositivo.

Comprueba la firma del APK con `apksigner verify --verbose <ruta-apk>`. Inspecciona
permisos, tamaño y funcionamiento del artefacto `release` antes de distribuirlo.
No subas un bundle sin firmar.

## 4. Ficha de Google Play

Prepara nombre (máximo 30 caracteres), descripción corta (80) y larga (4000),
icono PNG de 512 × 512, al menos dos capturas de teléfono, categoría, etiquetas,
clasificación de contenido y países de distribución. Publica una política de
privacidad cuando la app use permisos sensibles o recopile datos, e incluye su
URL en la ficha.

En Play Console crea la app, carga el AAB y escribe notas de versión de hasta
500 caracteres por idioma. Empieza por **Internal testing**, luego pasa a
**Closed testing**, **Open testing** y finalmente **Production**, según las
políticas vigentes de Play Console.

## 5. CI/CD

GitHub Actions puede construir al crear una etiqueta `v*`. Guarda el keystore
codificado y las credenciales de Play como GitHub Secrets. El workflow debe
preparar JDK y Android SDK, reconstruir el archivo de firma durante el job,
ejecutar `bundleRelease` y subir el AAB al track interno con una cuenta de
servicio. No incluyas valores de secrets en el YAML.

La pantalla informativa de la app puede mostrar `versionName`, `versionCode`,
package y tecnologías consultando los metadatos de la aplicación instalada.

## Ejercicios resueltos

Las variantes, el workflow de GitHub Actions, el análisis del APK y el asset pack
de ejemplo están implementados en
[`EJERCICIOS_PUBLICACION_PAGINA_22.md`](EJERCICIOS_PUBLICACION_PAGINA_22.md).
