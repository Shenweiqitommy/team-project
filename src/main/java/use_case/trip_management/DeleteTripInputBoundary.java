package use_case.trip_management;

/**
 * Input boundary for the Delete Trip use case, which deletes a trip together
 * with its packing items and activities. The controller calls it and {@link
 * DeleteTripInteractor} implements it.
 */
public interface DeleteTripInputBoundary {

    /**
     * Runs the Delete Trip use case.
     *
     * @param inputData the input from the controller
     */
    void execute(DeleteTripInputData inputData);
}
