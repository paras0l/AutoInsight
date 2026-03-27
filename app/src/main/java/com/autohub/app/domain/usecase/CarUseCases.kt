package com.autohub.app.domain.usecase

import com.autohub.app.domain.model.Car
import com.autohub.app.domain.repository.CarRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCarListUseCase @Inject constructor(
    private val carRepository: CarRepository
) {
    operator fun invoke() = carRepository.getCarList()
}

class GetCarDetailUseCase @Inject constructor(
    private val carRepository: CarRepository
) {
    suspend operator fun invoke(id: String) = carRepository.getCarDetail(id)
}

class SearchCarsUseCase @Inject constructor(
    private val carRepository: CarRepository
) {
    operator fun invoke(
        level: String? = null,
        priceRange: Pair<Double, Double>? = null,
        energyType: String? = null
    ) = carRepository.searchCars(level, priceRange, energyType)
}

class ToggleCarFavoriteUseCase @Inject constructor(
    private val carRepository: CarRepository
) {
    suspend operator fun invoke(id: String) = carRepository.toggleFavorite(id)
}
