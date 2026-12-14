# Documentación de Prompts — Fase 2 (Mejora con IA)

**Asistente utilizado:** Agente Gemini en Android Studio  
**Rama:** `mejora-ia`  
**Repositorio:** `[https://github.com/pieroguevaragarrido/RecuperacionMoviles](https://github.com/pieroguevaragarrido/RecuperacionMoviles)`

---

## Prompt 1: Elevación de estado (State Hoisting) para favoritos
**Prompt usado:**
> En mi proyecto com.guevara.tecsupstore, necesito conectar el DropdownMenu de cada producto con el estado global de la app. Eleva el estado de productos favoritos en AppNavegacion.kt usando un Set<Int> con los IDs de los productos marcados como favoritos. Pasa ese estado y una función onToggleFavorito(Int) hacia PantallaInicio y TarjetaProducto. En TarjetaProducto.kt, al pulsar la opción "Favoritos" del DropdownMenu, agrega o quita el producto de favoritos, cambia el ícono entre Icons.Default.Favorite y Icons.Default.FavoriteBorder según si ya es favorito, y muestra un Toast confirmando si se agregó o quitó.

**Resultado:**  
Se centralizó `favoritosIds` en `AppNavegacion.kt` y se conectó con `PantallaInicio` y `TarjetaProducto.kt` para agregar o quitar productos de favoritos desde el menú contextual de tres puntos, actualizando el ícono del menú y mostrando una notificación `Toast`.

---

## Prompt 2: Badge con contador dinámico en el NavigationDrawer
**Prompt usado:**
> Ahora actualiza AppDrawer.kt y AppNavegacion.kt para pasar la cantidad total de productos favoritos (favoritosIds.size) al AppDrawer. En el NavigationDrawerItem correspondiente a la ruta "favoritos", utiliza el parámetro badge de Material 3 para mostrar un Badge con el número de productos marcados como favoritos (muéstralo cuando el contador sea mayor a 0).

**Resultado:**  
Se añadió el parámetro `cantidadFavoritos: Int` en `AppDrawer.kt` y se configuró el componente `Badge` de Material 3 en el ítem "Favoritos", logrando que cada acción realizada en el `DropdownMenu` de los productos se refleje visualmente en el menú lateral.

---

## Prompt 3: Vista dinámica de la sección Favoritos
**Prompt usado:**
> Actualiza Pantallas.kt y AppNavegacion.kt para que, al navegar a la ruta "favoritos" desde el NavigationDrawer, se muestren los productos marcados como favoritos usando TarjetaProducto (permitiendo quitarlos desde su DropdownMenu), o un mensaje indicando que aún no hay favoritos si la lista está vacía.

**Resultado:**  
Se implementó `PantallaFavoritos` en `Pantallas.kt` filtrando los productos marcados por el usuario, permitiendo gestionarlos directamente y manteniendo sincronizado el contador del drawer.

---

## Prompt 4: Ajuste visual según la interfaz de referencia
**Prompt usado:**
> Mejora la estética visual de la aplicación en TarjetaProducto.kt, AppDrawer.kt, Pantallas.kt y AppNavegacion.kt para que coincida con la paleta morada y lila del diseño de referencia (TopAppBar morado con texto blanco, tarjetas en tono lila con borde morado al desplegar el DropdownMenu y drawer blanco con encabezado horizontal e ítem activo resaltado en lila), manteniendo todas las funcionalidades existentes.

**Resultado:**  
Se aplicó la paleta institucional morada (`#5B247A`) y lila suave en barra superior, tarjetas, chips, menú contextual y cajón de navegación sin añadir componentes fuera del alcance solicitado.

---

## Prompt 5: Flujo sencillo de inicio y cierre de sesión
**Prompt usado:**
> Agrega un flujo sencillo de inicio y cierre de sesión en Pantallas.kt, AppDrawer.kt y AppNavegacion.kt para que el botón "Cerrar sesión" del NavigationDrawer cierre la sesión actual, muestre una pantalla de login con correo y contraseña siguiendo la misma estética morada, y permita volver a ingresar actualizando el correo mostrado en el drawer.

**Resultado:**  
Se creó `PantallaLogin` en `Pantallas.kt` y se añadió el estado `sesionIniciada` en `AppNavegacion.kt` para alternar entre el inicio de sesión y la tienda al pulsar "Cerrar sesión" en el `AppDrawer`.
