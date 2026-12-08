package use_case.activity_scheduling;

/**
 * Input for the Delete Activity use case, built by the controller from what the
 * user entered.
 */
public class DeleteActivityInputData {

    private final String userId;
    private final String activityId;

    /**
     * Creates the input data.
     *
     * @param userId the user's ID
     * @param activityId the activity's ID
     */
    public DeleteActivityInputData(
            String userId, String activityId) {

        this.userId = userId;
        this.activityId = activityId;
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
     * Returns the activity ID.
     *
     * @return the activity ID
     */
    public String getActivityId() {
        return activityId;
    }
}
