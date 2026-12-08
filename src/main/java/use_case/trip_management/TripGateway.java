package use_case.trip_management;

import entity.Trip;
import java.util.List;

/**
 * Stores trips. Shared by the trip management use cases and the features that
 * belong to a trip.
 */
public interface TripGateway {

    /**
     * Saves a trip, replacing any saved trip with the same ID.
     *
     * @param trip the trip to save
     */
    void save(Trip trip);

    /**
     * Finds one trip.
     *
     * @param tripId the trip's ID
     * @return the trip, or null if there is none with that ID
     */
    Trip findById(String tripId);

    /**
     * Finds every trip that belongs to a user.
     *
     * @param userId the user's ID
     * @return the user's trips, possibly empty
     */
    List<Trip> findByUserId(String userId);

    /**
     * Deletes one trip. Its packing items and activities are deleted
     * separately.
     *
     * @param tripId the trip's ID
     */
    void delete(String tripId);
}

