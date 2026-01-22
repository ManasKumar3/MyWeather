package com.example.myweatherapp.api

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel: ViewModel() {

    private val repository = WeatherRepository()

    private val _currentWeather = MutableStateFlow<WeatherResponse?>(null)
    val currentWeather: StateFlow<WeatherResponse?> = _currentWeather

    private val _weatherForecast = MutableStateFlow<ForecastResponse?>(null)
    val weatherForecast: StateFlow<ForecastResponse?> = _weatherForecast

    fun getCurrentWeather(city: String) {
        _currentWeather.value = null
        viewModelScope.launch {

            val result = repository.getCurrentWeather(city)
            result.onSuccess {
                Log.i("WeatherViewModel", "Success: $it")
                _currentWeather.value = it
            }
                .onFailure {
                    Log.i("WeatherViewModel", "Failure $it")
                }
        }
    }

    fun getWeatherForecast(city: String) {
        _weatherForecast.value = null
        viewModelScope.launch {
            val result = repository.getForecast(city)
            result.onSuccess {
                Log.i("ForecastWeatherViewModel", "Success $it")
                _weatherForecast.value = it
            }
                .onFailure {
                    Log.i("ForecastWeatherViewModel", "Failure $it")
                }
        }
    }
}