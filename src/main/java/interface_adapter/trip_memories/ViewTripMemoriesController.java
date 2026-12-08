package interface_adapter.trip_memories;

import use_case.trip_memories.ViewTripMemoriesInputBoundary;
import use_case.trip_memories.ViewTripMemoriesInputData;

/**
 * Controller for the View Trip Memories use case. Packs what the user entered
 * into input data and passes it to the interactor.
 */
public class ViewTripMemoriesController {
  private final ViewTripMemoriesInputBoundary interactor;

  /**
   * Creates the controller.
   *
   * @param interactor the use case to run
   */
  public ViewTripMemoriesController(
      ViewTripMemoriesInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Runs the View Trip Memories use case with what the user entered.
   *
   * @param userId the user's ID
   * @param tripId the trip's ID
   */
  public void execute(String userId, String tripId) {
    interactor.execute(
        new ViewTripMemoriesInputData(
            userId,
            tripId
        )
    );
  }
}
