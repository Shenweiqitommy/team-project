package use_case.weather_forecast;

/**
 * Input boundary for the Weather Forecast use case, which gets a 7-day weather
 * forecast for a city. The controller calls it and {@link
 * WeatherForecastInteractor} implements it.
 */
public interface WeatherForecastInputBoundary {
    /**
     * Runs the Weather Forecast use case.
     *
     * @param inputData the input from the controller
     */
    void execute(WeatherForecastInputData inputData);
}
