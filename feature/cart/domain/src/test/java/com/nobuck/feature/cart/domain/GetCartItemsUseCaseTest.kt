package com.nobuck.feature.cart.domain

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetCartItemsUseCaseTest {
    @Test
    fun success() = runTest {
        val repo = object : CartRepository { override suspend fun getItems() = listOf(CartItem("1", "ok")) }
        val result = GetCartItemsUseCase(repo)()
        assertEquals("ok", result.first().title)
    }

    @Test
    fun errorFallback() = runTest {
        val repo = object : CartRepository { override suspend fun getItems() = emptyList() }
        val result = GetCartItemsUseCase(repo)()
        assertEquals(0, result.size)
    }
}
