
package interface_adapter.login;

import use_case.login.LoginInputBoundary;
import use_case.login.LoginInputData;

/**
 * Controller for the Log In use case. Packs what the user entered into input
 * data and passes it to the interactor.
 */
public class LoginController {

    private final LoginInputBoundary loginInteractor;

    /**
     * Creates the controller.
     *
     * @param loginInteractor the login interactor
     */
    public LoginController(LoginInputBoundary loginInteractor) {
        this.loginInteractor = loginInteractor;
    }

    /**
     * Runs the Log In use case with what the user entered.
     *
     * @param username the username
     * @param password the password
     */
    public void execute(String username, String password) {
        LoginInputData inputData =
                new LoginInputData(username, password);

        loginInteractor.execute(inputData);
    }
}
