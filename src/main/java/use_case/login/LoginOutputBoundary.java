
package use_case.login;

/**
 * Output boundary for the Log In use case. The interactor reports success or
 * failure through it, and the presenter implements it.
 */
public interface LoginOutputBoundary {
    /**
     * Shows the result after the Log In use case succeeds.
     *
     * @param outputData the result to show
     */
    void prepareSuccessView(LoginOutputData outputData);

    /**
     * Shows why the Log In use case failed.
     *
     * @param errorMessage the message to show the user
     */
    void prepareFailView(String errorMessage);
}

