package use_case.journal;

/**
 * Output boundary for the Tag Journal Entry with Location use case. The
 * interactor reports success or failure through it, and the presenter
 * implements it.
 */
public interface SearchLocationOutputBoundary {

    /**
     * Shows the result after the Tag Journal Entry with Location use case
     * succeeds.
     *
     * @param outputData the result to show
     */
    void prepareSuccessView(SearchLocationOutputData outputData);

    /**
     * Shows why the Tag Journal Entry with Location use case failed.
     *
     * @param errorMessage the message to show the user
     */
    void prepareFailView(String errorMessage);
}
