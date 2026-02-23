package com.nobuck.feature.cart.ui

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class CartViewModelTest {
    @Test
    fun initialStateExists() = runTest {
        assertTrue(CartViewModel().state.title.isNotBlank())
    }
}
