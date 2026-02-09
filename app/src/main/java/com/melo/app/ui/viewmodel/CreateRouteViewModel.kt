package com.melo.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.melo.app.data.MockData
import com.melo.app.data.model.Route
import com.melo.app.data.model.Stop
import com.melo.app.data.repository.MeloRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import kotlin.math.roundToInt

class CreateRouteViewModel(
    private val repository: MeloRepository
) : ViewModel() {
    var title: String = ""
    var description: String = ""
    var selectedCategories: MutableSet<String> = mutableSetOf()
    
    private val _stops = MutableStateFlow<List<Stop>>(emptyList())
    val stops: StateFlow<List<Stop>> = _stops.asStateFlow()
    
    var area: String = "כל מקום"
    var duration: String = "2-3 שעות"
    var isFree: Boolean = true
    var strollerFriendly: Boolean = false
    var coverImageUrl: String = "https://images.unsplash.com/photo-1556912172-45b7abe8b7e1?w=800"

    fun addStop(stop: Stop) {
        val currentStops = _stops.value.toMutableList()
        val updatedStop = if (currentStops.isNotEmpty()) {
            val previousStop = currentStops.last()
            val distance = calculateDistance(
                previousStop.lat, previousStop.lng,
                stop.lat, stop.lng
            )
            stop.copy(distanceFromPrevious = distance)
        } else {
            stop
        }
        currentStops.add(updatedStop)
        _stops.value = currentStops
    }

    fun updateStop(index: Int, stop: Stop) {
        val currentStops = _stops.value.toMutableList()
        if (index in currentStops.indices) {
            val previousStop = if (index > 0) currentStops[index - 1] else null
            val distance = previousStop?.let {
                calculateDistance(it.lat, it.lng, stop.lat, stop.lng)
            }
            currentStops[index] = stop.copy(distanceFromPrevious = distance)
            
            // Update next stop's distance if exists
            if (index < currentStops.size - 1) {
                val nextStop = currentStops[index + 1]
                val nextDistance = calculateDistance(stop.lat, stop.lng, nextStop.lat, nextStop.lng)
                currentStops[index + 1] = nextStop.copy(distanceFromPrevious = nextDistance)
            }
            _stops.value = currentStops
        }
    }

    fun removeStop(index: Int) {
        val currentStops = _stops.value.toMutableList()
        if (index in currentStops.indices) {
            currentStops.removeAt(index)
            // Update next stop's distance
            if (index < currentStops.size) {
                val nextStop = currentStops[index]
                val previousStop = if (index > 0) currentStops[index - 1] else null
                val distance = previousStop?.let {
                    calculateDistance(it.lat, it.lng, nextStop.lat, nextStop.lng)
                }
                currentStops[index] = nextStop.copy(distanceFromPrevious = distance)
            }
            _stops.value = currentStops
        }
    }

    fun saveRoute(onSuccess: () -> Unit, onError: (String) -> Unit) {
        if (title.isBlank()) {
            onError("נא להזין כותרת")
            return
        }
        if (description.isBlank()) {
            onError("נא להזין תיאור")
            return
        }
        if (selectedCategories.isEmpty()) {
            onError("נא לבחור לפחות קטגוריה אחת")
            return
        }
        if (_stops.value.isEmpty()) {
            onError("נא להוסיף לפחות תחנה אחת")
            return
        }

        viewModelScope.launch {
            val route = Route(
                id = UUID.randomUUID().toString(),
                title = title,
                description = description,
                categories = selectedCategories.toList(),
                duration = duration,
                area = area,
                isFree = isFree,
                strollerFriendly = strollerFriendly,
                coverImageUrl = coverImageUrl,
                stops = _stops.value,
                likesCount = 0,
                createdByUser = true
            )
            repository.saveUserRoute(route)
            onSuccess()
        }
    }

    private fun calculateDistance(lat1: Double, lng1: Double, lat2: Double, lng2: Double): Double {
        val results = FloatArray(1)
        android.location.Location.distanceBetween(lat1, lng1, lat2, lng2, results)
        return (results[0] / 1000.0 * 100.0).roundToInt() / 100.0 // Round to 2 decimals
    }

    companion object {
        fun provideFactory(repository: MeloRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return CreateRouteViewModel(repository) as T
                }
            }
    }
}
