package use_case.packing_checklist;

/**
 * Input boundary for the Create Packing Item use case, which adds an item to a
 * trip's packing checklist. The controller calls it and {@link
 * CreatePackingItemInteractor} implements it.
 */
public interface CreatePackingItemInputBoundary {

    /**
     * Runs the Create Packing Item use case.
     *
     * @param inputData the input from the controller
     */
    void execute(CreatePackingItemInputData inputData);
}
