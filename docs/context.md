# Project context

## Purpose
Build a tiny, intentionally vulnerable Java app to learn AppSec concepts step by step. The app should remain small and readable, with clear documentation for each vulnerability.
EverythingMart serves as the demo storefront experience for the exercises.

## Current scope
- Spring Boot (Java 17)
- SQLite for storage
- Server-side rendering with Thymeleaf
- One vulnerability at a time
- EverythingMart storefront landing page at `/` with search
- Login experience at `/login`

## Architecture (v0)
- Controller: `LoginController`
- Service: `LoginService` (login flow + user-facing messages)
- Repository: `LoginRepository` (SQL execution)
- Database: `Database` (SQLite connections via DataSource)
- SQL init: `src/main/resources/db/schema.sql` and `data.sql`
- Views: Thymeleaf templates in `src/main/resources/templates/`
- Styles: `src/main/resources/static/styles.css`

## Conventions
- Prefer simple, explicit code over abstractions.
- Keep HTML out of controllers.
- Maintain high code standards (clarity, correctness, and security hygiene) even in intentionally vulnerable areas.
- Document each vulnerability and how to reproduce it.
- Track challenges in `docs/challenges.md`.
- Keep vulnerability artifacts isolated and documented.
- Only render the vulnerability banner when a non-empty challenge name is present; it should sit above the main grid content.
- Badges act as navigation shortcuts back to the landing page.

## Safety guarantees
- Vulnerabilities are scoped and isolated for learning purposes and must not compromise the overall application.

## Current challenges
- SQLi via broken login (complete; SQL statement exposed via response header for DevTools inspection)
- DOM XSS detection via search (challenge banner triggers on common XSS payload patterns; payloads are not executed)

## Next ideas
- Add a safe login (prepared statements) for comparison.
- Add a second, isolated vulnerability (e.g., reflected XSS in search).
