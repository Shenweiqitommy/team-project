package use_case.journal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Result of the Write Daily Journal Entry use case, passed from the interactor
 * to the presenter.
 */
public class WriteJournalEntryOutputData {

    private final LocalDate date;
    private final List<String> storedPhotoPaths;
    private final boolean replacedExisting;

    /**
     * Creates the output data.
     *
     * @param date the date
     * @param storedPhotoPaths the stored photo paths
     * @param replacedExisting whether an older entry for that day was replaced
     */
    public WriteJournalEntryOutputData(
            LocalDate date,
            List<String> storedPhotoPaths,
            boolean replacedExisting) {

        this.date = date;
        this.storedPhotoPaths = new ArrayList<>(storedPhotoPaths);
        this.replacedExisting = replacedExisting;
    }

    /**
     * Returns the date.
     *
     * @return the date
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * Returns the stored photo paths.
     *
     * @return the stored photo paths
     */
    public List<String> getStoredPhotoPaths() {
        return new ArrayList<>(storedPhotoPaths);
    }

    /**
     * Returns whether an older entry for that day was replaced.
     *
     * @return true if the entry replaced an older one
     */
    public boolean isReplacedExisting() {
        return replacedExisting;
    }
}
