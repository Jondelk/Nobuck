package com.nobuck.feature.support.domain

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetSupportItemsUseCaseTest {
    @Test
    fun success() = runTest {
        val repo = object : SupportRepository { override suspend fun getItems() = listOf(SupportItem("1", "ok")) }
        val result = GetSupportItemsUseCase(repo)()
        assertEquals("ok", result.first().title)
    }

    @Test
    fun errorFallback() = runTest {
        val repo = object : SupportRepository { override suspend fun getItems() = emptyList() }
        val result = GetSupportItemsUseCase(repo)()
        assertEquals(0, result.size)
    }
}
