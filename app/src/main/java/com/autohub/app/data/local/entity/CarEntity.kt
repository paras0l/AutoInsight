package com.autohub.app.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cars")
data class CarEntity(
    @PrimaryKey
    val id: String,
    @ColumnInfo(name = "brand_id")
    val brandId: String,
    @ColumnInfo(name = "name")
    val name: String,
    @ColumnInfo(name = "level")
    val level: String,
    @ColumnInfo(name = "price_min")
    val priceMin: Double,
    @ColumnInfo(name = "price_max")
    val priceMax: Double,
    @ColumnInfo(name = "energy_type")
    val energyType: String,
    @ColumnInfo(name = "image_url")
    val imageUrl: String?,
    @ColumnInfo(name = "is_favorite")
    val isFavorite: Boolean = false,
    @ColumnInfo(name = "cached_at")
    val cachedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "car_brands")
data class CarBrandEntity(
    @PrimaryKey
    val id: String,
    @ColumnInfo(name = "name")
    val name: String,
    @ColumnInfo(name = "logo_url")
    val logoUrl: String?,
    @ColumnInfo(name = "initial")
    val initial: String,
    @ColumnInfo(name = "cached_at")
    val cachedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "car_details")
data class CarDetailEntity(
    @PrimaryKey
    val id: String,
    @ColumnInfo(name = "brand_id")
    val brandId: String,
    @ColumnInfo(name = "name")
    val name: String,
    @ColumnInfo(name = "level")
    val level: String,
    @ColumnInfo(name = "price_min")
    val priceMin: Double,
    @ColumnInfo(name = "price_max")
    val priceMax: Double,
    @ColumnInfo(name = "energy_type")
    val energyType: String,
    @ColumnInfo(name = "image_url")
    val imageUrl: String?,
    @ColumnInfo(name = "images")
    val images: String?, // JSON string of List<String>
    @ColumnInfo(name = "description")
    val description: String?,
    @ColumnInfo(name = "engine")
    val engine: String?,
    @ColumnInfo(name = "transmission")
    val transmission: String?,
    @ColumnInfo(name = "fuel_consumption")
    val fuelConsumption: String?,
    @ColumnInfo(name = "seats")
    val seats: Int?,
    @ColumnInfo(name = "dimensions")
    val dimensions: String?,
    @ColumnInfo(name = "is_favorite")
    val isFavorite: Boolean = false,
    @ColumnInfo(name = "cached_at")
    val cachedAt: Long = System.currentTimeMillis()
)
