package entity;

/**
 * One item on a trip's packing checklist, with a quantity and whether it is
 * packed.
 */
public class PackingItem {

    private final String itemId;
    private final String tripId;
    private final String name;
    private final int quantity;
    private boolean packed;

    /**
     * Creates a packing item.
     *
     * @param itemId the packing item's ID
     * @param tripId the trip's ID
     * @param name the name
     * @param quantity how many to pack
     * @param packed whether the item is packed
     */
    public PackingItem(
            String itemId,
            String tripId,
            String name,
            int quantity,
            boolean packed) {

        if (itemId == null || itemId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Item ID cannot be empty.");
        }

        if (tripId == null || tripId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Trip ID cannot be empty.");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Item name cannot be empty.");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero.");
        }

        this.itemId = itemId;
        this.tripId = tripId;
        this.name = name.trim();
        this.quantity = quantity;
        this.packed = packed;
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

    /**
     * Returns whether the item is packed.
     *
     * @return true if the item is packed
     */
    public boolean isPacked() {
        return packed;
    }

    /**
     * Sets whether the item is packed.
     *
     * @param packed true if the item is packed
     */
    public void setPacked(boolean packed) {
        this.packed = packed;
    }
}
