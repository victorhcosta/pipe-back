# ADR-002: PostgreSQL as the primary source of truth

## Status

Accepted

## Context

The application requires a relational database for persistent business data. Redis is available as an auxiliary component.

## Decision

Use PostgreSQL as the primary relational database and source of truth for all persistent business data.

## Consequences

### Positive

- Strong consistency and ACID guarantees.
- Mature ecosystem with Spring Data JPA support.
- Flyway integration for versioned schema migrations.

### Negative

- Operational overhead of running and backing up a relational database.

## Rules

- Never rely on Hibernate schema update in production.
- All schema changes must be versioned Flyway migrations.
- Do not modify existing migrations that have already been applied.
- Prefer explicit database constraints and indexes.

## Related

- [Database section](../../README.md#database) in the main README.
- [Redis section](../../README.md#redis) in the main README.
