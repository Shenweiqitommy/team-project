package use_case.activity_scheduling;

import entity.Activity;
import java.util.List;

/**
 * Stores activities. Used by the activity scheduling use cases and by delete
 * trip.
 */
public interface ActivityGateway {

    /**
     * Saves an activity, replacing any saved activity with the same ID.
     *
     * @param activity the activity to save
     */
    void save(Activity activity);

    /**
     * Finds one activity.
     *
     * @param activityId the activity's ID
     * @return the activity, or null if there is none with that ID
     */
    Activity findById(String activityId);

    /**
     * Finds every activity in a trip.
     *
     * @param tripId the trip's ID
     * @return the trip's activities, possibly empty
     */
    List<Activity> findByTripId(String tripId);

    /**
     * Deletes one activity.
     *
     * @param activityId the activity's ID
     */
    void delete(String activityId);

    /**
     * Deletes every activity in a trip. Used when a trip is deleted.
     *
     * @param tripId the trip's ID
     */
    void deleteByTripId(String tripId);
}
