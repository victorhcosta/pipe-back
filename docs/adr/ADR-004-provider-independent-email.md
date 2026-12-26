# ADR-004: Provider-independent transactional email delivery

## Status

Accepted

## Context

The application needs to send transactional emails (notifications, password resets, etc.) and must avoid coupling business services to a specific email provider.

## Decision

Use an application-level abstraction for sending transactional emails, independent of Brevo, Resend, SMTP implementations, or provider-specific SDKs.

## Consequences

### Positive

- Business services remain decoupled from email infrastructure.
- Easy to swap providers without changing business logic.
- Local development can use Mailpit; tests can use a mocked gateway.

### Negative

- Requires maintaining an abstraction layer and its implementations.

## Environments

- local: Mailpit
- test: mocked email gateway or test implementation
- staging/prod: configured external provider

## Rules

- Keep credentials in environment variables.
- Avoid sending real emails during automated tests.
- Use explicit sender configuration.
- Do not log email credentials or sensitive message contents.
- Design error handling for delivery failures.
- Avoid blocking important business operations on non-critical email delivery.
