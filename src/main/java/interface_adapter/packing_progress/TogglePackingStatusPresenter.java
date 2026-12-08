package interface_adapter.packing_progress;

import interface_adapter.packing_checklist.PackingChecklistViewModel;
import use_case.packing_progress.TogglePackingStatusOutputBoundary;

/**
 * Presenter for the Track Packing Progress use case. Copies the result or error
 * into the view model so the screen can update.
 */
public class TogglePackingStatusPresenter implements TogglePackingStatusOutputBoundary {

  private final PackingChecklistViewModel viewModel;

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model to update
   */
  public TogglePackingStatusPresenter(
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
  public void prepareFailView(String error) {

    viewModel.setSuccessMessage("");
    viewModel.setError(error);
    viewModel.firePropertyChanged();
  }
}
