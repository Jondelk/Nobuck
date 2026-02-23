package com.nobuck.feature.orders.data

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class OrdersRepositoryImplTest {
    @Test
    fun returnsFakeItems() = runTest {
        assertTrue(OrdersRepositoryImpl().getItems().isNotEmpty())
    }
}
