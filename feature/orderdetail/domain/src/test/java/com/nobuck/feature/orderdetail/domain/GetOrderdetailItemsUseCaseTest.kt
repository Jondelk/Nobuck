package com.nobuck.feature.orderdetail.domain

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetOrderdetailItemsUseCaseTest {
    @Test
    fun success() = runTest {
        val repo = object : OrderdetailRepository { override suspend fun getItems() = listOf(OrderdetailItem("1", "ok")) }
        val result = GetOrderdetailItemsUseCase(repo)()
        assertEquals("ok", result.first().title)
    }

    @Test
    fun errorFallback() = runTest {
        val repo = object : OrderdetailRepository { override suspend fun getItems() = emptyList() }
        val result = GetOrderdetailItemsUseCase(repo)()
        assertEquals(0, result.size)
    }
}
