package use_case.packing_checklist;

/**
 * Input boundary for the Update Packing Item use case, which changes an item on
 * a trip's packing checklist. The controller calls it and {@link
 * UpdatePackingItemInteractor} implements it.
 */
public interface UpdatePackingItemInputBoundary {

    /**
     * Runs the Update Packing Item use case.
     *
     * @param inputData the input from the controller
     */
    void execute(UpdatePackingItemInputData inputData);
}
