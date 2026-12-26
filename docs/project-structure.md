# Project Structure

Initial project organization:

```text
pipe-api/
├── AGENTS.md
├── README.md
├── README.br.md
├── Dockerfile
├── compose.yaml
├── compose.observability.yaml
├── compose.dev.yaml
├── compose.test.yaml
├── .env.example
├── .gitignore
├── build.gradle.kts
├── settings.gradle.kts
├── gradlew
├── gradlew.bat
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/pipe/
│   │   └── resources/
│   │       ├── application.yaml
│   │       ├── application-local.yaml
│   │       ├── application-test.yaml
│   │       └── application-prod.yaml
│   └── test/
│       └── java/
│           └── com/pipe/
└── docs/
    ├── env-variables.md
    ├── docker-infrastructure.md
    ├── project-structure.md
    └── adr/
```

The structure may evolve as actual business modules are introduced.
