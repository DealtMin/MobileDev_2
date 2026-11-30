package ru.mirea.belkinaed.recipeheaven.data.storage.api;

import android.util.Log;

import java.io.IOException;

import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import ru.mirea.belkinaed.recipeheaven.data.storage.WeatherStorage;
import ru.mirea.belkinaed.recipeheaven.data.storage.api.dto.CurrentWeatherDto;
import ru.mirea.belkinaed.recipeheaven.data.storage.api.dto.WeatherResponseDto;
import ru.mirea.belkinaed.recipeheaven.data.storage.models.Weather;

public class NetworkApi implements WeatherStorage {

    private static final String TAG = "NetworkApi";
    private static final String DEFAULT_WEATHER_BASE_URL = "https://api.open-meteo.com/";

    private final WeatherApiService weatherApiService;

    public NetworkApi() {
        this(DEFAULT_WEATHER_BASE_URL);
    }

    public NetworkApi(String baseUrl) {
        String safeBaseUrl = (baseUrl != null && baseUrl.endsWith("/")) ? baseUrl : DEFAULT_WEATHER_BASE_URL;

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(safeBaseUrl)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        this.weatherApiService = retrofit.create(WeatherApiService.class);
    }

    @Override
    public Weather getWeather() {
        return fetchWeather();
    }

    public Weather fetchWeather() {
        try {
            Response<WeatherResponseDto> response = weatherApiService
                    .getWeather(55.751244, 37.618423, true)
                    .execute();

            if (response.isSuccessful() && response.body() != null) {
                CurrentWeatherDto currentWeather = response.body().getCurrentWeather();
                if (currentWeather != null) {
                    int weatherCode = currentWeather.getWeatherCode();
                    String parsedWeather = parseWeatherCode(weatherCode);
                    Log.d(TAG, "Successfully fetched weather via Retrofit: " + parsedWeather);
                    return new Weather(parsedWeather);
                } else {
                    Log.w(TAG, "Weather response body missing current_weather object");
                }
            } else {
                Log.e(TAG, "Weather API HTTP error: Code " + response.code() + ", Message: " + response.message());
            }
        } catch (IOException e) {
            Log.e(TAG, "Network IO error during fetchWeather: " + e.getLocalizedMessage(), e);
        } catch (Exception e) {
            Log.e(TAG, "Unexpected error during fetchWeather: " + e.getLocalizedMessage(), e);
        }

        // Fallback in case of error
        return new Weather("sunny");
    }

    private String parseWeatherCode(int code) {
        if (code == 0) {
            return "sunny";
        } else if (code >= 1 && code <= 3) {
            return "cloudy";
        } else if ((code >= 51 && code <= 67) || (code >= 80 && code <= 82)) {
            return "rainy";
        } else if ((code >= 71 && code <= 77) || (code >= 85 && code <= 86)) {
            return "snowy";
        } else if (code >= 95) {
            return "stormy";
        }
        return "sunny";
    }
}
