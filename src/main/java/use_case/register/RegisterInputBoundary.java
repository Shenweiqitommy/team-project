
package use_case.register;

/**
 * Input boundary for the Register use case, which creates a new account and
 * stores a salted hash of the password. The controller calls it and {@link
 * RegisterInteractor} implements it.
 */
public interface RegisterInputBoundary {
    /**
     * Runs the Register use case.
     *
     * @param inputData the input from the controller
     */
    void execute(RegisterInputData inputData);
}
