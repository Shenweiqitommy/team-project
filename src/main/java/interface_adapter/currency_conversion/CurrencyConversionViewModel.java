package interface_adapter.currency_conversion;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/**
 * Holds what the currency converter shows: the converted amount, the rate and
 * any error.
 */
public class CurrencyConversionViewModel {
    private String result = "";
    private String error = "";
    private String exchangeRate = "";

    private final PropertyChangeSupport support =
            new PropertyChangeSupport(this);

    /**
     * Sets the result.
     *
     * @param result the new result
     */
    public void setResult(String result) {
        this.result = result;
    }

    /**
     * Returns the result.
     *
     * @return the result
     */
    public String getResult(){
        return result;
    }

    /**
     * Returns the exchange rate.
     *
     * @return the exchange rate
     */
    public String getExchangeRate() {
        return exchangeRate;
    }

    /**
     * Sets the exchange rate.
     *
     * @param exchangeRate the new exchange rate
     */
    public void setExchangeRate(String exchangeRate) {
        this.exchangeRate = exchangeRate;
    }

    /**
     * Sets the error.
     *
     * @param error the new error
     */
    public void setError(String error) {
        this.error = error;
    }

    /**
     * Returns the error.
     *
     * @return the error
     */
    public String getError(){
        return error;
    }

    /**
     * Tells every listener that this view model has changed.
     */
    public void firePropertyChanged(){
        support.firePropertyChange("state", null, null);
    }

    /**
     * Registers a listener to be told when this view model changes.
     *
     * @param listener the listener to add
     */
    public void addPropertyChangeListener(
            PropertyChangeListener listener){
        support.addPropertyChangeListener(listener);
    }
}
