package interface_adapter.trip_management;

import use_case.trip_management.GetTripsInputBoundary;

/**
 * Controller for the Get Trips use case. Packs what the user entered into input
 * data and passes it to the interactor.
 */
public class GetTripsController {

    private final GetTripsInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public GetTripsController(GetTripsInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Runs the Get Trips use case with what the user entered.
     *
     * @param userId the user's ID
     */
    public void execute(String userId) {
        interactor.execute(userId);
    }
}
