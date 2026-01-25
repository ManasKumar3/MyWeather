package com.example.myweatherapp.ui.theme

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.myweatherapp.R
import com.example.myweatherapp.api.ForecastResponse
import com.example.myweatherapp.ui.HourlyForecastItem
import com.example.myweatherapp.ui.StatsBox
import com.example.myweatherapp.ui.WeeklyForecastItem
import java.text.SimpleDateFormat
import java.time.LocalTime
import java.util.Locale

@Composable
fun ScreenContent(modifier: Modifier = Modifier, forecastData: ForecastResponse?, textColor: Color, bgColor: Color) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(
                        8.dp,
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
                        color = textColor,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(Modifier.height(16.dp))
                AsyncImage(
                    model = "https:${forecastData?.current?.condition?.icon}".replace(
                        "64x64",
                        "128x128"
                    ),
                    contentDescription = null,
                    modifier = Modifier.size(128.dp)
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    text = forecastData?.current?.condition?.text.toString(),
                    color = textColor,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    text = "${forecastData?.current?.temp_c}°C",
                    color = textColor,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.ExtraBold,
                )

            }
        }
        item {
            StatsBox(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                currentData = forecastData?.current,
                textColor = bgColor,
                bgColor = textColor
            )
        }
        item {
            Spacer(Modifier.height(16.dp))
            Text(
                text = "Hourly Forecast",
                color = textColor,
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(Modifier.height(16.dp))
        }
        item {
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(color = textColor),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val hours = forecastData!!.forecast.forecastday[0].hour
                val localTime =
                    forecastData.location.localtime?.split(" ")?.getOrNull(1) ?: "00:00"
                val forecastIdx = hours.indexOfFirst { hour ->
                    val hourTime = hour.time.split(" ").getOrNull(1) ?: ""
                    hourTime > localTime
                }.let { if (it == -1) 0 else it }

                items(hours.subList(forecastIdx, hours.size)) { hour ->
                    val inputFormat =
                        SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
                    val outputFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
                    val formattedTime = try {
                        val date = inputFormat.parse(hour.time)
                        outputFormat.format(date!!)
                    } catch (e: Exception) {
                        hour.time.split(" ").getOrNull(1) ?: ""
                    }

                    HourlyForecastItem(
                        time = formattedTime,
                        textColor = bgColor,
                        temp = hour.temp_c.toString(),
                        icon = hour.condition.icon ?: ""
                    )
                }
            }
        }
        item {
            Spacer(Modifier.height(16.dp))
            Text(
                text = "Weekly Forecast",
                color = textColor,
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(Modifier.height(16.dp))
        }
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 24.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(color = textColor),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val weekList = forecastData!!.forecast.forecastday
                Log.i("WeeklyList", weekList.toString())
                weekList.subList(1, weekList.size).forEach {
                    WeeklyForecastItem(
                        date = it.date,
                        minTemp = it.day.mintemp_c.toString(),
                        maxTemp = it.day.maxtemp_c.toString(),
                        icon = it.day.condition.icon.toString(),
                        textColor = bgColor
                    )
                }
            }
        }
    }
}