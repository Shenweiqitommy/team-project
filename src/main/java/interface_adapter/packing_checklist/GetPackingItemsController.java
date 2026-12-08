package interface_adapter.packing_checklist;

import use_case.packing_checklist.GetPackingItemsInputBoundary;
import use_case.packing_checklist.GetPackingItemsInputData;

/**
 * Controller for the Get Packing Items use case. Packs what the user entered
 * into input data and passes it to the interactor.
 */
public class GetPackingItemsController {

    private final GetPackingItemsInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public GetPackingItemsController(
            GetPackingItemsInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Runs the Get Packing Items use case with what the user entered.
     *
     * @param userId the user's ID
     * @param tripId the trip's ID
     */
    public void execute(String userId, String tripId) {

        interactor.execute(
                new GetPackingItemsInputData(userId, tripId));
    }
}
