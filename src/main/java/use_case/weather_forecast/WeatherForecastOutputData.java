package use_case.weather_forecast;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Result of the Weather Forecast use case, passed from the interactor to the
 * presenter.
 */
public class WeatherForecastOutputData {

    private final String city;
    private final List<WeatherForecastDay> forecastDays;

    /**
     * Creates the output data.
     *
     * @param city the city name
     * @param forecastDays the forecast days
     */
    public WeatherForecastOutputData(
            String city,
            List<WeatherForecastDay> forecastDays) {

        this.city = city;
        this.forecastDays = Collections.unmodifiableList(
                new ArrayList<>(forecastDays));
    }

    /**
     * Returns the city.
     *
     * @return the city
     */
    public String getCity() {
        return city;
    }

    /**
     * Returns the forecast days.
     *
     * @return the forecast days
     */
    public List<WeatherForecastDay> getForecastDays() {
        return forecastDays;
    }
}


