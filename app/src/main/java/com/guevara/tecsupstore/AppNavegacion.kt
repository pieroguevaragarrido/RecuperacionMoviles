package com.guevara.tecsupstore

import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import kotlinx.coroutines.launch

private val MoradoPrincipal = Color(0xFF5B247A)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavegacion() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    var sesionIniciada by remember { mutableStateOf(true) }
    var correoUsuario by remember { mutableStateOf("piero.guevara@tecsup.edu.pe") }

    var favoritosIds by remember { mutableStateOf(setOf<Int>()) }
    val onToggleFavorito: (Int) -> Unit = { id ->
        favoritosIds = if (id in favoritosIds) favoritosIds - id else favoritosIds + id
    }

    if (!sesionIniciada) {
        PantallaLogin(
            onIniciarSesion = { correo ->
                correoUsuario = correo
                sesionIniciada = true
                Toast.makeText(context, "Sesión iniciada", Toast.LENGTH_SHORT).show()
            }
        )
        return
    }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val rutaActual = navBackStackEntry?.destination?.route ?: "inicio"

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            AppDrawer(
                rutaActual = rutaActual,
                correoUsuario = correoUsuario,
                cantidadFavoritos = favoritosIds.size,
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
                    navController.popBackStack("inicio", inclusive = false)
                    sesionIniciada = false
                    Toast.makeText(context, "Sesión cerrada", Toast.LENGTH_SHORT).show()
                }
            )
        }
    ) {
        Scaffold(
            containerColor = Color.White,
            topBar = {
                TopAppBar(
                    title = {
                        val titulo = when (rutaActual) {
                            "pedidos" -> "Mis pedidos"
                            "favoritos" -> "Favoritos"
                            "perfil" -> "Perfil"
                            else -> "TECSUP Store"
                        }
                        Text(titulo, fontWeight = FontWeight.Bold)
                    },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Abrir menú")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MoradoPrincipal,
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White
                    )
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
                        favoritosIds = favoritosIds,
                        onToggleFavorito = onToggleFavorito,
                        onVerProducto = { navController.navigate("detalle/$it") }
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
                        favoritosIds = favoritosIds,
                        onToggleFavorito = onToggleFavorito,
                        onVerProducto = { navController.navigate("detalle/$it") }
                    )
                }
                composable("perfil") {
                    PantallaSeccion("Perfil", "Piero Guevara — $correoUsuario")
                }
            }
        }
    }
}