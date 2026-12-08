package use_case.packing_checklist;

/**
 * Output boundary for the Get Packing Items use case. The interactor reports
 * success or failure through it, and the presenter implements it.
 */
public interface GetPackingItemsOutputBoundary {

    /**
     * Shows the result after the Get Packing Items use case succeeds.
     *
     * @param outputData the result to show
     */
    void prepareSuccessView(
            GetPackingItemsOutputData outputData);

    /**
     * Shows why the Get Packing Items use case failed.
     *
     * @param errorMessage the message to show the user
     */
    void prepareFailView(String errorMessage);
}
