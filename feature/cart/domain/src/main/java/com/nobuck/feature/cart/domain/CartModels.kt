package com.nobuck.feature.cart.domain

data class CartItem(val id: String, val title: String)

interface CartRepository {
    suspend fun getItems(): List<CartItem>
}

class GetCartItemsUseCase(private val repository: CartRepository) {
    suspend operator fun invoke(): List<CartItem> = repository.getItems()
}
