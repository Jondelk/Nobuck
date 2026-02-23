package com.nobuck.feature.home.ui

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeViewModelTest {
    @Test
    fun initialStateExists() = runTest {
        assertTrue(HomeViewModel().state.title.isNotBlank())
    }
}
