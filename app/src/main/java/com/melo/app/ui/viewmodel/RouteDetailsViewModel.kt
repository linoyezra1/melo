package com.melo.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.melo.app.data.MockData
import com.melo.app.data.local.entity.UserCommentEntity
import com.melo.app.data.model.Route
import com.melo.app.data.repository.MeloRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID

class RouteDetailsViewModel(
    private val repository: MeloRepository,
    routeId: String
) : ViewModel() {
    private val _route = MutableStateFlow<Route?>(null)
    val route: StateFlow<Route?> = _route.asStateFlow()

    val comments = repository.getCommentsByRouteId(routeId)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _isLiked = MutableStateFlow(false)
    val isLiked: StateFlow<Boolean> = _isLiked.asStateFlow()

    init {
        loadRoute(routeId)
        checkIfLiked(routeId)
    }

    private fun loadRoute(routeId: String) {
        viewModelScope.launch {
            // Try to get from mock data first
            val mockRoute = MockData.routes.find { it.id == routeId }
            if (mockRoute != null) {
                _route.value = mockRoute
            } else {
                // Try to get from user routes
                val userRoute = repository.getUserRouteWithStops(routeId)
                _route.value = userRoute
            }
        }
    }

    private fun checkIfLiked(routeId: String) {
        viewModelScope.launch {
            _isLiked.value = repository.isLiked(routeId)
        }
    }

    fun addComment(username: String, text: String, rating: Int? = null) {
        val routeId = _route.value?.id ?: return
        viewModelScope.launch {
            val comment = UserCommentEntity(
                id = UUID.randomUUID().toString(),
                routeId = routeId,
                username = username,
                text = text,
                rating = rating,
                timestamp = System.currentTimeMillis()
            )
            repository.addComment(comment)
        }
    }

    fun toggleLike() {
        val routeId = _route.value?.id ?: return
        viewModelScope.launch {
            if (_isLiked.value) {
                repository.unlikeRoute(routeId)
                _isLiked.value = false
                _route.value = _route.value?.copy(likesCount = maxOf(0, (_route.value?.likesCount ?: 0) - 1))
            } else {
                repository.likeRoute(routeId)
                _isLiked.value = true
                _route.value = _route.value?.copy(likesCount = (_route.value?.likesCount ?: 0) + 1)
            }
        }
    }

    companion object {
        fun provideFactory(
            repository: MeloRepository,
            routeId: String
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return RouteDetailsViewModel(repository, routeId) as T
            }
        }
    }
}
