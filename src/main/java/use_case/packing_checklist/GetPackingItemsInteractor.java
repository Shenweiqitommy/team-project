package use_case.packing_checklist;

import entity.Trip;
import entity.PackingItem;
import use_case.trip_management.TripGateway;

import java.util.List;

/**
 * Interactor for the Get Packing Items use case: loads a trip's packing
 * checklist. It checks the input, applies the rules, and reports the result
 * through the output boundary.
 */
public class GetPackingItemsInteractor
        implements GetPackingItemsInputBoundary {

    private final PackingGateway packingGateway;
    private final TripGateway tripGateway;
    private final GetPackingItemsOutputBoundary presenter;

    /**
     * Creates the interactor with the gateways and presenter it uses.
     *
     * @param packingGateway stores or fetches packing data
     * @param tripGateway stores or fetches trip data
     * @param presenter receives the result
     */
    public GetPackingItemsInteractor(
            PackingGateway packingGateway,
            TripGateway tripGateway,
            GetPackingItemsOutputBoundary presenter) {

        this.packingGateway = packingGateway;
        this.tripGateway = tripGateway;
        this.presenter = presenter;
    }

    @Override
    public void execute(GetPackingItemsInputData inputData) {

        if (inputData == null
                || inputData.getUserId() == null
                || inputData.getUserId().trim().isEmpty()
                || inputData.getTripId() == null
                || inputData.getTripId().trim().isEmpty()) {

            presenter.prepareFailView(
                    "Invalid trip or user information.");
            return;
        }

        final Trip trip;

        try {
            trip = tripGateway.findById(inputData.getTripId());
        } catch (RuntimeException e) {
            presenter.prepareFailView("Unable to load trip.");
            return;
        }

        if (trip == null) {
            presenter.prepareFailView("Trip not found.");
            return;
        }

        if (!trip.getUserId().equals(inputData.getUserId())) {
            presenter.prepareFailView(
                    "You cannot access another user's trip.");
            return;
        }

        final List<PackingItem> items;

        try {
            items = packingGateway.findByTripId(
                    inputData.getTripId());
        } catch (RuntimeException e) {
            presenter.prepareFailView(
                    "Unable to load packing items.");
            return;
        }

        presenter.prepareSuccessView(
                new GetPackingItemsOutputData(items));
    }
}
