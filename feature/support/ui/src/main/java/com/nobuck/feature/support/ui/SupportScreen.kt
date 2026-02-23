package com.nobuck.feature.support.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.nobuck.feature.support.data.SupportRepositoryImpl
import com.nobuck.feature.support.domain.GetSupportItemsUseCase
import kotlinx.coroutines.launch

data class SupportUiState(val title: String = "Support")
sealed interface SupportUiEvent { data object Load : SupportUiEvent }

class SupportViewModel : ViewModel() {
    var state by mutableStateOf(SupportUiState())
        private set
    private val useCase = GetSupportItemsUseCase(SupportRepositoryImpl())
    fun onEvent(event: SupportUiEvent) {
        if (event is SupportUiEvent.Load) {
            viewModelScope.launch { state = state.copy(title = useCase().first().title) }
        }
    }
}

@Composable
fun SupportRoute() { Text("Support screen") }

fun NavGraphBuilder.supportGraph(route: String) {
    composable(route) { SupportRoute() }
}
