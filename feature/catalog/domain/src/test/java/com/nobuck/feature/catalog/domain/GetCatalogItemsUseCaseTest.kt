package com.nobuck.feature.catalog.domain

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetCatalogItemsUseCaseTest {
    @Test
    fun success() = runTest {
        val repo = object : CatalogRepository { override suspend fun getItems() = listOf(CatalogItem("1", "ok")) }
        val result = GetCatalogItemsUseCase(repo)()
        assertEquals("ok", result.first().title)
    }

    @Test
    fun errorFallback() = runTest {
        val repo = object : CatalogRepository { override suspend fun getItems() = emptyList() }
        val result = GetCatalogItemsUseCase(repo)()
        assertEquals(0, result.size)
    }
}
