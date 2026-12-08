package interface_adapter.trip_memories;

import entity.Trip;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;

/**
 * Holds the upcoming and past trips shown on the History &amp; Memories tab.
 */
public class ViewSavedTripsViewModel {
  private final PropertyChangeSupport support =
      new PropertyChangeSupport(this);

  private List<Trip> upcomingTrips = new ArrayList<>();
  private List<Trip> pastTrips = new ArrayList<>();
  private String error = "";

  /**
   * Returns the upcoming trips.
   *
   * @return the upcoming trips
   */
  public List<Trip> getUpcomingTrips() {
    return new ArrayList<>(upcomingTrips);
  }

  /**
   * Returns the past trips.
   *
   * @return the past trips
   */
  public List<Trip> getPastTrips() {
    return new ArrayList<>(pastTrips);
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
   * Sets the trips to show and clears any error.
   *
   * @param upcomingTrips trips that have not ended
   * @param pastTrips trips that have ended
   */
  public void setTrips(
      List<Trip> upcomingTrips,
      List<Trip> pastTrips) {

    this.upcomingTrips = new ArrayList<>(upcomingTrips);
    this.pastTrips = new ArrayList<>(pastTrips);
    this.error = "";
    firePropertyChanged();
  }

  /**
   * Sets the error.
   *
   * @param error the new error
   */
  public void setError(String error) {
    this.error = error;
    this.upcomingTrips = new ArrayList<>();
    this.pastTrips = new ArrayList<>();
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
    support.firePropertyChange("savedTrips", null, this);
  }
}
