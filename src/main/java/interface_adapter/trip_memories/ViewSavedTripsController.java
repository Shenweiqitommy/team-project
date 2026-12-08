package interface_adapter.trip_memories;

import use_case.trip_memories.ViewSavedTripsInputBoundary;
import use_case.trip_memories.ViewSavedTripsInputData;

/**
 * Controller for the View Saved Trips use case. Packs what the user entered
 * into input data and passes it to the interactor.
 */
public class ViewSavedTripsController {
  private final ViewSavedTripsInputBoundary interactor;

  /**
   * Creates the controller.
   *
   * @param interactor the use case to run
   */
  public ViewSavedTripsController(
      ViewSavedTripsInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Runs the View Saved Trips use case with what the user entered.
   *
   * @param userId the user's ID
   */
  public void execute(String userId) {

    interactor.execute(
        new ViewSavedTripsInputData(userId)
    );
  }
}
