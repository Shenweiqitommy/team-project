package use_case.activity_scheduling;

import entity.Activity;
import entity.Trip;
import use_case.trip_management.TripGateway;

import java.time.LocalDate;

/**
 * Interactor for the Update Activity use case: changes an activity that is
 * already scheduled. It checks the input, applies the rules, and reports the
 * result through the output boundary.
 */
public class UpdateActivityInteractor
        implements UpdateActivityInputBoundary {

    private final ActivityGateway activityGateway;
    private final TripGateway tripGateway;
    private final UpdateActivityOutputBoundary presenter;

    /**
     * Creates the interactor with the gateways and presenter it uses.
     *
     * @param activityGateway stores or fetches activity data
     * @param tripGateway stores or fetches trip data
     * @param presenter receives the result
     */
    public UpdateActivityInteractor(
            ActivityGateway activityGateway,
            TripGateway tripGateway,
            UpdateActivityOutputBoundary presenter) {

        this.activityGateway = activityGateway;
        this.tripGateway = tripGateway;
        this.presenter = presenter;
    }

    @Override
    public void execute(UpdateActivityInputData inputData) {

        if (inputData == null
                || inputData.getUserId() == null
                || inputData.getUserId().trim().isEmpty()
                || inputData.getActivityId() == null
                || inputData.getActivityId().trim().isEmpty()) {

            presenter.prepareFailView(
                    "Invalid activity or user information.");
            return;
        }

        final Activity existing;
        final Trip trip;

        try {
            existing = activityGateway.findById(
                    inputData.getActivityId());

            if (existing == null) {
                presenter.prepareFailView("Activity not found.");
                return;
            }

            trip = tripGateway.findById(
                    existing.getTripId());

        } catch (RuntimeException e) {
            presenter.prepareFailView(
                    "Unable to load activity.");
            return;
        }

        if (trip == null) {
            presenter.prepareFailView("Trip not found.");
            return;
        }

        if (!trip.getUserId().equals(inputData.getUserId())) {
            presenter.prepareFailView(
                    "You cannot modify another user's trip.");
            return;
        }

        LocalDate date = inputData.getDate();

        if (date == null) {
            presenter.prepareFailView(
                    "Activity date cannot be null.");
            return;
        }

        if (date.isBefore(trip.getStartDate())
                || date.isAfter(trip.getEndDate())) {

            presenter.prepareFailView(
                    "Activity date must be within the trip dates.");
            return;
        }

        final Activity updated;

        try {
            updated = new Activity(
                    existing.getActivityId(),
                    existing.getTripId(),
                    inputData.getName(),
                    date,
                    inputData.getStartTime(),
                    inputData.getEndTime(),
                    inputData.getLocation(),
                    inputData.getDescription()
            );

        } catch (IllegalArgumentException e) {
            presenter.prepareFailView(e.getMessage());
            return;
        }

        try {
            activityGateway.save(updated);

        } catch (RuntimeException e) {
            presenter.prepareFailView(
                    "Unable to update activity.");
            return;
        }

        presenter.prepareSuccessView(
                "Activity updated successfully!");
    }
}
