package use_case.trip_memories;

import entity.Trip;
import java.util.List;

/**
 * Output boundary for the View Saved Trips use case. The interactor reports
 * success or failure through it, and the presenter implements it.
 */
public interface ViewSavedTripsOutputBoundary {
  /**
   * Shows the result after the View Saved Trips use case succeeds.
   *
   * @param upcomingTrips trips that have not ended
   * @param pastTrips trips that have ended
   */
  void prepareSuccessView(
      List<Trip> upcomingTrips,
      List<Trip> pastTrips);
  /**
   * Shows why the View Saved Trips use case failed.
   *
   * @param error the message to show the user
   */
  void prepareFailView(String error);
}
