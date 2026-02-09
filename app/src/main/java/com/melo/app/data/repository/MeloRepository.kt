package com.melo.app.data.repository

import com.melo.app.data.local.MeloDatabase
import com.melo.app.data.local.dao.CommentDao
import com.melo.app.data.local.dao.LikedRouteDao
import com.melo.app.data.local.dao.UserRouteDao
import com.melo.app.data.local.dao.UserStopDao
import com.melo.app.data.local.entity.LikedRouteEntity
import com.melo.app.data.local.entity.UserCommentEntity
import com.melo.app.data.local.entity.UserRouteEntity
import com.melo.app.data.local.entity.UserStopEntity
import com.melo.app.data.model.Route
import com.melo.app.data.model.Stop
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.runBlocking

class MeloRepository(
    private val database: MeloDatabase
) {
    private val commentDao: CommentDao = database.commentDao()
    private val likedRouteDao: LikedRouteDao = database.likedRouteDao()
    private val userRouteDao: UserRouteDao = database.userRouteDao()
    private val userStopDao: UserStopDao = database.userStopDao()

    // Comments
    fun getCommentsByRouteId(routeId: String): Flow<List<UserCommentEntity>> {
        return commentDao.getCommentsByRouteId(routeId)
    }

    suspend fun addComment(comment: UserCommentEntity) {
        commentDao.insertComment(comment)
    }

    // Likes
    fun getAllLikedRoutes(): Flow<List<LikedRouteEntity>> {
        return likedRouteDao.getAllLikedRoutes()
    }

    suspend fun isLiked(routeId: String): Boolean {
        return likedRouteDao.isLiked(routeId)
    }

    suspend fun likeRoute(routeId: String) {
        likedRouteDao.insertLikedRoute(LikedRouteEntity(routeId, System.currentTimeMillis()))
    }

    suspend fun unlikeRoute(routeId: String) {
        likedRouteDao.unlikeRoute(routeId)
    }

    // User Routes
    fun getAllUserRoutes(): Flow<List<Route>> {
        return userRouteDao.getAllUserRoutes().flatMapLatest { routes: List<UserRouteEntity> ->
            flow {
                val routesWithStops: List<Route> = routes.map { routeEntity: UserRouteEntity ->
                    val stops: List<Stop> = runBlocking {
                        userStopDao.getStopsByRouteIdSync(routeEntity.id)
                    }
                        .sortedBy { it.orderIndex }
                        .map { stopEntity: UserStopEntity ->
                            Stop(
                                id = stopEntity.id,
                                name = stopEntity.name,
                                description = stopEntity.description,
                                tip = stopEntity.tip,
                                lat = stopEntity.lat,
                                lng = stopEntity.lng,
                                imageUrl = stopEntity.imageUrl,
                                distanceFromPrevious = stopEntity.distanceFromPrevious,
                                navigationLink = stopEntity.navigationLink,
                                instagramLink = stopEntity.instagramLink
                            )
                        }
                    Route(
                        id = routeEntity.id,
                        title = routeEntity.title,
                        description = routeEntity.description,
                        categories = routeEntity.categories,
                        duration = routeEntity.duration,
                        area = routeEntity.area,
                        isFree = routeEntity.isFree,
                        strollerFriendly = routeEntity.strollerFriendly,
                        coverImageUrl = routeEntity.coverImageUrl,
                        stops = stops,
                        likesCount = routeEntity.likesCount,
                        createdByUser = true
                    )
                }
                emit(routesWithStops)
            }
        }
    }

    suspend fun saveUserRoute(route: Route) {
        val routeEntity = UserRouteEntity(
            id = route.id,
            title = route.title,
            description = route.description,
            categories = route.categories,
            duration = route.duration,
            area = route.area,
            isFree = route.isFree,
            strollerFriendly = route.strollerFriendly,
            coverImageUrl = route.coverImageUrl,
            likesCount = route.likesCount,
            createdAt = System.currentTimeMillis()
        )
        userRouteDao.insertRoute(routeEntity)

        val stopEntities = route.stops.mapIndexed { index, stop ->
            UserStopEntity(
                id = stop.id,
                routeId = route.id,
                name = stop.name,
                description = stop.description,
                tip = stop.tip,
                lat = stop.lat,
                lng = stop.lng,
                imageUrl = stop.imageUrl,
                distanceFromPrevious = stop.distanceFromPrevious,
                navigationLink = stop.navigationLink,
                instagramLink = stop.instagramLink,
                orderIndex = index
            )
        }
        userStopDao.insertStops(stopEntities)
    }

    suspend fun getUserRouteWithStops(routeId: String): Route? {
        val routeEntity = userRouteDao.getRouteById(routeId) ?: return null
        val stops = userStopDao.getStopsByRouteIdSync(routeId)
            .sortedBy { it.orderIndex }
            .map { stopEntity ->
                Stop(
                    id = stopEntity.id,
                    name = stopEntity.name,
                    description = stopEntity.description,
                    tip = stopEntity.tip,
                    lat = stopEntity.lat,
                    lng = stopEntity.lng,
                    imageUrl = stopEntity.imageUrl,
                    distanceFromPrevious = stopEntity.distanceFromPrevious,
                    navigationLink = stopEntity.navigationLink,
                    instagramLink = stopEntity.instagramLink
                )
            }
        return Route(
            id = routeEntity.id,
            title = routeEntity.title,
            description = routeEntity.description,
            categories = routeEntity.categories,
            duration = routeEntity.duration,
            area = routeEntity.area,
            isFree = routeEntity.isFree,
            strollerFriendly = routeEntity.strollerFriendly,
            coverImageUrl = routeEntity.coverImageUrl,
            stops = stops,
            likesCount = routeEntity.likesCount,
            createdByUser = true
        )
    }
}
