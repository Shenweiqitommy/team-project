package use_case.currency_conversion;

/**
 * Result of the Convert Currency use case, passed from the interactor to the
 * presenter.
 */
public class CurrencyConversionOutputData {
    private final double convertedAmount;
    private final double exchangeRate;
    private final String targetCurrency;

    /**
     * Creates the output data.
     *
     * @param convertedAmount the amount after conversion
     * @param exchangeRate the rate used
     * @param targetCurrency the currency code to convert to
     */
    public CurrencyConversionOutputData(
            double convertedAmount,
            double exchangeRate,
            String targetCurrency){

        this.convertedAmount = convertedAmount;
        this.exchangeRate = exchangeRate;
        this.targetCurrency = targetCurrency;
    }

    /**
     * Returns the converted amount.
     *
     * @return the converted amount
     */
    public double getConvertedAmount() {
        return convertedAmount;
    }
    /**
     * Returns the exchange rate.
     *
     * @return the exchange rate
     */
    public double getExchangeRate() {
        return exchangeRate;
    }
    /**
     * Returns the target currency.
     *
     * @return the target currency
     */
    public String getTargetCurrency() {
        return targetCurrency;
    }
}
