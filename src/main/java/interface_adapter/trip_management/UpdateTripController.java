package interface_adapter.trip_management;

import use_case.trip_management.UpdateTripInputBoundary;
import use_case.trip_management.UpdateTripInputData;

import java.time.LocalDate;

/**
 * Controller for the Update Trip use case. Packs what the user entered into
 * input data and passes it to the interactor.
 */
public class UpdateTripController {

    private final UpdateTripInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public UpdateTripController(
            UpdateTripInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Runs the Update Trip use case with what the user entered.
     *
     * @param tripId the trip's ID
     * @param userId the user's ID
     * @param destination where the trip goes
     * @param startDate the first day of the trip
     * @param endDate the last day of the trip
     */
    public void execute(
            String tripId,
            String userId,
            String destination,
            LocalDate startDate,
            LocalDate endDate) {

        UpdateTripInputData inputData =
                new UpdateTripInputData(
                        tripId,
                        userId,
                        destination,
                        startDate,
                        endDate
                );

        interactor.execute(inputData);
    }
}
