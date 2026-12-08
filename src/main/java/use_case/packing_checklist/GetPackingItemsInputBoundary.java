package use_case.packing_checklist;

/**
 * Input boundary for the Get Packing Items use case, which loads a trip's
 * packing checklist. The controller calls it and {@link
 * GetPackingItemsInteractor} implements it.
 */
public interface GetPackingItemsInputBoundary {

    /**
     * Runs the Get Packing Items use case.
     *
     * @param inputData the input from the controller
     */
    void execute(GetPackingItemsInputData inputData);
}
