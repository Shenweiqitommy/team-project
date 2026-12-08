
package use_case.register;

/**
 * Input for the Register use case, built by the controller from what the user
 * entered.
 */
public class RegisterInputData {
    private final String username;
    private final String password;
    private final String repeatPassword;

    /**
     * Creates the input data.
     *
     * @param username the username
     * @param password the password
     * @param repeatPassword the password typed a second time
     */
    public RegisterInputData(String username, String password,
                             String repeatPassword) {
        this.username = username;
        this.password = password;
        this.repeatPassword = repeatPassword;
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

    /**
     * Returns the repeat password.
     *
     * @return the repeat password
     */
    public String getRepeatPassword() {
        return repeatPassword;
    }
}
