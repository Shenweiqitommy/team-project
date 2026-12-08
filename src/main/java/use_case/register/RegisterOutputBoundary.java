
package use_case.register;

/**
 * Output boundary for the Register use case. The interactor reports success or
 * failure through it, and the presenter implements it.
 */
public interface RegisterOutputBoundary {
    /**
     * Shows the result after the Register use case succeeds.
     *
     * @param outputData the result to show
     */
    void prepareSuccessView(RegisterOutputData outputData);

    /**
     * Shows why the Register use case failed.
     *
     * @param errorMessage the message to show the user
     */
    void prepareFailView(String errorMessage);
}
