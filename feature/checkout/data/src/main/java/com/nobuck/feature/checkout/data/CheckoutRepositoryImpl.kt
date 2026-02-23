package com.nobuck.feature.checkout.data

import com.nobuck.feature.checkout.domain.CheckoutItem
import com.nobuck.feature.checkout.domain.CheckoutRepository

class CheckoutRepositoryImpl : CheckoutRepository {
    override suspend fun getItems(): List<CheckoutItem> = listOf(CheckoutItem("1", "Checkout demo"))
}
