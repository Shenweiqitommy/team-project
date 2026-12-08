package use_case.packing_checklist;

/**
 * Output boundary for the Delete Packing Item use case. The interactor reports
 * success or failure through it, and the presenter implements it.
 */
public interface DeletePackingItemOutputBoundary {

    /**
     * Shows the result after the Delete Packing Item use case succeeds.
     *
     * @param message the message to show the user
     */
    void prepareSuccessView(String message);

    /**
     * Shows why the Delete Packing Item use case failed.
     *
     * @param errorMessage the message to show the user
     */
    void prepareFailView(String errorMessage);
}
