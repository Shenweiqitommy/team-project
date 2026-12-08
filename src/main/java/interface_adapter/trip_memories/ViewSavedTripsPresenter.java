package interface_adapter.trip_memories;

import entity.Trip;
import use_case.trip_memories.ViewSavedTripsOutputBoundary;
import java.util.List;

/**
 * Presenter for the View Saved Trips use case. Copies the result or error into
 * the view model so the screen can update.
 */
public class ViewSavedTripsPresenter implements ViewSavedTripsOutputBoundary{
  private final ViewSavedTripsViewModel viewModel;

  /**
   * Creates the presenter.
   *
   * @param viewModel the view model to update
   */
  public ViewSavedTripsPresenter(
      ViewSavedTripsViewModel viewModel) {
    this.viewModel = viewModel;
  }

  @Override
  public void prepareSuccessView(
      List<Trip> upcomingTrips,
      List<Trip> pastTrips) {
    viewModel.setTrips(upcomingTrips, pastTrips);
  }

  @Override
  public void prepareFailView(String error) {
    viewModel.setError(error);
  }
}
