package com.guevara.tecsupstore

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private val MoradoPrincipal = Color(0xFF5B247A)
private val LilaActivo = Color(0xFFF0E7FA)
private val LilaAvatar = Color(0xFFE9DFF5)

data class DestinoDrawer(
    val ruta: String,
    val titulo: String,
    val icono: ImageVector
)

val destinosDrawer = listOf(
    DestinoDrawer("inicio", "Inicio", Icons.Default.Home),
    DestinoDrawer("pedidos", "Mis pedidos", Icons.Default.ShoppingCart),
    DestinoDrawer("favoritos", "Favoritos", Icons.Default.Favorite),
    DestinoDrawer("perfil", "Perfil", Icons.Default.Person)
)

@Composable
fun AppDrawer(
    rutaActual: String,
    correoUsuario: String,
    cantidadFavoritos: Int,
    onSeleccionarRuta: (String) -> Unit,
    onCerrarSesion: () -> Unit
) {
    ModalDrawerSheet(drawerContainerColor = Color.White) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(LilaAvatar),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "PG",
                    style = MaterialTheme.typography.titleMedium,
                    color = MoradoPrincipal,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column {
                Text(
                    text = "Piero Guevara",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1D1B20)
                )
                Text(
                    text = correoUsuario,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF6E6A75)
                )
            }
        }

        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp),
            color = Color(0xFFE6E0EC)
        )
        Spacer(modifier = Modifier.height(12.dp))

        val coloresItem = NavigationDrawerItemDefaults.colors(
            selectedContainerColor = LilaActivo,
            selectedIconColor = MoradoPrincipal,
            selectedTextColor = MoradoPrincipal,
            unselectedIconColor = Color(0xFF49454F),
            unselectedTextColor = Color(0xFF1D1B20)
        )

        destinosDrawer.forEach { destino ->
            val seleccionado = rutaActual == destino.ruta
            NavigationDrawerItem(
                label = {
                    Text(
                        text = destino.titulo,
                        fontWeight = if (seleccionado) FontWeight.Bold else FontWeight.Normal
                    )
                },
                icon = { Icon(destino.icono, contentDescription = destino.titulo) },
                badge = {
                    if (destino.ruta == "favoritos" && cantidadFavoritos > 0) {
                        Badge(
                            containerColor = MoradoPrincipal,
                            contentColor = Color.White
                        ) {
                            Text(cantidadFavoritos.toString())
                        }
                    }
                },
                selected = seleccionado,
                onClick = { onSeleccionarRuta(destino.ruta) },
                shape = RoundedCornerShape(12.dp),
                colors = coloresItem,
                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
            )
        }

        Spacer(modifier = Modifier.weight(1f))
        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            color = Color(0xFFE6E0EC)
        )

        NavigationDrawerItem(
            label = { Text("Cerrar sesión") },
            icon = { Icon(Icons.Default.Close, contentDescription = "Cerrar sesión") },
            selected = false,
            onClick = onCerrarSesion,
            shape = RoundedCornerShape(12.dp),
            colors = coloresItem,
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )
        Spacer(modifier = Modifier.height(12.dp))
    }
}