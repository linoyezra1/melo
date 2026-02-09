package com.melo.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "user_stops",
    foreignKeys = [
        ForeignKey(
            entity = UserRouteEntity::class,
            parentColumns = ["id"],
            childColumns = ["routeId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("routeId")]
)
data class UserStopEntity(
    @PrimaryKey
    val id: String,
    val routeId: String,
    val name: String,
    val description: String,
    val tip: String? = null,
    val lat: Double,
    val lng: Double,
    val imageUrl: String,
    val distanceFromPrevious: Double? = null,
    val navigationLink: String? = null,
    val instagramLink: String? = null,
    val orderIndex: Int
)


