package com.melo.app.data.local.dao

import androidx.room.*
import com.melo.app.data.local.entity.UserRouteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserRouteDao {
    @Query("SELECT * FROM user_routes ORDER BY createdAt DESC")
    fun getAllUserRoutes(): Flow<List<UserRouteEntity>>

    @Query("SELECT * FROM user_routes WHERE id = :routeId")
    suspend fun getRouteById(routeId: String): UserRouteEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoute(route: UserRouteEntity)

    @Update
    suspend fun updateRoute(route: UserRouteEntity)

    @Delete
    suspend fun deleteRoute(route: UserRouteEntity)
}


