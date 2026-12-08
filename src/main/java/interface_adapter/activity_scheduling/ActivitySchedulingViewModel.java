package interface_adapter.activity_scheduling;

import entity.Activity;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;

/**
 * Holds what the activity scheduling screen shows: the trip's activities and
 * any message.
 */
public class ActivitySchedulingViewModel {

    private List<Activity> activities = new ArrayList<>();
    private String error = "";
    private String successMessage = "";

    private final PropertyChangeSupport support =
            new PropertyChangeSupport(this);

    /**
     * Returns the activities.
     *
     * @return the activities
     */
    public List<Activity> getActivities() {
        return new ArrayList<>(activities);
    }

    /**
     * Sets the activities.
     *
     * @param activities the new activities
     */
    public void setActivities(List<Activity> activities) {
        this.activities = new ArrayList<>(activities);
    }

    /**
     * Returns the error.
     *
     * @return the error
     */
    public String getError() {
        return error;
    }

    /**
     * Sets the error.
     *
     * @param error the new error
     */
    public void setError(String error) {
        this.error = error;
    }

    /**
     * Returns the success message.
     *
     * @return the success message
     */
    public String getSuccessMessage() {
        return successMessage;
    }

    /**
     * Sets the success message.
     *
     * @param successMessage the new success message
     */
    public void setSuccessMessage(String successMessage) {
        this.successMessage = successMessage;
    }

    /**
     * Tells every listener that this view model has changed.
     */
    public void firePropertyChanged() {
        support.firePropertyChange(
                "activityScheduling", null, this);
    }

    /**
     * Registers a listener to be told when this view model changes.
     *
     * @param listener the listener to add
     */
    public void addPropertyChangeListener(
            PropertyChangeListener listener) {

        support.addPropertyChangeListener(listener);
    }
}
