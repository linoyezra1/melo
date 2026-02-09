package com.melo.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.melo.app.ui.screens.create.CreateRouteScreen
import com.melo.app.ui.screens.favorites.FavoritesScreen
import com.melo.app.ui.screens.home.HomeScreen
import com.melo.app.ui.screens.map.MapScreen
import com.melo.app.ui.screens.routedetails.RouteDetailsScreen
import com.melo.app.ui.viewmodel.ViewModelFactory

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object RouteDetails : Screen("route_details/{routeId}") {
        fun createRoute(routeId: String) = "route_details/$routeId"
    }
    object Map : Screen("map/{routeId}") {
        fun createRoute(routeId: String) = "map/$routeId"
    }
    object CreateRoute : Screen("create_route")
    object Favorites : Screen("favorites")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModelFactory: ViewModelFactory
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onRouteClick = { routeId ->
                    navController.navigate(Screen.RouteDetails.createRoute(routeId))
                },
                onNavigateToFavorites = {
                    navController.navigate(Screen.Favorites.route)
                },
                onNavigateToCreate = {
                    navController.navigate(Screen.CreateRoute.route)
                },
                viewModelFactory = viewModelFactory
            )
        }
        composable(Screen.RouteDetails.route) { backStackEntry ->
            val routeId = backStackEntry.arguments?.getString("routeId") ?: ""
            RouteDetailsScreen(
                routeId = routeId,
                onNavigateToMap = { routeId ->
                    navController.navigate(Screen.Map.createRoute(routeId))
                },
                onNavigateBack = {
                    navController.popBackStack()
                },
                viewModelFactory = viewModelFactory
            )
        }
        composable(Screen.Map.route) { backStackEntry ->
            val routeId = backStackEntry.arguments?.getString("routeId") ?: ""
            MapScreen(
                routeId = routeId,
                onNavigateBack = {
                    navController.popBackStack()
                },
                viewModelFactory = viewModelFactory
            )
        }
        composable(Screen.CreateRoute.route) {
            CreateRouteScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onRouteCreated = {
                    navController.popBackStack()
                },
                viewModelFactory = viewModelFactory
            )
        }
        composable(Screen.Favorites.route) {
            FavoritesScreen(
                onRouteClick = { routeId ->
                    navController.navigate(Screen.RouteDetails.createRoute(routeId))
                },
                onNavigateBack = {
                    navController.popBackStack()
                },
                viewModelFactory = viewModelFactory
            )
        }
    }
}

