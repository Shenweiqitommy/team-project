
package use_case.login;

/**
 * Input for the Log In use case, built by the controller from what the user
 * entered.
 */
public class LoginInputData {
    private final String username;
    private final String password;

    /**
     * Creates the input data.
     *
     * @param username the username
     * @param password the password
     */
    public LoginInputData(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /**
     * Returns the username.
     *
     * @return the username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Returns the password.
     *
     * @return the password
     */
    public String getPassword() {
        return password;
    }
}
