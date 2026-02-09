package com.melo.app.ui.screens.routedetails

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.melo.app.R
import com.melo.app.data.model.Stop
import com.melo.app.ui.theme.*
import com.melo.app.ui.viewmodel.RouteDetailsViewModel
import com.melo.app.ui.viewmodel.ViewModelFactory
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RouteDetailsScreen(
    routeId: String,
    onNavigateToMap: (String) -> Unit,
    onNavigateBack: () -> Unit,
    viewModelFactory: ViewModelFactory
) {
    val viewModel: RouteDetailsViewModel = viewModel(
        factory = RouteDetailsViewModel.provideFactory(
            repository = viewModelFactory.repository,
            routeId = routeId
        )
    )
    val route by viewModel.route.collectAsState()
    val comments by viewModel.comments.collectAsState()
    val isLiked by viewModel.isLiked.collectAsState()

    route?.let { routeData ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundWhite)
        ) {
            // Top App Bar
            TopAppBar(
                title = { },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = stringResource(R.string.back),
                            tint = WatermelonBlack
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.toggleLike() }) {
                        Icon(
                            imageVector = if (isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = if (isLiked) stringResource(R.string.unlike) else stringResource(R.string.like),
                            tint = if (isLiked) WatermelonRed else WatermelonBlack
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
            ) {
                // Hero Image
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                ) {
                    AsyncImage(
                        model = routeData.coverImageUrl,
                        contentDescription = routeData.title,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }

                // Content
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)
                ) {
                    // Title with likes
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = routeData.title,
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.Bold,
                            color = WatermelonBlack,
                            modifier = Modifier.weight(1f),
                            textAlign = TextAlign.Start
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Favorite,
                                contentDescription = null,
                                tint = WatermelonRed,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "${routeData.likesCount}",
                                style = MaterialTheme.typography.bodyLarge,
                                color = WatermelonBlack
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Tags Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        routeData.categories.forEach { category ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = WatermelonRed.copy(alpha = 0.1f)
                            ) {
                                Text(
                                    text = category,
                                    style = MaterialTheme.typography.labelMedium,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    color = WatermelonRed,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Description
                    Text(
                        text = routeData.description,
                        style = MaterialTheme.typography.bodyLarge,
                        color = WatermelonBlack.copy(alpha = 0.8f),
                        lineHeight = 24.sp,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Start
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Info Chips
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        InfoChip(
                            text = routeData.duration,
                            icon = "⏱"
                        )
                        InfoChip(
                            text = if (routeData.isFree) "חינם" else "בתשלום",
                            icon = if (routeData.isFree) "🆓" else "💰"
                        )
                        if (routeData.strollerFriendly) {
                            InfoChip(
                                text = "מתאים לעגלה",
                                icon = "👶"
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Primary Button
                    val context = LocalContext.current
                    Button(
                        onClick = {
                            val intent = Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("https://www.google.com/maps/search/?api=1&query=${routeData.stops.firstOrNull()?.lat},${routeData.stops.firstOrNull()?.lng}")
                            )
                            context.startActivity(intent)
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
                            text = stringResource(R.string.open_in_google_maps),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(40.dp))

                    // Stops Timeline
                    Text(
                        text = stringResource(R.string.stops_in_route),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = WatermelonBlack,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Start
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Timeline
                    routeData.stops.forEachIndexed { index, stop ->
                        StopTimelineItem(
                            stop = stop,
                            isLast = index == routeData.stops.size - 1,
                            isFirst = index == 0,
                            context = context
                        )
                        if (index < routeData.stops.size - 1) {
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }

                    Spacer(modifier = Modifier.height(40.dp))

                    // Comments Section
                    CommentsSection(
                        comments = comments,
                        onAddComment = { username, text, rating ->
                            viewModel.addComment(username, text, rating)
                        }
                    )
                }
            }
        }
    } ?: run {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = WatermelonRed)
        }
    }
}

@Composable
fun InfoChip(text: String, icon: String) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = WatermelonGreen.copy(alpha = 0.1f),
        modifier = Modifier.padding(0.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = icon, fontSize = 16.sp)
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium,
                color = WatermelonGreen,
                fontSize = 13.sp
            )
        }
    }
}

@Composable
fun StopTimelineItem(
    stop: Stop,
    isLast: Boolean,
    isFirst: Boolean,
    context: android.content.Context
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Timeline indicator
        Column(
            modifier = Modifier.width(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Circle
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(WatermelonRed),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "●",
                    color = Color.White,
                    fontSize = 12.sp
                )
            }
            // Line (if not last)
            if (!isLast) {
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(120.dp)
                        .background(WatermelonRed.copy(alpha = 0.3f))
                )
            }
        }

        // Content
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(bottom = if (isLast) 0.dp else 8.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    // Image
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                    ) {
                        AsyncImage(
                            model = stop.imageUrl,
                            contentDescription = stop.name,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }

                    // Content
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text(
                            text = stop.name,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = WatermelonBlack
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stop.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = WatermelonBlack.copy(alpha = 0.7f),
                            lineHeight = 20.sp
                        )
                        
                        // Distance from previous
                        if (!isFirst && stop.distanceFromPrevious != null) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = context.getString(R.string.distance_from_previous, String.format("%.1f", stop.distanceFromPrevious)),
                                style = MaterialTheme.typography.bodySmall,
                                color = WatermelonGreen,
                                fontSize = 12.sp
                            )
                        }
                        
                        if (!stop.tip.isNullOrEmpty()) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = WatermelonGreen.copy(alpha = 0.1f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "💡",
                                        fontSize = 16.sp
                                    )
                                    Text(
                                        text = stop.tip,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = WatermelonGreen,
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        // Navigation and Instagram buttons
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    val uri = stop.navigationLink ?: "https://www.google.com/maps/search/?api=1&query=${stop.lat},${stop.lng}"
                                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uri))
                                    context.startActivity(intent)
                                },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = WatermelonRed
                                )
                            ) {
                                Text(
                                    text = stringResource(R.string.navigate_to_destination),
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                            
                            if (!stop.instagramLink.isNullOrEmpty()) {
                                OutlinedButton(
                                    onClick = {
                                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(stop.instagramLink))
                                        context.startActivity(intent)
                                    },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        contentColor = WatermelonRed
                                    )
                                ) {
                                    Text(
                                        text = stringResource(R.string.open_instagram),
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CommentsSection(
    comments: List<com.melo.app.data.local.entity.UserCommentEntity>,
    onAddComment: (String, String, Int?) -> Unit
) {
    var showAddComment by remember { mutableStateOf(false) }
    var username by remember { mutableStateOf("") }
    var commentText by remember { mutableStateOf("") }
    var rating by remember { mutableStateOf<Int?>(null) }

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.comments),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = WatermelonBlack
            )
            TextButton(onClick = { showAddComment = !showAddComment }) {
                Text(
                    text = stringResource(R.string.add_comment),
                    color = WatermelonRed
                )
            }
        }

        if (showAddComment) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = username,
                        onValueChange = { username = it },
                        label = { Text(text = stringResource(R.string.username_hint)) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = commentText,
                        onValueChange = { commentText = it },
                        label = { Text(text = stringResource(R.string.comment_hint)) },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3
                    )
                    Button(
                        onClick = {
                            if (username.isNotBlank() && commentText.isNotBlank()) {
                                onAddComment(username, commentText, rating)
                                username = ""
                                commentText = ""
                                rating = null
                                showAddComment = false
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = WatermelonRed
                        )
                    ) {
                        Text(text = stringResource(R.string.submit_comment))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (comments.isEmpty()) {
            Text(
                text = stringResource(R.string.no_comments),
                style = MaterialTheme.typography.bodyMedium,
                color = WatermelonBlack.copy(alpha = 0.6f),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp),
                textAlign = TextAlign.Center
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(comments) { comment ->
                    CommentCard(comment = comment)
                }
            }
        }
    }
}

@Composable
fun CommentCard(comment: com.melo.app.data.local.entity.UserCommentEntity) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = comment.username,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = WatermelonBlack
                )
                Text(
                    text = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                        .format(Date(comment.timestamp)),
                    style = MaterialTheme.typography.bodySmall,
                    color = WatermelonBlack.copy(alpha = 0.5f)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = comment.text,
                style = MaterialTheme.typography.bodyMedium,
                color = WatermelonBlack.copy(alpha = 0.8f),
                lineHeight = 20.sp
            )
            if (comment.rating != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    repeat(comment.rating ?: 0) {
                        Text(text = "⭐", fontSize = 16.sp)
                    }
                }
            }
        }
    }
}
