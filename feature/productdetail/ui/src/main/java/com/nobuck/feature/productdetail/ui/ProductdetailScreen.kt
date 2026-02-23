package com.nobuck.feature.productdetail.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.nobuck.feature.productdetail.data.ProductdetailRepositoryImpl
import com.nobuck.feature.productdetail.domain.GetProductdetailItemsUseCase
import kotlinx.coroutines.launch

data class ProductdetailUiState(val title: String = "Productdetail")
sealed interface ProductdetailUiEvent { data object Load : ProductdetailUiEvent }

class ProductdetailViewModel : ViewModel() {
    var state by mutableStateOf(ProductdetailUiState())
        private set
    private val useCase = GetProductdetailItemsUseCase(ProductdetailRepositoryImpl())
    fun onEvent(event: ProductdetailUiEvent) {
        if (event is ProductdetailUiEvent.Load) {
            viewModelScope.launch { state = state.copy(title = useCase().first().title) }
        }
    }
}

@Composable
fun ProductdetailRoute() { Text("Productdetail screen") }

fun NavGraphBuilder.productdetailGraph(route: String) {
    composable(route) { ProductdetailRoute() }
}
