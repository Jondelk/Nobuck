package com.nobuck.feature.cart.data

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class CartRepositoryImplTest {
    @Test
    fun returnsFakeItems() = runTest {
        assertTrue(CartRepositoryImpl().getItems().isNotEmpty())
    }
}
