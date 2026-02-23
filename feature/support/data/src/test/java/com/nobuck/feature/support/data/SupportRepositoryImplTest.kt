package com.nobuck.feature.support.data

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class SupportRepositoryImplTest {
    @Test
    fun returnsFakeItems() = runTest {
        assertTrue(SupportRepositoryImpl().getItems().isNotEmpty())
    }
}
