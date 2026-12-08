package use_case.trip_memories;

import entity.JournalEntry;
import entity.Trip;
import use_case.trip_management.TripGateway;

import java.util.List;


/**
 * Interactor for the View Trip Memories use case: shows the journal entries and
 * photos saved for one trip. It checks the input, applies the rules, and
 * reports the result through the output boundary.
 */
public class ViewTripMemoriesInteractor implements ViewTripMemoriesInputBoundary{
  private final TripGateway tripGateway;
  private final TripMemoriesGateway memoriesGateway;
  private final ViewTripMemoriesOutputBoundary presenter;

  /**
   * Creates the interactor with the gateways and presenter it uses.
   *
   * @param tripGateway stores or fetches trip data
   * @param memoriesGateway stores or fetches memories data
   * @param presenter receives the result
   */
  public ViewTripMemoriesInteractor(
      TripGateway tripGateway,
      TripMemoriesGateway memoriesGateway,
      ViewTripMemoriesOutputBoundary presenter) {

    this.tripGateway = tripGateway;
    this.memoriesGateway = memoriesGateway;
    this.presenter = presenter;
  }

  @Override
  public void execute(ViewTripMemoriesInputData inputData) {

    if (inputData == null
        || inputData.getUserId() == null
        || inputData.getUserId().trim().isEmpty()
        || inputData.getTripId() == null
        || inputData.getTripId().trim().isEmpty()) {

      presenter.prepareFailView("Please select a trip and log in.");
      return;
    }

    Trip trip;

    try {
      trip = tripGateway.findById(
          inputData.getTripId());
    } catch (RuntimeException e) {
      presenter.prepareFailView("Unable to load trip.");
      return;
    }

    if (trip == null) {
      presenter.prepareFailView("Trip not found.");
      return;
    }

    // Prevent access to another user's memories.
    if (!inputData.getUserId().equals(
        trip.getUserId())) {
      presenter.prepareFailView("You cannot view another user's trip.");
      return;
    }

    List<JournalEntry> entries;

    try {
      entries = memoriesGateway.findByTripId(
          trip.getTripId());
    } catch (RuntimeException e) {
      presenter.prepareFailView("Unable to load travel memories.");
      return;
    }

    if (entries == null) {
      presenter.prepareFailView("Unable to load travel memories.");
      return;
    }

    presenter.prepareSuccessView(
        new ViewTripMemoriesOutputData(
            trip, entries));
  }
}
