package com.nobuck.feature.support.ui

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class SupportViewModelTest {
    @Test
    fun initialStateExists() = runTest {
        assertTrue(SupportViewModel().state.title.isNotBlank())
    }
}
