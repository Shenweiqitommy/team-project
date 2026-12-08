package interface_adapter.packing_progress;

import use_case.packing_progress.TogglePackingStatusInputBoundary;
import use_case.packing_progress.TogglePackingStatusInputData;

/**
 * Controller for the Track Packing Progress use case. Packs what the user
 * entered into input data and passes it to the interactor.
 */
public class TogglePackingStatusController{

  private final TogglePackingStatusInputBoundary interactor;

  /**
   * Creates the controller.
   *
   * @param interactor the use case to run
   */
  public TogglePackingStatusController(
      TogglePackingStatusInputBoundary interactor) {

    this.interactor = interactor;
  }

  /**
   * Runs the Track Packing Progress use case with what the user entered.
   *
   * @param userId the user's ID
   * @param itemId the packing item's ID
   * @param packed whether the item is packed
   */
  public void execute(
      String userId,
      String itemId,
      boolean packed) {

    interactor.execute(
        new TogglePackingStatusInputData(
            userId,
            itemId,
            packed
        )
    );
  }
}
