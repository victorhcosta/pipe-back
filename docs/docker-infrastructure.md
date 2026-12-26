# Docker Infrastructure

## Base infrastructure

The base Docker Compose configuration includes:

| Service | Purpose | Default Port |
|---|---|---|
| PostgreSQL | Relational database | 5432 |
| Redis | Cache and temporary data | 6379 |
| Mailpit SMTP | Local email delivery | 1025 |
| Mailpit Web UI | Inspect outgoing emails | 8025 |

### Start

```bash
docker compose up -d
```

### Check running containers

```bash
docker compose ps
```

### Stop

```bash
docker compose down
```

### Stop and remove local volumes

```bash
docker compose down -v
```

> **Warning:** The last command permanently removes local persistent container data.

## Optional observability infrastructure

Grafana LGTM is available as an optional Docker configuration.

It includes:

- Grafana: dashboards and visualization.
- Prometheus: metrics.
- Loki: logs.
- Tempo: distributed traces.
- OpenTelemetry Collector / Grafana Alloy: telemetry collection and forwarding.

### Start the complete local infrastructure

```bash
docker compose \
  -f compose.yaml \
  -f compose.observability.yaml \
  up -d
```

### Stop the observability stack

```bash
docker compose \
  -f compose.yaml \
  -f compose.observability.yaml \
  down
```

The observability infrastructure is not required to run the API.

## Rules

- Use persistent volumes for stateful services when appropriate.
- Add health checks.
- Use environment variables for configurable values.
- Avoid hardcoded production credentials.
- Do not expose unnecessary container ports.
- Prefer pinned, supported image versions over floating latest tags.
