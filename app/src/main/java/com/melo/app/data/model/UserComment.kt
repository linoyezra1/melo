package com.melo.app.data.model

data class UserComment(
    val id: String,
    val routeId: String,
    val username: String,
    val text: String,
    val rating: Int? = null, // 1-5
    val timestamp: Long
)

