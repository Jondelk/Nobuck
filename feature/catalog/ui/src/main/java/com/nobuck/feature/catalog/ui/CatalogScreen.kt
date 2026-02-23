package com.nobuck.feature.catalog.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.nobuck.feature.catalog.data.CatalogRepositoryImpl
import com.nobuck.feature.catalog.domain.GetCatalogItemsUseCase
import kotlinx.coroutines.launch

data class CatalogUiState(val title: String = "Catalog")
sealed interface CatalogUiEvent { data object Load : CatalogUiEvent }

class CatalogViewModel : ViewModel() {
    var state by mutableStateOf(CatalogUiState())
        private set
    private val useCase = GetCatalogItemsUseCase(CatalogRepositoryImpl())
    fun onEvent(event: CatalogUiEvent) {
        if (event is CatalogUiEvent.Load) {
            viewModelScope.launch { state = state.copy(title = useCase().first().title) }
        }
    }
}

@Composable
fun CatalogRoute() { Text("Catalog screen") }

fun NavGraphBuilder.catalogGraph(route: String) {
    composable(route) { CatalogRoute() }
}
