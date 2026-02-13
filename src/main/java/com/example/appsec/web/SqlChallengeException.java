package com.example.appsec.web;

/**
 * Signals a SQL error discovered during the challenge flow.
 */
public class SqlChallengeException extends RuntimeException {
    private final String sql;

    /**
     * Creates the exception with the SQL that triggered the failure.
     *
     * @param sql SQL statement that failed
     */
    public SqlChallengeException(String sql) {
        super("SQL error");
        this.sql = sql;
    }

    /**
     * Returns the SQL associated with the failure.
     *
     * @return SQL statement
     */
    public String getSql() {
        return sql;
    }
}
