package use_case.login;

/**
 * Input boundary for the Log In use case, which checks a username and password
 * and signs the user in. The controller calls it and {@link LoginInteractor}
 * implements it.
 */
public interface LoginInputBoundary {
    /**
     * Runs the Log In use case.
     *
     * @param loginInputData the login input data
     */
    void execute(LoginInputData loginInputData);
}