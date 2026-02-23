package com.nobuck.feature.orderdetail.domain

data class OrderdetailItem(val id: String, val title: String)

interface OrderdetailRepository {
    suspend fun getItems(): List<OrderdetailItem>
}

class GetOrderdetailItemsUseCase(private val repository: OrderdetailRepository) {
    suspend operator fun invoke(): List<OrderdetailItem> = repository.getItems()
}
