package com.autohub.app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class CarDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("brand_id")
    val brandId: String,
    @SerializedName("name")
    val name: String,
    @SerializedName("level")
    val level: String,
    @SerializedName("price_min")
    val priceMin: Double,
    @SerializedName("price_max")
    val priceMax: Double,
    @SerializedName("energy_type")
    val energyType: String,
    @SerializedName("image_url")
    val imageUrl: String?,
    @SerializedName("is_favorite")
    val isFavorite: Boolean
)

data class CarListResponse(
    @SerializedName("code")
    val code: Int,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val data: CarListData
)

data class CarListData(
    @SerializedName("list")
    val list: List<CarDto>,
    @SerializedName("total")
    val total: Int,
    @SerializedName("page")
    val page: Int,
    @SerializedName("pageSize")
    val pageSize: Int
)

data class CarBrandDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("name")
    val name: String,
    @SerializedName("logo_url")
    val logoUrl: String?,
    @SerializedName("initial")
    val initial: String
)

data class CarBrandListResponse(
    @SerializedName("code")
    val code: Int,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val data: List<CarBrandDto>
)

data class CarDetailDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("brand_id")
    val brandId: String,
    @SerializedName("name")
    val name: String,
    @SerializedName("level")
    val level: String,
    @SerializedName("price_min")
    val priceMin: Double,
    @SerializedName("price_max")
    val priceMax: Double,
    @SerializedName("energy_type")
    val energyType: String,
    @SerializedName("image_url")
    val imageUrl: String?,
    @SerializedName("images")
    val images: List<String>?,
    @SerializedName("description")
    val description: String?,
    @SerializedName("specs")
    val specs: CarSpecsDto?,
    @SerializedName("is_favorite")
    val isFavorite: Boolean
)

data class CarSpecsDto(
    @SerializedName("engine")
    val engine: String?,
    @SerializedName("transmission")
    val transmission: String?,
    @SerializedName("fuel_consumption")
    val fuelConsumption: String?,
    @SerializedName("seats")
    val seats: Int?,
    @SerializedName("dimensions")
    val dimensions: String?
)

data class CarDetailResponse(
    @SerializedName("code")
    val code: Int,
    @SerializedName("message")
    val message: String,
    @SerializedName("data")
    val data: CarDetailDto
)
