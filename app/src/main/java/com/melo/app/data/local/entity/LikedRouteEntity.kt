package com.melo.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "liked_routes")
data class LikedRouteEntity(
    @PrimaryKey
    val routeId: String,
    val likedAt: Long
)

