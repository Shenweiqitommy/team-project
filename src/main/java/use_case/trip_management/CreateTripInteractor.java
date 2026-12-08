package use_case.trip_management;

import entity.Trip;

import java.util.UUID;

/**
 * Interactor for the Create Trip use case: creates a trip with a destination
 * and start and end dates. It checks the input, applies the rules, and reports
 * the result through the output boundary.
 */
public class CreateTripInteractor implements CreateTripInputBoundary {

    private final TripGateway tripGateway;
    private final CreateTripOutputBoundary presenter;

    /**
     * Creates the interactor with the gateways and presenter it uses.
     *
     * @param tripGateway stores or fetches trip data
     * @param presenter receives the result
     */
    public CreateTripInteractor(
            TripGateway tripGateway,
            CreateTripOutputBoundary presenter) {

        this.tripGateway = tripGateway;
        this.presenter = presenter;
    }

    @Override
    public void execute(CreateTripInputData inputData) {

        if (inputData == null) {
            presenter.prepareFailView("Invalid trip information.");
            return;
        }

        try {
            // Generate a unique ID for the new trip.
            String tripId = UUID.randomUUID().toString();

            // Create and validate the Trip entity.
            Trip trip = new Trip(
                    tripId,
                    inputData.getUserId(),
                    inputData.getDestination(),
                    inputData.getStartDate(),
                    inputData.getEndDate()
            );

            // Save the trip.
            tripGateway.save(trip);

            // Prepare the successful result.
            CreateTripOutputData outputData =
                    new CreateTripOutputData(
                            trip.getTripId(),
                            trip.getDestination(),
                            trip.getStartDate(),
                            trip.getEndDate()
                    );

            presenter.prepareSuccessView(outputData);

        } catch (IllegalArgumentException e) {
            presenter.prepareFailView(e.getMessage());

        } catch (RuntimeException e) {
            presenter.prepareFailView("Unable to save the trip.");
        }
    }
}
