package interface_adapter.trip_memories;

import use_case.trip_memories.ViewTripMemoriesOutputData;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;


/**
 * Holds the memories shown on the trip memories screen, or an error.
 */
public class ViewTripMemoriesViewModel {
  private final PropertyChangeSupport support =
      new PropertyChangeSupport(this);

  private ViewTripMemoriesOutputData data;
  private String error = "";

  /**
   * Returns the data.
   *
   * @return the data
   */
  public ViewTripMemoriesOutputData getData() {
    return data;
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
   * Sets the data.
   *
   * @param data the new data
   */
  public void setData(ViewTripMemoriesOutputData data) {
    this.data = data;
    this.error = "";
    support.firePropertyChange("memories", null, this);
  }

  /**
   * Sets the error.
   *
   * @param error the new error
   */
  public void setError(String error) {
    this.data = null;
    this.error = error;
    support.firePropertyChange("memories", null, this);
  }

  /**
   * Removes the trip and entries currently shown.
   */
  public void clear() {
    this.data = null;
    this.error = "";
    support.firePropertyChange("memories", null, this);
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
