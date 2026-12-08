package use_case.activity_recommendation;

/**
 * Input for the Get Activity Recommendations use case, built by the controller
 * from what the user entered.
 */
public class GetRecommendationsInputData {

    private final String userId;
    private final String tripId;
    private final String searchTerm;

    /**
     * Creates the input data.
     *
     * @param userId the user's ID
     * @param tripId the trip's ID
     */
    public GetRecommendationsInputData(
            String userId, String tripId) {
        this(userId, tripId, "popular attractions");
    }

    /**
     * Creates the input data.
     *
     * @param userId the user's ID
     * @param tripId the trip's ID
     * @param searchTerm what the user is looking for
     */
    public GetRecommendationsInputData(
            String userId,
            String tripId,
            String searchTerm) {

        this.userId = userId;
        this.tripId = tripId;
        this.searchTerm = searchTerm;
    }

    /**
     * Returns the user ID.
     *
     * @return the user ID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * Returns the trip ID.
     *
     * @return the trip ID
     */
    public String getTripId() {
        return tripId;
    }

    /**
     * Returns the search term.
     *
     * @return the search term
     */
    public String getSearchTerm() {
        return searchTerm;
    }
}
