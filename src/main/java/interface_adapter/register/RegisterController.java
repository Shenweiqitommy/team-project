
package interface_adapter.register;

import use_case.register.RegisterInputBoundary;
import use_case.register.RegisterInputData;

/**
 * Controller for the Register use case. Packs what the user entered into input
 * data and passes it to the interactor.
 */
public class RegisterController {

    private final RegisterInputBoundary registerInteractor;

    /**
     * Creates the controller.
     *
     * @param registerInteractor the register interactor
     */
    public RegisterController(RegisterInputBoundary registerInteractor) {
        this.registerInteractor = registerInteractor;
    }

    /**
     * Runs the Register use case with what the user entered.
     *
     * @param username the username
     * @param password the password
     * @param repeatPassword the password typed a second time
     */
    public void execute(String username, String password,
                        String repeatPassword) {

        RegisterInputData inputData = new RegisterInputData(
                username, password, repeatPassword);

        registerInteractor.execute(inputData);
    }
}
