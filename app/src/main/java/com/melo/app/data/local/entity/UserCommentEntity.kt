package com.melo.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_comments")
data class UserCommentEntity(
    @PrimaryKey
    val id: String,
    val routeId: String,
    val username: String,
    val text: String,
    val rating: Int? = null,
    val timestamp: Long
)
