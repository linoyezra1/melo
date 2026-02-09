package com.melo.app.ui.screens.map

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import com.melo.app.data.model.Route
import com.melo.app.ui.theme.*
import com.melo.app.ui.viewmodel.MapViewModel
import com.melo.app.ui.viewmodel.ViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(
    routeId: String,
    onNavigateBack: () -> Unit,
    viewModelFactory: ViewModelFactory
) {
    val viewModel: MapViewModel = viewModel(factory = viewModelFactory)
    val route by viewModel.route.collectAsState()

    LaunchedEffect(routeId) {
        viewModel.loadRoute(routeId)
    }

    route?.let { routeData ->
        val stops = routeData.stops.filter { it.lat != 0.0 && it.lng != 0.0 }
        
        if (stops.isNotEmpty()) {
            val firstStop = stops.first()
            val cameraPositionState = rememberCameraPositionState {
                position = CameraPosition.fromLatLngZoom(
                    LatLng(firstStop.lat, firstStop.lng),
                    13f
                )
            }

            Box(modifier = Modifier.fillMaxSize()) {
                GoogleMap(
                    modifier = Modifier.fillMaxSize(),
                    cameraPositionState = cameraPositionState
                ) {
                    // Markers for each stop
                    stops.forEachIndexed { index, stop ->
                        Marker(
                            state = MarkerState(position = LatLng(stop.lat, stop.lng)),
                            title = stop.name,
                            snippet = "${index + 1}. ${stop.description}"
                        )
                    }

                    // Polyline connecting stops
                    if (stops.size > 1) {
                        val path = stops.map { LatLng(it.lat, it.lng) }
                        Polyline(
                            points = path,
                            color = WatermelonRed,
                            width = 8f
                        )
                    }
                }

                // Top App Bar
                TopAppBar(
                    title = { 
                        Text(
                            text = routeData.title,
                            color = WatermelonBlack
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onNavigateBack) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "חזור",
                                tint = WatermelonBlack
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.White.copy(alpha = 0.95f)
                    )
                )
            }
        } else {
            // No valid coordinates
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(BackgroundWhite)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "אין מיקומים זמינים למסלול זה",
                    style = MaterialTheme.typography.bodyLarge,
                    color = WatermelonBlack
                )
            }
        }
    } ?: run {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundWhite),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = WatermelonRed)
        }
    }
}

