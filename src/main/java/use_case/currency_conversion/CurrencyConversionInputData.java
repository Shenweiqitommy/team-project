package use_case.currency_conversion;

/**
 * Input for the Convert Currency use case, built by the controller from what
 * the user entered.
 */
public class CurrencyConversionInputData {
    private final double amount;
    private final String fromCurrency;
    private final String toCurrency;

    /**
     * Creates the input data.
     *
     * @param amount the amount to convert
     * @param fromCurrency the currency code to convert from
     * @param toCurrency the currency code to convert to
     */
    public CurrencyConversionInputData(
            double amount,
            String fromCurrency,
            String toCurrency){

        this.amount = amount;
        this.fromCurrency = fromCurrency;
        this.toCurrency = toCurrency;
    }

    /**
     * Returns the amount.
     *
     * @return the amount
     */
    public double getAmount() {
        return amount;
    }

    /**
     * Returns the from currency.
     *
     * @return the from currency
     */
    public String getFromCurrency() {
        return fromCurrency;
    }

    /**
     * Returns the currency code to convert to.
     *
     * @return the currency code, such as "JPY"
     */
    public String getToCurrency() {
        return toCurrency;
    }
}
