package use_case.trip_management;

/**
 * Input boundary for the Get Trips use case, which loads all trips that belong
 * to the signed-in user. The controller calls it and {@link GetTripsInteractor}
 * implements it.
 */
public interface GetTripsInputBoundary {

    /**
     * Runs the Get Trips use case.
     *
     * @param userId the user's ID
     */
    void execute(String userId);
}
