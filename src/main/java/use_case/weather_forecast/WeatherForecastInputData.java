package use_case.weather_forecast;

/**
 * Input for the Weather Forecast use case, built by the controller from what
 * the user entered.
 */
public class WeatherForecastInputData {

    private final String city;

    /**
     * Creates the input data.
     *
     * @param city the city name
     */
    public WeatherForecastInputData(String city) {
        this.city = city;
    }

    /**
     * Returns the city.
     *
     * @return the city
     */
    public String getCity() {
        return city;
    }
}

