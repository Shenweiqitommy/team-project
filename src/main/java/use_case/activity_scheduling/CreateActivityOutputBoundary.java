package use_case.activity_scheduling;

/**
 * Output boundary for the Create Activity use case. The interactor reports
 * success or failure through it, and the presenter implements it.
 */
public interface CreateActivityOutputBoundary {

    /**
     * Shows the result after the Create Activity use case succeeds.
     *
     * @param outputData the result to show
     */
    void prepareSuccessView(
            CreateActivityOutputData outputData);

    /**
     * Shows why the Create Activity use case failed.
     *
     * @param errorMessage the message to show the user
     */
    void prepareFailView(String errorMessage);
}
