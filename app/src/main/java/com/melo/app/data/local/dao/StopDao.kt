package com.melo.app.data.local.dao

import androidx.room.*
import com.melo.app.data.local.entity.StopEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StopDao {
    @Query("SELECT * FROM stops WHERE routeId = :routeId ORDER BY id")
    fun getStopsByRouteId(routeId: String): Flow<List<StopEntity>>

    @Query("SELECT * FROM stops WHERE routeId = :routeId")
    suspend fun getStopsByRouteIdSync(routeId: String): List<StopEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStop(stop: StopEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStops(stops: List<StopEntity>)

    @Update
    suspend fun updateStop(stop: StopEntity)

    @Delete
    suspend fun deleteStop(stop: StopEntity)

    @Query("DELETE FROM stops WHERE routeId = :routeId")
    suspend fun deleteStopsByRouteId(routeId: String)
}

