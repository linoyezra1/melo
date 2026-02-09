package com.melo.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.melo.app.data.local.converter.ListConverter
import com.melo.app.data.local.dao.CommentDao
import com.melo.app.data.local.dao.LikedRouteDao
import com.melo.app.data.local.dao.UserRouteDao
import com.melo.app.data.local.dao.UserStopDao
import com.melo.app.data.local.entity.LikedRouteEntity
import com.melo.app.data.local.entity.UserCommentEntity
import com.melo.app.data.local.entity.UserRouteEntity
import com.melo.app.data.local.entity.UserStopEntity

@Database(
    entities = [
        UserCommentEntity::class,
        LikedRouteEntity::class,
        UserRouteEntity::class,
        UserStopEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(ListConverter::class)
abstract class MeloDatabase : RoomDatabase() {
    abstract fun commentDao(): CommentDao
    abstract fun likedRouteDao(): LikedRouteDao
    abstract fun userRouteDao(): UserRouteDao
    abstract fun userStopDao(): UserStopDao
}
