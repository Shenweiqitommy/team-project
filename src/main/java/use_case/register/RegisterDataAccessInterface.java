
package use_case.register;

import entity.User;

/**
 * Stores new user accounts for the register use case.
 */
public interface RegisterDataAccessInterface {
    /**
     * Checks whether a username is taken.
     *
     * @param username the username to check
     * @return true if an account already uses it
     */
    boolean existsByName(String username);

    /**
     * Saves a new account.
     *
     * @param user the account to save
     */
    void save(User user);
}
