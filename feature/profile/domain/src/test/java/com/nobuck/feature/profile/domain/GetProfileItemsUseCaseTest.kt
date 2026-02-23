package com.nobuck.feature.profile.domain

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetProfileItemsUseCaseTest {
    @Test
    fun success() = runTest {
        val repo = object : ProfileRepository { override suspend fun getItems() = listOf(ProfileItem("1", "ok")) }
        val result = GetProfileItemsUseCase(repo)()
        assertEquals("ok", result.first().title)
    }

    @Test
    fun errorFallback() = runTest {
        val repo = object : ProfileRepository { override suspend fun getItems() = emptyList() }
        val result = GetProfileItemsUseCase(repo)()
        assertEquals(0, result.size)
    }
}
