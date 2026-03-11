package com.autohub.app.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.autohub.app.data.repository.MockCarRepository
import com.autohub.app.domain.model.Car
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CarDetailViewModel @Inject constructor(
    private val carRepository: MockCarRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val carId: Int = savedStateHandle["carId"] ?: 0

    private val _uiState = MutableStateFlow(CarDetailUiState())
    val uiState: StateFlow<CarDetailUiState> = _uiState.asStateFlow()

    init {
        loadCarDetail()
    }

    private fun loadCarDetail() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            carRepository.getCarDetail(carId)
                .onSuccess { car ->
                    _uiState.value = _uiState.value.copy(
                        car = car,
                        isLoading = false
                    )
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = error.message
                    )
                }
        }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            _uiState.value.car?.let { car ->
                carRepository.toggleFavorite(car.id)
                    .onSuccess { isFavorite ->
                        _uiState.value = _uiState.value.copy(
                            car = car.copy(isFavorite = isFavorite)
                        )
                    }
            }
        }
    }
}

data class CarDetailUiState(
    val car: Car? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
