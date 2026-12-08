package use_case.packing_checklist;

import entity.PackingItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Result of the Get Packing Items use case, passed from the interactor to the
 * presenter.
 */
public class GetPackingItemsOutputData {

    private final List<PackingItem> items;

    /**
     * Creates the output data.
     *
     * @param items the packing items
     */
    public GetPackingItemsOutputData(List<PackingItem> items) {
        this.items = new ArrayList<>();

        for (PackingItem item : items) {
            this.items.add(new PackingItem(
                    item.getItemId(),
                    item.getTripId(),
                    item.getName(),
                    item.getQuantity(),
                    item.isPacked()
            ));
        }
    }

    /**
     * Returns the items.
     *
     * @return the items
     */
    public List<PackingItem> getItems() {
        List<PackingItem> result = new ArrayList<>();

        for (PackingItem item : items) {
            result.add(new PackingItem(
                    item.getItemId(),
                    item.getTripId(),
                    item.getName(),
                    item.getQuantity(),
                    item.isPacked()
            ));
        }

        return Collections.unmodifiableList(result);
    }
}
