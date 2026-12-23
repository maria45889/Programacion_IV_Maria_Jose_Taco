# ShopApp Android — Proyecto Final

**Estudiante:** María José Taco  
**Asignatura:** Programación IV  
**Docente:** Francisco Javier Higuera González  
**Modalidad:** Individual  
**Tutorial de Referencia:** [ShopApp Kotlin Tutorial](https://francisco-higuera.site/tutorials/shop-app-kotlin)

---

## 📱 Descripción del Proyecto
**ShopApp** es una aplicación móvil de comercio electrónico desarrollada para Android utilizando **Kotlin** y **Jetpack Compose**. La aplicación implementa una arquitectura limpia (Clean Architecture / MVI-MVVM) con inyección de dependencias mediante **Dagger Hilt**, comunicación asíncrona con el backend mediante **Retrofit** y **OkHttp**, persistencia de sesión con **DataStore Preferences** y un sistema de diseño personalizado en **Material 3 (Light Theme)**.

---

## 🛠️ Tecnologías Utilizadas
- **Lenguaje:** Kotlin 2.0.21
- **UI Framework:** Jetpack Compose + Material 3 (Tema Claro / Light Theme)
- **Navegación:** Jetpack Navigation Compose
- **Inyección de Dependencias:** Dagger Hilt 2.52
- **Networking:** Retrofit 2.11.0 + OkHttp 4.12.0 (con Logging Interceptor)
- **Autenticación & JWT:** Interceptores personalizados (`BearerTokenInterceptor` y `AuthInterceptor` Authenticator con rotación de refresh tokens)
- **Persistencia Local:** Jetpack DataStore Preferences 1.1.1
- **Carga de Imágenes:** Coil Compose 2.7.0
- **Asincronía:** Kotlin Coroutines & Flow

---

## 🎨 Personalización de la Interfaz (Light Theme)
- **Tema Claro:** Transformación integral de la paleta de colores de Dark Theme a Light Theme.
- **Fondo:** `#F8F9FA` (Soft Off-White).
- **Superficies y Tarjetas:** `#FFFFFF` y `#F1F5F9`.
- **Texto Principal:** `#0F172A` (Slate Dark) garantizando un contraste óptimo.
- **Acento:** `#D97706` (Ámbar Dorado elegante) y `#2563EB` (Azul Royal para componentes de estado).
- **Identificación:** El nombre completo **María José Taco** está presente de forma visible en las pantallas principales (Home, Perfil, Menú Lateral Admin, etc.).

---

## 📑 Checkpoints Completados

1. **Módulo 1 — Setup + Estructura + Design System Material 3 (Light Theme)**
   - Configuración base de Gradle con Version Catalog (`libs.versions.toml`).
   - Paleta de colores Light Theme personalizada, tipografía Material 3 y modelos de dominio (`Auth`, `Category`, `Product`, `Order`, `User`).

2. **Módulo 2 — Retrofit + Interceptores JWT + DTOs + Repositorios + DataStore**
   - Configuración de `TokenDataStore`, DTOs con `@SerializedName`, mappers `toDomain()`, cliente OkHttp con autenticador síncrono JWT y manejo centralizado de errores `ApiError`.

3. **Módulo 3 — Auth: Login, Registro, AuthViewModel y Persistencia de Sesión**
   - `AuthRepository`, `AuthViewModel` con flujo reactivo, pantallas de Login y Registro con validación en tiempo real y restauración automática de sesión al iniciar la app.

4. **Módulo 4 — Navegación Completa: NavGraph con Guards, Scaffold y Tienda Pública**
   - `NavGraph` principal con `BottomNavBar`, badge en el ícono del carrito, pantallas `HomeScreen` (con Hero y novedades) y `CatalogScreen` (con búsqueda con debounce 400ms, filtros por categoría/ordenamiento y scroll infinito).

5. **Módulo 5 — Detalle de Producto, Carrito con BottomSheet y Checkout**
   - `ProductDetailScreen` con selector de cantidad limitado por stock, `CartViewModel` con checkout en 3 pasos, y `CartBottomSheet` con desglose de Subtotal + IVA 15% + Total.

6. **Módulo 6 — Mis Pedidos: Historial Paginado, Detalle con Barra de Progreso y Perfil**
   - `OrdersScreen` con tarjetas interactivas e insignias de estado, `OrderDetailScreen` con barra visual de progreso de 4 pasos e IVA desglosado, y `ProfileScreen` con avatar e información de cuenta.

7. **Módulo 7 — Panel de Administración: Scaffold con NavigationDrawer y Dashboard con KPIs**
   - `AdminScaffold` con `ModalNavigationDrawer`, `DashboardScreen` con 6 métricas KPI cargadas en paralelo con `async`, gráfica de barras por estado de pedido y alertas de stock bajo.

8. **Módulo 8 — Admin CRUD Categorías: Lista, Crear, Editar y Toggle Optimista**
   - `CategoriesAdminScreen`, `CategoryFormSheet` con auto-generación de slugs limpios para URLs, interruptor optimista de estado activa/inactiva y diálogo de confirmación inteligente.

---

## 🚀 Instrucciones para Ejecutar la Aplicación

1. **Clonar el Repositorio:**
   ```bash
   git clone https://github.com/maria45889/Programacion_IV_Maria_Jose_Taco.git
   cd Programacion_IV_Maria_Jose_Taco/kotlin_projects/ShopApp
   ```

2. **Abrir en Android Studio:**
   - Abrir el proyecto desde Android Studio.
   - Realizar un **Gradle Sync** (**File → Sync Project with Gradle Files**).

3. **Variables de Entorno (`local.properties`):**
   - El archivo `local.properties` se conecta automáticamente al backend remoto de ShopAPI:
     ```properties
     API_BASE_URL=https://higuera-fastapi-shopapi.francisco-higuera.site/api/
     ```

4. **Compilar y Ejecutar:**
   - Seleccionar el dispositivo o emulador Android (API 26+) y presionar ▶ **Run** (`Shift + F10`).
