package interface_adapter.trip_management;

import java.time.LocalDate;

import use_case.trip_management.CreateTripInputBoundary;
import use_case.trip_management.CreateTripInputData;

/**
 * Controller for the Create Trip use case. Packs what the user entered into
 * input data and passes it to the interactor.
 */
public class CreateTripController {

    private final CreateTripInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public CreateTripController(
            CreateTripInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Runs the Create Trip use case with what the user entered.
     *
     * @param userId the user's ID
     * @param destination where the trip goes
     * @param startDate the first day of the trip
     * @param endDate the last day of the trip
     */
    public void execute(
            String userId,
            String destination,
            LocalDate startDate,
            LocalDate endDate) {

        CreateTripInputData inputData =
                new CreateTripInputData(
                        userId,
                        destination,
                        startDate,
                        endDate
                );

        interactor.execute(inputData);
    }
}
