package interface_adapter.weather_forecast;

import use_case.weather_forecast.WeatherForecastInputBoundary;
import use_case.weather_forecast.WeatherForecastInputData;

/**
 * Controller for the Weather Forecast use case. Packs what the user entered
 * into input data and passes it to the interactor.
 */
public class WeatherForecastController {

    private final WeatherForecastInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public WeatherForecastController(
            WeatherForecastInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Runs the Weather Forecast use case with what the user entered.
     *
     * @param city the city name
     */
    public void execute(String city) {

        WeatherForecastInputData inputData =
                new WeatherForecastInputData(city);

        interactor.execute(inputData);
    }
}

