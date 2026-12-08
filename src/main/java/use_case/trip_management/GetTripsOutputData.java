package use_case.trip_management;

import entity.Trip;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Result of the Get Trips use case, passed from the interactor to the
 * presenter.
 */
public class GetTripsOutputData {

    private final List<Trip> trips;

    /**
     * Creates the output data.
     *
     * @param trips the trips
     */
    public GetTripsOutputData(List<Trip> trips) {
        this.trips = Collections.unmodifiableList(
                new ArrayList<>(trips));
    }

    /**
     * Returns the trips.
     *
     * @return the trips
     */
    public List<Trip> getTrips() {
        return trips;
    }
}
