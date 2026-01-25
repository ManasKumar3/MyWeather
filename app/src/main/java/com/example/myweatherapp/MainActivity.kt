package com.example.myweatherapp

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.myweatherapp.api.WeatherViewModel
import com.example.myweatherapp.ui.HomeScreen
import com.example.myweatherapp.ui.Nav
import com.example.myweatherapp.ui.theme.MyWeatherAppTheme
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority

class MainActivity : ComponentActivity() {
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ){ permissions ->

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        enableEdgeToEdge()
        setContent {
            var currentLocation by remember { mutableStateOf<Location?>(null) }

            // Request location permission when composable launches
            LaunchedEffect(Unit) {
                requestLocationPermission()
            }

            // Fetch location when permission is granted
            LaunchedEffect(key1 = hasLocationPermission()) {
                if (hasLocationPermission() && currentLocation == null) {
                    getCurrentLocation { location ->
                        Log.i("MainActivity", "Location received: $location")
                        if (location != null) {
                            Log.i("MainActivity", "Lat: ${location.latitude}, Lng: ${location.longitude}")
                        } else {
                            Log.e("MainActivity", "Location is null")
                        }
                        currentLocation = location
                    }
                }
            }

            val weatherViewModel = ViewModelProvider(this)[WeatherViewModel::class.java]

            MyWeatherAppTheme {
                val navController = rememberNavController()
                Nav(
                    navController = navController,
                    viewModel = weatherViewModel,
                    userLocation = currentLocation
                )
            }
        }
    }

    private fun requestLocationPermission() {
        if (!hasLocationPermission()) {
            requestPermissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    private fun hasLocationPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED ||
        ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    private fun getCurrentLocation(onResult: (Location?) -> Unit) {
        try {
            Log.i("MainActivity", "Requesting fresh location...")
            fusedLocationClient.getCurrentLocation(
                Priority.PRIORITY_HIGH_ACCURACY,
                null
            ).addOnSuccessListener { location ->
                Log.i("MainActivity", "Location callback: $location")
                onResult(location)
            }.addOnFailureListener { exception ->
                Log.e("MainActivity", "Failed to get location: ${exception.message}", exception)
                onResult(null)
            }
        } catch (e: SecurityException) {
            Log.e("MainActivity", "SecurityException: ${e.message}", e)
            onResult(null)
        }
    }
}

