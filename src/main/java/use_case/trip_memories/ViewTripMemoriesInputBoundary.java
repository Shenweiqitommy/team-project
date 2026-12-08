package use_case.trip_memories;

/**
 * Input boundary for the View Trip Memories use case, which shows the journal
 * entries and photos saved for one trip. The controller calls it and {@link
 * ViewTripMemoriesInteractor} implements it.
 */
public interface ViewTripMemoriesInputBoundary {
  /**
   * Runs the View Trip Memories use case.
   *
   * @param inputData the input from the controller
   */
  void execute(ViewTripMemoriesInputData inputData);
}
