
package use_case.login;

import entity.User;

/**
 * Looks up user accounts for the login use case.
 */
public interface LoginDataAccessInterface {
    /**
     * Finds an account by username.
     *
     * @param username the username to look up
     * @return the user, or null if there is no such account
     */
    User getUser(String username);
}
