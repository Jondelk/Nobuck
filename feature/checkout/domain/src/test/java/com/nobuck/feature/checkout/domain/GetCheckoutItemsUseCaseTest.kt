package com.nobuck.feature.checkout.domain

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetCheckoutItemsUseCaseTest {
    @Test
    fun success() = runTest {
        val repo = object : CheckoutRepository { override suspend fun getItems() = listOf(CheckoutItem("1", "ok")) }
        val result = GetCheckoutItemsUseCase(repo)()
        assertEquals("ok", result.first().title)
    }

    @Test
    fun errorFallback() = runTest {
        val repo = object : CheckoutRepository { override suspend fun getItems() = emptyList() }
        val result = GetCheckoutItemsUseCase(repo)()
        assertEquals(0, result.size)
    }
}
