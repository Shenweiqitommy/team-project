package entity;

import java.time.LocalDate;

/**
 * A trip that belongs to one user, with a destination and start and end dates.
 */
public class Trip {

    private final String tripId;
    private final String userId;
    private String destination;
    private LocalDate startDate;
    private LocalDate endDate;

    /**
     * Creates a trip.
     *
     * @param tripId the trip's ID
     * @param userId the user's ID
     * @param destination where the trip goes
     * @param startDate the first day of the trip
     * @param endDate the last day of the trip
     */
    public Trip(String tripId, String userId,
                String destination, LocalDate startDate,
                LocalDate endDate) {

        if (tripId == null || tripId.trim().isEmpty()) {
            throw new IllegalArgumentException("Trip ID cannot be empty.");
        }

        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be empty.");
        }

        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Destination cannot be empty.");
        }

        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Trip dates cannot be null.");
        }

        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException(
                    "End date cannot be before start date.");
        }
        this.tripId = tripId;
        this.userId = userId;
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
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
     * Returns the user ID.
     *
     * @return the user ID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * Returns the destination.
     *
     * @return the destination
     */
    public String getDestination() {
        return destination;
    }

    /**
     * Returns the start date.
     *
     * @return the start date
     */
    public LocalDate getStartDate() {
        return startDate;
    }

    /**
     * Returns the end date.
     *
     * @return the end date
     */
    public LocalDate getEndDate() {
        return endDate;
    }

    /**
     * Returns whether the given date falls on or between the trip's start and end dates.
     */
    public boolean isWithinTripDates(LocalDate date) {
        return date != null
                && !date.isBefore(startDate)
                && !date.isAfter(endDate);
    }

    /**
     * Returns the given date if it falls during the trip, otherwise the trip's first day.
     * Screens use this to pick a sensible default date for a new journal entry or activity.
     */
    public LocalDate dateDuringTrip(LocalDate date) {
        return isWithinTripDates(date) ? date : startDate;
    }
}
