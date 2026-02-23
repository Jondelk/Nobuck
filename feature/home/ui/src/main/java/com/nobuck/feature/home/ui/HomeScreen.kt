package com.nobuck.feature.home.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.nobuck.feature.home.data.HomeRepositoryImpl
import com.nobuck.feature.home.domain.GetHomeItemsUseCase
import kotlinx.coroutines.launch

data class HomeUiState(val title: String = "Home")
sealed interface HomeUiEvent { data object Load : HomeUiEvent }

class HomeViewModel : ViewModel() {
    var state by mutableStateOf(HomeUiState())
        private set
    private val useCase = GetHomeItemsUseCase(HomeRepositoryImpl())
    fun onEvent(event: HomeUiEvent) {
        if (event is HomeUiEvent.Load) {
            viewModelScope.launch { state = state.copy(title = useCase().first().title) }
        }
    }
}

@Composable
fun HomeRoute() { Text("Home screen") }

fun NavGraphBuilder.homeGraph(route: String) {
    composable(route) { HomeRoute() }
}
