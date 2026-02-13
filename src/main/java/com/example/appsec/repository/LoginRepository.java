package com.example.appsec.repository;

import com.example.appsec.db.Database;
import com.example.appsec.model.User;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;

/**
 * Executes login queries against the database.
 */
@Repository
public class LoginRepository {
    private final Database database;

    /**
     * Creates a repository backed by the shared {@link Database} helper.
     *
     * @param database database helper
     */
    public LoginRepository(Database database) {
        this.database = database;
    }

    /**
     * Executes a raw SQL query and maps the first user row, if any.
     *
     * @param sql full SQL statement to run
     * @return optional user when a row is found
     * @throws SQLException if the query fails
     */
    public Optional<User> findByRawSql(String sql) throws SQLException {
        try (Connection connection = database.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            if (resultSet.next()) {
                long id = resultSet.getLong("id");
                String user = resultSet.getString("username");
                return Optional.of(new User(id, user));
            }

            return Optional.empty();
        }
    }
}
