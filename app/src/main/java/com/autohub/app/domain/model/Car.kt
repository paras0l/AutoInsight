package com.autohub.app.domain.model

data class Car(
    val id: Int,
    val brandId: Int,
    val name: String,
    val level: String,
    val priceMin: Double,
    val priceMax: Double,
    val energyType: String,
    val imageUrl: String?,
    val isFavorite: Boolean = false
)
