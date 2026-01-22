package com.example.myweatherapp.api

data class ForecastResponse(
    val current: Current,
    val forecast: Forecast,
    val location: Location
)