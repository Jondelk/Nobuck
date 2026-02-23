package com.nobuck.feature.productdetail.ui

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class ProductdetailViewModelTest {
    @Test
    fun initialStateExists() = runTest {
        assertTrue(ProductdetailViewModel().state.title.isNotBlank())
    }
}
