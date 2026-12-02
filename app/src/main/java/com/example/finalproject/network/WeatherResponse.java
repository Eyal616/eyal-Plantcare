package com.example.finalproject.network;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class WeatherResponse {
    @SerializedName("name")
    private String cityName;

    @SerializedName("main")
    private MainData main;

    @SerializedName("weather")
    private List<WeatherCondition> weather;

    public String getCityName() { return cityName; }
    public MainData getMain() { return main; }
    public List<WeatherCondition> getWeather() { return weather; }

    public static class MainData {
        @SerializedName("temp")
        private double temp;

        @SerializedName("humidity")
        private int humidity;

        public double getTemp() { return temp; }
        public int getHumidity() { return humidity; }
    }

    public static class WeatherCondition {
        @SerializedName("main")
        private String main;

        @SerializedName("description")
        private String description;

        @SerializedName("icon")
        private String icon;

        public String getMain() { return main; }
        public String getDescription() { return description; }
        public String getIcon() { return icon; }
    }
}
