package use_case.trip_management;

import entity.Trip;
import java.util.List;

/**
 * Interactor for the Get Trips use case: loads all trips that belong to the
 * signed-in user. It checks the input, applies the rules, and reports the
 * result through the output boundary.
 */
public class GetTripsInteractor implements GetTripsInputBoundary {

    private final TripGateway tripGateway;
    private final GetTripsOutputBoundary presenter;

    /**
     * Creates the interactor with the gateways and presenter it uses.
     *
     * @param tripGateway stores or fetches trip data
     * @param presenter receives the result
     */
    public GetTripsInteractor(
            TripGateway tripGateway,
            GetTripsOutputBoundary presenter) {

        this.tripGateway = tripGateway;
        this.presenter = presenter;
    }

    @Override
    public void execute(String userId) {

        if (userId == null || userId.trim().isEmpty()) {
            presenter.prepareFailView("Invalid user ID.");
            return;
        }

        final List<Trip> trips;

        try {
            trips = tripGateway.findByUserId(userId);
        } catch (RuntimeException e) {
            presenter.prepareFailView("Unable to load trips.");
            return;
        }

        GetTripsOutputData outputData =
                new GetTripsOutputData(trips);

        presenter.prepareSuccessView(outputData);
    }
}
