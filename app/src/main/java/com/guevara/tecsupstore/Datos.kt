package com.guevara.tecsupstore

data class Producto(val id: Int, val nombre: String, val precio: Double, val categoria: String)

val categorias = listOf("Todos", "Tecnología", "Ropa", "Útiles")

val productos = listOf(
    Producto(1, "Mouse inalámbrico", 45.0, "Tecnología"),
    Producto(2, "Audífonos", 89.9, "Tecnología"),
    Producto(3, "Polo TECSUP", 35.0, "Ropa"),
    Producto(4, "Casaca TECSUP", 120.0, "Ropa"),
    Producto(5, "Cuaderno A4", 8.5, "Útiles"),
    Producto(6, "Lapiceros x3", 6.0, "Útiles")
)