package com.autohub.app.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.autohub.app.domain.model.Car
import com.autohub.app.domain.usecase.GetCarListUseCase
import com.autohub.app.domain.usecase.SearchCarsUseCase
import com.autohub.app.domain.usecase.ToggleCarFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CarViewModel @Inject constructor(
    getCarListUseCase: GetCarListUseCase,
    private val searchCarsUseCase: SearchCarsUseCase,
    private val toggleCarFavoriteUseCase: ToggleCarFavoriteUseCase
) : ViewModel() {

    val carList: Flow<List<Car>> = getCarListUseCase()

    private val _uiState = MutableStateFlow(CarUiState())
    val uiState: StateFlow<CarUiState> = _uiState.asStateFlow()

    fun searchCars(
        level: String? = null,
        priceRange: Pair<Double, Double>? = null,
        energyType: String? = null
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            searchCarsUseCase(level, priceRange, energyType)
            _uiState.value = _uiState.value.copy(isLoading = false)
        }
    }

    fun toggleFavorite(carId: Int) {
        viewModelScope.launch {
            toggleCarFavoriteUseCase(carId)
                .onSuccess { }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        errorMessage = error.message
                    )
                }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

data class CarUiState(
    val isLoading: Boolean = false,
    val selectedLevel: String? = null,
    val selectedPriceRange: Pair<Double, Double>? = null,
    val selectedEnergyType: String? = null,
    val errorMessage: String? = null
)
