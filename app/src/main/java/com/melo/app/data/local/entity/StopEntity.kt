package com.melo.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "stops",
    foreignKeys = [
        ForeignKey(
            entity = RouteEntity::class,
            parentColumns = ["id"],
            childColumns = ["routeId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class StopEntity(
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
    val instagramLink: String? = null
)

