package com.melo.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.melo.app.data.MockData
import com.melo.app.data.model.Route
import com.melo.app.data.repository.MeloRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class FavoritesViewModel(
    private val repository: MeloRepository
) : ViewModel() {
    val likedRoutes: StateFlow<List<Route>> = combine(
        repository.getAllLikedRoutes(),
        flowOf(MockData.routes),
        repository.getAllUserRoutes()
    ) { likedEntities, mockRoutes, userRoutes ->
        val allRoutes = (mockRoutes + userRoutes)
        likedEntities.mapNotNull { likedEntity ->
            allRoutes.find { it.id == likedEntity.routeId }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    companion object {
        fun provideFactory(repository: MeloRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return FavoritesViewModel(repository) as T
                }
            }
    }
}
