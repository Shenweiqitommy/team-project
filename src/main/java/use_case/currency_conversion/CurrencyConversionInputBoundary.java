package use_case.currency_conversion;

/**
 * Input boundary for the Convert Currency use case, which converts an amount
 * from Canadian dollars to another currency at the live rate. The controller
 * calls it and {@link CurrencyConversionInteractor} implements it.
 */
public interface CurrencyConversionInputBoundary {
    /**
     * Runs the Convert Currency use case.
     *
     * @param inputData the input from the controller
     */
    void execute(CurrencyConversionInputData inputData);
}
