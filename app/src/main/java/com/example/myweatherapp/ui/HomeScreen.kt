package com.example.myweatherapp.ui

import android.location.Location
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myweatherapp.R
import com.example.myweatherapp.api.WeatherViewModel
import com.example.myweatherapp.ui.theme.ScreenContent
import com.example.myweatherapp.ui.theme.WeatherTheme

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: WeatherViewModel,
    userLocation: Location? = null,
    onLocationReceived: (Location) -> Unit = {},
    onSearchClicked: () -> Unit
) {
    LaunchedEffect(userLocation) {
        if (userLocation != null) {
            // Use coordinates in the format "latitude,longitude"
            val locationString = "${userLocation.latitude},${userLocation.longitude}"
            viewModel.getWeatherForecast(locationString)
        }
    }
    val forecastData by viewModel.weatherForecast.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    val themeColors = WeatherTheme.getThemeColors(
        isDay = forecastData?.current?.is_day ?: 1,
        condition = forecastData?.current?.condition?.text
    )
    
    val bgColor = themeColors.backgroundColor
    val textColor = themeColors.contentColor

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = textColor)
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_search),
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(bgColor),
                    modifier = Modifier
                        .size(40.dp)
                        .clickable {
                            onSearchClicked()
                            viewModel.resetForecast()
                        }
                )
            }
        },
        containerColor = bgColor
    ) { innerPadding ->
        if(isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.size(64.dp),
                    strokeWidth = 5.dp,
                    color = textColor
                )
            }
        }
        if(error != null) {
            Text(
                text = "Error: $error",
                color = Color.Red,
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp, vertical = 24.dp)
            )
        }
        if (forecastData != null) {
            ScreenContent(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(innerPadding),
                forecastData = forecastData,
                textColor = textColor,
                bgColor = bgColor
            )
        }
    }
}
