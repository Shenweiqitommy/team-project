package use_case.activity_scheduling;

import entity.Activity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Result of the Get Activities use case, passed from the interactor to the
 * presenter.
 */
public class GetActivitiesOutputData {

    private final List<Activity> activities;

    /**
     * Creates the output data.
     *
     * @param activities the activities
     */
    public GetActivitiesOutputData(List<Activity> activities) {
        this.activities = new ArrayList<>(activities);
    }

    /**
     * Returns the activities.
     *
     * @return the activities
     */
    public List<Activity> getActivities() {
        return Collections.unmodifiableList(activities);
    }
}
