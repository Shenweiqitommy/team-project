package interface_adapter.trip_memories;

import use_case.trip_memories.ViewTripMemoriesOutputBoundary;
import use_case.trip_memories.ViewTripMemoriesOutputData;

/**
 * Presenter for the View Trip Memories use case. Copies the result or error
 * into the view model so the screen can update.
 */
public class ViewTripMemoriesPresenter implements ViewTripMemoriesOutputBoundary {
  private final ViewTripMemoriesViewModel viewModel;

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model to update
   */
  public ViewTripMemoriesPresenter(
      ViewTripMemoriesViewModel viewModel) {

    this.viewModel = viewModel;
  }

  @Override
  public void prepareSuccessView(
      ViewTripMemoriesOutputData outputData) {

    viewModel.setData(outputData);
  }

  @Override
  public void prepareFailView(String error) {

    viewModel.setError(error);
  }
}
