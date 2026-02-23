package com.nobuck.feature.orderdetail.data

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class OrderdetailRepositoryImplTest {
    @Test
    fun returnsFakeItems() = runTest {
        assertTrue(OrderdetailRepositoryImpl().getItems().isNotEmpty())
    }
}
