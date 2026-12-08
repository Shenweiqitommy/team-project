package entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * A journal entry for one day of a trip, with up to 3 photos and an optional location.
 * A trip has at most one entry per date.
 */
public class JournalEntry {

    public static final int MAX_PHOTOS = 3;

    private final String tripId;
    private final LocalDate date;
    private final String text;
    private final List<String> photoPaths = new ArrayList<>();
    private Location location;

    /**
     * Creates a journal entry.
     *
     * @param tripId the trip's ID
     * @param date the date
     * @param text what the user wrote
     */
    public JournalEntry(String tripId, LocalDate date, String text) {

        if (tripId == null || tripId.trim().isEmpty()) {
            throw new IllegalArgumentException("Trip ID cannot be empty.");
        }

        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null.");
        }

        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Journal text cannot be empty.");
        }

        this.tripId = tripId;
        this.date = date;
        this.text = text;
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
     * Attaches a photo to the entry. An entry holds at most 3 photos.
     *
     * @param photoPath the stored photo's path
     */
    public void addPhotoPath(String photoPath) {

        if (photoPaths.size() >= MAX_PHOTOS) {
            throw new IllegalStateException(
                    "A journal entry can have at most " + MAX_PHOTOS + " photos.");
        }

        photoPaths.add(photoPath);
    }

    /**
     * Returns where this entry happened, or null if it has no location.
     */
    public Location getLocation() {
        return location;
    }

    /**
     * Sets the location.
     *
     * @param location the new location
     */
    public void setLocation(Location location) {
        this.location = location;
    }
}
