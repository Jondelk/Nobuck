package com.nobuck.feature.sizing.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.nobuck.feature.sizing.data.SizingRepositoryImpl
import com.nobuck.feature.sizing.domain.GetSizingItemsUseCase
import kotlinx.coroutines.launch

data class SizingUiState(val title: String = "Sizing")
sealed interface SizingUiEvent { data object Load : SizingUiEvent }

class SizingViewModel : ViewModel() {
    var state by mutableStateOf(SizingUiState())
        private set
    private val useCase = GetSizingItemsUseCase(SizingRepositoryImpl())
    fun onEvent(event: SizingUiEvent) {
        if (event is SizingUiEvent.Load) {
            viewModelScope.launch { state = state.copy(title = useCase().first().title) }
        }
    }
}

@Composable
fun SizingRoute() { Text("Sizing screen") }

fun NavGraphBuilder.sizingGraph(route: String) {
    composable(route) { SizingRoute() }
}
