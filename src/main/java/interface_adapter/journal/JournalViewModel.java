package interface_adapter.journal;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;

/**
 * Everything the journal screen shows. Shared by the three journal presenters.
 */
public class JournalViewModel {

    private List<String> photoPaths = new ArrayList<>();

    // The tagged place; locationName is null when the entry has no location.
    private String locationName;
    private Double latitude;
    private Double longitude;
    private byte[] mapImage;
    private String locationError = "";

    private String error = "";
    private String successMessage = "";

    private final PropertyChangeSupport support =
            new PropertyChangeSupport(this);

    /**
     * Returns the photo paths.
     *
     * @return the photo paths
     */
    public List<String> getPhotoPaths() {
        return new ArrayList<>(photoPaths);
    }

    /**
     * Sets the photo paths.
     *
     * @param photoPaths the new photo paths
     */
    public void setPhotoPaths(List<String> photoPaths) {
        this.photoPaths = new ArrayList<>(photoPaths);
    }

    /**
     * Returns the location name.
     *
     * @return the location name
     */
    public String getLocationName() {
        return locationName;
    }

    /**
     * Returns the latitude.
     *
     * @return the latitude
     */
    public Double getLatitude() {
        return latitude;
    }

    /**
     * Returns the longitude.
     *
     * @return the longitude
     */
    public Double getLongitude() {
        return longitude;
    }

    /**
     * Returns the map image.
     *
     * @return the map image
     */
    public byte[] getMapImage() {
        return mapImage;
    }

    /**
     * Sets the place tagged on the current entry and its map.
     *
     * @param name the place's name
     * @param latitude the latitude
     * @param longitude the longitude
     * @param mapImage a PNG map of the place
     */
    public void setLocation(
            String name,
            double latitude,
            double longitude,
            byte[] mapImage) {

        this.locationName = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.mapImage = mapImage;
    }

    /**
     * Removes the place tagged on the current entry.
     */
    public void clearLocation() {
        locationName = null;
        latitude = null;
        longitude = null;
        mapImage = null;
    }

    /**
     * Returns the location error.
     *
     * @return the location error
     */
    public String getLocationError() {
        return locationError;
    }

    /**
     * Sets the location error.
     *
     * @param locationError the new location error
     */
    public void setLocationError(String locationError) {
        this.locationError = locationError;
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
     * Empties the screen, for example when a different trip is opened.
     */
    public void clear() {
        photoPaths = new ArrayList<>();
        clearLocation();
        locationError = "";
        error = "";
        successMessage = "";
    }

    /**
     * Tells every listener that this view model has changed.
     */
    public void firePropertyChanged() {
        support.firePropertyChange("journal", null, this);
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
