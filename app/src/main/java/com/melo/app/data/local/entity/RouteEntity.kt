package com.melo.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.melo.app.data.local.converter.StringListConverter

@Entity(tableName = "routes")
@TypeConverters(StringListConverter::class)
data class RouteEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val categories: List<String>,
    val duration: String,
    val area: String,
    val isFree: Boolean,
    val strollerFriendly: Boolean,
    val coverImageUrl: String,
    val likesCount: Int = 0,
    val createdByUser: Boolean = false
)

