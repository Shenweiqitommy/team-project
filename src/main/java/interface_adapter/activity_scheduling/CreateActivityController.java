package interface_adapter.activity_scheduling;

import use_case.activity_scheduling.CreateActivityInputBoundary;
import use_case.activity_scheduling.CreateActivityInputData;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Controller for the Create Activity use case. Packs what the user entered into
 * input data and passes it to the interactor.
 */
public class CreateActivityController {

    private final CreateActivityInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public CreateActivityController(
            CreateActivityInputBoundary interactor) {

        this.interactor = interactor;
    }

    /**
     * Runs the Create Activity use case with what the user entered.
     *
     * @param userId the user's ID
     * @param tripId the trip's ID
     * @param name the name
     * @param date the date
     * @param startTime when it starts, or null
     * @param endTime when it ends, or null
     * @param location the place
     * @param description a short description
     */
    public void execute(
            String userId,
            String tripId,
            String name,
            LocalDate date,
            LocalTime startTime,
            LocalTime endTime,
            String location,
            String description) {

        CreateActivityInputData inputData =
                new CreateActivityInputData(
                        userId,
                        tripId,
                        name,
                        date,
                        startTime,
                        endTime,
                        location,
                        description
                );

        interactor.execute(inputData);
    }
}
