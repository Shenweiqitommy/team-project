package use_case.trip_memories;

/**
 * Output boundary for the View Trip Memories use case. The interactor reports
 * success or failure through it, and the presenter implements it.
 */
public interface ViewTripMemoriesOutputBoundary {
  /**
   * Shows the result after the View Trip Memories use case succeeds.
   *
   * @param outputData the result to show
   */
  void prepareSuccessView(ViewTripMemoriesOutputData outputData);
  /**
   * Shows why the View Trip Memories use case failed.
   *
   * @param error the message to show the user
   */
  void prepareFailView(String error);
}
