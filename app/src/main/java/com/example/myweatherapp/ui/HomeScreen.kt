package com.example.myweatherapp.ui

import android.location.Location
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.myweatherapp.R
import com.example.myweatherapp.api.WeatherViewModel
import kotlinx.coroutines.flow.combine

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: WeatherViewModel,
    userLocation: Location? = null,
    onLocationReceived: (Location) -> Unit = {}
) {
    LaunchedEffect(userLocation) {
        if (userLocation != null) {
            // Use coordinates in the format "latitude,longitude"
            val locationString = "${userLocation.latitude},${userLocation.longitude}"
            viewModel.getWeatherForecast(locationString)
        } else {
            // Fallback to London if location not available
            viewModel.getWeatherForecast("LONDON")
        }
    }
    val forecastData by viewModel.weatherForecast.collectAsState()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {

        },
        containerColor = Color.Black
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
//                AsyncImage(
//                model = currentWeatherData?.current?.condition?.icon?.let {
//                    if (it.startsWith("//")) "https:$it" else it
//                },
//                contentDescription = "Weather icon",
//                alignment = Alignment.TopCenter,
//                modifier = Modifier.fillMaxWidth()
//                    .clip(RoundedCornerShape(16.dp))
//
//                )
//                Image(
//                    painter = painterResource(id = R.drawable.ic_launcher_background),
//                    contentDescription = null,
//                    alignment = Alignment.TopCenter,
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .height(200.dp)
//
//                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(innerPadding)
                        .padding(vertical = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(
                            16.dp,
                            Alignment.CenterHorizontally
                        ),
                        verticalAlignment = Alignment.Top
                    ) {
                        Image(
                            painter = painterResource(R.drawable.ic_location),
                            contentDescription = null,
                            modifier = Modifier.size(32.dp)
                        )
                        Text(
                            text = "${forecastData?.location?.name}, ${forecastData?.location?.country}",
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Spacer(
                        modifier.height(16.dp)
                    )
                    Text(
                        text = "${forecastData?.current?.temp_c}°C",
                        color = Color.White,
                        fontSize = 64.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(
                        modifier.height(16.dp)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(
                            16.dp,
                            Alignment.CenterHorizontally
                        ),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = forecastData?.current?.condition?.text.toString(),
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        AsyncImage(
                            model = forecastData?.current?.condition?.icon?.let {
                                if (it.startsWith("//")) "https:$it" else it
                            },
                            contentDescription = null,
                            modifier = Modifier.size(50.dp)
                        )
                    }
                }
            }

        }
    }
}
