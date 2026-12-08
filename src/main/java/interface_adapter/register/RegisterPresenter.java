
package interface_adapter.register;

import use_case.register.RegisterOutputBoundary;
import use_case.register.RegisterOutputData;

/**
 * Presenter for the Register use case. Copies the result or error into the view
 * model so the screen can update.
 */
public class RegisterPresenter implements RegisterOutputBoundary {

    private final RegisterViewModel registerViewModel;

    /**
     * Creates the presenter.
     *
     * @param registerViewModel the register view model
     */
    public RegisterPresenter(RegisterViewModel registerViewModel) {
        this.registerViewModel = registerViewModel;
    }

    @Override
    public void prepareSuccessView(RegisterOutputData outputData) {
        RegisterState state = new RegisterState();

        state.setUsername(outputData.getUsername());
        state.setRegistered(true);
        state.setErrorMessage("");

        registerViewModel.setState(state);
        registerViewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {
        RegisterState state = new RegisterState();

        state.setRegistered(false);
        state.setErrorMessage(errorMessage);

        registerViewModel.setState(state);
        registerViewModel.firePropertyChanged();
    }
}
