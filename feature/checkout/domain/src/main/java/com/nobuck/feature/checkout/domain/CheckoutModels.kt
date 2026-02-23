package com.nobuck.feature.checkout.domain

data class CheckoutItem(val id: String, val title: String)

interface CheckoutRepository {
    suspend fun getItems(): List<CheckoutItem>
}

class GetCheckoutItemsUseCase(private val repository: CheckoutRepository) {
    suspend operator fun invoke(): List<CheckoutItem> = repository.getItems()
}
