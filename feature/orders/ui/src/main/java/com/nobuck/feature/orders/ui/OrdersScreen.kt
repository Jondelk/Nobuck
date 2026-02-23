package com.nobuck.feature.orders.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.nobuck.feature.orders.data.OrdersRepositoryImpl
import com.nobuck.feature.orders.domain.GetOrdersItemsUseCase
import kotlinx.coroutines.launch

data class OrdersUiState(val title: String = "Orders")
sealed interface OrdersUiEvent { data object Load : OrdersUiEvent }

class OrdersViewModel : ViewModel() {
    var state by mutableStateOf(OrdersUiState())
        private set
    private val useCase = GetOrdersItemsUseCase(OrdersRepositoryImpl())
    fun onEvent(event: OrdersUiEvent) {
        if (event is OrdersUiEvent.Load) {
            viewModelScope.launch { state = state.copy(title = useCase().first().title) }
        }
    }
}

@Composable
fun OrdersRoute() { Text("Orders screen") }

fun NavGraphBuilder.ordersGraph(route: String) {
    composable(route) { OrdersRoute() }
}
