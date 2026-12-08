package use_case.journal;

/**
 * Input for the Tag Journal Entry with Location use case, built by the
 * controller from what the user entered.
 */
public class SearchLocationInputData {

    private final String query;

    /**
     * Creates the input data.
     *
     * @param query what the user searched for
     */
    public SearchLocationInputData(String query) {
        this.query = query;
    }

    /**
     * Returns the query.
     *
     * @return the query
     */
    public String getQuery() {
        return query;
    }
}
