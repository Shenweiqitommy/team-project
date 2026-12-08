
package use_case.register;

/**
 * Result of the Register use case, passed from the interactor to the presenter.
 */
public class RegisterOutputData {
    private final String username;

    /**
     * Creates the output data.
     *
     * @param username the username
     */
    public RegisterOutputData(String username) {
        this.username = username;
    }

    /**
     * Returns the username.
     *
     * @return the username
     */
    public String getUsername() {
        return username;
    }
}
