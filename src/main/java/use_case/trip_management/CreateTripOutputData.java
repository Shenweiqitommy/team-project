package use_case.trip_management;

import java.time.LocalDate;

/**
 * Result of the Create Trip use case, passed from the interactor to the
 * presenter.
 */
public class CreateTripOutputData {

    private final String tripId;
    private final String destination;
    private final LocalDate startDate;
    private final LocalDate endDate;

    /**
     * Creates the output data.
     *
     * @param tripId the trip's ID
     * @param destination where the trip goes
     * @param startDate the first day of the trip
     * @param endDate the last day of the trip
     */
    public CreateTripOutputData(
            String tripId,
            String destination,
            LocalDate startDate,
            LocalDate endDate) {

        this.tripId = tripId;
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
