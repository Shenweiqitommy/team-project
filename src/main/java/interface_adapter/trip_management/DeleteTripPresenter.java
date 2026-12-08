package interface_adapter.trip_management;

import use_case.trip_management.DeleteTripOutputBoundary;

/**
 * Presenter for the Delete Trip use case. Copies the result or error into the
 * view model so the screen can update.
 */
public class DeleteTripPresenter
        implements DeleteTripOutputBoundary {

    private final GetTripsViewModel viewModel;

    /**
     * Creates the presenter.
     *
     * @param viewModel the view model to update
     */
    public DeleteTripPresenter(GetTripsViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(String message) {
        viewModel.setError("");
        viewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {
        viewModel.setError(errorMessage);
        viewModel.firePropertyChanged();
    }
}
