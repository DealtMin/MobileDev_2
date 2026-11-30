package ru.mirea.belkinaed.recipeheaven.data.storage.api;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;
import ru.mirea.belkinaed.recipeheaven.data.storage.api.dto.WeatherResponseDto;

public interface WeatherApiService {

    @GET("v1/forecast")
    Call<WeatherResponseDto> getWeather(
            @Query("latitude") double latitude,
            @Query("longitude") double longitude,
            @Query("current_weather") boolean currentWeather
    );
}
