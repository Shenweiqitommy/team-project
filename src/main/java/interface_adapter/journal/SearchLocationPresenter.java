package interface_adapter.journal;

import use_case.journal.SearchLocationOutputBoundary;
import use_case.journal.SearchLocationOutputData;

/**
 * Presenter for the Tag Journal Entry with Location use case. Copies the result
 * or error into the view model so the screen can update.
 */
public class SearchLocationPresenter
        implements SearchLocationOutputBoundary {

    private final JournalViewModel viewModel;

    /**
     * Creates the presenter.
     *
     * @param viewModel the view model to update
     */
    public SearchLocationPresenter(JournalViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(SearchLocationOutputData outputData) {
        viewModel.setLocation(
                outputData.getName(),
                outputData.getLatitude(),
                outputData.getLongitude(),
                outputData.getMapImage());
        viewModel.setLocationError("");
        viewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {
        // Keep any place found earlier; a failed search should not remove it.
        viewModel.setLocationError(errorMessage);
        viewModel.firePropertyChanged();
    }
}
