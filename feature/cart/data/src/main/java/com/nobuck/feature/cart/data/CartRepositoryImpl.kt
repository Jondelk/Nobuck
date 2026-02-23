package com.nobuck.feature.cart.data

import com.nobuck.feature.cart.domain.CartItem
import com.nobuck.feature.cart.domain.CartRepository

class CartRepositoryImpl : CartRepository {
    override suspend fun getItems(): List<CartItem> = listOf(CartItem("1", "Cart demo"))
}
