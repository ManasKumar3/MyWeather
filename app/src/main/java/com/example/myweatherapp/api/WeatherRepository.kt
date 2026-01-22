package com.example.myweatherapp.api

class WeatherRepository {
    private val apiService = RetrofitInstance.weatherAPi

    suspend fun getCurrentWeather(city: String): Result<WeatherResponse> {
        return try {
            val response = apiService.getCurrentWeather(city = city)
            Result.success(response.body()?: throw Exception("Response is null"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getForecast(city: String): Result<ForecastResponse> {
        return try {
            val response = apiService.getForecast(city = city, days = 7)
            Result.success(response.body()?: throw Exception("Response is null"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}