package interface_adapter.currency_conversion;

import use_case.currency_conversion.CurrencyConversionInputBoundary;
import use_case.currency_conversion.CurrencyConversionInputData;

/**
 * Controller for the Convert Currency use case. Packs what the user entered
 * into input data and passes it to the interactor.
 */
public class CurrencyConversionController {
    private final CurrencyConversionInputBoundary interactor;

    /**
     * Creates the controller.
     *
     * @param interactor the use case to run
     */
    public CurrencyConversionController(
            CurrencyConversionInputBoundary interactor){
        this.interactor = interactor;
    }

    /**
     * Runs the Convert Currency use case with what the user entered.
     *
     * @param amount the amount to convert
     * @param fromCurrency the currency code to convert from
     * @param toCurrency the currency code to convert to
     */
    public void execute(
            double amount,
            String fromCurrency,
            String toCurrency){
        CurrencyConversionInputData inputData =
                new CurrencyConversionInputData(
                        amount, fromCurrency, toCurrency);
        interactor.execute(inputData);
    }
}
