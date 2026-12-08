package interface_adapter.packing_checklist;

import use_case.packing_checklist.DeletePackingItemInputBoundary;
import use_case.packing_checklist.DeletePackingItemInputData;

/**
 * Controller for the Delete Packing Item use case. Packs what the user entered
 * into input data and passes it to the interactor.
 */
public class DeletePackingItemController {

    private final DeletePackingItemInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public DeletePackingItemController(
            DeletePackingItemInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Runs the Delete Packing Item use case with what the user entered.
     *
     * @param userId the user's ID
     * @param itemId the packing item's ID
     */
    public void execute(String userId, String itemId) {
        interactor.execute(
                new DeletePackingItemInputData(userId, itemId));
    }
}
