package com.example.myweatherapp.ui

import android.location.Location
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myweatherapp.api.WeatherViewModel

object Routes {
    const val HOME = "home"
    const val SEARCH = "search"
}

@Composable
fun Nav(navController: NavHostController, viewModel: WeatherViewModel, userLocation: Location? = null) {
    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) {
            HomeScreen(
                viewModel = viewModel,
                userLocation = userLocation,
                onLocationReceived = { location ->

                },
                onSearchClicked = {
                    navController.navigate(Routes.SEARCH)
                }
            )
        }

        composable(Routes.SEARCH) {
            SearchScreen(
                viewModel = viewModel,
                onBackButtonClicked = {
                    navController.popBackStack()
                }
            )
        }
    }
}