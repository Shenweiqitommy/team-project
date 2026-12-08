package use_case.trip_management;

/**
 * Output boundary for the Get Trips use case. The interactor reports success or
 * failure through it, and the presenter implements it.
 */
public interface GetTripsOutputBoundary {

    /**
     * Shows the result after the Get Trips use case succeeds.
     *
     * @param outputData the result to show
     */
    void prepareSuccessView(GetTripsOutputData outputData);

    /**
     * Shows why the Get Trips use case failed.
     *
     * @param errorMessage the message to show the user
     */
    void prepareFailView(String errorMessage);
}
