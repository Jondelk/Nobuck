package com.nobuck.feature.checkout.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.nobuck.feature.checkout.data.CheckoutRepositoryImpl
import com.nobuck.feature.checkout.domain.GetCheckoutItemsUseCase
import kotlinx.coroutines.launch

data class CheckoutUiState(val title: String = "Checkout")
sealed interface CheckoutUiEvent { data object Load : CheckoutUiEvent }

class CheckoutViewModel : ViewModel() {
    var state by mutableStateOf(CheckoutUiState())
        private set
    private val useCase = GetCheckoutItemsUseCase(CheckoutRepositoryImpl())
    fun onEvent(event: CheckoutUiEvent) {
        if (event is CheckoutUiEvent.Load) {
            viewModelScope.launch { state = state.copy(title = useCase().first().title) }
        }
    }
}

@Composable
fun CheckoutRoute() { Text("Checkout screen") }

fun NavGraphBuilder.checkoutGraph(route: String) {
    composable(route) { CheckoutRoute() }
}
