package com.autohub.app.data.mapper

import com.autohub.app.data.local.entity.CarBrandEntity
import com.autohub.app.data.local.entity.CarDetailEntity
import com.autohub.app.data.local.entity.CarEntity
import com.autohub.app.data.remote.dto.CarBrandDto
import com.autohub.app.data.remote.dto.CarDetailDto
import com.autohub.app.data.remote.dto.CarDto
import com.autohub.app.domain.model.Car
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import javax.inject.Inject

class CarMapper @Inject constructor() {

    private val gson = Gson()

    fun mapFromDto(dto: CarDto): Car {
        return Car(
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
    }

    fun mapToEntity(dto: CarDto): CarEntity {
        return CarEntity(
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
    }

    fun mapFromEntity(entity: CarEntity): Car {
        return Car(
            id = entity.id,
            brandId = entity.brandId,
            name = entity.name,
            level = entity.level,
            priceMin = entity.priceMin,
            priceMax = entity.priceMax,
            energyType = entity.energyType,
            imageUrl = entity.imageUrl,
            isFavorite = entity.isFavorite
        )
    }

    fun mapBrandFromDto(dto: CarBrandDto): CarBrandEntity {
        return CarBrandEntity(
            id = dto.id,
            name = dto.name,
            logoUrl = dto.logoUrl,
            initial = dto.initial
        )
    }

    fun mapDetailToEntity(dto: CarDetailDto): CarDetailEntity {
        return CarDetailEntity(
            id = dto.id,
            brandId = dto.brandId,
            name = dto.name,
            level = dto.level,
            priceMin = dto.priceMin,
            priceMax = dto.priceMax,
            energyType = dto.energyType,
            imageUrl = dto.imageUrl,
            images = dto.images?.let { gson.toJson(it) },
            description = dto.description,
            engine = dto.specs?.engine,
            transmission = dto.specs?.transmission,
            fuelConsumption = dto.specs?.fuelConsumption,
            seats = dto.specs?.seats,
            dimensions = dto.specs?.dimensions,
            isFavorite = dto.isFavorite
        )
    }
}
