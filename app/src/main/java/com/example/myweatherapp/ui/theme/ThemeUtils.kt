package com.example.myweatherapp.ui.theme

import androidx.compose.ui.graphics.Color

data class WeatherThemeColors(
    val backgroundColor: Color,
    val contentColor: Color,
    val cardBackgroundColor: Color = Color.White.copy(alpha = 0.8f)
)

object WeatherTheme {
    fun getThemeColors(isDay: Int, condition: String?): WeatherThemeColors {
        val lowercaseCondition = condition?.lowercase() ?: ""
        
        return if (isDay == 1) {
            when {
                lowercaseCondition.contains("sun") || lowercaseCondition.contains("clear") -> 
                    WeatherThemeColors(Color(0xFF91E5F6), Color(0xFF003366), Color.White.copy(alpha = 0.7f))
                lowercaseCondition.contains("cloud") || lowercaseCondition.contains("overcast") -> 
                    WeatherThemeColors(Color(0xFFB0BEC5), Color(0xFF263238), Color.White.copy(alpha = 0.7f))
                lowercaseCondition.contains("rain") || lowercaseCondition.contains("drizzle") -> 
                    WeatherThemeColors(Color(0xFF607D8B), Color.White, Color.White.copy(alpha = 0.2f))
                lowercaseCondition.contains("thunder") -> 
                    WeatherThemeColors(Color(0xFF455A64), Color(0xFFFFD600), Color.White.copy(alpha = 0.1f))
                else -> WeatherThemeColors(Color(0xFF91E5F6), Color.Black, Color.White.copy(alpha = 0.7f))
            }
        } else {
            when {
                lowercaseCondition.contains("clear") -> 
                    WeatherThemeColors(Color(0xFF133C55), Color.White, Color.White.copy(alpha = 0.1f))
                lowercaseCondition.contains("cloud") || lowercaseCondition.contains("overcast") -> 
                    WeatherThemeColors(Color(0xFF263238), Color(0xFFCFD8DC), Color.White.copy(alpha = 0.05f))
                lowercaseCondition.contains("rain") -> 
                    WeatherThemeColors(Color(0xFF1A237E), Color(0xFF9FA8DA), Color.White.copy(alpha = 0.1f))
                else -> WeatherThemeColors(Color(0xFF133C55), Color.White, Color.White.copy(alpha = 0.1f))
            }
        }
    }
}
