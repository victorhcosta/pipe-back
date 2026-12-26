# Pipe

Backend application built with Java and Spring Boot.

## Overview

Pipe is a backend project designed with maintainability, modularity, security, and observability in mind.

The application uses a synchronous Spring MVC architecture and relies on PostgreSQL for relational persistence and Redis for auxiliary data operations.

## Technology Stack

| Category | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot |
| Web | Spring MVC |
| Build | Gradle Kotlin DSL |
| Configuration | YAML |
| Database | PostgreSQL |
| Persistence | Spring Data JPA |
| Migrations | Flyway |
| Cache | Redis |
| Containerization | Docker |
| Orchestration | Docker Compose |
| Testing | JUnit, Mockito, AssertJ |
| Integration Testing | Testcontainers |
| Metrics | Micrometer, Prometheus |
| Logs | Grafana Loki |
| Tracing | OpenTelemetry, Grafana Tempo |
| Dashboards | Grafana |
| Email | Spring Mail |
| Local Email | Mailpit |

## Requirements

Before running the project, make sure you have:

- Java 21
- Docker
- Docker Compose v2
- Git

Gradle is managed through the included Gradle Wrapper. A global Gradle installation is not required.

## Getting Started

### 1. Clone the repository

```bash
git clone <REPOSITORY_URL>
cd pipe-api
```

### 2. Configure environment variables

Create your local environment file:

```bash
cp .env.example .env
```

Review the variables and change any local credentials if necessary.

Never commit `.env` or production credentials.

### 3. Start local infrastructure

Start PostgreSQL, Redis, and Mailpit:

```bash
docker compose up -d
```

Check running containers:

```bash
docker compose ps
```

### 4. Run the application

Using the Gradle Wrapper:

```bash
./gradlew bootRun --args='--spring.profiles.active=local'
```

The API will be available at:

```text
http://localhost:8080
```

### 5. Run tests

Run all tests:

```bash
./gradlew test
```

Build the application:

```bash
./gradlew clean build
```

## Docker Infrastructure

### Base infrastructure

The base Docker Compose configuration includes:

| Service | Purpose | Default Port |
|---|---|---|
| PostgreSQL | Relational database | 5432 |
| Redis | Cache and temporary data | 6379 |
| Mailpit SMTP | Local email delivery | 1025 |
| Mailpit Web UI | Inspect outgoing emails | 8025 |

Start:

```bash
docker compose up -d
```

Stop:

```bash
docker compose down
```

Stop and remove local volumes:

```bash
docker compose down -v
```

**Warning:** The last command permanently removes local persistent container data.

### Optional observability infrastructure

Grafana LGTM is available as an optional Docker configuration.

It includes:

- Grafana: dashboards and visualization.
- Prometheus: metrics.
- Loki: logs.
- Tempo: distributed traces.
- OpenTelemetry Collector / Grafana Alloy: telemetry collection and forwarding.

Start the complete local infrastructure:

```bash
docker compose \
  -f compose.yaml \
  -f compose.observability.yaml \
  up -d
```

Stop the observability stack:

```bash
docker compose \
  -f compose.yaml \
  -f compose.observability.yaml \
  down
```

The observability infrastructure is not required to run the API.

## Application Configuration

The application uses Spring Profiles.

| Profile | Purpose |
|---|---|
| local | Local development |
| test | Automated tests |
| prod | Production deployment |

Configuration files:

```text
src/main/resources/
├── application.yaml
├── application-local.yaml
├── application-test.yaml
└── application-prod.yaml
```

Activate a profile:

```bash
SPRING_PROFILES_ACTIVE=local
```

Environment-specific values must be externalized.

Do not commit secrets or credentials.

## Environment Variables

The following variables represent the initial configuration contract. Refer to `.env.example` for the actual defaults and complete list.

### Database

```dotenv
DB_URL=jdbc:postgresql://localhost:5432/pipe
DB_USER=pipe
DB_PASSWORD=change-me
```

### Redis

```dotenv
REDIS_HOST=localhost
REDIS_PORT=6379
```

### Email

```dotenv
MAIL_HOST=localhost
MAIL_PORT=1025
MAIL_USERNAME=
MAIL_PASSWORD=
MAIL_FROM=no-reply@example.local
```

### Observability

```dotenv
OBSERVABILITY_ENABLED=false
OTEL_EXPORTER_OTLP_ENDPOINT=http://localhost:4318
TRACING_SAMPLING=1.0
```

Observability settings must allow local instrumentation and external telemetry export without requiring code changes.

Production secrets must be provided through the deployment platform's secret management mechanism.

## Email Development

Mailpit is used to capture outgoing emails during local development.

SMTP:

```text
localhost:1025
```

Web interface:

```text
http://localhost:8025
```

Emails sent by the application are captured locally and are not delivered to real recipients.

External transactional email delivery can be configured through an SMTP-compatible provider such as Brevo or Resend.

## Observability

The local observability stack is optional.

When enabled, Grafana provides a unified interface for:

- Application metrics.
- JVM metrics.
- HTTP request metrics.
- Application logs.
- Distributed traces.
- Service health.

The application must support exporting telemetry to an external observability provider in production.

Local observability containers must not be required in production.

## Project Structure

Initial project organization:

```text
pipe-api/
├── AGENTS.md
├── README.md
├── Dockerfile
├── compose.yaml
├── compose.observability.yaml
├── .env.example
├── .gitignore
├── build.gradle.kts
├── settings.gradle.kts
├── gradlew
├── gradlew.bat
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/pipe/
    │   └── resources/
    │       ├── application.yaml
    │       ├── application-local.yaml
    │       ├── application-test.yaml
    │       └── application-prod.yaml
    └── test/
        └── java/
            └── com/pipe/
```

The structure may evolve as actual business modules are introduced.

## Development Commands

| Command | Description |
|---|---|
| `./gradlew bootRun` | Run the application |
| `./gradlew test` | Run automated tests |
| `./gradlew clean` | Clean build outputs |
| `./gradlew build` | Build and test |
| `./gradlew bootJar` | Generate executable JAR |
| `docker build -t pipe-api:0.0.1-SNAPSHOT .` | Build the Docker image |
| `docker compose up -d` | Start base infrastructure |
| `docker compose ps` | Check containers |
| `docker compose logs -f` | Follow container logs |
| `docker compose down` | Stop infrastructure |

## Architecture Decisions

The project follows these initial decisions:

- Spring MVC instead of WebFlux.
- PostgreSQL as the primary source of truth.
- Redis as auxiliary infrastructure.
- Flyway for database schema versioning.
- Docker Compose for local infrastructure.
- Optional Grafana LGTM observability stack.
- Environment-driven configuration.
- Provider-independent transactional email delivery.
- Automated unit and integration testing.

Architectural changes should be documented when they materially affect the project.

## License

License not yet defined.
