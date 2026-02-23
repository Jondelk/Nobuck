package com.nobuck.feature.checkout.data

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class CheckoutRepositoryImplTest {
    @Test
    fun returnsFakeItems() = runTest {
        assertTrue(CheckoutRepositoryImpl().getItems().isNotEmpty())
    }
}
