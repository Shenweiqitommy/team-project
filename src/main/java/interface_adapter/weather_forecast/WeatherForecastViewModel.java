package interface_adapter.weather_forecast;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Holds what the weather screen shows: the city, the daily forecasts and any
 * error.
 */
public class WeatherForecastViewModel {

    private String city = "";
    private List<String> forecastDays = Collections.emptyList();
    private String error = "";

    private final PropertyChangeSupport support =
            new PropertyChangeSupport(this);

    /**
     * Returns the city.
     *
     * @return the city
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city.
     *
     * @param city the new city
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Returns the forecast days.
     *
     * @return the forecast days
     */
    public List<String> getForecastDays() {
        return forecastDays;
    }

    /**
     * Sets the forecast days.
     *
     * @param forecastDays the new forecast days
     */
    public void setForecastDays(List<String> forecastDays) {
        this.forecastDays = Collections.unmodifiableList(
                new ArrayList<>(forecastDays));
    }

    /**
     * Returns the error.
     *
     * @return the error
     */
    public String getError() {
        return error;
    }

    /**
     * Sets the error.
     *
     * @param error the new error
     */
    public void setError(String error) {
        this.error = error;
    }

    /**
     * Tells every listener that this view model has changed.
     */
    public void firePropertyChanged() {
        support.firePropertyChange("weather", null, this);
    }

    /**
     * Registers a listener to be told when this view model changes.
     *
     * @param listener the listener to add
     */
    public void addPropertyChangeListener(
            PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }
}


