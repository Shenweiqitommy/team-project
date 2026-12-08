package interface_adapter.journal;

import use_case.journal.SearchLocationInputBoundary;
import use_case.journal.SearchLocationInputData;

/**
 * Controller for the Tag Journal Entry with Location use case. Packs what the
 * user entered into input data and passes it to the interactor.
 */
public class SearchLocationController {

    private final SearchLocationInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public SearchLocationController(SearchLocationInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Runs the Tag Journal Entry with Location use case with what the user
     * entered.
     *
     * @param query what the user searched for
     */
    public void execute(String query) {
        interactor.execute(new SearchLocationInputData(query));
    }
}
