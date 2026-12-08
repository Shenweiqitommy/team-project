package use_case.trip_memories;

/**
 * Input for the View Saved Trips use case, built by the controller from what
 * the user entered.
 */
public class ViewSavedTripsInputData {
  private final String userId;

  /**
   * Creates the input data.
   *
   * @param userId the user's ID
   */
  public ViewSavedTripsInputData(String userId) {
    this.userId = userId;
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
