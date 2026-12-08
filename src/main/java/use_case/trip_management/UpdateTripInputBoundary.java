package use_case.trip_management;

/**
 * Input boundary for the Update Trip use case, which changes a trip's
 * destination or dates. The controller calls it and {@link
 * UpdateTripInteractor} implements it.
 */
public interface UpdateTripInputBoundary {

    /**
     * Runs the Update Trip use case.
     *
     * @param inputData the input from the controller
     */
    void execute(UpdateTripInputData inputData);
}