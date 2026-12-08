package use_case.currency_conversion;

/**
 * Interactor for the Convert Currency use case: converts an amount from
 * Canadian dollars to another currency at the live rate. It checks the input,
 * applies the rules, and reports the result through the output boundary.
 */
public class CurrencyConversionInteractor
        implements CurrencyConversionInputBoundary{
    private final CurrencyConversionGateway gateway;
    private final CurrencyConversionOutputBoundary presenter;

    /**
     * Creates the interactor with the gateways and presenter it uses.
     *
     * @param gateway the gateway
     * @param presenter receives the result
     */
    public CurrencyConversionInteractor(
            CurrencyConversionGateway gateway,
            CurrencyConversionOutputBoundary presenter){

        this.gateway = gateway;
        this.presenter = presenter;
    }

    @Override
    public void execute(CurrencyConversionInputData inputData){

        if(!Double.isFinite(inputData.getAmount())||inputData.getAmount()<0){
            presenter.prepareFailView("Invalid amount.");
            return;
        }

        double rate;
        try{
            rate = gateway.getExchangeRate(
                    inputData.getFromCurrency(),
                    inputData.getToCurrency()
            );
        }catch (RuntimeException e){
            presenter.prepareFailView("Unable to retrieve the exchange rate.");
            return;
        }

            if (!Double.isFinite(rate)||rate<0) {
                presenter.prepareFailView("Invalid exchange rate.");
                return;
            }

            double convertedAmount = inputData.getAmount()*rate;
            if (!Double.isFinite(convertedAmount)) {
                presenter.prepareFailView("Converted amount is too large.");
                return;
            }

            CurrencyConversionOutputData outputData =
                    new CurrencyConversionOutputData(convertedAmount,rate,inputData.getToCurrency());
            presenter.prepareSuccessView(outputData);
    }
}
