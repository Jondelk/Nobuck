package com.nobuck.feature.orderdetail.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.nobuck.feature.orderdetail.data.OrderdetailRepositoryImpl
import com.nobuck.feature.orderdetail.domain.GetOrderdetailItemsUseCase
import kotlinx.coroutines.launch

data class OrderdetailUiState(val title: String = "Orderdetail")
sealed interface OrderdetailUiEvent { data object Load : OrderdetailUiEvent }

class OrderdetailViewModel : ViewModel() {
    var state by mutableStateOf(OrderdetailUiState())
        private set
    private val useCase = GetOrderdetailItemsUseCase(OrderdetailRepositoryImpl())
    fun onEvent(event: OrderdetailUiEvent) {
        if (event is OrderdetailUiEvent.Load) {
            viewModelScope.launch { state = state.copy(title = useCase().first().title) }
        }
    }
}

@Composable
fun OrderdetailRoute() { Text("Orderdetail screen") }

fun NavGraphBuilder.orderdetailGraph(route: String) {
    composable(route) { OrderdetailRoute() }
}
