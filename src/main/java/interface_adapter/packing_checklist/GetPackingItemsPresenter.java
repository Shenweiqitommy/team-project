package interface_adapter.packing_checklist;

import use_case.packing_checklist.GetPackingItemsOutputBoundary;
import use_case.packing_checklist.GetPackingItemsOutputData;

import java.util.Collections;

/**
 * Presenter for the Get Packing Items use case. Copies the result or error into
 * the view model so the screen can update.
 */
public class GetPackingItemsPresenter
        implements GetPackingItemsOutputBoundary {

    private final PackingChecklistViewModel viewModel;

    /**
     * Creates the presenter.
     *
     * @param viewModel the view model to update
     */
    public GetPackingItemsPresenter(
            PackingChecklistViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(
            GetPackingItemsOutputData outputData) {

        viewModel.setItems(outputData.getItems());
        viewModel.setError("");
        viewModel.setSuccessMessage("");
        viewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {

        viewModel.setItems(Collections.emptyList());
        viewModel.setError(errorMessage);
        viewModel.setSuccessMessage("");
        viewModel.firePropertyChanged();
    }
}
