package com.melo.app.data.local.dao

import androidx.room.*
import com.melo.app.data.local.entity.LikedRouteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LikedRouteDao {
    @Query("SELECT * FROM liked_routes ORDER BY likedAt DESC")
    fun getAllLikedRoutes(): Flow<List<LikedRouteEntity>>

    @Query("SELECT * FROM liked_routes WHERE routeId = :routeId")
    suspend fun getLikedRoute(routeId: String): LikedRouteEntity?

    @Query("SELECT COUNT(*) FROM liked_routes WHERE routeId = :routeId")
    suspend fun isLiked(routeId: String): Boolean

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLikedRoute(likedRoute: LikedRouteEntity)

    @Delete
    suspend fun deleteLikedRoute(likedRoute: LikedRouteEntity)

    @Query("DELETE FROM liked_routes WHERE routeId = :routeId")
    suspend fun unlikeRoute(routeId: String)
}
