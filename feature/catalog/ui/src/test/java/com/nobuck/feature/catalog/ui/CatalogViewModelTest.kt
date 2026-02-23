package com.nobuck.feature.catalog.ui

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogViewModelTest {
    @Test
    fun initialStateExists() = runTest {
        assertTrue(CatalogViewModel().state.title.isNotBlank())
    }
}
