package use_case.weather_forecast;

/**
 * Gets weather forecasts. The use case owns this interface; {@link
 * data_access.OpenMeteoWeatherGateway} implements it.
 */
public interface WeatherForecastGateway {
    /**
     * Gets the 7-day forecast for a city.
     *
     * @param city the city name
     * @return the forecast, one item per day
     */
    WeatherForecastOutputData getForecast(String city);
}
