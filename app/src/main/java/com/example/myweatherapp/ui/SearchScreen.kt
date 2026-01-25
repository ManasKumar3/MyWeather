package com.example.myweatherapp.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
fun SearchScreen(modifier: Modifier = Modifier, viewModel: WeatherViewModel, onBackButtonClicked: () -> Unit) {
    var searchQuery by remember { mutableStateOf("") }
    val forecastData by viewModel.weatherForecast.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    val themeColors = WeatherTheme.getThemeColors(
        isDay = forecastData?.current?.is_day ?: 1,
        condition = forecastData?.current?.condition?.text
    )

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(themeColors.backgroundColor)
                    .padding(start = 16.dp, top = 36.dp, bottom = 12.dp, end = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_close),
                    contentDescription = null,
                    modifier = Modifier
                        .size(24.dp)
                        .clickable {
                            onBackButtonClicked()
                        },
                    colorFilter = ColorFilter.tint(themeColors.contentColor)
                )
                TextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 8.dp)
                )
                Image(
                    painter = painterResource(R.drawable.ic_search),
                    contentDescription = null,
                    modifier = Modifier
                        .size(24.dp)
                        .clickable {
                            if(searchQuery != "") {
                                viewModel.getWeatherForecast(searchQuery)
                            }
                        },
                    colorFilter = ColorFilter.tint(themeColors.contentColor)
                )
            }
        },
        containerColor = themeColors.backgroundColor
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            if(isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(64.dp),
                        strokeWidth = 5.dp,
                        color = themeColors.contentColor
                    )
                }
            }
            
            error?.let { err ->
                Text(
                    text = "Error: $err",
                    color = Color.Red,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .padding(16.dp)
                        .align(Alignment.TopCenter)
                )
            }

            forecastData?.let { data ->
                ScreenContent(
                    modifier = Modifier.fillMaxSize(),
                    forecastData = data,
                    textColor = themeColors.contentColor,
                    bgColor = themeColors.backgroundColor
                )
            }
        }
    }
}
