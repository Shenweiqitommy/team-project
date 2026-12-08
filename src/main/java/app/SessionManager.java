
package app;

/**
 * Remembers who is signed in while the app runs. Signing out clears it.
 */
public class SessionManager {

    private String userId;
    private String username;

    /**
     * Records that a user has signed in.
     *
     * @param userId the user's ID
     * @param username the user's name
     */
    public void login(String userId, String username) {
        this.userId = userId;
        this.username = username;
    }

    /**
     * Clears the signed-in user.
     */
    public void logout() {
        this.userId = null;
        this.username = null;
    }

    /**
     * Returns whether someone is signed in.
     *
     * @return true if a user is signed in
     */
    public boolean isLoggedIn() {
        return userId != null;
    }

    /**
     * Returns the signed-in user's ID.
     *
     * @return the user's ID, or null if nobody is signed in
     */
    public String getUserId() {
        return userId;
    }

    /**
     * Returns the signed-in user's name.
     *
     * @return the username, or null if nobody is signed in
     */
    public String getUsername() {
        return username;
    }
}
