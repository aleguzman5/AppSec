package com.example.appsec.model;

/**
 * Represents a user row from the database.
 *
 * @param id database identifier
 * @param username login name
 */
public record User(long id, String username) {
}
