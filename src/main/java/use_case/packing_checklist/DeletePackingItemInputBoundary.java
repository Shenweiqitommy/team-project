package use_case.packing_checklist;

/**
 * Input boundary for the Delete Packing Item use case, which removes an item
 * from a trip's packing checklist. The controller calls it and {@link
 * DeletePackingItemInteractor} implements it.
 */
public interface DeletePackingItemInputBoundary {

    /**
     * Runs the Delete Packing Item use case.
     *
     * @param inputData the input from the controller
     */
    void execute(DeletePackingItemInputData inputData);
}
