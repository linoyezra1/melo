package com.melo.app.data.local.dao

import androidx.room.*
import com.melo.app.data.local.entity.UserStopEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserStopDao {
    @Query("SELECT * FROM user_stops WHERE routeId = :routeId ORDER BY orderIndex ASC")
    fun getStopsByRouteId(routeId: String): Flow<List<UserStopEntity>>

    @Query("SELECT * FROM user_stops WHERE routeId = :routeId ORDER BY orderIndex ASC")
    suspend fun getStopsByRouteIdSync(routeId: String): List<UserStopEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStop(stop: UserStopEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStops(stops: List<UserStopEntity>)

    @Delete
    suspend fun deleteStop(stop: UserStopEntity)

    @Query("DELETE FROM user_stops WHERE routeId = :routeId")
    suspend fun deleteStopsByRouteId(routeId: String)
}


