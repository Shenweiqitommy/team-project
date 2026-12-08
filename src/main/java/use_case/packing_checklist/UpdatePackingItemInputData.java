package use_case.packing_checklist;

/**
 * Input for the Update Packing Item use case, built by the controller from what
 * the user entered.
 */
public class UpdatePackingItemInputData {

    private final String userId;
    private final String itemId;
    private final String name;
    private final int quantity;

    /**
     * Creates the input data.
     *
     * @param userId the user's ID
     * @param itemId the packing item's ID
     * @param name the name
     * @param quantity how many to pack
     */
    public UpdatePackingItemInputData(
            String userId,
            String itemId,
            String name,
            int quantity) {

        this.userId = userId;
        this.itemId = itemId;
        this.name = name;
        this.quantity = quantity;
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
     * Returns the item ID.
     *
     * @return the item ID
     */
    public String getItemId() {
        return itemId;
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
