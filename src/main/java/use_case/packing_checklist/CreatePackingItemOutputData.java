
package use_case.packing_checklist;

/**
 * Result of the Create Packing Item use case, passed from the interactor to the
 * presenter.
 */
public class CreatePackingItemOutputData {

    private final String itemId;
    private final String tripId;
    private final String name;
    private final int quantity;

    /**
     * Creates the output data.
     *
     * @param itemId the packing item's ID
     * @param tripId the trip's ID
     * @param name the name
     * @param quantity how many to pack
     */
    public CreatePackingItemOutputData(
            String itemId,
            String tripId,
            String name,
            int quantity) {

        this.itemId = itemId;
        this.tripId = tripId;
        this.name = name;
        this.quantity = quantity;
    }

    /**
     * Returns the item ID.
     *
     * @return the item ID
     */
    public String getItemId() {
        return itemId;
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
     * Returns the name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the quantity.
     *
     * @return the quantity
     */
    public int getQuantity() {
        return quantity;
    }
}
