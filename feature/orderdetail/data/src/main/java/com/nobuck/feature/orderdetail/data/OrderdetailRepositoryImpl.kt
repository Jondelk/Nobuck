package com.nobuck.feature.orderdetail.data

import com.nobuck.feature.orderdetail.domain.OrderdetailItem
import com.nobuck.feature.orderdetail.domain.OrderdetailRepository

class OrderdetailRepositoryImpl : OrderdetailRepository {
    override suspend fun getItems(): List<OrderdetailItem> = listOf(OrderdetailItem("1", "Orderdetail demo"))
}
