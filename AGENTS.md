# Pipe — Agent Instructions

## 1. Project Overview

Pipe is a Java backend application built with Spring Boot.

The project prioritizes maintainability, modularity, testability, security, observability, and straightforward deployment.

All implementation decisions must respect the existing architecture and the requirements explicitly defined by the project owner.

Do not invent product requirements or implement features that have not been requested.

## 2. Technology Stack

### Application
- Java 21
- Spring Boot
- Spring MVC (Servlet-based, synchronous architecture)
- Gradle with Kotlin DSL
- YAML configuration

### Internationalization (i18n)
- The project will support i18n for Brazilian Portuguese, English, and Spanish.
- No extra libraries are required: Spring MVC already provides sufficient i18n support through `MessageSource`/`ResourceBundleMessageSource`, `Accept-Language` header resolution, and `LocaleResolver`.
- Message bundles should live under `src/main/resources/i18n/` (e.g. `messages_pt_BR.properties`, `messages_en.properties`, `messages_es.properties`).

### Persistence and Infrastructure
- PostgreSQL
- Spring Data JPA
- Flyway for database migrations
- Redis
- Docker
- Docker Compose

### Testing
- JUnit Jupiter
- Mockito
- AssertJ
- Spring Boot Test
- Testcontainers

### Observability
- Spring Boot Actuator
- Micrometer
- Prometheus
- OpenTelemetry
- Grafana
- Loki
- Tempo
- Grafana Alloy / OpenTelemetry Collector

### Email
- Spring Mail / JavaMailSender
- Mailpit for local development
- Brevo or Resend for external transactional email delivery

## 3. Architectural Principles

- Use Spring MVC. Do not introduce WebFlux or reactive programming without an explicitly approved architectural decision.
- Prefer simple, maintainable solutions over unnecessary abstractions.
- Keep business logic independent from infrastructure and external providers.
- Apply separation of concerns and dependency inversion where appropriate.
- Avoid unnecessary coupling between controllers, services, repositories, and external integrations.
- Use constructor injection.
- Prefer immutable objects and explicit dependencies.
- Avoid static mutable state and service locators.
- Do not introduce microservices without an explicit requirement.
- Do not introduce frameworks or libraries without a clear justification.

## 4. Code Organization

Organize code by business/domain feature when the project structure allows it.

Suggested initial structure:

src/main/java/com/pipe/
├── PipeApplication.java
├── config/
├── shared/
└── modules/
    ├── example/
    │   ├── controller/
    │   ├── service/
    │   ├── repository/
    │   ├── dto/
    │   ├── entity/
    │   └── mapper/

This is a starting convention, not permission to create placeholder modules without actual requirements.

Keep HTTP DTOs separate from persistence entities.

Controllers must not contain business logic or directly implement persistence operations.

Services should coordinate business operations.

Repositories should encapsulate persistence access.

Avoid generic abstractions that only wrap a single implementation without adding meaningful value.

## 5. Configuration and Environments

Use Spring profiles:

- local
- test
- prod

Configuration files:

- application.yaml
- application-local.yaml
- application-test.yaml
- application-prod.yaml

Rules:

- Externalize environment-specific values.
- Use environment variables for credentials, URLs, endpoints, and secrets.
- Never commit credentials, tokens, API keys, or production secrets.
- Provide safe defaults only for non-sensitive local development settings.
- Do not hardcode infrastructure endpoints in business logic.
- Do not duplicate the entire application configuration across profiles.
- Keep production configuration independent from local Docker infrastructure.

Observability must be configurable through environment variables.

Local observability must be optional.

Production must be able to export telemetry to an external provider without requiring local observability containers.

## 6. Database

- PostgreSQL is the primary relational database.
- Use Spring Data JPA for persistence.
- Use Flyway for schema migrations.
- All schema changes must be versioned migrations.
- Never rely on Hibernate schema update in production.
- Do not modify existing migrations that have already been applied.
- Prefer explicit database constraints and indexes.
- Avoid N+1 queries.
- Use transactions at appropriate application-service boundaries.

Hibernate schema generation must not replace Flyway.

## 7. Redis

Redis is an auxiliary infrastructure component.

Potential responsibilities include:

- Caching.
- Temporary data.
- Rate limiting.
- Distributed coordination when explicitly required.

Rules:

- PostgreSQL remains the source of truth for persistent business data.
- Define cache expiration policies explicitly.
- Avoid caching sensitive information without an explicit security assessment.
- Do not introduce Redis persistence as a replacement for relational persistence.
- Handle Redis failures according to the operation's criticality.

## 8. Email

Email delivery must be provider-independent.

Use an application-level abstraction for sending transactional emails.

Do not couple business services directly to Brevo, Resend, SMTP implementations, or provider-specific SDKs.

Environments:

- local: Mailpit
- test: mocked email gateway or test implementation
- staging/prod: configured external provider

Rules:

- Keep credentials in environment variables.
- Avoid sending real emails during automated tests.
- Use explicit sender configuration.
- Do not log email credentials or sensitive message contents.
- Design error handling for delivery failures.
- Avoid blocking important business operations on non-critical email delivery.

## 9. Observability

Implement the three observability pillars:

### Metrics
- Micrometer.
- Prometheus-compatible metrics.
- Spring Boot Actuator.
- Application and JVM metrics.

### Logs
- Structured application logs.
- Correlation identifiers where appropriate.
- Loki-compatible log collection.

### Traces
- OpenTelemetry instrumentation.
- OTLP export.
- Trace context propagation.

Grafana LGTM is the local observability stack.

Local components must be optional and must not be required to start the application.

Never expose sensitive information through logs, metrics, traces, or Actuator endpoints.

Do not expose Prometheus or administrative endpoints publicly without appropriate protection.

## 10. Docker

- Provide Docker Compose for local infrastructure.
- Separate base infrastructure from optional observability infrastructure.
- PostgreSQL, Redis, and Mailpit belong to the base infrastructure.
- Grafana LGTM belongs to the optional observability configuration.
- Use persistent volumes for stateful services when appropriate.
- Add health checks.
- Use environment variables for configurable values.
- Avoid hardcoded production credentials.
- Do not expose unnecessary container ports.
- Prefer pinned, supported image versions over floating latest tags.

The application must be runnable locally without requiring the observability stack.

## 11. Testing Standards

Use the testing pyramid appropriately.

### Unit tests
- JUnit Jupiter.
- Mockito when mocking external collaborators is necessary.
- AssertJ for expressive assertions.
- Test business rules independently from infrastructure.

### Integration tests
- Spring Boot Test.
- Testcontainers for PostgreSQL and Redis when needed.
- Validate persistence, transactions, migrations, and integration behavior.

### General rules
- Test behavior rather than implementation details.
- Cover success paths, validation failures, and relevant error scenarios.
- Avoid excessive mocking.
- Do not mock the behavior of the framework being tested.
- Do not make automated tests dependent on external network services.
- Tests must be deterministic and isolated.
- Do not weaken assertions just to make tests pass.

## 12. API Design

- Use request and response DTOs.
- Validate incoming data using Jakarta Bean Validation.
- Return consistent error responses.
- Use appropriate HTTP status codes.
- Avoid exposing persistence entities directly.
- Keep controllers thin.
- Document public API contracts when appropriate.
- Maintain backward compatibility when changing established contracts.

## 13. Security

- Never commit secrets.
- Validate untrusted input.
- Avoid leaking internal exceptions or stack traces through API responses.
- Protect sensitive endpoints and infrastructure.
- Apply least privilege to database and external service credentials.
- Do not introduce authentication or authorization mechanisms before their requirements have been defined.
- Review dependencies and Docker images for security risks.

## 14. Development Workflow

Before making changes:

1. Inspect the existing project structure.
2. Read the relevant configuration and implementation files.
3. Check the current Gradle and Spring Boot versions.
4. Understand existing conventions.
5. Avoid replacing working configuration unnecessarily.

After making changes:

1. Run the relevant tests.
2. Run the Gradle build.
3. Verify Docker Compose configuration.
4. Check formatting and static analysis if configured.
5. Report what changed and what was validated.

Never claim a test or command succeeded without actually running it.

## 15. Dependency Management

- Use Spring Boot dependency management.
- Avoid manually specifying versions for dependencies already managed by Spring Boot.
- Prefer official Spring integrations.
- Avoid duplicate dependencies.
- Explain the purpose of new dependencies.
- Keep Gradle configuration readable.
- Use Gradle Wrapper for all project builds.

## 16. Agent Behavior

- Follow these instructions unless the project owner explicitly changes a decision.
- Do not silently change the architecture.
- Do not add unnecessary dependencies.
- Do not introduce speculative features.
- Ask for clarification when an important business or architectural requirement is missing.
- Prefer incremental, reviewable changes.
- Update documentation when implementation changes affect setup or architecture.
- Never overwrite existing work without inspecting it first.

## 17. Documentation synchronization

Any change made to a `README.md` must be replicated to the other README (`README.md` ↔ `README.br.md`), keeping both in sync.

## 18. Environment files — no read / no expose

Agents must NOT read, display, transcribe, or otherwise expose the contents of any `.env`, `.dev.env`, `.test.env`, or similar local environment file. The only environment file whose contents may be shared is `.env.example`.

- `.env`, `.dev.env`, `.test.env` are ignored by `.gitignore` and must never be committed.
- When documenting usage, refer to `.env.example` and to variable names only — never to real values.
- Do not use shell commands, `grep`, `cat`, `read`, or any other tool to fetch the contents of `.env.*` files other than `.env.example`.
