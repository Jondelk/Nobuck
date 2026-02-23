package com.nobuck.feature.orders.data

import com.nobuck.feature.orders.domain.OrdersItem
import com.nobuck.feature.orders.domain.OrdersRepository

class OrdersRepositoryImpl : OrdersRepository {
    override suspend fun getItems(): List<OrdersItem> = listOf(OrdersItem("1", "Orders demo"))
}
