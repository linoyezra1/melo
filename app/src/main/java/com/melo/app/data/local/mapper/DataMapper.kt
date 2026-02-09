package com.melo.app.data.local.mapper

import com.melo.app.data.local.entity.*
import com.melo.app.data.model.*

fun RouteEntity.toRoute(stops: List<Stop>): Route {
    return Route(
        id = id,
        title = title,
        description = description,
        categories = categories,
        duration = duration,
        area = area,
        isFree = isFree,
        strollerFriendly = strollerFriendly,
        coverImageUrl = coverImageUrl,
        stops = stops,
        likesCount = likesCount,
        createdByUser = createdByUser
    )
}

fun Route.toRouteEntity(): RouteEntity {
    return RouteEntity(
        id = id,
        title = title,
        description = description,
        categories = categories,
        duration = duration,
        area = area,
        isFree = isFree,
        strollerFriendly = strollerFriendly,
        coverImageUrl = coverImageUrl,
        likesCount = likesCount,
        createdByUser = createdByUser
    )
}

fun StopEntity.toStop(): Stop {
    return Stop(
        id = id,
        name = name,
        description = description,
        tip = tip,
        lat = lat,
        lng = lng,
        imageUrl = imageUrl,
        distanceFromPrevious = distanceFromPrevious,
        navigationLink = navigationLink,
        instagramLink = instagramLink
    )
}

fun Stop.toStopEntity(routeId: String): StopEntity {
    return StopEntity(
        id = id,
        routeId = routeId,
        name = name,
        description = description,
        tip = tip,
        lat = lat,
        lng = lng,
        imageUrl = imageUrl,
        distanceFromPrevious = distanceFromPrevious,
        navigationLink = navigationLink,
        instagramLink = instagramLink
    )
}

fun UserCommentEntity.toUserComment(): UserComment {
    return UserComment(
        id = id,
        routeId = routeId,
        username = username,
        text = text,
        rating = rating,
        timestamp = timestamp
    )
}

fun UserComment.toUserCommentEntity(): UserCommentEntity {
    return UserCommentEntity(
        id = id,
        routeId = routeId,
        username = username,
        text = text,
        rating = rating,
        timestamp = timestamp
    )
}

fun LikedRouteEntity.toLikedRoute(): LikedRoute {
    return LikedRoute(
        routeId = routeId,
        likedAt = likedAt
    )
}

fun LikedRoute.toLikedRouteEntity(): LikedRouteEntity {
    return LikedRouteEntity(
        routeId = routeId,
        likedAt = likedAt
    )
}

