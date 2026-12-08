package use_case.journal;

/**
 * Output boundary for the Write Daily Journal Entry use case. The interactor
 * reports success or failure through it, and the presenter implements it.
 */
public interface WriteJournalEntryOutputBoundary {

    /**
     * Shows the result after the Write Daily Journal Entry use case succeeds.
     *
     * @param outputData the result to show
     */
    void prepareSuccessView(WriteJournalEntryOutputData outputData);

    /**
     * Shows why the Write Daily Journal Entry use case failed.
     *
     * @param errorMessage the message to show the user
     */
    void prepareFailView(String errorMessage);
}
