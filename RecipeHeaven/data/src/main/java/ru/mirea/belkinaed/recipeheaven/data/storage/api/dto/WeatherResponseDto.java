package ru.mirea.belkinaed.recipeheaven.data.storage.api.dto;

import com.google.gson.annotations.SerializedName;

public class WeatherResponseDto {

    @SerializedName("current_weather")
    private CurrentWeatherDto currentWeather;

    public CurrentWeatherDto getCurrentWeather() {
        return currentWeather;
    }

}
