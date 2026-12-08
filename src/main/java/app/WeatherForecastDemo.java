package app;

import data_access.OpenMeteoWeatherGateway;
import interface_adapter.weather_forecast.WeatherForecastController;
import interface_adapter.weather_forecast.WeatherForecastPresenter;
import interface_adapter.weather_forecast.WeatherForecastViewModel;
import use_case.weather_forecast.WeatherForecastGateway;
import use_case.weather_forecast.WeatherForecastInputBoundary;
import use_case.weather_forecast.WeatherForecastInteractor;
import use_case.weather_forecast.WeatherForecastOutputBoundary;
import view.WeatherForecastView;

import javax.swing.*;

/**
 * Opens only the weather forecast screen, for trying the feature on its own.
 */
public class WeatherForecastDemo {

    /**
     * Opens the weather forecast demo window.
     *
     * @param args not used
     */
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            WeatherForecastViewModel viewModel =
                    new WeatherForecastViewModel();

            WeatherForecastOutputBoundary presenter =
                    new WeatherForecastPresenter(viewModel);

            WeatherForecastGateway gateway =
                    new OpenMeteoWeatherGateway();

            WeatherForecastInputBoundary interactor =
                    new WeatherForecastInteractor(
                            gateway, presenter);

            WeatherForecastController controller =
                    new WeatherForecastController(interactor);

            WeatherForecastView view =
                    new WeatherForecastView(controller, viewModel);

            JFrame frame = new JFrame("Roamly - Weather Forecast");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(view);
            frame.setSize(650, 500);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

