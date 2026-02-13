# Architecture (v0)

## Overview
Single Spring Boot application that serves a tiny HTML login page and performs a database lookup on form submit.

## Components
- Web: `LoginController` serves HTML and handles `/login`.
- Service: `LoginService` orchestrates the login flow.
- Repository: `LoginRepository` runs SQL and returns query results.
- DB: `Database` provides connections (SQLite via Spring DataSource).
- SQL init: `src/main/resources/db/schema.sql` and `data.sql`.

## Data flow
1. User opens `/` and sees the login form.
2. User submits POST `/login` with `username` and `password`.
3. Repository builds SQL using string concatenation (intentional vulnerability).
4. SQLite executes the query and returns a matching row or an error.

## Storage
- SQLite file: `appsec.db` (created in the project root)
- Table: `users(id, username, password)`
- Seed user: `admin / password` (from `data.sql`)
