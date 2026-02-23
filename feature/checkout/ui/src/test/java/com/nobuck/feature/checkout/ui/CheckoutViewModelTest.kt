package com.nobuck.feature.checkout.ui

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class CheckoutViewModelTest {
    @Test
    fun initialStateExists() = runTest {
        assertTrue(CheckoutViewModel().state.title.isNotBlank())
    }
}
