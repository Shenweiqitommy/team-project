package use_case.packing_progress;

/**
 * Output boundary for the Track Packing Progress use case. The interactor
 * reports success or failure through it, and the presenter implements it.
 */
public interface TogglePackingStatusOutputBoundary {
  /**
   * Shows the result after the Track Packing Progress use case succeeds.
   *
   * @param message the message to show the user
   */
  void prepareSuccessView(String message);
  /**
   * Shows why the Track Packing Progress use case failed.
   *
   * @param error the message to show the user
   */
  void prepareFailView(String error);
}
