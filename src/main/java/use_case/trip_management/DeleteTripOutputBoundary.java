package use_case.trip_management;

/**
 * Output boundary for the Delete Trip use case. The interactor reports success
 * or failure through it, and the presenter implements it.
 */
public interface DeleteTripOutputBoundary {

    /**
     * Shows the result after the Delete Trip use case succeeds.
     *
     * @param message the message to show the user
     */
    void prepareSuccessView(String message);

    /**
     * Shows why the Delete Trip use case failed.
     *
     * @param errorMessage the message to show the user
     */
    void prepareFailView(String errorMessage);
}
