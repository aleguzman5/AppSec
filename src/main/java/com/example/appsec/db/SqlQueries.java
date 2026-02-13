package com.example.appsec.db;

/**
 * Centralizes SQL snippets used by the app.
 */
public final class SqlQueries {
    /**
     * Prevents instantiation of this utility class.
     */
    private SqlQueries() {
    }

    /**
     * Base SQL statement used for the vulnerable login query.
     */
    public static final String LOGIN_QUERY_BASE =
            "SELECT id, username FROM users WHERE username = '";

    /**
     * Builds the intentionally vulnerable login SQL by concatenating inputs.
     *
     * @param username raw username input
     * @param password raw password input
     * @return concatenated SQL statement
     */
    public static String buildVulnerableLoginQuery(String username, String password) {
        return LOGIN_QUERY_BASE + username + "' AND password = '" + password + "'";
    }
}
