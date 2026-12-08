package use_case.activity_scheduling;

/**
 * Input boundary for the Delete Activity use case, which removes an activity
 * from a trip. The controller calls it and {@link DeleteActivityInteractor}
 * implements it.
 */
public interface DeleteActivityInputBoundary {

    /**
     * Runs the Delete Activity use case.
     *
     * @param inputData the input from the controller
     */
    void execute(DeleteActivityInputData inputData);
}
