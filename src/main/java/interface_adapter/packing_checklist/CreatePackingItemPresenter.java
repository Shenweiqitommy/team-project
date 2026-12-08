package interface_adapter.packing_checklist;

import use_case.packing_checklist.CreatePackingItemOutputBoundary;
import use_case.packing_checklist.CreatePackingItemOutputData;

/**
 * Presenter for the Create Packing Item use case. Copies the result or error
 * into the view model so the screen can update.
 */
public class CreatePackingItemPresenter
        implements CreatePackingItemOutputBoundary {

    private final PackingChecklistViewModel viewModel;

    /**
     * Creates the presenter.
     *
     * @param viewModel the view model to update
     */
    public CreatePackingItemPresenter(
            PackingChecklistViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(
            CreatePackingItemOutputData outputData) {

        viewModel.setError("");
        viewModel.setSuccessMessage(
                outputData.getName() + " added successfully!");
        viewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {
        viewModel.setSuccessMessage("");
        viewModel.setError(errorMessage);
        viewModel.firePropertyChanged();
    }
}
