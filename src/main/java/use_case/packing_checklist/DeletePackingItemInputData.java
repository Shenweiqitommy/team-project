package use_case.packing_checklist;

/**
 * Input for the Delete Packing Item use case, built by the controller from what
 * the user entered.
 */
public class DeletePackingItemInputData {

    private final String userId;
    private final String itemId;

    /**
     * Creates the input data.
     *
     * @param userId the user's ID
     * @param itemId the packing item's ID
     */
    public DeletePackingItemInputData(
            String userId, String itemId) {
        this.userId = userId;
        this.itemId = itemId;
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
}
