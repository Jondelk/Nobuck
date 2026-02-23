package com.nobuck.feature.cart.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.nobuck.feature.cart.data.CartRepositoryImpl
import com.nobuck.feature.cart.domain.GetCartItemsUseCase
import kotlinx.coroutines.launch

data class CartUiState(val title: String = "Cart")
sealed interface CartUiEvent { data object Load : CartUiEvent }

class CartViewModel : ViewModel() {
    var state by mutableStateOf(CartUiState())
        private set
    private val useCase = GetCartItemsUseCase(CartRepositoryImpl())
    fun onEvent(event: CartUiEvent) {
        if (event is CartUiEvent.Load) {
            viewModelScope.launch { state = state.copy(title = useCase().first().title) }
        }
    }
}

@Composable
fun CartRoute() { Text("Cart screen") }

fun NavGraphBuilder.cartGraph(route: String) {
    composable(route) { CartRoute() }
}
