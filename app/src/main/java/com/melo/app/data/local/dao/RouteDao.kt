package com.melo.app.data.local.dao

import androidx.room.*
import com.melo.app.data.local.entity.RouteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RouteDao {
    @Query("SELECT * FROM routes ORDER BY likesCount DESC")
    fun getAllRoutes(): Flow<List<RouteEntity>>

    @Query("SELECT * FROM routes WHERE id = :routeId")
    suspend fun getRouteById(routeId: String): RouteEntity?

    @Query("SELECT * FROM routes WHERE createdByUser = 1")
    fun getUserCreatedRoutes(): Flow<List<RouteEntity>>

    @Query("""
        SELECT DISTINCT r.* FROM routes r
        INNER JOIN liked_routes lr ON r.id = lr.routeId
        ORDER BY lr.likedAt DESC
    """)
    fun getLikedRoutes(): Flow<List<RouteEntity>>

    @Query("""
        SELECT * FROM routes 
        WHERE (:categories IS NULL OR categories LIKE '%' || :category || '%')
        ORDER BY likesCount DESC
    """)
    fun getRoutesByCategory(category: String?): Flow<List<RouteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoute(route: RouteEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoutes(routes: List<RouteEntity>)

    @Update
    suspend fun updateRoute(route: RouteEntity)

    @Query("UPDATE routes SET likesCount = likesCount + 1 WHERE id = :routeId")
    suspend fun incrementLikes(routeId: String)

    @Query("UPDATE routes SET likesCount = likesCount - 1 WHERE id = :routeId")
    suspend fun decrementLikes(routeId: String)

    @Delete
    suspend fun deleteRoute(route: RouteEntity)
}

