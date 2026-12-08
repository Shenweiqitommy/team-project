
package interface_adapter.login;

/**
 * The login screen's state: the username, the signed-in user's ID, any error,
 * and whether login worked.
 */
public class LoginState {

    private String username = "";
    private String userId = "";
    private String errorMessage = "";
    private boolean loggedIn = false;

    /**
     * Returns the username.
     *
     * @return the username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the username.
     *
     * @param username the new username
     */
    public void setUsername(String username) {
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
     * Sets the user ID.
     *
     * @param userId the new user ID
     */
    public void setUserId(String userId) {
        this.userId = userId;
    }

    /**
     * Returns the error message.
     *
     * @return the error message
     */
    public String getErrorMessage() {
        return errorMessage;
    }

    /**
     * Sets the error message.
     *
     * @param errorMessage the new error message
     */
    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    /**
     * Returns whether login worked.
     *
     * @return true if the user is signed in
     */
    public boolean isLoggedIn() {
        return loggedIn;
    }

    /**
     * Sets whether login worked.
     *
     * @param loggedIn true if the user is signed in
     */
    public void setLoggedIn(boolean loggedIn) {
        this.loggedIn = loggedIn;
    }
}
