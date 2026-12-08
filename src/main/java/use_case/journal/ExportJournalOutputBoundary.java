package use_case.journal;

/**
 * Output boundary for the Export Trip Journal use case. The interactor reports
 * success or failure through it, and the presenter implements it.
 */
public interface ExportJournalOutputBoundary {

    /**
     * Shows the result after the Export Trip Journal use case succeeds.
     *
     * @param outputData the result to show
     */
    void prepareSuccessView(ExportJournalOutputData outputData);

    /**
     * Shows why the Export Trip Journal use case failed.
     *
     * @param errorMessage the message to show the user
     */
    void prepareFailView(String errorMessage);
}
