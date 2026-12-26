# ADR-003: Flyway for database schema versioning

## Status

Accepted

## Context

The application needs a strategy for evolving the database schema over time in a versioned, repeatable way.

## Decision

Use Flyway for database schema migrations.

## Consequences

### Positive

- Versioned, auditable schema changes.
- Works consistently across local, test, and production environments.
- Integration with Spring Boot is straightforward.

### Negative

- Adds a build-time dependency on Flyway.
- Requires discipline to never modify applied migrations.

## Rules

- Hibernate schema generation must not replace Flyway.
- All schema changes must be versioned migrations.
- Do not modify existing migrations that have already been applied.
