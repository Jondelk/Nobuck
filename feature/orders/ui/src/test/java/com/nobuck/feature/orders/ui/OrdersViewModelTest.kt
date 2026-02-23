package com.nobuck.feature.orders.ui

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class OrdersViewModelTest {
    @Test
    fun initialStateExists() = runTest {
        assertTrue(OrdersViewModel().state.title.isNotBlank())
    }
}
