package use_case.weather_forecast;

/**
 * The forecast for one day: high and low temperature, a short description and
 * the chance of rain.
 */
public class WeatherForecastDay {

    private final String date;
    private final double maxTemperature;
    private final double minTemperature;
    private final String weatherDescription;
    private final int precipitationProbability;

    /**
     * Creates a weather forecast day.
     *
     * @param date the date
     * @param maxTemperature the high, in degrees Celsius
     * @param minTemperature the low, in degrees Celsius
     * @param weatherDescription a short description such as "Light rain"
     * @param precipitationProbability the chance of rain, as a percentage
     */
    public WeatherForecastDay(
            String date,
            double maxTemperature,
            double minTemperature,
            String weatherDescription,
            int precipitationProbability) {

        this.date = date;
        this.maxTemperature = maxTemperature;
        this.minTemperature = minTemperature;
        this.weatherDescription = weatherDescription;
        this.precipitationProbability = precipitationProbability;
    }

    /**
     * Returns the date.
     *
     * @return the date
     */
    public String getDate() {
        return date;
    }

    /**
     * Returns the max temperature.
     *
     * @return the max temperature
     */
    public double getMaxTemperature() {
        return maxTemperature;
    }

    /**
     * Returns the min temperature.
     *
     * @return the min temperature
     */
    public double getMinTemperature() {
        return minTemperature;
    }

    /**
     * Returns the weather description.
     *
     * @return the weather description
     */
    public String getWeatherDescription() {
        return weatherDescription;
    }

    /**
     * Returns the precipitation probability.
     *
     * @return the precipitation probability
     */
    public int getPrecipitationProbability() {
        return precipitationProbability;
    }
}
