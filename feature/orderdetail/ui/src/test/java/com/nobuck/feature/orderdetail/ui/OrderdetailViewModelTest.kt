package com.nobuck.feature.orderdetail.ui

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class OrderdetailViewModelTest {
    @Test
    fun initialStateExists() = runTest {
        assertTrue(OrderdetailViewModel().state.title.isNotBlank())
    }
}
