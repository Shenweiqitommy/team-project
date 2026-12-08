package use_case.trip_management;

/**
 * Input boundary for the Create Trip use case, which creates a trip with a
 * destination and start and end dates. The controller calls it and {@link
 * CreateTripInteractor} implements it.
 */
public interface CreateTripInputBoundary {

    /**
     * Runs the Create Trip use case.
     *
     * @param inputData the input from the controller
     */
    void execute(CreateTripInputData inputData);
}
