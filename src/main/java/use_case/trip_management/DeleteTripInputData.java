package use_case.trip_management;

/**
 * Input for the Delete Trip use case, built by the controller from what the
 * user entered.
 */
public class DeleteTripInputData {

    private final String tripId;
    private final String userId;

    /**
     * Creates the input data.
     *
     * @param tripId the trip's ID
     * @param userId the user's ID
     */
    public DeleteTripInputData(String tripId, String userId) {
        this.tripId = tripId;
        this.userId = userId;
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
     * Returns the user ID.
     *
     * @return the user ID
     */
    public String getUserId() {
        return userId;
    }
}
