package entity;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Something planned on one day of a trip, with optional times, location and
 * description.
 */
public class Activity {

    private final String activityId;
    private final String tripId;
    private final String name;
    private final LocalDate date;
    private final LocalTime startTime;
    private final LocalTime endTime;
    private final String location;
    private final String description;

    /**
     * Creates a activity.
     *
     * @param activityId the activity's ID
     * @param tripId the trip's ID
     * @param name the name
     * @param date the date
     * @param startTime when it starts, or null
     * @param endTime when it ends, or null
     * @param location the place
     * @param description a short description
     */
    public Activity(
            String activityId,
            String tripId,
            String name,
            LocalDate date,
            LocalTime startTime,
            LocalTime endTime,
            String location,
            String description) {

        if (activityId == null || activityId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Activity ID cannot be empty.");
        }

        if (tripId == null || tripId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Trip ID cannot be empty.");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Activity name cannot be empty.");
        }

        if (date == null) {
            throw new IllegalArgumentException(
                    "Activity date cannot be null.");
        }

        if (startTime == null || endTime == null) {
            throw new IllegalArgumentException(
                    "Activity times cannot be null.");
        }

        if (!endTime.isAfter(startTime)) {
            throw new IllegalArgumentException(
                    "End time must be after start time.");
        }

        this.activityId = activityId;
        this.tripId = tripId;
        this.name = name.trim();
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.location = location == null
                ? "" : location.trim();
        this.description = description == null
                ? "" : description.trim();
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
