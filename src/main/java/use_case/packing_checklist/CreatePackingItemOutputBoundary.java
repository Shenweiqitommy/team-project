package use_case.packing_checklist;

/**
 * Output boundary for the Create Packing Item use case. The interactor reports
 * success or failure through it, and the presenter implements it.
 */
public interface CreatePackingItemOutputBoundary {

    /**
     * Shows the result after the Create Packing Item use case succeeds.
     *
     * @param outputData the result to show
     */
    void prepareSuccessView(
            CreatePackingItemOutputData outputData);

    /**
     * Shows why the Create Packing Item use case failed.
     *
     * @param errorMessage the message to show the user
     */
    void prepareFailView(String errorMessage);
}
