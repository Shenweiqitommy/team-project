package use_case.journal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Input for the Write Daily Journal Entry use case, built by the controller
 * from what the user entered.
 */
public class WriteJournalEntryInputData {

    private final String userId;
    private final String tripId;
    private final LocalDate date;
    private final String text;
    private final List<String> photoPaths;

    // The tagged place; all three are null when the entry has no location.
    private final String locationName;
    private final Double latitude;
    private final Double longitude;

    /**
     * Creates the input data.
     *
     * @param userId the user's ID
     * @param tripId the trip's ID
     * @param date the date
     * @param text what the user wrote
     * @param photoPaths paths of the attached photos
     * @param locationName the name of the tagged place, or null
     * @param latitude the latitude, or null
     * @param longitude the longitude, or null
     */
    public WriteJournalEntryInputData(
            String userId,
            String tripId,
            LocalDate date,
            String text,
            List<String> photoPaths,
            String locationName,
            Double latitude,
            Double longitude) {

        this.userId = userId;
        this.tripId = tripId;
        this.date = date;
        this.text = text;
        this.photoPaths = photoPaths == null
                ? new ArrayList<>()
                : new ArrayList<>(photoPaths);
        this.locationName = locationName;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    /**
     * Returns the user ID.
     *
     * @return the user ID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * Returns the trip ID.
     *
     * @return the trip ID
     */
    public String getTripId() {
        return tripId;
    }

    /**
     * Returns the date.
     *
     * @return the date
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * Returns the text.
     *
     * @return the text
     */
    public String getText() {
        return text;
    }

    /**
     * Returns the photo paths.
     *
     * @return the photo paths
     */
    public List<String> getPhotoPaths() {
        return new ArrayList<>(photoPaths);
    }

    /**
     * Returns whether the user tagged a place.
     *
     * @return true if the name and coordinates are all set
     */
    public boolean hasLocation() {
        return locationName != null && latitude != null && longitude != null;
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
}
