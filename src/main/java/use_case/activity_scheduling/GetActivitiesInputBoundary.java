package use_case.activity_scheduling;

/**
 * Input boundary for the Get Activities use case, which loads the activities
 * scheduled for a trip. The controller calls it and {@link
 * GetActivitiesInteractor} implements it.
 */
public interface GetActivitiesInputBoundary {

    /**
     * Runs the Get Activities use case.
     *
     * @param inputData the input from the controller
     */
    void execute(GetActivitiesInputData inputData);
}
