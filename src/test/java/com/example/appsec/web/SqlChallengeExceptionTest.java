package com.example.appsec.web;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link SqlChallengeException}.
 */
class SqlChallengeExceptionTest {
    /**
     * Verifies that SQL is stored and message is set on construction.
     */
    @Test
    void storesSqlAndMessage() {
        String sql = "SELECT * FROM users";

        SqlChallengeException ex = new SqlChallengeException(sql);

        assertEquals(sql, ex.getSql());
        assertEquals("SQL error", ex.getMessage());
        assertTrue(ex instanceof RuntimeException);
    }
}
