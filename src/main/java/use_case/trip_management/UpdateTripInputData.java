package use_case.trip_management;

import java.time.LocalDate;

/**
 * Input for the Update Trip use case, built by the controller from what the
 * user entered.
 */
public class UpdateTripInputData {

    private final String tripId;
    private final String userId;
    private final String destination;
    private final LocalDate startDate;
    private final LocalDate endDate;

    /**
     * Creates the input data.
     *
     * @param tripId the trip's ID
     * @param userId the user's ID
     * @param destination where the trip goes
     * @param startDate the first day of the trip
     * @param endDate the last day of the trip
     */
    public UpdateTripInputData(
            String tripId,
            String userId,
            String destination,
            LocalDate startDate,
            LocalDate endDate) {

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
}
