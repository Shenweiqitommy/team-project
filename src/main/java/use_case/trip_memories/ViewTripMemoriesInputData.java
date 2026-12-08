package use_case.trip_memories;

/**
 * Input for the View Trip Memories use case, built by the controller from what
 * the user entered.
 */
public class ViewTripMemoriesInputData {
  private final String userId;
  private final String tripId;

  /**
   * Creates the input data.
   *
   * @param userId the user's ID
   * @param tripId the trip's ID
   */
  public ViewTripMemoriesInputData(
      String userId, String tripId) {
    this.userId = userId;
    this.tripId = tripId;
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
}
