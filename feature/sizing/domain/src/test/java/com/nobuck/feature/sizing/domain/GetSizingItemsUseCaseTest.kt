package com.nobuck.feature.sizing.domain

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetSizingItemsUseCaseTest {
    @Test
    fun success() = runTest {
        val repo = object : SizingRepository { override suspend fun getItems() = listOf(SizingItem("1", "ok")) }
        val result = GetSizingItemsUseCase(repo)()
        assertEquals("ok", result.first().title)
    }

    @Test
    fun errorFallback() = runTest {
        val repo = object : SizingRepository { override suspend fun getItems() = emptyList() }
        val result = GetSizingItemsUseCase(repo)()
        assertEquals(0, result.size)
    }
}
