# ADR-001: Use Spring MVC instead of WebFlux

## Status

Accepted

## Context

The Pipe backend needs a web framework for exposing REST APIs. The team must choose between Spring MVC (servlet-based, synchronous) and Spring WebFlux (reactive, non-blocking).

## Decision

Use Spring MVC with a synchronous, servlet-based architecture.

## Consequences

### Positive

- Simple, maintainable, and easy to reason about.
- Wide team familiarity and extensive ecosystem.
- Compatible with standard servlet containers and blocking JDBC/JPA code.

### Negative

- Not optimized for high-concurrency, non-blocking I/O use cases.
- Thread-per-request model can consume more memory under extreme load.

## Related

- [Architecture Principles](../README.md#architecture-decisions) in the main README.
