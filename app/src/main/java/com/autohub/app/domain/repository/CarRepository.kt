package com.autohub.app.domain.repository

import com.autohub.app.domain.model.Car
import kotlinx.coroutines.flow.Flow

interface CarRepository {
    fun getCarList(): Flow<List<Car>>
    suspend fun getCarDetail(id: String): Result<Car>
    fun searchCars(
        level: String? = null,
        priceRange: Pair<Double, Double>? = null,
        energyType: String? = null
    ): Flow<List<Car>>
    suspend fun toggleFavorite(id: String): Result<Boolean>
    fun getFavoriteCars(): Flow<List<Car>>
    suspend fun refreshCars(): Result<Unit>
}
