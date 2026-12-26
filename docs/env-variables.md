# Environment Variables

The following variables represent the initial configuration contract. Refer to `.env.example` for the actual defaults and complete list.

## Database

```dotenv
DB_URL=jdbc:postgresql://localhost:5432/pipe
DB_USER=pipe
DB_PASSWORD=change-me
```

## Redis

```dotenv
REDIS_HOST=localhost
REDIS_PORT=6379
```

## Email

```dotenv
MAIL_HOST=localhost
MAIL_PORT=1025
MAIL_USERNAME=
MAIL_PASSWORD=
MAIL_FROM=no-reply@example.local
```

## Observability

```dotenv
OBSERVABILITY_ENABLED=false
OTEL_EXPORTER_OTLP_ENDPOINT=http://localhost:4318
TRACING_SAMPLING=1.0
```

Observability settings must allow local instrumentation and external telemetry export without requiring code changes.

Production secrets must be provided through the deployment platform's secret management mechanism.

## Rules

- Environment-specific values must be externalized.
- Use environment variables for credentials, URLs, endpoints, and secrets.
- Never commit `.env` or production credentials.
- Provide safe defaults only for non-sensitive local development settings.
