package com.melo.app.data.model

data class Stop(
    val id: String,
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

