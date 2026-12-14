package com.guevara.tecsupstore

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun TarjetaProducto(
    producto: Producto,
    esFavorito: Boolean = false,
    onToggleFavorito: (Int) -> Unit = {},
    onClick: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, top = 12.dp, bottom = 12.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(producto.nombre, style = MaterialTheme.typography.titleMedium)
                Text("S/ %.2f".format(producto.precio))
            }

            Box {
                IconButton(onClick = { expanded = true }) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "Más opciones"
                    )
                }

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Favoritos") },
                        leadingIcon = {
                            Icon(
                                imageVector = if (esFavorito) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "Favoritos"
                            )
                        },
                        onClick = {
                            expanded = false
                            val mensaje = if (esFavorito) {
                                "${producto.nombre} quitado de Favoritos"
                            } else {
                                "${producto.nombre} agregado a Favoritos"
                            }
                            onToggleFavorito(producto.id)
                            Toast.makeText(context, mensaje, Toast.LENGTH_SHORT).show()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Compartir") },
                        leadingIcon = {
                            Icon(Icons.Default.Share, contentDescription = "Compartir")
                        },
                        onClick = {
                            expanded = false
                            Toast.makeText(
                                context,
                                "Compartiendo ${producto.nombre}",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    )
                    HorizontalDivider()
                    DropdownMenuItem(
                        text = { Text("Reportar") },
                        leadingIcon = {
                            Icon(Icons.Default.Warning, contentDescription = "Reportar")
                        },
                        onClick = {
                            expanded = false
                            Toast.makeText(
                                context,
                                "Producto reportado",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun TarjetaProducto(
    producto: Producto,
    favoritos: Set<Int>,
    onToggleFavorito: (Int) -> Unit = {},
    onClick: () -> Unit
) {
    TarjetaProducto(
        producto = producto,
        esFavorito = producto.id in favoritos,
        onToggleFavorito = onToggleFavorito,
        onClick = onClick
    )
}

@Composable
fun TarjetaProducto(
    producto: Producto,
    onClick: () -> Unit
) {
    TarjetaProducto(
        producto = producto,
        esFavorito = false,
        onToggleFavorito = {},
        onClick = onClick
    )
}