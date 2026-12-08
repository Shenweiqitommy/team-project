package use_case.journal;

/**
 * Result of the Export Trip Journal use case, passed from the interactor to the
 * presenter.
 */
public class ExportJournalOutputData {

    private final int entryCount;
    private final String destinationPath;

    /**
     * Creates the output data.
     *
     * @param entryCount the entry count
     * @param destinationPath where to write the file
     */
    public ExportJournalOutputData(int entryCount, String destinationPath) {
        this.entryCount = entryCount;
        this.destinationPath = destinationPath;
    }

    /**
     * Returns the entry count.
     *
     * @return the entry count
     */
    public int getEntryCount() {
        return entryCount;
    }

    /**
     * Returns the destination path.
     *
     * @return the destination path
     */
    public String getDestinationPath() {
        return destinationPath;
    }
}
