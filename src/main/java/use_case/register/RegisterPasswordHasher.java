
package use_case.register;

/**
 * Turns a password into a salted hash, so the register use case does not depend
 * on how hashing works.
 */
public interface RegisterPasswordHasher {
    /**
     * Hashes a password with a new random salt.
     *
     * @param password the password the user chose
     * @return the salted hash to store
     */
    String hash(String password);
}
