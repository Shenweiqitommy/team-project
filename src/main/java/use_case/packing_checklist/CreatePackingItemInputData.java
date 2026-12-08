package use_case.packing_checklist;

/**
 * Input for the Create Packing Item use case, built by the controller from what
 * the user entered.
 */
public class CreatePackingItemInputData {

    private final String userId;
    private final String tripId;
    private final String name;
    private final int quantity;

    /**
     * Creates the input data.
     *
     * @param userId the user's ID
     * @param tripId the trip's ID
     * @param name the name
     * @param quantity how many to pack
     */
    public CreatePackingItemInputData(
            String userId,
            String tripId,
            String name,
            int quantity) {

        this.userId = userId;
        this.tripId = tripId;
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
