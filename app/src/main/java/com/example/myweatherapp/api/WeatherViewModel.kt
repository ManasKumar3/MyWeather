package com.example.myweatherapp.api

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel: ViewModel() {

    private val repository = WeatherRepository()

    private val _weatherForecast = MutableStateFlow<ForecastResponse?>(null)
    val weatherForecast: StateFlow<ForecastResponse?> = _weatherForecast

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error





    fun getWeatherForecast(city: String) {
        _isLoading.value = true
        _error.value = null
        _weatherForecast.value = null
        viewModelScope.launch {
            val result = repository.getForecast(city)
            result.onSuccess {
                Log.i("ForecastWeatherViewModel", "Success $it")
                _weatherForecast.value = it
                _isLoading.value = false
            }
                .onFailure {
                    Log.i("ForecastWeatherViewModel", "Failure $it")
                    _error.value = it.message
                    _isLoading.value = false
                }
        }
    }

    fun resetForecast() {
        _weatherForecast.value = null
        _isLoading.value = false
        _error.value = null
    }
}