package use_case.packing_progress;

/**
 * Input for the Track Packing Progress use case, built by the controller from
 * what the user entered.
 */
public class TogglePackingStatusInputData {
  private final String userId;
  private final String itemId;
  private final boolean packed;

  /**
   * Creates the input data.
   *
   * @param userId the user's ID
   * @param itemId the packing item's ID
   * @param packed whether the item is packed
   */
  public TogglePackingStatusInputData(
      String userId,
      String itemId,
      boolean packed) {

    this.userId = userId;
    this.itemId = itemId;
    this.packed = packed;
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
   * Returns whether the item should be marked packed.
   *
   * @return true to mark it packed, false to unmark it
   */
  public boolean isPacked() {
    return packed;
  }
}
