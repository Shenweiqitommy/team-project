package use_case.activity_scheduling;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Input for the Update Activity use case, built by the controller from what the
 * user entered.
 */
public class UpdateActivityInputData {

    private final String userId;
    private final String activityId;
    private final String name;
    private final LocalDate date;
    private final LocalTime startTime;
    private final LocalTime endTime;
    private final String location;
    private final String description;

    /**
     * Creates the input data.
     *
     * @param userId the user's ID
     * @param activityId the activity's ID
     * @param name the name
     * @param date the date
     * @param startTime when it starts, or null
     * @param endTime when it ends, or null
     * @param location the place
     * @param description a short description
     */
    public UpdateActivityInputData(
            String userId,
            String activityId,
            String name,
            LocalDate date,
            LocalTime startTime,
            LocalTime endTime,
            String location,
            String description) {

        this.userId = userId;
        this.activityId = activityId;
        this.name = name;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.location = location;
        this.description = description;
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

    /**
     * Returns the name.
     *
     * @return the name
     */
    public String getName() {
        return name;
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
     * Returns the start time.
     *
     * @return the start time
     */
    public LocalTime getStartTime() {
        return startTime;
    }

    /**
     * Returns the end time.
     *
     * @return the end time
     */
    public LocalTime getEndTime() {
        return endTime;
    }

    /**
     * Returns the location.
     *
     * @return the location
     */
    public String getLocation() {
        return location;
    }

    /**
     * Returns the description.
     *
     * @return the description
     */
    public String getDescription() {
        return description;
    }
}
