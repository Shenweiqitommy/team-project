package use_case.packing_progress;

/**
 * Input boundary for the Track Packing Progress use case, which marks a packing
 * item as packed or not packed and reports the trip's progress. The controller
 * calls it and {@link TogglePackingStatusInteractor} implements it.
 */
public interface TogglePackingStatusInputBoundary {
  /**
   * Runs the Track Packing Progress use case.
   *
   * @param inputData the input from the controller
   */
  void execute(TogglePackingStatusInputData inputData);
}
