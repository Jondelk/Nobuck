package com.nobuck.feature.home.domain

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetHomeItemsUseCaseTest {
    @Test
    fun success() = runTest {
        val repo = object : HomeRepository { override suspend fun getItems() = listOf(HomeItem("1", "ok")) }
        val result = GetHomeItemsUseCase(repo)()
        assertEquals("ok", result.first().title)
    }

    @Test
    fun errorFallback() = runTest {
        val repo = object : HomeRepository { override suspend fun getItems() = emptyList() }
        val result = GetHomeItemsUseCase(repo)()
        assertEquals(0, result.size)
    }
}
