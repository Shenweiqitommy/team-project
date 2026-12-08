package interface_adapter.trip_management;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/**
 * Holds what the create trip screen shows after the user submits: the new trip
 * or an error.
 */
public class CreateTripViewModel {

    private String tripId = "";
    private String destination = "";
    private String startDate = "";
    private String endDate = "";
    private String successMessage = "";
    private String error = "";

    private final PropertyChangeSupport support =
            new PropertyChangeSupport(this);

    /**
     * Returns the trip ID.
     *
     * @return the trip ID
     */
    public String getTripId() {
        return tripId;
    }

    /**
     * Sets the trip ID.
     *
     * @param tripId the new trip ID
     */
    public void setTripId(String tripId) {
        this.tripId = tripId;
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
     * Sets the destination.
     *
     * @param destination the new destination
     */
    public void setDestination(String destination) {
        this.destination = destination;
    }

    /**
     * Returns the start date.
     *
     * @return the start date
     */
    public String getStartDate() {
        return startDate;
    }

    /**
     * Sets the start date.
     *
     * @param startDate the new start date
     */
    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    /**
     * Returns the end date.
     *
     * @return the end date
     */
    public String getEndDate() {
        return endDate;
    }

    /**
     * Sets the end date.
     *
     * @param endDate the new end date
     */
    public void setEndDate(String endDate) {
        this.endDate = endDate;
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
     * Tells every listener that this view model has changed.
     */
    public void firePropertyChanged() {
        support.firePropertyChange("trip", null, this);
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
