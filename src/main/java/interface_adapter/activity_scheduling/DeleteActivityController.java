package interface_adapter.activity_scheduling;

import use_case.activity_scheduling.DeleteActivityInputBoundary;
import use_case.activity_scheduling.DeleteActivityInputData;

/**
 * Controller for the Delete Activity use case. Packs what the user entered into
 * input data and passes it to the interactor.
 */
public class DeleteActivityController {

    private final DeleteActivityInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public DeleteActivityController(
            DeleteActivityInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Runs the Delete Activity use case with what the user entered.
     *
     * @param userId the user's ID
     * @param activityId the activity's ID
     */
    public void execute(String userId, String activityId) {
        interactor.execute(
                new DeleteActivityInputData(
                        userId, activityId));
    }
}
