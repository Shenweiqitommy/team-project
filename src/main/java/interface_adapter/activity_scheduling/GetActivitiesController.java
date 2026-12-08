package interface_adapter.activity_scheduling;

import use_case.activity_scheduling.GetActivitiesInputBoundary;
import use_case.activity_scheduling.GetActivitiesInputData;

/**
 * Controller for the Get Activities use case. Packs what the user entered into
 * input data and passes it to the interactor.
 */
public class GetActivitiesController {

    private final GetActivitiesInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public GetActivitiesController(
            GetActivitiesInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Runs the Get Activities use case with what the user entered.
     *
     * @param userId the user's ID
     * @param tripId the trip's ID
     */
    public void execute(String userId, String tripId) {

        interactor.execute(
                new GetActivitiesInputData(userId, tripId));
    }
}
