package com.example.myweatherapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage

@Composable
fun HourlyForecastItem(modifier: Modifier = Modifier, time: String, textColor: Color, temp: String, icon: String) {
    Column(
        modifier = modifier.padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.Top)
    ) {
        Text(
            text = time,
            color = textColor,
            fontSize = 18.sp,
        )
        AsyncImage(
            model = "https:${icon}",
            contentDescription = null,
            modifier = Modifier.size(48.dp)
        )
        Text(
            text = "${temp}°C",
            color = textColor,
            fontSize = 18.sp,
        )
    }
}