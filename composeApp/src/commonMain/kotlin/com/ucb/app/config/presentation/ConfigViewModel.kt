package com.ucb.app.config.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ucb.app.config.domain.GetAppConfigUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ConfigViewModel(
    private val getAppConfigUseCase: GetAppConfigUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ConfigUiState())
    val uiState: StateFlow<ConfigUiState> = _uiState.asStateFlow()

    init {
        observeConfig()
    }

    private fun observeConfig() {
        viewModelScope.launch {
            getAppConfigUseCase().collectLatest { config ->
                _uiState.value = ConfigUiState(
                    message = config?.message ?: "No hay configuración guardada todavía",
                    isLoading = false
                )
            }
        }
    }
}