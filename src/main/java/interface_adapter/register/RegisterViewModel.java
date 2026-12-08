
package interface_adapter.register;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/**
 * Holds the register screen's state and tells the view when it changes.
 */
public class RegisterViewModel {

    private RegisterState state = new RegisterState();

    private final PropertyChangeSupport support =
            new PropertyChangeSupport(this);

    /**
     * Returns the state.
     *
     * @return the state
     */
    public RegisterState getState() {
        return state;
    }

    /**
     * Sets the state.
     *
     * @param state the new state
     */
    public void setState(RegisterState state) {
        this.state = state;
    }

    /**
     * Tells every listener that this view model has changed.
     */
    public void firePropertyChanged() {
        support.firePropertyChange("state", null, state);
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
     * Removes a listener added with addPropertyChangeListener.
     *
     * @param listener the listener to remove
     */
    public void removePropertyChangeListener(
            PropertyChangeListener listener) {
        support.removePropertyChangeListener(listener);
    }
}
