package interface_adapter.trip_management;

import use_case.trip_management.GetTripsOutputBoundary;
import use_case.trip_management.GetTripsOutputData;

/**
 * Presenter for the Get Trips use case. Copies the result or error into the
 * view model so the screen can update.
 */
public class GetTripsPresenter implements GetTripsOutputBoundary {

    private final GetTripsViewModel viewModel;

    /**
     * Creates the presenter.
     *
     * @param viewModel the view model to update
     */
    public GetTripsPresenter(GetTripsViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(GetTripsOutputData outputData) {

        viewModel.setTrips(outputData.getTrips());
        viewModel.setError("");

        viewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {

        viewModel.setTrips(java.util.Collections.emptyList());
        viewModel.setError(errorMessage);

        viewModel.firePropertyChanged();
    }
}
