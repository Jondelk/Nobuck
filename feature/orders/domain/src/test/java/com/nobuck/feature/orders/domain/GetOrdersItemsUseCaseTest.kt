package com.nobuck.feature.orders.domain

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetOrdersItemsUseCaseTest {
    @Test
    fun success() = runTest {
        val repo = object : OrdersRepository { override suspend fun getItems() = listOf(OrdersItem("1", "ok")) }
        val result = GetOrdersItemsUseCase(repo)()
        assertEquals("ok", result.first().title)
    }

    @Test
    fun errorFallback() = runTest {
        val repo = object : OrdersRepository { override suspend fun getItems() = emptyList() }
        val result = GetOrdersItemsUseCase(repo)()
        assertEquals(0, result.size)
    }
}
