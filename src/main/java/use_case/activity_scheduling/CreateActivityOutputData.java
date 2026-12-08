package use_case.activity_scheduling;

/**
 * Result of the Create Activity use case, passed from the interactor to the
 * presenter.
 */
public class CreateActivityOutputData {

    private final String activityId;
    private final String tripId;
    private final String name;

    /**
     * Creates the output data.
     *
     * @param activityId the activity's ID
     * @param tripId the trip's ID
     * @param name the name
     */
    public CreateActivityOutputData(
            String activityId,
            String tripId,
            String name) {

        this.activityId = activityId;
        this.tripId = tripId;
        this.name = name;
    }

    /**
     * Returns the activity ID.
     *
     * @return the activity ID
     */
    public String getActivityId() {
        return activityId;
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
     * Returns the name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }
}
