# Documentación de Prompts — Fase 2 (Mejora con IA)

**Asistente utilizado:** Agente Gemini en Android Studio  
**Rama:** `mejora-ia`

---

## Prompt 1: Elevación de estado (State Hoisting) para favoritos
**Prompt usado:**
> En mi proyecto com.guevara.tecsupstore, necesito conectar el DropdownMenu de cada producto con el estado global de la app. Eleva el estado de productos favoritos en AppNavegacion.kt usando un Set<Int> con los IDs de los productos marcados como favoritos. Pasa ese estado y una función onToggleFavorito(Int) hacia PantallaInicio y TarjetaProducto. En TarjetaProducto.kt, al pulsar la opción "Favoritos" del DropdownMenu, agrega o quita el producto de favoritos, cambia el ícono entre Icons.Default.Favorite y Icons.Default.FavoriteBorder según si ya es favorito, y muestra un Toast confirmando si se agregó o quitó.

**Resultado:**  
Gemini refactorizó `AppNavegacion.kt`, `Pantallas.kt` y `TarjetaProducto.kt` para centralizar `favoritosIds` en el nivel superior de navegación y permitir alternar el estado de favorito desde el menú contextual de tres puntos.

---

## Prompt 2: Badge con contador en el NavigationDrawer
**Prompt usado:**
> Ahora actualiza AppDrawer.kt y AppNavegacion.kt para pasar la cantidad total de productos favoritos (favoritosIds.size) al AppDrawer. En el NavigationDrawerItem correspondiente a la ruta "favoritos", utiliza el parámetro badge de Material 3 para mostrar un Badge con el número de productos marcados como favoritos (muéstralo cuando el contador sea mayor a 0).

**Resultado:**  
Se añadió el parámetro `cantidadFavoritos: Int` en `AppDrawer` y se configuró el componente `Badge` de Material 3 dentro del `NavigationDrawerItem` de "Favoritos", reflejando en tiempo real las acciones realizadas en el `DropdownMenu`.

---

## Prompt 3: Vista dinámica de la sección Favoritos
**Prompt usado:**
> Actualiza Pantallas.kt y AppNavegacion.kt para que, al navegar a la ruta "favoritos" desde el NavigationDrawer, se muestren los productos marcados como favoritos usando TarjetaProducto (permitiendo quitarlos desde su DropdownMenu), o un mensaje indicando que aún no hay favoritos si la lista está vacía.

**Resultado:**  
Se reemplazó la vista estática de favoritos por una lista filtrada con los productos seleccionados por el usuario, manteniendo sincronizado el contador del drawer.