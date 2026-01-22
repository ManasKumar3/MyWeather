package com.example.myweatherapp.api

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {

    @GET("current.json")
    suspend fun getCurrentWeather(
        @Query("key") apiKey: String = Constants.API_KEY,
        @Query("q") city: String
    ): Response<WeatherResponse>

    @GET("forecast.json")
    suspend fun getForecast(
        @Query("key") apiKey : String = Constants.API_KEY,
        @Query("q") city : String,
        @Query("days") days : Int,
        @Query("aqi") showAqi: String = "no",
        @Query("alerts") alerts : String = "no"
    ): Response<ForecastResponse>
}