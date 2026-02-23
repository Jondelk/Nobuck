package com.nobuck.feature.orders.domain

data class OrdersItem(val id: String, val title: String)

interface OrdersRepository {
    suspend fun getItems(): List<OrdersItem>
}

class GetOrdersItemsUseCase(private val repository: OrdersRepository) {
    suspend operator fun invoke(): List<OrdersItem> = repository.getItems()
}
