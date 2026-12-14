package com.guevara.tecsupstore

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

private val MoradoPrincipal = Color(0xFF5B247A)
private val LilaIcono = Color(0xFFE9DFF5)

@Composable
fun PantallaLogin(
    onIniciarSesion: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var correo by rememberSaveable { mutableStateOf("piero.guevara@tecsup.edu.pe") }
    var clave by rememberSaveable { mutableStateOf("123456") }
    var error by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(LilaIcono),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = null,
                    tint = MoradoPrincipal,
                    modifier = Modifier.size(34.dp)
                )
            }

            Text(
                text = "TECSUP Store",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MoradoPrincipal
            )
            Text(
                text = "Inicia sesión para continuar",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF6E6A75)
            )

            Spacer(modifier = Modifier.height(4.dp))

            OutlinedTextField(
                value = correo,
                onValueChange = {
                    correo = it
                    error = false
                },
                label = { Text("Correo institucional") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = clave,
                onValueChange = {
                    clave = it
                    error = false
                },
                label = { Text("Contraseña") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )

            if (error) {
                Text(
                    text = "Ingresa tu correo y contraseña",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Button(
                onClick = {
                    if (correo.isNotBlank() && clave.isNotBlank()) {
                        onIniciarSesion(correo.trim())
                    } else {
                        error = true
                    }
                },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MoradoPrincipal),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text("Iniciar sesión", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun PantallaInicio(
    favoritosIds: Set<Int>,
    onToggleFavorito: (Int) -> Unit,
    onVerProducto: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var seleccionada by rememberSaveable { mutableStateOf("Todos") }
    val visibles = productos.filter { seleccionada == "Todos" || it.categoria == seleccionada }

    Column(modifier.padding(horizontal = 16.dp)) {
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 10.dp)
        ) {
            items(categorias) { categoria ->
                FilterChip(
                    selected = categoria == seleccionada,
                    onClick = { seleccionada = categoria },
                    label = { Text(categoria) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MoradoPrincipal,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            visibles.groupBy { it.categoria }.forEach { (seccion, lista) ->
                item {
                    Text(
                        text = seccion,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF3A1652),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                items(lista, key = { it.id }) { p ->
                    TarjetaProducto(
                        producto = p,
                        esFavorito = p.id in favoritosIds,
                        onToggleFavorito = { onToggleFavorito(p.id) },
                        onClick = { onVerProducto(p.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun PantallaFavoritos(
    favoritosIds: Set<Int>,
    onToggleFavorito: (Int) -> Unit,
    onVerProducto: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val listaFavoritos = productos.filter { it.id in favoritosIds }

    if (listaFavoritos.isEmpty()) {
        PantallaSeccion("Favoritos", "Aún no has agregado productos a favoritos.")
    } else {
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 12.dp)
        ) {
            items(listaFavoritos, key = { it.id }) { p ->
                TarjetaProducto(
                    producto = p,
                    esFavorito = true,
                    onToggleFavorito = { onToggleFavorito(p.id) },
                    onClick = { onVerProducto(p.id) }
                )
            }
        }
    }
}

@Composable
fun PantallaDetalle(id: Int, onVolver: () -> Unit, modifier: Modifier = Modifier) {
    val producto = productos.first { it.id == id }
    Column(modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = producto.nombre,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text("Categoría: ${producto.categoria}", color = Color(0xFF6E6A75))
        Text(
            text = "S/ %.2f".format(producto.precio),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MoradoPrincipal
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = onVolver,
            colors = ButtonDefaults.buttonColors(containerColor = MoradoPrincipal)
        ) {
            Text("Volver")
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
            Text(titulo, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(mensaje, style = MaterialTheme.typography.bodyMedium, color = Color(0xFF6E6A75))
        }
    }
}