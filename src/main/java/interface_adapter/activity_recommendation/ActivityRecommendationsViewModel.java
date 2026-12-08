package interface_adapter.activity_recommendation;

import entity.RecommendedActivity;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Holds what the recommendations screen shows: the destination, the suggested
 * places and any error.
 */
public class ActivityRecommendationsViewModel {

    private final PropertyChangeSupport support =
            new PropertyChangeSupport(this);

    private String destination = "";
    private String error = "";

    private List<RecommendedActivity> recommendations =
            new ArrayList<>();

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
        this.destination =
                destination == null ? "" : destination;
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
        this.error = error == null ? "" : error;
    }

    /**
     * Returns the recommendations.
     *
     * @return the recommendations
     */
    public List<RecommendedActivity> getRecommendations() {
        return Collections.unmodifiableList(
                recommendations);
    }

    /**
     * Sets the recommendations.
     *
     * @param recommendations the new recommendations
     */
    public void setRecommendations(
            List<RecommendedActivity> recommendations) {

        this.recommendations =
                new ArrayList<>(recommendations);
    }

    /**
     * Removes the current results and error.
     */
    public void clear() {
        destination = "";
        error = "";
        recommendations.clear();
        firePropertyChanged();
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

    /**
     * Tells every listener that this view model has changed.
     */
    public void firePropertyChanged() {
        support.firePropertyChange(
                "recommendations", null, this);
    }
}
