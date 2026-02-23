package com.nobuck.feature.profile.data

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class ProfileRepositoryImplTest {
    @Test
    fun returnsFakeItems() = runTest {
        assertTrue(ProfileRepositoryImpl().getItems().isNotEmpty())
    }
}
