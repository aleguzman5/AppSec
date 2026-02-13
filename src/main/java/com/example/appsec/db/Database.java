package com.example.appsec.db;

import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * Provides database connections from the configured {@link DataSource}.
 */
@Component
public class Database {
    private final DataSource dataSource;

    /**
     * Creates a database helper that wraps the Spring-managed {@link DataSource}.
     *
     * @param dataSource configured datasource
     */
    public Database(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /**
     * Obtains a new JDBC connection from the datasource.
     *
     * @return open JDBC connection
     * @throws SQLException if the connection cannot be created
     */
    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
}
