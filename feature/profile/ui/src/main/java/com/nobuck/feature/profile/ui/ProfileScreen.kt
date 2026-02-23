package com.nobuck.feature.profile.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.nobuck.feature.profile.data.ProfileRepositoryImpl
import com.nobuck.feature.profile.domain.GetProfileItemsUseCase
import kotlinx.coroutines.launch

data class ProfileUiState(val title: String = "Profile")
sealed interface ProfileUiEvent { data object Load : ProfileUiEvent }

class ProfileViewModel : ViewModel() {
    var state by mutableStateOf(ProfileUiState())
        private set
    private val useCase = GetProfileItemsUseCase(ProfileRepositoryImpl())
    fun onEvent(event: ProfileUiEvent) {
        if (event is ProfileUiEvent.Load) {
            viewModelScope.launch { state = state.copy(title = useCase().first().title) }
        }
    }
}

@Composable
fun ProfileRoute() { Text("Profile screen") }

fun NavGraphBuilder.profileGraph(route: String) {
    composable(route) { ProfileRoute() }
}
