package com.nobuck.feature.sizing.data

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class SizingRepositoryImplTest {
    @Test
    fun returnsFakeItems() = runTest {
        assertTrue(SizingRepositoryImpl().getItems().isNotEmpty())
    }
}
