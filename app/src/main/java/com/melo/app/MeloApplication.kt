package com.melo.app

import android.app.Application
import androidx.room.Room
import com.melo.app.data.local.MeloDatabase
import com.melo.app.data.repository.MeloRepository
import java.util.Locale

class MeloApplication : Application() {
    val database: MeloDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            MeloDatabase::class.java,
            "melo_database"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    val repository: MeloRepository by lazy {
        MeloRepository(database)
    }

    override fun onCreate() {
        super.onCreate()
        // Force Hebrew locale for RTL support
        val config = resources.configuration
        config.setLocale(Locale("he"))
        resources.updateConfiguration(config, resources.displayMetrics)
    }
}

