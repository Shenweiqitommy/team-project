package interface_adapter.trip_management;

import use_case.trip_management.DeleteTripInputBoundary;
import use_case.trip_management.DeleteTripInputData;

/**
 * Controller for the Delete Trip use case. Packs what the user entered into
 * input data and passes it to the interactor.
 */
public class DeleteTripController {

    private final DeleteTripInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public DeleteTripController(
            DeleteTripInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Runs the Delete Trip use case with what the user entered.
     *
     * @param tripId the trip's ID
     * @param userId the user's ID
     */
    public void execute(String tripId, String userId) {
        DeleteTripInputData inputData =
                new DeleteTripInputData(tripId, userId);

        interactor.execute(inputData);
    }
}
