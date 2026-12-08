package interface_adapter.journal;

import use_case.journal.WriteJournalEntryInputBoundary;
import use_case.journal.WriteJournalEntryInputData;

import java.time.LocalDate;
import java.util.List;

/**
 * Controller for the Write Daily Journal Entry use case. Packs what the user
 * entered into input data and passes it to the interactor.
 */
public class WriteJournalEntryController {

    private final WriteJournalEntryInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public WriteJournalEntryController(
            WriteJournalEntryInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Runs the Write Daily Journal Entry use case with what the user entered.
     *
     * @param userId the user's ID
     * @param tripId the trip's ID
     * @param date the date
     * @param text what the user wrote
     * @param photoPaths paths of the attached photos
     * @param locationName the name of the tagged place, or null
     * @param latitude the latitude, or null
     * @param longitude the longitude, or null
     */
    public void execute(
            String userId,
            String tripId,
            LocalDate date,
            String text,
            List<String> photoPaths,
            String locationName,
            Double latitude,
            Double longitude) {

        interactor.execute(new WriteJournalEntryInputData(
                userId,
                tripId,
                date,
                text,
                photoPaths,
                locationName,
                latitude,
                longitude));
    }
}
