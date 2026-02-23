package com.nobuck.feature.sizing.ui

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class SizingViewModelTest {
    @Test
    fun initialStateExists() = runTest {
        assertTrue(SizingViewModel().state.title.isNotBlank())
    }
}
