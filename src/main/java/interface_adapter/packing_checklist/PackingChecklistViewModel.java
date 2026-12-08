package interface_adapter.packing_checklist;

import entity.PackingItem;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;

/**
 * Holds what the packing checklist shows: the items and any message.
 */
public class PackingChecklistViewModel {

    private List<PackingItem> items = new ArrayList<>();
    private String error = "";
    private String successMessage = "";

    private final PropertyChangeSupport support =
            new PropertyChangeSupport(this);

    /**
     * Returns the items.
     *
     * @return the items
     */
    public List<PackingItem> getItems() {
        List<PackingItem> result = new ArrayList<>();

        for (PackingItem item : items) {
            result.add(new PackingItem(
                    item.getItemId(),
                    item.getTripId(),
                    item.getName(),
                    item.getQuantity(),
                    item.isPacked()
            ));
        }

        return result;
    }

    /**
     * Sets the items.
     *
     * @param items the new items
     */
    public void setItems(List<PackingItem> items) {
        List<PackingItem> copy = new ArrayList<>();

        for (PackingItem item : items) {
            copy.add(new PackingItem(
                    item.getItemId(),
                    item.getTripId(),
                    item.getName(),
                    item.getQuantity(),
                    item.isPacked()
            ));
        }

        this.items = copy;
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
        support.firePropertyChange("packingItems", null, this);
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
