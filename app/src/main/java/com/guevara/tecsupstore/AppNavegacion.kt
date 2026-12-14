package com.guevara.tecsupstore

import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavegacion() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    var favoritos by rememberSaveable { mutableStateOf(setOf<Int>()) }

    fun onToggleFavorito(id: Int) {
        favoritos = if (id in favoritos) favoritos - id else favoritos + id
    }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val rutaActual = navBackStackEntry?.destination?.route ?: "inicio"

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            AppDrawer(
                rutaActual = rutaActual,
                cantidadFavoritos = favoritos.size,
                onSeleccionarRuta = { nuevaRuta ->
                    scope.launch { drawerState.close() }
                    if (nuevaRuta != rutaActual) {
                        navController.navigate(nuevaRuta) {
                            popUpTo("inicio") { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                onCerrarSesion = {
                    scope.launch { drawerState.close() }
                    Toast.makeText(context, "Sesión cerrada", Toast.LENGTH_SHORT).show()
                }
            )
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        val titulo = when (rutaActual) {
                            "pedidos" -> "Mis pedidos"
                            "favoritos" -> "Favoritos"
                            "perfil" -> "Perfil"
                            else -> "TECSUP Store"
                        }
                        Text(titulo)
                    },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Abrir menú")
                        }
                    }
                )
            }
        ) { padding ->
            NavHost(
                navController = navController,
                startDestination = "inicio",
                modifier = Modifier.padding(padding)
            ) {
                composable("inicio") {
                    PantallaInicio(
                        onVerProducto = { navController.navigate("detalle/$it") },
                        favoritos = favoritos,
                        onToggleFavorito = { id -> onToggleFavorito(id) }
                    )
                }
                composable(
                    "detalle/{id}",
                    arguments = listOf(navArgument("id") { type = NavType.IntType })
                ) { entrada ->
                    PantallaDetalle(
                        id = entrada.arguments?.getInt("id") ?: 1,
                        onVolver = { navController.popBackStack() }
                    )
                }
                composable("pedidos") {
                    PantallaSeccion("Mis pedidos", "Aún no tienes pedidos registrados.")
                }
                composable("favoritos") {
                    PantallaFavoritos(
                        favoritos = favoritos,
                        onToggleFavorito = { id -> onToggleFavorito(id) },
                        onVerProducto = { navController.navigate("detalle/$it") }
                    )
                }
                composable("perfil") {
                    PantallaSeccion("Perfil", "Estudiante Guevara — guevara@tecsup.edu.pe")
                }
            }
        }
    }
}