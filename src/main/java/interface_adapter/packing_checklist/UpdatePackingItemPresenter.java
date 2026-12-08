package interface_adapter.packing_checklist;

import use_case.packing_checklist.UpdatePackingItemOutputBoundary;

/**
 * Presenter for the Update Packing Item use case. Copies the result or error
 * into the view model so the screen can update.
 */
public class UpdatePackingItemPresenter
        implements UpdatePackingItemOutputBoundary {

    private final PackingChecklistViewModel viewModel;

    /**
     * Creates the presenter.
     *
     * @param viewModel the view model to update
     */
    public UpdatePackingItemPresenter(
            PackingChecklistViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(String message) {
        viewModel.setError("");
        viewModel.setSuccessMessage(message);
        viewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {
        viewModel.setSuccessMessage("");
        viewModel.setError(errorMessage);
        viewModel.firePropertyChanged();
    }
}
