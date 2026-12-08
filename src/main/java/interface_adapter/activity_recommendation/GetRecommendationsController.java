package interface_adapter.activity_recommendation;

import use_case.activity_recommendation.GetRecommendationsInputBoundary;
import use_case.activity_recommendation.GetRecommendationsInputData;

/**
 * Controller for the Get Activity Recommendations use case. Packs what the user
 * entered into input data and passes it to the interactor.
 */
public class GetRecommendationsController {

    private final GetRecommendationsInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public GetRecommendationsController(
            GetRecommendationsInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Runs the Get Activity Recommendations use case with what the user
     * entered.
     *
     * @param userId the user's ID
     * @param tripId the trip's ID
     */
    public void execute(String userId, String tripId) {
        execute(userId, tripId, "popular attractions");
    }

    /**
     * Runs the Get Activity Recommendations use case with what the user
     * entered.
     *
     * @param userId the user's ID
     * @param tripId the trip's ID
     * @param searchTerm what the user is looking for
     */
    public void execute(
            String userId, String tripId, String searchTerm) {

        interactor.execute(
                new GetRecommendationsInputData(
                        userId, tripId, searchTerm));
    }
}
