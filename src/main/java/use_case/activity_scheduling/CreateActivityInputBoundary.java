package use_case.activity_scheduling;

/**
 * Input boundary for the Create Activity use case, which adds an activity to a
 * trip, on a date within the trip. The controller calls it and {@link
 * CreateActivityInteractor} implements it.
 */
public interface CreateActivityInputBoundary {

    /**
     * Runs the Create Activity use case.
     *
     * @param inputData the input from the controller
     */
    void execute(CreateActivityInputData inputData);
}
