# Ejercicios resueltos — páginas 11–12

Las pantallas completas están en
`app/src/main/java/com/ute/componentes/ui/components/EjerciciosCurso.kt` y
existen también en `componentes_app_mp`. Para probarlas temporalmente, llama
una función desde el bloque `setContent` de `MainActivity`:

```kotlin
E01_ContadorHistorial()
// E02_Semaforo()
// E03_Votacion()
// E04_Onboarding()
// E05_Tareas()
// E06_Perfil()
// E07_Carrito()
// E08_SwipeToDismiss()
```

Los cuatro primeros ejercicios mantienen el contador e historial, el estado
cíclico del semáforo, el mapa de votos en el padre y los cinco pasos de
onboarding. Los cuatro siguientes implementan la lista filtrable de tareas con
prioridad y diálogo, perfil validado con Snackbar, catálogo/carrito reactivo y
eliminación mediante `SwipeToDismissBox` con confirmación.

Las demos básicas de TextField, Card, LazyColumn, Scaffold, NavigationBar y
AlertDialog ya están en `EjercicioBasico*` y `Paso*`. Las variaciones propuestas
(múltiplos de 3, total de filas, limpiar formulario, perfil, etc.) se pueden
probar desde esos ejemplos; los estados y callbacks permanecen en sus
composables padres.
