
package interface_adapter.register;

/**
 * The register screen's state: the username, any error, and whether the account
 * was created.
 */
public class RegisterState {

    private String username = "";
    private String errorMessage = "";
    private boolean registered = false;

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
     * Returns whether the account was created.
     *
     * @return true if the account was created
     */
    public boolean isRegistered() {
        return registered;
    }

    /**
     * Sets whether the account was created.
     *
     * @param registered true if the account was created
     */
    public void setRegistered(boolean registered) {
        this.registered = registered;
    }
}
