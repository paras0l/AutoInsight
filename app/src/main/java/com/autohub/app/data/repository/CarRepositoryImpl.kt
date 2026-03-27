package com.autohub.app.data.repository

import com.autohub.app.data.local.dao.CarDao
import com.autohub.app.data.mapper.CarMapper
import com.autohub.app.data.remote.api.AutoHubApi
import com.autohub.app.domain.model.Car
import com.autohub.app.domain.repository.CarRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CarRepositoryImpl @Inject constructor(
    private val api: AutoHubApi,
    private val carDao: CarDao,
    private val mapper: CarMapper
) : CarRepository {

    override fun getCarList(): Flow<List<Car>> {
        return carDao.getAllCars().map { entities ->
            entities.map { mapper.mapFromEntity(it) }
        }
    }

    override suspend fun getCarDetail(id: String): Result<Car> {
        return try {
            val response = api.getCarDetail(id)
            if (response.isSuccessful) {
                response.body()?.data?.let { dto ->
                    val car = mapper.mapFromDto(
                        com.autohub.app.data.remote.dto.CarDto(
                            id = dto.id,
                            brandId = dto.brandId,
                            name = dto.name,
                            level = dto.level,
                            priceMin = dto.priceMin,
                            priceMax = dto.priceMax,
                            energyType = dto.energyType,
                            imageUrl = dto.imageUrl,
                            isFavorite = dto.isFavorite
                        )
                    )
                    Result.success(car)
                } ?: Result.failure(Exception("Empty response"))
            } else {
                Result.failure(Exception("Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun searchCars(
        level: String?,
        priceRange: Pair<Double, Double>?,
        energyType: String?
    ): Flow<List<Car>> = flow {
        emit(emptyList())
    }

    override suspend fun toggleFavorite(id: String): Result<Boolean> {
        return try {
            val car = carDao.getCarById(id)
            val newStatus = !(car?.isFavorite ?: false)
            carDao.updateFavoriteStatus(id, newStatus)
            Result.success(newStatus)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getFavoriteCars(): Flow<List<Car>> {
        return carDao.getFavoriteCars().map { entities ->
            entities.map { mapper.mapFromEntity(it) }
        }
    }

    override suspend fun refreshCars(): Result<Unit> {
        return try {
            val response = api.getCarList(1)
            if (response.isSuccessful) {
                response.body()?.data?.list?.let { dtoList ->
                    val entities = dtoList.map { mapper.mapToEntity(it) }
                    carDao.insertAllCars(entities)
                }
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
