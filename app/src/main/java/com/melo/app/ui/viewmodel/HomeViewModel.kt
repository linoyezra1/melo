package com.melo.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.melo.app.data.MockData
import com.melo.app.data.model.Route
import com.melo.app.data.repository.MeloRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: MeloRepository
) : ViewModel() {
    val categories = MockData.categories

    private val _selectedCategories = MutableStateFlow<Set<String>>(emptySet())
    val selectedCategories: StateFlow<Set<String>> = _selectedCategories.asStateFlow()

    val allRoutes: StateFlow<List<Route>> = combine(
        flowOf(MockData.routes),
        repository.getAllUserRoutes()
    ) { mockRoutes, userRoutes ->
        (mockRoutes + userRoutes).sortedByDescending { it.likesCount }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MockData.routes
    )

    val filteredRoutes: StateFlow<List<Route>> = combine(
        allRoutes,
        selectedCategories
    ) { routes, selected ->
        if (selected.isEmpty()) {
            routes
        } else {
            routes.filter { route ->
                route.categories.any { it in selected }
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MockData.routes
    )

    val popularRoutes: StateFlow<List<Route>> = filteredRoutes.map { routes ->
        routes.take(3)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MockData.routes.take(3)
    )

    fun toggleCategory(category: String) {
        _selectedCategories.value = if (category in _selectedCategories.value) {
            _selectedCategories.value - category
        } else {
            _selectedCategories.value + category
        }
    }

    fun clearFilters() {
        _selectedCategories.value = emptySet()
    }

    companion object {
        fun provideFactory(repository: MeloRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return HomeViewModel(repository) as T
                }
            }
    }
}
