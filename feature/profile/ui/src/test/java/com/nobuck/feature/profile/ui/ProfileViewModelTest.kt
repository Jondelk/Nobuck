package com.nobuck.feature.profile.ui

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class ProfileViewModelTest {
    @Test
    fun initialStateExists() = runTest {
        assertTrue(ProfileViewModel().state.title.isNotBlank())
    }
}
