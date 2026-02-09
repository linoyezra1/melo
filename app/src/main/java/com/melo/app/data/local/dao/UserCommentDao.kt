package com.melo.app.data.local.dao

import androidx.room.*
import com.melo.app.data.local.entity.UserCommentEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserCommentDao {
    @Query("SELECT * FROM user_comments WHERE routeId = :routeId ORDER BY timestamp DESC")
    fun getCommentsByRouteId(routeId: String): Flow<List<UserCommentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertComment(comment: UserCommentEntity)

    @Delete
    suspend fun deleteComment(comment: UserCommentEntity)

    @Query("DELETE FROM user_comments WHERE routeId = :routeId")
    suspend fun deleteCommentsByRouteId(routeId: String)
}

