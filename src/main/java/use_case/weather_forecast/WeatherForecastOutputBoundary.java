package use_case.weather_forecast;

/**
 * Output boundary for the Weather Forecast use case. The interactor reports
 * success or failure through it, and the presenter implements it.
 */
public interface WeatherForecastOutputBoundary {
    /**
     * Shows the result after the Weather Forecast use case succeeds.
     *
     * @param outputData the result to show
     */
    void prepareSuccessView(WeatherForecastOutputData outputData);
    /**
     * Shows why the Weather Forecast use case failed.
     *
     * @param errorMessage the message to show the user
     */
    void prepareFailView(String errorMessage);

}

