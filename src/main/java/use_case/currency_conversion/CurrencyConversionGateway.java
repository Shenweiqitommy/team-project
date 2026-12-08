package use_case.currency_conversion;

/**
 * Gets exchange rates. The use case owns this interface; {@link
 * data_access.FrankfurterCurrencyGateway} implements it.
 */
public interface CurrencyConversionGateway {
    /**
     * Gets the current exchange rate between two currencies.
     *
     * @param fromCurrency the currency code to convert from, such as "CAD"
     * @param toCurrency the currency code to convert to, such as "JPY"
     * @return how many units of toCurrency one unit of fromCurrency buys
     */
    double getExchangeRate(
            String fromCurrency,
            String toCurrency
    );
}
