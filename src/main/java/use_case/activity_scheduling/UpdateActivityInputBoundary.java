package use_case.activity_scheduling;

/**
 * Input boundary for the Update Activity use case, which changes an activity
 * that is already scheduled. The controller calls it and {@link
 * UpdateActivityInteractor} implements it.
 */
public interface UpdateActivityInputBoundary {

    /**
     * Runs the Update Activity use case.
     *
     * @param inputData the input from the controller
     */
    void execute(UpdateActivityInputData inputData);
}
