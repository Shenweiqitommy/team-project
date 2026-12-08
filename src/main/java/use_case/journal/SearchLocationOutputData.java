package use_case.journal;

/**
 * Result of the Tag Journal Entry with Location use case, passed from the
 * interactor to the presenter.
 */
public class SearchLocationOutputData {

    private final String name;
    private final double latitude;
    private final double longitude;

    // PNG bytes, or null if the map could not be drawn.
    private final byte[] mapImage;

    /**
     * Creates the output data.
     *
     * @param name the name
     * @param latitude the latitude, or null
     * @param longitude the longitude, or null
     * @param mapImage the map image
     */
    public SearchLocationOutputData(
            String name,
            double latitude,
            double longitude,
            byte[] mapImage) {

        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.mapImage = mapImage;
    }

    /**
     * Returns the name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the latitude.
     *
     * @return the latitude
     */
    public double getLatitude() {
        return latitude;
    }

    /**
     * Returns the longitude.
     *
     * @return the longitude
     */
    public double getLongitude() {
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
}
