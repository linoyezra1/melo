package com.melo.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.melo.app.data.MockData
import com.melo.app.data.model.Route
import com.melo.app.data.repository.MeloRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class MapViewModel(
    private val repository: MeloRepository
) : ViewModel() {
    private val _routeId = MutableStateFlow<String?>(null)
    
    val route: StateFlow<Route?> = _routeId
        .filterNotNull()
        .flatMapLatest { id ->
            flow {
                val mockRoute = MockData.routes.find { it.id == id }
                if (mockRoute != null) {
                    emit(mockRoute)
                } else {
                    val userRoute = repository.getUserRouteWithStops(id)
                    emit(userRoute)
                }
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    fun loadRoute(routeId: String) {
        _routeId.value = routeId
    }

    companion object {
        fun provideFactory(repository: MeloRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return MapViewModel(repository) as T
                }
            }
    }
}
