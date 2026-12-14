# Página 22 — Publicación

## Variantes

En `app/build.gradle.kts`, `debug`, `staging` y `release` usan distintos `BASE_URL`.
Debug y staging añaden `.debug` y `.staging` al identificador de paquete para poder
instalarlos simultáneamente; release conserva el identificador público. Las URLs
`example.com` son marcadores que deben reemplazarse por los endpoints reales.

Generar las variantes con `gradlew assembleDebug assembleStaging assembleRelease`.
Los artefactos se encuentran en `app/build/outputs/apk/`.

## Firmado y subida a Play

El workflow `.github/workflows/release.yml` genera y sube un AAB al track interno
al crear un tag `v*`. Configura en GitHub Actions los secrets
`KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD` y
`SERVICE_ACCOUNT_JSON`. Nunca guardes el keystore ni estas credenciales en el
repositorio. El package name del workflow es `com.ute.techdash`.

Para analizar el APK local: `gradlew assembleRelease`, luego Android Studio →
**Build → Analyze APK** y revisa el tamaño de `app/build/outputs/apk/release/`.
Compara `lib/`, `classes*.dex` y `res/` para identificar dependencias y recursos
pesados antes de reemplazarlos.

## Play Asset Delivery

`assetpack_demo` contiene `ejemplo.txt` y se configura como pack `on-demand`.
La app muestra el aviso de descarga en el primer inicio y solicita el pack con
Play Asset Delivery; el avance se muestra en pantalla. El acceso real requiere
un AAB publicado o un entorno de prueba de Play Asset Delivery; un APK instalado
localmente no puede validar la entrega desde Play.
