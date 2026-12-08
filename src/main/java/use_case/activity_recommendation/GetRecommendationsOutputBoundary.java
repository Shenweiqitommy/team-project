package use_case.activity_recommendation;

/**
 * Output boundary for the Get Activity Recommendations use case. The interactor
 * reports success or failure through it, and the presenter implements it.
 */
public interface GetRecommendationsOutputBoundary {

    /**
     * Shows the result after the Get Activity Recommendations use case
     * succeeds.
     *
     * @param outputData the result to show
     */
    void prepareSuccessView(
            GetRecommendationsOutputData outputData);

    /**
     * Shows why the Get Activity Recommendations use case failed.
     *
     * @param error the message to show the user
     */
    void prepareFailView(String error);
}
