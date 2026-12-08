
package entity;

/**
 * Represents a registered user of the application.
 */
public class User {
    private final String userId;
    private final String username;
    private final String passwordHash;

    /**
     * Creates a user.
     *
     * @param userId the user's ID
     * @param username the username
     * @param passwordHash the salted password hash
     */
    public User(String userId, String username, String passwordHash) {
        this.userId = userId;
        this.username = username;
        this.passwordHash = passwordHash;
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

    /**
     * Returns the salted hash of the user's password.
     *
     * @return the stored hash, never the password itself
     */
    public String getPasswordHash() {
        return passwordHash;
    }
}

