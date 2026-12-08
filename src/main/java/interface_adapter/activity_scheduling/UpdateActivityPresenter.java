package interface_adapter.activity_scheduling;

import use_case.activity_scheduling.UpdateActivityOutputBoundary;

/**
 * Presenter for the Update Activity use case. Copies the result or error into
 * the view model so the screen can update.
 */
public class UpdateActivityPresenter
        implements UpdateActivityOutputBoundary {

    private final ActivitySchedulingViewModel viewModel;

    /**
     * Creates the presenter.
     *
     * @param viewModel the view model to update
     */
    public UpdateActivityPresenter(
            ActivitySchedulingViewModel viewModel) {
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
