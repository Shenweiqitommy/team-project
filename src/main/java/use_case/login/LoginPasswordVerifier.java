
package use_case.login;

/**
 * Checks a password against a stored hash, so the login use case does not
 * depend on how hashing works.
 */
public interface LoginPasswordVerifier {
    /**
     * Checks whether a password matches a stored hash.
     *
     * @param password the password the user typed
     * @param passwordHash the salted hash saved for the account
     * @return true if the password is correct
     */
    boolean verify(String password, String passwordHash);
}