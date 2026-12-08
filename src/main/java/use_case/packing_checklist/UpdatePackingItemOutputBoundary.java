package use_case.packing_checklist;

/**
 * Output boundary for the Update Packing Item use case. The interactor reports
 * success or failure through it, and the presenter implements it.
 */
public interface UpdatePackingItemOutputBoundary {

    /**
     * Shows the result after the Update Packing Item use case succeeds.
     *
     * @param message the message to show the user
     */
    void prepareSuccessView(String message);

    /**
     * Shows why the Update Packing Item use case failed.
     *
     * @param errorMessage the message to show the user
     */
    void prepareFailView(String errorMessage);
}
