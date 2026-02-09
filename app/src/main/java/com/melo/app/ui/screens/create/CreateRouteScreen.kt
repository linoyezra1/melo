package com.melo.app.ui.screens.create

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.melo.app.R
import com.melo.app.data.model.Stop
import com.melo.app.ui.theme.*
import com.melo.app.ui.viewmodel.CreateRouteViewModel
import com.melo.app.ui.viewmodel.ViewModelFactory
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateRouteScreen(
    onNavigateBack: () -> Unit,
    onRouteCreated: () -> Unit,
    viewModelFactory: ViewModelFactory
) {
    val viewModel: CreateRouteViewModel = viewModel(factory = viewModelFactory)
    val context = LocalContext.current
    var showError by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
    ) {
        TopAppBar(
            title = {
                Text(
                    text = stringResource(R.string.create_route),
                    color = WatermelonBlack
                )
            },
            navigationIcon = {
                IconButton(onClick = onNavigateBack) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = stringResource(R.string.back),
                        tint = WatermelonBlack
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = BackgroundWhite
            )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Title
            OutlinedTextField(
                value = viewModel.title,
                onValueChange = { viewModel.title = it },
                label = { Text(text = stringResource(R.string.route_title)) },
                placeholder = { Text(text = stringResource(R.string.route_title_hint)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Description
            OutlinedTextField(
                value = viewModel.description,
                onValueChange = { viewModel.description = it },
                label = { Text(text = stringResource(R.string.route_description)) },
                placeholder = { Text(text = stringResource(R.string.route_description_hint)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                minLines = 3
            )

            // Categories
            Text(
                text = stringResource(R.string.select_categories),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = WatermelonBlack
            )
            val categories = remember {
                listOf(
                    R.string.category_couples,
                    R.string.category_friends,
                    R.string.category_family,
                    R.string.category_with_kids,
                    R.string.category_food,
                    R.string.category_nature,
                    R.string.category_urban,
                    R.string.category_spontaneous,
                    R.string.category_home
                )
            }
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories) { categoryRes ->
                    val category = stringResource(categoryRes)
                    FilterChip(
                        selected = category in viewModel.selectedCategories,
                        onClick = {
                            if (category in viewModel.selectedCategories) {
                                viewModel.selectedCategories.remove(category)
                            } else {
                                viewModel.selectedCategories.add(category)
                            }
                        },
                        label = { Text(text = category) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Stops
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.stops),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = WatermelonBlack
                )
                TextButton(onClick = {
                    viewModel.addStop(
                        Stop(
                            id = UUID.randomUUID().toString(),
                            name = "",
                            description = "",
                            lat = 0.0,
                            lng = 0.0,
                            imageUrl = "https://images.unsplash.com/photo-1517248135467-4c7edcad34c4?w=600"
                        )
                    )
                }) {
                    Text(text = stringResource(R.string.add_stop), color = WatermelonRed)
                }
            }

            val stops by viewModel.stops.collectAsState()
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                itemsIndexed(stops) { index, stop ->
                    StopEditCard(
                        stop = stop,
                        index = index,
                        onUpdate = { updatedStop ->
                            viewModel.updateStop(index, updatedStop)
                        },
                        onRemove = {
                            viewModel.removeStop(index)
                        },
                        onPickLocation = {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps"))
                            context.startActivity(intent)
                        }
                    )
                }
            }

            // Error message
            showError?.let { error ->
                Text(
                    text = error,
                    color = WatermelonRed,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            // Save button
            Button(
                onClick = {
                    viewModel.saveRoute(
                        onSuccess = {
                            onRouteCreated()
                        },
                        onError = { error ->
                            showError = error
                        }
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = WatermelonRed
                )
            ) {
                Text(
                    text = stringResource(R.string.save_route),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun StopEditCard(
    stop: Stop,
    index: Int,
    onUpdate: (Stop) -> Unit,
    onRemove: () -> Unit,
    onPickLocation: () -> Unit
) {
    var name by remember(stop.id) { mutableStateOf(stop.name) }
    var description by remember(stop.id) { mutableStateOf(stop.description) }
    var tip by remember(stop.id) { mutableStateOf(stop.tip ?: "") }
    var instagramLink by remember(stop.id) { mutableStateOf(stop.instagramLink ?: "") }
    var imageUrl by remember(stop.id) { mutableStateOf(stop.imageUrl) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${stringResource(R.string.stop_name)} ${index + 1}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = WatermelonBlack
                )
                IconButton(onClick = onRemove) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = stringResource(R.string.remove_stop),
                        tint = WatermelonRed
                    )
                }
            }

            OutlinedTextField(
                value = name,
                onValueChange = {
                    name = it
                    onUpdate(stop.copy(name = it))
                },
                label = { Text(text = stringResource(R.string.stop_name)) },
                placeholder = { Text(text = stringResource(R.string.stop_name_hint)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = description,
                onValueChange = {
                    description = it
                    onUpdate(stop.copy(description = it))
                },
                label = { Text(text = stringResource(R.string.stop_description)) },
                placeholder = { Text(text = stringResource(R.string.stop_description_hint)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                minLines = 3
            )

            OutlinedTextField(
                value = tip,
                onValueChange = {
                    tip = it
                    onUpdate(stop.copy(tip = it.takeIf { it.isNotBlank() }))
                },
                label = { Text(text = stringResource(R.string.tip)) },
                placeholder = { Text(text = stringResource(R.string.tip_hint)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = imageUrl,
                onValueChange = {
                    imageUrl = it
                    onUpdate(stop.copy(imageUrl = it))
                },
                label = { Text(text = "קישור לתמונה") },
                placeholder = { Text(text = "https://...") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedButton(
                onClick = onPickLocation,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = stringResource(R.string.pick_location))
            }

            OutlinedTextField(
                value = instagramLink,
                onValueChange = {
                    instagramLink = it
                    onUpdate(stop.copy(instagramLink = it.takeIf { it.isNotBlank() }))
                },
                label = { Text(text = stringResource(R.string.instagram_link)) },
                placeholder = { Text(text = stringResource(R.string.instagram_link_hint)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }
    }
}

