package use_case.activity_scheduling;

/**
 * Output boundary for the Update Activity use case. The interactor reports
 * success or failure through it, and the presenter implements it.
 */
public interface UpdateActivityOutputBoundary {

    /**
     * Shows the result after the Update Activity use case succeeds.
     *
     * @param message the message to show the user
     */
    void prepareSuccessView(String message);

    /**
     * Shows why the Update Activity use case failed.
     *
     * @param errorMessage the message to show the user
     */
    void prepareFailView(String errorMessage);
}
