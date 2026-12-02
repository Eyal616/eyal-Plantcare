package com.example.finalproject.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    private static final String WEATHER_BASE_URL = "https://api.openweathermap.org/";
    private static final String AI_BASE_URL = "https://plantcare-ai-backend.example.com/"; // Configurable backend

    private static Retrofit weatherRetrofit;
    private static Retrofit aiRetrofit;

    public static WeatherApiService getWeatherApiService() {
        if (weatherRetrofit == null) {
            weatherRetrofit = new Retrofit.Builder()
                    .baseUrl(WEATHER_BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return weatherRetrofit.create(WeatherApiService.class);
    }

    public static AiApiService getAiApiService() {
        if (aiRetrofit == null) {
            aiRetrofit = new Retrofit.Builder()
                    .baseUrl(AI_BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return aiRetrofit.create(AiApiService.class);
    }
}
