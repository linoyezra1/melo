package com.melo.app.data.model

data class Route(
    val id: String,
    val title: String,
    val description: String,
    val categories: List<String>,
    val duration: String,
    val area: String,
    val isFree: Boolean,
    val strollerFriendly: Boolean,
    val coverImageUrl: String,
    val stops: List<Stop>,
    val likesCount: Int = 0,
    val createdByUser: Boolean = false
)

