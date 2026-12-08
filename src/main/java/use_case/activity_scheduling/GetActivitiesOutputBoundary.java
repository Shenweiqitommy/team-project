package use_case.activity_scheduling;

/**
 * Output boundary for the Get Activities use case. The interactor reports
 * success or failure through it, and the presenter implements it.
 */
public interface GetActivitiesOutputBoundary {

    /**
     * Shows the result after the Get Activities use case succeeds.
     *
     * @param outputData the result to show
     */
    void prepareSuccessView(
            GetActivitiesOutputData outputData);

    /**
     * Shows why the Get Activities use case failed.
     *
     * @param errorMessage the message to show the user
     */
    void prepareFailView(String errorMessage);
}
