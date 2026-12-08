package interface_adapter.journal;

import use_case.journal.ExportJournalInputBoundary;
import use_case.journal.ExportJournalInputData;

/**
 * Controller for the Export Trip Journal use case. Packs what the user entered
 * into input data and passes it to the interactor.
 */
public class ExportJournalController {

    private final ExportJournalInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public ExportJournalController(ExportJournalInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Runs the Export Trip Journal use case with what the user entered.
     *
     * @param userId the user's ID
     * @param tripId the trip's ID
     * @param destinationPath where to write the file
     */
    public void execute(String userId, String tripId, String destinationPath) {
        interactor.execute(new ExportJournalInputData(
                userId, tripId, destinationPath));
    }
}
