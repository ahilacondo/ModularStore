package com.solucionesmoviles.modularstore.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.solucionesmoviles.modularstore.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class StoreViewModel : ViewModel() {

    // Catálogo completo de productos con datos de alta calidad
    val catalog = listOf(
        Product(1, "Laptop Gamer Pro", "RTX 4070, Ryzen 9, 32GB RAM, 1TB SSD. Pantalla 165Hz.", 2500.0, "Portátiles", 4.9, 0),
        Product(2, "MacBook M3 Air", "Chip M3 de Apple, CPU de 8 núcleos, GPU de 10 núcleos, 16GB RAM, 512GB SSD.", 1499.0, "Portátiles", 4.8, 1),
        Product(3, "Teclado Mecánico RGB", "Interruptores mecánicos Blue, retroiluminación RGB personalizable, teclas PBT.", 120.0, "Teclados", 4.6, 2),
        Product(4, "Mouse Inalámbrico Ultra", "Sensor de 16000 DPI, diseño ergonómico, batería recargable, ultra ligero.", 75.0, "Accesorios", 4.4, 3),
        Product(5, "Audífonos Noise Cancelling", "Cancelación de ruido activa híbrida, 30 horas de reproducción, sonido Hi-Res.", 299.0, "Audio", 4.7, 0),
        Product(6, "Parlante Bluetooth Mini", "Sonido envolvente 360°, resistencia al agua IPX7, 12 horas de batería.", 45.0, "Audio", 4.2, 1),
        Product(7, "Monitor Curvo 34\"", "Resolución UltraWide QHD, tasa de refresco 144Hz, curvatura 1500R para inmersión.", 450.0, "Monitores", 4.7, 2),
        Product(8, "Hub USB-C Multipuerto 8 en 1", "Conector HDMI 4K, lector SD/MicroSD, puertos USB 3.0, entrega de energía de 100W.", 35.0, "Accesorios", 4.3, 3)
    )

    // Lista de categorías únicas
    val categories = listOf("Todos", "Portátiles", "Teclados", "Monitores", "Audio", "Accesorios")

    // Estado para la búsqueda
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // Estado para la categoría seleccionada
    private val _selectedCategory = MutableStateFlow("Todos")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    // Lista filtrada reactivamente basada en búsqueda y categoría
    val filteredProducts: StateFlow<List<Product>> = combine(
        _searchQuery,
        _selectedCategory
    ) { query, category ->
        catalog.filter { product ->
            val matchesQuery = product.name.contains(query, ignoreCase = true) ||
                    product.description.contains(query, ignoreCase = true)
            val matchesCategory = category == "Todos" || product.category.equals(category, ignoreCase = true)
            matchesQuery && matchesCategory
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), catalog)

    // Estado para Favoritos (Conjunto de IDs de productos)
    private val _favoriteProductIds = MutableStateFlow<Set<Int>>(emptySet())
    val favoriteProductIds: StateFlow<Set<Int>> = _favoriteProductIds.asStateFlow()

    // Estado para el Carrito (Mapea Product ID -> Cantidad)
    private val _cartItems = MutableStateFlow<Map<Int, Int>>(emptyMap())
    val cartItems: StateFlow<Map<Int, Int>> = _cartItems.asStateFlow()

    // Actualiza el término de búsqueda
    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    // Actualiza la categoría seleccionada
    fun setSelectedCategory(category: String) {
        _selectedCategory.value = category
    }

    // Alternar favoritos
    fun toggleFavorite(productId: Int) {
        val currentFavorites = _favoriteProductIds.value
        _favoriteProductIds.value = if (currentFavorites.contains(productId)) {
            currentFavorites - productId
        } else {
            currentFavorites + productId
        }
    }

    // Agregar al carrito
    fun addToCart(productId: Int) {
        val currentCart = _cartItems.value.toMutableMap()
        val currentQty = currentCart[productId] ?: 0
        currentCart[productId] = currentQty + 1
        _cartItems.value = currentCart
    }

    // Disminuir cantidad o quitar del carrito
    fun decreaseCartQuantity(productId: Int) {
        val currentCart = _cartItems.value.toMutableMap()
        val currentQty = currentCart[productId] ?: 0
        if (currentQty > 1) {
            currentCart[productId] = currentQty - 1
        } else {
            currentCart.remove(productId)
        }
        _cartItems.value = currentCart
    }

    // Remover por completo del carrito
    fun removeFromCart(productId: Int) {
        val currentCart = _cartItems.value.toMutableMap()
        currentCart.remove(productId)
        _cartItems.value = currentCart
    }

    // Vaciar carrito
    fun clearCart() {
        _cartItems.value = emptyMap()
    }

    // Obtener producto por ID
    fun getProductById(productId: Int): Product? {
        return catalog.find { it.id == productId }
    }

    // Obtener cantidad total de artículos en el carrito
    fun getCartTotalItemsCount(): Int {
        return _cartItems.value.values.sum()
    }

    // Obtener el precio total acumulado del carrito
    fun getCartTotalPrice(): Double {
        return _cartItems.value.entries.sumOf { (productId, qty) ->
            val product = getProductById(productId)
            (product?.price ?: 0.0) * qty
        }
    }
}
