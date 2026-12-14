package com.ute.catalogo.ui

// ui/Paso03_NavigationTaco_mp.kt

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.*
import androidx.navigation.compose.*
import com.ute.catalogo.viewmodel.ProductosViewModelTacoPaso2_mp

sealed class Ruta_mp(val path: String) {
    object Lista : Ruta_mp("veterinaria")
    object Detalle : Ruta_mp("veterinaria/{id}") {
        fun conId(id: Int) = "veterinaria/$id"
    }
    object Perfil : Ruta_mp("perfil")
    object Categoria : Ruta_mp("categoria")
}

data class ItemNav_mp(
    val ruta: Ruta_mp,
    val etiqueta: String,
    val iconoActivo: ImageVector,
    val iconoInactivo: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Paso03_NavigationScreenTaco_mp() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val rutaActual = backStackEntry?.destination?.route

    val itemsNav = listOf(
        ItemNav_mp(Ruta_mp.Lista, "Farmacia", Icons.Filled.Pets, Icons.Outlined.Pets),
        ItemNav_mp(Ruta_mp.Perfil, "Perfil", Icons.Filled.AccountCircle, Icons.Outlined.AccountCircle),
        ItemNav_mp(Ruta_mp.Categoria, "Categoría", Icons.Filled.Category, Icons.Outlined.Category),
    )

    val rutasConBar = listOf(Ruta_mp.Lista.path, Ruta_mp.Perfil.path, Ruta_mp.Categoria.path)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        when (rutaActual) {
                            Ruta_mp.Lista.path -> "Veterinaria Huellitas"
                            Ruta_mp.Perfil.path -> "Perfil"
                            Ruta_mp.Categoria.path -> "Categorías"
                            "acerca" -> "Acerca de"
                            else -> "Detalle del producto"
                        },
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    if (rutaActual !in rutasConBar) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.Default.ArrowBack, "Volver")
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { navController.navigate("acerca") }) {
                        Icon(Icons.Default.Info, contentDescription = "Acerca de")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            if (rutaActual in rutasConBar) {
                NavigationBar {
                    itemsNav.forEach { item ->
                        val sel = rutaActual == item.ruta.path
                        NavigationBarItem(
                            selected = sel,
                            onClick = {
                                navController.navigate(item.ruta.path) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    if (sel) item.iconoActivo else item.iconoInactivo,
                                    item.etiqueta
                                )
                            },
                            label = { Text(item.etiqueta) }
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Ruta_mp.Lista.path,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(Ruta_mp.Lista.path) {
                val vm: ProductosViewModelTacoPaso2_mp = viewModel()
                val uiState by vm.uiState.collectAsStateWithLifecycle()
                val busqueda by vm.busqueda.collectAsStateWithLifecycle()

                ListaProductosContent_mp(
                    uiState = uiState,
                    busqueda = busqueda,
                    onBusqueda = { vm.actualizarBusqueda(it) },
                    onRecargar = { vm.recargar() },
                    onVerDetalle = { id ->
                        navController.navigate(Ruta_mp.Detalle.conId(id))
                    }
                )
            }

            composable(
                route = Ruta_mp.Detalle.path,
                arguments = listOf(navArgument("id") { type = NavType.IntType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getInt("id") ?: return@composable
                DetalleProductoSimple_mp(
                    productoId = id,
                    onVolver = { navController.popBackStack() }
                )
            }

            composable(Ruta_mp.Perfil.path) {
                PantallaPerfilSimple_mp()
            }
            composable(Ruta_mp.Categoria.path) {
                PantallaCategoria_mp()
            }
            composable("acerca") {
                PantallaAcercaDe()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Paso03_Preview_mp() {
    MaterialTheme { Paso03_NavigationScreenTaco_mp() }
}
