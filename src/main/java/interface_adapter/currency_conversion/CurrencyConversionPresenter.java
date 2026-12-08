package interface_adapter.currency_conversion;

import use_case.currency_conversion.CurrencyConversionOutputBoundary;
import use_case.currency_conversion.CurrencyConversionOutputData;

/**
 * Presenter for the Convert Currency use case. Copies the result or error into
 * the view model so the screen can update.
 */
public class CurrencyConversionPresenter
        implements CurrencyConversionOutputBoundary {

    private final CurrencyConversionViewModel viewModel;

    /**
     * Creates the presenter.
     *
     * @param viewModel the view model to update
     */
    public CurrencyConversionPresenter(
            CurrencyConversionViewModel viewModel){
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(CurrencyConversionOutputData outputData){
        String result = String.format(
                "%.2f %s",
                outputData.getConvertedAmount(),
                outputData.getTargetCurrency()
        );

        viewModel.setExchangeRate(
                String.format(
                        java.util.Locale.US,
                        "1 CAD = %.4f %s",
                        outputData.getExchangeRate(),
                        outputData.getTargetCurrency()
                )
        );
        viewModel.setResult(result);
        viewModel.setError("");
        viewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String errorMessage){
        viewModel.setResult("");
        viewModel.setExchangeRate("");
        viewModel.setError(errorMessage);
        viewModel.firePropertyChanged();
    }
}
