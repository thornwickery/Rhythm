package com.onlyh.rhythm.feature.home

import androidx.lifecycle.ViewModel
import com.onlyh.rhythm.domain.repository.WelcomeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class HomeUiState(
    val message: String
)

class HomeViewModel(
    welcomeRepository: WelcomeRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(
        HomeUiState(message = welcomeRepository.welcomeMessage())
    )
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
}
