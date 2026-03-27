package com.autohub.app.data.repository

import com.autohub.app.data.mock.MockData
import com.autohub.app.domain.model.Car
import com.autohub.app.domain.repository.CarRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockCarRepository @Inject constructor() : CarRepository {

    override fun getCarList(): Flow<List<Car>> = flow {
        emit(MockData.mockCarList)
    }

    override suspend fun getCarDetail(id: String): Result<Car> {
        val car = MockData.getCarById(id)
        return if (car != null) {
            Result.success(car)
        } else {
            Result.failure(Exception("Car not found"))
        }
    }

    override fun searchCars(
        level: String?,
        priceRange: Pair<Double, Double>?,
        energyType: String?
    ): Flow<List<Car>> = flow {
        val filtered = MockData.getCarsByFilter(
            level,
            energyType,
            priceRange?.first,
            priceRange?.second
        )
        emit(filtered)
    }

    override suspend fun toggleFavorite(id: String): Result<Boolean> {
        val car = MockData.getCarById(id)
        return if (car != null) {
            Result.success(!car.isFavorite)
        } else {
            Result.failure(Exception("Car not found"))
        }
    }

    override fun getFavoriteCars(): Flow<List<Car>> = flow {
        emit(MockData.mockCarList.filter { it.isFavorite })
    }

    override suspend fun refreshCars(): Result<Unit> {
        return Result.success(Unit)
    }

    fun searchCarsByQuery(query: String): Flow<List<Car>> = flow {
        emit(MockData.searchCars(query))
    }
}
