package com.autohub.app.data.local.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.autohub.app.data.local.entity.CarEntity
import com.autohub.app.data.local.entity.CarBrandEntity
import com.autohub.app.data.local.entity.CarDetailEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CarDao {
    @Query("SELECT * FROM cars ORDER BY id DESC")
    fun getAllCars(): Flow<List<CarEntity>>
    
    @Query("SELECT * FROM cars ORDER BY id DESC")
    fun getCarsPagingSource(): PagingSource<Int, CarEntity>
    
    @Query("SELECT * FROM cars WHERE id = :id")
    suspend fun getCarById(id: String): CarEntity?
    
    @Query("SELECT * FROM cars WHERE brand_id = :brandId ORDER BY id DESC")
    fun getCarsByBrand(brandId: String): Flow<List<CarEntity>>
    
    @Query("SELECT * FROM cars WHERE level = :level ORDER BY id DESC")
    fun getCarsByLevel(level: String): Flow<List<CarEntity>>
    
    @Query("SELECT * FROM cars WHERE energy_type = :energyType ORDER BY id DESC")
    fun getCarsByEnergyType(energyType: String): Flow<List<CarEntity>>
    
    @Query("SELECT * FROM cars WHERE price_min >= :minPrice AND price_max <= :maxPrice ORDER BY id DESC")
    fun getCarsByPriceRange(minPrice: Double, maxPrice: Double): Flow<List<CarEntity>>
    
    @Query("SELECT * FROM cars WHERE is_favorite = 1 ORDER BY id DESC")
    fun getFavoriteCars(): Flow<List<CarEntity>>
    
    @Query("""
        SELECT * FROM cars 
        WHERE (:level IS NULL OR level = :level)
        AND (:energyType IS NULL OR energy_type = :energyType)
        AND (:minPrice IS NULL OR price_max >= :minPrice)
        AND (:maxPrice IS NULL OR price_min <= :maxPrice)
        ORDER BY id DESC
    """)
    fun getCarsByFilters(
        level: String?,
        energyType: String?,
        minPrice: Double?,
        maxPrice: Double?
    ): Flow<List<CarEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCar(car: CarEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllCars(cars: List<CarEntity>)
    
    @Query("UPDATE cars SET is_favorite = :isFavorite WHERE id = :id")
    suspend fun updateFavoriteStatus(id: String, isFavorite: Boolean)
    
    @Query("DELETE FROM cars WHERE cached_at < :timestamp")
    suspend fun deleteOldCars(timestamp: Long)
    
    @Query("DELETE FROM cars")
    suspend fun deleteAllCars()
}

@Dao
interface CarBrandDao {
    @Query("SELECT * FROM car_brands ORDER BY initial ASC, name ASC")
    fun getAllBrands(): Flow<List<CarBrandEntity>>
    
    @Query("SELECT * FROM car_brands WHERE initial = :initial ORDER BY name ASC")
    fun getBrandsByInitial(initial: String): Flow<List<CarBrandEntity>>
    
    @Query("SELECT * FROM car_brands WHERE id = :id")
    suspend fun getBrandById(id: String): CarBrandEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBrand(brand: CarBrandEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllBrands(brands: List<CarBrandEntity>)
    
    @Query("DELETE FROM car_brands")
    suspend fun deleteAllBrands()
}

@Dao
interface CarDetailDao {
    @Query("SELECT * FROM car_details WHERE id = :id")
    suspend fun getCarDetailById(id: String): CarDetailEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCarDetail(carDetail: CarDetailEntity)
    
    @Query("UPDATE car_details SET is_favorite = :isFavorite WHERE id = :id")
    suspend fun updateFavoriteStatus(id: String, isFavorite: Boolean)
    
    @Query("DELETE FROM car_details WHERE cached_at < :timestamp")
    suspend fun deleteOldCarDetails(timestamp: Long)
}
