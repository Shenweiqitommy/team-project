package interface_adapter.packing_checklist;

import use_case.packing_checklist.CreatePackingItemInputBoundary;
import use_case.packing_checklist.CreatePackingItemInputData;

/**
 * Controller for the Create Packing Item use case. Packs what the user entered
 * into input data and passes it to the interactor.
 */
public class CreatePackingItemController {

    private final CreatePackingItemInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public CreatePackingItemController(
            CreatePackingItemInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Runs the Create Packing Item use case with what the user entered.
     *
     * @param userId the user's ID
     * @param tripId the trip's ID
     * @param name the name
     * @param quantity how many to pack
     */
    public void execute(
            String userId,
            String tripId,
            String name,
            int quantity) {

        CreatePackingItemInputData inputData =
                new CreatePackingItemInputData(
                        userId,
                        tripId,
                        name,
                        quantity
                );

        interactor.execute(inputData);
    }
}
