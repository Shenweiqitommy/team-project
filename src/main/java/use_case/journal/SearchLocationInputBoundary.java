package use_case.journal;

/**
 * Input boundary for the Tag Journal Entry with Location use case, which finds
 * a place by name and shows it on a map, so it can be tagged on an entry. The
 * controller calls it and {@link SearchLocationInteractor} implements it.
 */
public interface SearchLocationInputBoundary {

    /**
     * Runs the Tag Journal Entry with Location use case.
     *
     * @param inputData the input from the controller
     */
    void execute(SearchLocationInputData inputData);
}
