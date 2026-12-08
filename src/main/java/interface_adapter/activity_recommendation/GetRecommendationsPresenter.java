package interface_adapter.activity_recommendation;

import use_case.activity_recommendation.GetRecommendationsOutputBoundary;
import use_case.activity_recommendation.GetRecommendationsOutputData;

import java.util.Collections;

/**
 * Presenter for the Get Activity Recommendations use case. Copies the result or
 * error into the view model so the screen can update.
 */
public class GetRecommendationsPresenter
        implements GetRecommendationsOutputBoundary {

    private final ActivityRecommendationsViewModel viewModel;

    /**
     * Creates the presenter.
     *
     * @param viewModel the view model to update
     */
    public GetRecommendationsPresenter(
            ActivityRecommendationsViewModel viewModel) {

        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(
            GetRecommendationsOutputData outputData) {

        viewModel.setDestination(
                outputData.getDestination());

        viewModel.setRecommendations(
                outputData.getRecommendations());

        viewModel.setError("");
        viewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String error) {

        viewModel.setDestination("");
        viewModel.setRecommendations(
                Collections.emptyList());

        viewModel.setError(error);
        viewModel.firePropertyChanged();
    }
}
