package use_case.journal;

import entity.Location;

import java.io.IOException;

/**
 * Looks up places and draws maps (Geoapify in the real app).
 * Implementations throw an IOException whose message can be shown to the user.
 */
public interface MapGateway {

    /**
     * Finds the best match for what the user typed.
     *
     * @param query the place name or address the user typed
     * @return the location, or null if nothing matches
     * @throws IOException if the map service fails; the message can be shown to
     *     the user
     */
    Location findPlace(String query) throws IOException;

    /**
     * Draws a map centred on a location, with a marker.
     *
     * @param location the place to show
     * @return the map as PNG image data
     * @throws IOException if the map service fails; the message can be shown to
     *     the user
     */
    byte[] getMapImage(Location location) throws IOException;
}
