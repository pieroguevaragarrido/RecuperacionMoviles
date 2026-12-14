package com.guevara.tecsupstore

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PantallaInicio(
    onVerProducto: (Int) -> Unit,
    favoritos: Set<Int> = emptySet(),
    onToggleFavorito: (Int) -> Unit = {},
    modifier: Modifier = Modifier
) {
    var seleccionada by rememberSaveable { mutableStateOf("Todos") }
    val visibles = productos.filter { seleccionada == "Todos" || it.categoria == seleccionada }

    Column(modifier.padding(horizontal = 16.dp)) {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(categorias) { categoria ->
                FilterChip(
                    selected = categoria == seleccionada,
                    onClick = { seleccionada = categoria },
                    label = { Text(categoria) }
                )
            }
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            visibles.groupBy { it.categoria }.forEach { (seccion, lista) ->
                item { Text(seccion, style = MaterialTheme.typography.titleLarge) }
                items(lista, key = { it.id }) { p ->
                    TarjetaProducto(
                        producto = p,
                        esFavorito = p.id in favoritos,
                        onToggleFavorito = onToggleFavorito,
                        onClick = { onVerProducto(p.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun PantallaDetalle(id: Int, onVolver: () -> Unit, modifier: Modifier = Modifier) {
    val producto = productos.first { it.id == id }
    Column(modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(producto.nombre, style = MaterialTheme.typography.headlineMedium)
        Text("Categoría: ${producto.categoria}")
        Text("S/ %.2f".format(producto.precio))
        Button(onClick = onVolver) { Text("Volver") }
    }
}

@Composable
fun PantallaFavoritos(
    favoritos: Set<Int>,
    onToggleFavorito: (Int) -> Unit,
    onVerProducto: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val listaFavoritos = productos.filter { it.id in favoritos }

    if (listaFavoritos.isEmpty()) {
        PantallaSeccion(
            titulo = "Favoritos",
            mensaje = "Aún no tienes productos favoritos.",
            modifier = modifier
        )
    } else {
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(listaFavoritos, key = { it.id }) { p ->
                TarjetaProducto(
                    producto = p,
                    esFavorito = true,
                    onToggleFavorito = onToggleFavorito,
                    onClick = { onVerProducto(p.id) }
                )
            }
        }
    }
}

@Composable
fun PantallaSeccion(titulo: String, mensaje: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(titulo, style = MaterialTheme.typography.headlineSmall)
            Text(mensaje, style = MaterialTheme.typography.bodyMedium)
        }
    }
}