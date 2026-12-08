package use_case.currency_conversion;

/**
 * Output boundary for the Convert Currency use case. The interactor reports
 * success or failure through it, and the presenter implements it.
 */
public interface CurrencyConversionOutputBoundary {

    /**
     * Shows the result after the Convert Currency use case succeeds.
     *
     * @param outputData the result to show
     */
    void prepareSuccessView(CurrencyConversionOutputData outputData);

    /**
     * Shows why the Convert Currency use case failed.
     *
     * @param errorMessage the message to show the user
     */
    void prepareFailView(String errorMessage);
}