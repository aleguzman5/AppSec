# Tiny Vulnerable App (Java + Spring Boot)

This is a deliberately insecure app for learning. It starts as small as possible and grows one vulnerability at a time.
EverythingMart is a demo e-commerce storefront used to practice AppSec concepts in a controlled environment.

## Prerequisites
- Java 17
- Maven

## Run
```
mvn spring-boot:run
```

Open: http://localhost:8080/

## Current challenges
- SQLi via broken login

## Notes
This app is intentionally vulnerable. Do not expose it to the internet.
- Maintain high code standards (clarity, correctness, and security hygiene).
- Vulnerabilities are scoped and isolated for learning and must not compromise the overall application.
- Challenges are designed to be triggered by specific inputs while keeping the app safe to run locally.
- Landing page is `/` (EverythingMart). Login is `/login`.

## Project context
See `docs/context.md` for goals, architecture, and conventions.
