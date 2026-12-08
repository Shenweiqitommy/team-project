package interface_adapter.activity_scheduling;

import use_case.activity_scheduling.UpdateActivityInputBoundary;
import use_case.activity_scheduling.UpdateActivityInputData;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Controller for the Update Activity use case. Packs what the user entered into
 * input data and passes it to the interactor.
 */
public class UpdateActivityController {

    private final UpdateActivityInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public UpdateActivityController(
            UpdateActivityInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Runs the Update Activity use case with what the user entered.
     *
     * @param userId the user's ID
     * @param activityId the activity's ID
     * @param name the name
     * @param date the date
     * @param startTime when it starts, or null
     * @param endTime when it ends, or null
     * @param location the place
     * @param description a short description
     */
    public void execute(
            String userId,
            String activityId,
            String name,
            LocalDate date,
            LocalTime startTime,
            LocalTime endTime,
            String location,
            String description) {

        interactor.execute(new UpdateActivityInputData(
                userId,
                activityId,
                name,
                date,
                startTime,
                endTime,
                location,
                description
        ));
    }
}
