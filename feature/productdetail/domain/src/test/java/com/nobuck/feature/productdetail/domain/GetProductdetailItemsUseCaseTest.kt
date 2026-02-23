package com.nobuck.feature.productdetail.domain

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetProductdetailItemsUseCaseTest {
    @Test
    fun success() = runTest {
        val repo = object : ProductdetailRepository { override suspend fun getItems() = listOf(ProductdetailItem("1", "ok")) }
        val result = GetProductdetailItemsUseCase(repo)()
        assertEquals("ok", result.first().title)
    }

    @Test
    fun errorFallback() = runTest {
        val repo = object : ProductdetailRepository { override suspend fun getItems() = emptyList() }
        val result = GetProductdetailItemsUseCase(repo)()
        assertEquals(0, result.size)
    }
}
