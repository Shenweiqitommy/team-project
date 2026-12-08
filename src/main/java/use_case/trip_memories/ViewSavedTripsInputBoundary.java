package use_case.trip_memories;

/**
 * Input boundary for the View Saved Trips use case, which lists the user's
 * trips, split into upcoming and past trips. The controller calls it and {@link
 * ViewSavedTripsInteractor} implements it.
 */
public interface ViewSavedTripsInputBoundary {
  /**
   * Runs the View Saved Trips use case.
   *
   * @param inputData the input from the controller
   */
  void execute(ViewSavedTripsInputData inputData);
}
