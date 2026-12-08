package use_case.trip_management;

/**
 * Output boundary for the Create Trip use case. The interactor reports success
 * or failure through it, and the presenter implements it.
 */
public interface CreateTripOutputBoundary {

    /**
     * Shows the result after the Create Trip use case succeeds.
     *
     * @param outputData the result to show
     */
    void prepareSuccessView(CreateTripOutputData outputData);

    /**
     * Shows why the Create Trip use case failed.
     *
     * @param errorMessage the message to show the user
     */
    void prepareFailView(String errorMessage);
}
