package interface_adapter.activity_scheduling;

import use_case.activity_scheduling.GetActivitiesOutputBoundary;
import use_case.activity_scheduling.GetActivitiesOutputData;

import java.util.Collections;

/**
 * Presenter for the Get Activities use case. Copies the result or error into
 * the view model so the screen can update.
 */
public class GetActivitiesPresenter
        implements GetActivitiesOutputBoundary {

    private final ActivitySchedulingViewModel viewModel;

    /**
     * Creates the presenter.
     *
     * @param viewModel the view model to update
     */
    public GetActivitiesPresenter(
            ActivitySchedulingViewModel viewModel) {

        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(
            GetActivitiesOutputData outputData) {

        viewModel.setActivities(outputData.getActivities());
        viewModel.setError("");
        viewModel.setSuccessMessage("");
        viewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {

        viewModel.setActivities(Collections.emptyList());
        viewModel.setError(errorMessage);
        viewModel.setSuccessMessage("");
        viewModel.firePropertyChanged();
    }
}
