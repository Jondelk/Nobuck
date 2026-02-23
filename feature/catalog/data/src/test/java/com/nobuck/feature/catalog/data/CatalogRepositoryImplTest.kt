package com.nobuck.feature.catalog.data

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogRepositoryImplTest {
    @Test
    fun returnsFakeItems() = runTest {
        assertTrue(CatalogRepositoryImpl().getItems().isNotEmpty())
    }
}
