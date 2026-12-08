
package use_case.packing_checklist;

import entity.PackingItem;
import java.util.List;

/**
 * Stores packing items. Used by the packing checklist use cases and by delete
 * trip.
 */
public interface PackingGateway {

    /**
     * Saves a packing item, replacing any saved item with the same ID.
     *
     * @param item the item to save
     */
    void save(PackingItem item);

    /**
     * Finds one packing item.
     *
     * @param itemId the item's ID
     * @return the item, or null if there is none with that ID
     */
    PackingItem findById(String itemId);

    /**
     * Finds every item on a trip's checklist.
     *
     * @param tripId the trip's ID
     * @return the trip's items, possibly empty
     */
    List<PackingItem> findByTripId(String tripId);

    /**
     * Deletes one packing item.
     *
     * @param itemId the item's ID
     */
    void delete(String itemId);

    /**
     * Deletes every packing item in a trip. Used when a trip is deleted.
     *
     * @param tripId the trip's ID
     */
    void deleteByTripId(String tripId);
}
