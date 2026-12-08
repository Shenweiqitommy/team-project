package use_case.activity_recommendation;

/**
 * Input boundary for the Get Activity Recommendations use case, which suggests
 * things to do at a trip's destination using Google Places. The controller
 * calls it and {@link GetRecommendationsInteractor} implements it.
 */
public interface GetRecommendationsInputBoundary {

    /**
     * Runs the Get Activity Recommendations use case.
     *
     * @param inputData the input from the controller
     */
    void execute(GetRecommendationsInputData inputData);
}
