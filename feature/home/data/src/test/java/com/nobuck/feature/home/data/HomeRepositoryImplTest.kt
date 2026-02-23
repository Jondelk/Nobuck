package com.nobuck.feature.home.data

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeRepositoryImplTest {
    @Test
    fun returnsFakeItems() = runTest {
        assertTrue(HomeRepositoryImpl().getItems().isNotEmpty())
    }
}
