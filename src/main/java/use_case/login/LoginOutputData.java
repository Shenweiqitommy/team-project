
package use_case.login;

/**
 * Result of the Log In use case, passed from the interactor to the presenter.
 */
public class LoginOutputData {
    private final String userId;
    private final String username;

    /**
     * Creates the output data.
     *
     * @param userId the user's ID
     * @param username the username
     */
    public LoginOutputData(String userId, String username) {
        this.userId = userId;
        this.username = username;
    }

    /**
     * Returns the user ID.
     *
     * @return the user ID
     */
    public String getUserId() {
        return userId;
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
