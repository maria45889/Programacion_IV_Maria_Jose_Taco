# Ejercicios resueltos — páginas 13–15

Las soluciones ejecutables están en los paquetes `network`, `repository`,
`domain`, `data`, `viewmodel` y `ui` de `app/src/main/java/com/ute/catalogo`.
Los archivos nuevos se espejan en `catalogo_mp`.

## Página 13: API, detalle, refresco, debounce y caché

- `ProductosApiService` implementa `GET products/` y `GET products/{id}/`.
- `DetalleApiViewModel` obtiene el `id` desde `SavedStateHandle`; la pantalla
  `PantallaDetalleApi` presenta el estado de carga, error o producto.
- `PantallaEjerciciosCatalogo` envuelve la lista en `PullToRefreshBox`; el
  gesto ejecuta `vm.recargar()`.
- `ProductosApiViewModel.actualizarQuery` publica el texto en un `StateFlow`;
  la consulta usa `debounce(500)` y `collectLatest`.
- `ProductosRepository.observarProductos` emite primero una respuesta
  cacheada y luego el resultado remoto. Si falla la red, entrega el error sin
  borrar los productos que la UI ya mostraba.

La URL base corresponde a la API empleada en el material del curso. Si el
servidor cambia, modifica `RetrofitClient.BASE_URL`.

## Página 14: carga skeleton y tema persistente

`SkeletonBox` anima la opacidad con `rememberInfiniteTransition` y aparece
mientras no hay productos y la consulta sigue cargando. `TemaViewModel` guarda
el modo oscuro con Preferences DataStore y expone `StateFlow<Boolean>`;
`PreferenciaTemaScreen` lo observa con `collectAsStateWithLifecycle`.

## Página 15: Clean Architecture y elemento compartido

La capa `domain` contiene `Producto`, `ProductosRepositoryDomain` y
`ObtenerProductosUseCase` sin imports Android. `ProductosRepositoryAdapter`
convierte el DTO de red al modelo de dominio; `CatalogoCleanViewModel` usa el
caso de uso y expone un estado observable.

`DemoSharedElement(imageUrl, productName)` aplica el mismo identificador de
elemento compartido a la imagen en los estados de catálogo y detalle. Para
usarla desde una ruta de navegación, coloca el `NavHost` dentro de
`SharedTransitionLayout` y pasa el mismo `SharedTransitionScope` a ambas
pantallas. Las rutas de navegación existentes no se reemplazan por esta demo.
