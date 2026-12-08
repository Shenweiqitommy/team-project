
package use_case.login;

import entity.User;

/**
 * Interactor for the Log In use case: checks a username and password and signs
 * the user in. It checks the input, applies the rules, and reports the result
 * through the output boundary.
 */
public class LoginInteractor implements LoginInputBoundary {

    private final LoginDataAccessInterface userDataAccess;
    private final LoginOutputBoundary loginPresenter;
    private final LoginPasswordVerifier passwordVerifier;

    /**
     * Creates the interactor with the gateways and presenter it uses.
     *
     * @param userDataAccess the user data access
     * @param loginPresenter the login presenter
     * @param passwordVerifier the password verifier
     */
    public LoginInteractor(
            LoginDataAccessInterface userDataAccess,
            LoginOutputBoundary loginPresenter,
            LoginPasswordVerifier passwordVerifier) {

        this.userDataAccess = userDataAccess;
        this.loginPresenter = loginPresenter;
        this.passwordVerifier = passwordVerifier;
    }

    @Override
    public void execute(LoginInputData loginInputData) {
        String username = loginInputData.getUsername();
        String password = loginInputData.getPassword();

        if (username == null || username.trim().isEmpty()
                || password == null || password.isEmpty()) {
            loginPresenter.prepareFailView(
                    "Username and password are required.");
            return;
        }

        User user = userDataAccess.getUser(username);

        if (user == null || !passwordVerifier.verify(
                password, user.getPasswordHash())) {
            loginPresenter.prepareFailView(
                    "Invalid username or password.");
            return;
        }

        LoginOutputData outputData = new LoginOutputData(
                user.getUserId(),
                user.getUsername());

        loginPresenter.prepareSuccessView(outputData);
    }
}
