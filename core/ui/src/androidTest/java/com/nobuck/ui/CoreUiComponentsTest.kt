package com.nobuck.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Rule
import org.junit.Test

class CoreUiComponentsTest {
    @get:Rule val composeRule = createComposeRule()

    @Test fun protectedPurchaseCardRenders() {
        composeRule.setContent { ProtectedPurchaseCard() }
        composeRule.onNodeWithText("Compra protegida").assertIsDisplayed()
    }

    @Test fun orderTimelineRenders() {
        composeRule.setContent { OrderTimeline(listOf("confirmado", "entregado")) }
        composeRule.onNodeWithText("confirmado").assertIsDisplayed()
    }

    @Test fun sizeConversionCardRenders() {
        composeRule.setContent { SizeConversionCard("EU 42") }
        composeRule.onNodeWithText("EU 42").assertIsDisplayed()
    }

    @Test fun filterBottomSheetRenders() {
        composeRule.setContent { FilterBottomSheet("Filtros") }
        composeRule.onNodeWithText("Filtros").assertIsDisplayed()
    }
}
