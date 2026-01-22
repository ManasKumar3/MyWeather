package com.example.myweatherapp.api

data class WeatherResponse(
    val current: Current?,
    val location: Location?
)