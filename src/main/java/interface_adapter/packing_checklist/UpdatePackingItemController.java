package interface_adapter.packing_checklist;

import use_case.packing_checklist.UpdatePackingItemInputBoundary;
import use_case.packing_checklist.UpdatePackingItemInputData;

/**
 * Controller for the Update Packing Item use case. Packs what the user entered
 * into input data and passes it to the interactor.
 */
public class UpdatePackingItemController {

    private final UpdatePackingItemInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public UpdatePackingItemController(
            UpdatePackingItemInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Runs the Update Packing Item use case with what the user entered.
     *
     * @param userId the user's ID
     * @param itemId the packing item's ID
     * @param name the name
     * @param quantity how many to pack
     */
    public void execute(
            String userId,
            String itemId,
            String name,
            int quantity) {

        interactor.execute(new UpdatePackingItemInputData(
                userId, itemId, name, quantity));
    }
}
