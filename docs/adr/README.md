# Architecture Decision Records (ADRs)

This directory contains versioned architectural decisions for the Pipe backend.

| ADR | Title | Status |
|-----|-------|--------|
| [ADR-001](./ADR-001-spring-mvc.md) | Use Spring MVC instead of WebFlux | Accepted |
| [ADR-002](./ADR-002-postgresql-primary-database.md) | PostgreSQL as the primary source of truth | Accepted |
| [ADR-003](./ADR-003-flyway-schema-versioning.md) | Flyway for database schema versioning | Accepted |
| [ADR-004](./ADR-004-provider-independent-email.md) | Provider-independent transactional email delivery | Accepted |

## How to use

Create a new ADR whenever an architectural decision materially affects the project. Follow the existing ADR format and link it from this index.
