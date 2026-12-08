package use_case.journal;

/**
 * Input boundary for the Export Trip Journal use case, which writes all of a
 * trip's journal entries to one HTML page. The controller calls it and {@link
 * ExportJournalInteractor} implements it.
 */
public interface ExportJournalInputBoundary {

    /**
     * Runs the Export Trip Journal use case.
     *
     * @param inputData the input from the controller
     */
    void execute(ExportJournalInputData inputData);
}
