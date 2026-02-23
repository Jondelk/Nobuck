package com.nobuck.feature.productdetail.data

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class ProductdetailRepositoryImplTest {
    @Test
    fun returnsFakeItems() = runTest {
        assertTrue(ProductdetailRepositoryImpl().getItems().isNotEmpty())
    }
}
