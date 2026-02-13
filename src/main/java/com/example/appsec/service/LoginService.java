package com.example.appsec.service;

import com.example.appsec.db.SqlQueries;
import com.example.appsec.model.User;
import com.example.appsec.repository.LoginRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.Optional;

/**
 * Orchestrates login flow and maps results into UI-friendly messages.
 */
@Service
public class LoginService {
    private final LoginRepository loginRepository;

    /**
     * Creates the service with the login repository.
     *
     * @param loginRepository repository for query execution
     */
    public LoginService(LoginRepository loginRepository) {
        this.loginRepository = loginRepository;
    }

    /**
     * Attempts a login using the intentionally vulnerable SQL query.
     *
     * @param username raw username input
     * @param password raw password input
     * @return login result with message and optional debug details
     */
    public LoginResult login(String username, String password) {
        String sql = SqlQueries.buildVulnerableLoginQuery(username, password);
        Optional<User> user;

        try {
            user = loginRepository.findByRawSql(sql);
        } catch (SQLException e) {
            return new LoginResult("Database error (expected for this exercise).", sql, e.getMessage());
        }

        if (user.isPresent()) {
            return new LoginResult("Welcome, " + user.get().username() + "!", null, null);
        }

        return new LoginResult("Invalid username or password.", null, null);
    }

    /**
     * Carries data needed to render the login result.
     *
     * @param message user-facing message
     * @param sql executed SQL when an error occurs
     * @param error database error message when present
     */
    public record LoginResult(String message, String sql, String error) {
    }
}
