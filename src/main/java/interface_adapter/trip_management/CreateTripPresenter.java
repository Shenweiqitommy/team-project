package interface_adapter.trip_management;

import use_case.trip_management.CreateTripOutputBoundary;
import use_case.trip_management.CreateTripOutputData;

/**
 * Presenter for the Create Trip use case. Copies the result or error into the
 * view model so the screen can update.
 */
public class CreateTripPresenter
        implements CreateTripOutputBoundary {

    private final CreateTripViewModel viewModel;

    /**
     * Creates the presenter.
     *
     * @param viewModel the view model to update
     */
    public CreateTripPresenter(CreateTripViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(
            CreateTripOutputData outputData) {

        viewModel.setTripId(outputData.getTripId());
        viewModel.setDestination(outputData.getDestination());
        viewModel.setStartDate(
                outputData.getStartDate().toString());
        viewModel.setEndDate(
                outputData.getEndDate().toString());

        viewModel.setSuccessMessage(
                "Trip to " + outputData.getDestination()
                        + " created successfully!");

        viewModel.setError("");
        viewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {

        viewModel.setTripId("");
        viewModel.setDestination("");
        viewModel.setStartDate("");
        viewModel.setEndDate("");
        viewModel.setSuccessMessage("");

        viewModel.setError(errorMessage);
        viewModel.firePropertyChanged();
    }
}
