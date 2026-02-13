package com.example.appsec.service;

import com.example.appsec.db.SqlQueries;
import com.example.appsec.model.User;
import com.example.appsec.repository.LoginRepository;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Unit tests for {@link LoginService}.
 */
class LoginServiceTest {
    /**
     * Verifies that a found user returns a welcome message and no debug details.
     */
    @Test
    void returnsWelcomeWhenUserFound() throws SQLException {
        LoginRepository repo = mock(LoginRepository.class);
        LoginService service = new LoginService(repo);
        String username = "admin";
        String password = "secret";
        String sql = SqlQueries.buildVulnerableLoginQuery(username, password);

        when(repo.findByRawSql(sql)).thenReturn(Optional.of(new User(1L, username)));

        LoginService.LoginResult result = service.login(username, password);

        assertEquals("Welcome, " + username + "!", result.message());
        assertNull(result.sql());
        assertNull(result.error());
        verify(repo).findByRawSql(sql);
    }

    /**
     * Verifies that a missing user returns an invalid credentials message.
     */
    @Test
    void returnsInvalidWhenUserNotFound() throws SQLException {
        LoginRepository repo = mock(LoginRepository.class);
        LoginService service = new LoginService(repo);
        String username = "missing";
        String password = "bad";
        String sql = SqlQueries.buildVulnerableLoginQuery(username, password);

        when(repo.findByRawSql(sql)).thenReturn(Optional.empty());

        LoginService.LoginResult result = service.login(username, password);

        assertEquals("Invalid username or password.", result.message());
        assertNull(result.sql());
        assertNull(result.error());
        verify(repo).findByRawSql(sql);
    }

    /**
     * Verifies that SQL errors return the debug SQL and error message.
     */
    @Test
    void returnsSqlErrorWhenRepositoryThrows() throws SQLException {
        LoginRepository repo = mock(LoginRepository.class);
        LoginService service = new LoginService(repo);
        String username = "'";
        String password = "x";
        String sql = SqlQueries.buildVulnerableLoginQuery(username, password);
        SQLException failure = new SQLException("bad sql");

        when(repo.findByRawSql(sql)).thenThrow(failure);

        LoginService.LoginResult result = service.login(username, password);

        assertEquals("Database error (expected for this exercise).", result.message());
        assertEquals(sql, result.sql());
        assertEquals("bad sql", result.error());
        verify(repo).findByRawSql(sql);
    }
}
