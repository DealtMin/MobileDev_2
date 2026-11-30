package ru.mirea.belkinaed.recipeheaven.data.storage.api.dto;

import com.google.gson.annotations.SerializedName;

public class CurrentWeatherDto {

    @SerializedName("weathercode")
    private int weatherCode;

    public int getWeatherCode() {
        return weatherCode;
    }

}
