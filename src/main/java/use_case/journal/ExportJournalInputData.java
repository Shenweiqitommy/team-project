package use_case.journal;

/**
 * Input for the Export Trip Journal use case, built by the controller from what
 * the user entered.
 */
public class ExportJournalInputData {

    private final String userId;
    private final String tripId;
    private final String destinationPath;

    /**
     * Creates the input data.
     *
     * @param userId the user's ID
     * @param tripId the trip's ID
     * @param destinationPath where to write the file
     */
    public ExportJournalInputData(
            String userId,
            String tripId,
            String destinationPath) {

        this.userId = userId;
        this.tripId = tripId;
        this.destinationPath = destinationPath;
    }

    /**
     * Returns the user ID.
     *
     * @return the user ID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * Returns the trip ID.
     *
     * @return the trip ID
     */
    public String getTripId() {
        return tripId;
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
