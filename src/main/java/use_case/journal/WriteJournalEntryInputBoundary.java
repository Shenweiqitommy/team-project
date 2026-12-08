package use_case.journal;

/**
 * Input boundary for the Write Daily Journal Entry use case, which saves the
 * journal entry for one day of a trip, with up to 3 photos. The controller
 * calls it and {@link WriteJournalEntryInteractor} implements it.
 */
public interface WriteJournalEntryInputBoundary {

    /**
     * Runs the Write Daily Journal Entry use case.
     *
     * @param inputData the input from the controller
     */
    void execute(WriteJournalEntryInputData inputData);
}
