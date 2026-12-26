# Pipe

Aplicação backend desenvolvida em Java com Spring Boot.

## Visão Geral

O Pipe é um projeto backend projetado com foco em manutenibilidade, modularidade, segurança e observabilidade.

A aplicação utiliza uma arquitetura síncrona com Spring MVC e depende do PostgreSQL para persistência relacional e do Redis para operações de dados auxiliares.

## Pilha de Tecnologia

| Categoria | Tecnologia |
|---|---|
| Linguagem | Java 21 |
| Framework | Spring Boot |
| Web | Spring MVC |
| Build | Gradle Kotlin DSL |
| Configuração | YAML |
| Banco de Dados | PostgreSQL |
| Persistência | Spring Data JPA |
| Migrações | Flyway |
| Cache | Redis |
| Containerização | Docker |
| Orquestração | Docker Compose |
| Testes | JUnit, Mockito, AssertJ |
| Testes de Integração | Testcontainers |
| Métricas | Micrometer, Prometheus |
| Logs | Grafana Loki |
| Traces | OpenTelemetry, Grafana Tempo |
| Dashboards | Grafana |
| E-mail | Spring Mail |
| E-mail Local | Mailpit |

## Requisitos

Antes de executar o projeto, certifique-se de ter:

- Java 21
- Docker
- Docker Compose v2
- Git

O Gradle é gerenciado através do Gradle Wrapper incluído. Não é necessária uma instalação global do Gradle.

## Primeiros Passos

### 1. Clone o repositório

```bash
git clone <URL_DO_REPOSITORIO>
cd pipe-api
```

### 2. Configure as variáveis de ambiente

Crie seu arquivo de ambiente local:

```bash
cp .env.example .env
```

Revise as variáveis e altere as credenciais locais, se necessário.

Nunca faça commit de `.env` ou de credenciais de produção.

### 3. Inicie a infraestrutura local

Inicie o PostgreSQL, Redis e Mailpit:

```bash
docker compose up -d
```

Verifique os contêineres em execução:

```bash
docker compose ps
```

### 4. Execute a aplicação

Usando o Gradle Wrapper:

```bash
./gradlew bootRun --args='--spring.profiles.active=local'
```

A API estará disponível em:

```text
http://localhost:8080
```

### 5. Execute os testes

Execute todos os testes:

```bash
./gradlew test
```

Crie a aplicação:

```bash
./gradlew clean build
```

## Infraestrutura Docker

### Infraestrutura base

A configuração base do Docker Compose inclui:

| Serviço | Finalidade | Porta Padrão |
|---|---|---|
| PostgreSQL | Banco de dados relacional | 5432 |
| Redis | Cache e dados temporários | 6379 |
| Mailpit SMTP | Envio local de e-mails | 1025 |
| Mailpit Web UI | Inspeção de e-mails enviados | 8025 |

Iniciar:

```bash
docker compose up -d
```

Parar:

```bash
docker compose down
```

Parar e remover volumes locais:

```bash
docker compose down -v
```

**Aviso:** o último comando remove permanentemente os dados persistentes dos contêineres locais.

### Infraestrutura opcional de observabilidade

O Grafana LGTM está disponível como uma configuração opcional do Docker.

Inclui:

- Grafana: dashboards e visualização.
- Prometheus: métricas.
- Loki: logs.
- Tempo: traces distribuídos.
- OpenTelemetry Collector / Grafana Alloy: coleta e encaminhamento de telemetria.

Inicie a infraestrutura local completa:

```bash
docker compose \
  -f compose.yaml \
  -f compose.observability.yaml \
  up -d
```

Pare a pilha de observabilidade:

```bash
docker compose \
  -f compose.yaml \
  -f compose.observability.yaml \
  down
```

A infraestrutura de observabilidade não é necessária para executar a API.

## Configuração da Aplicação

A aplicação utiliza Spring Profiles.

| Perfil | Finalidade |
|---|---|
| local | Desenvolvimento local |
| test | Testes automatizados |
| prod | Implantação em produção |

Arquivos de configuração:

```text
src/main/resources/
├── application.yaml
├── application-local.yaml
├── application-test.yaml
└── application-prod.yaml
```

Ative um perfil:

```bash
SPRING_PROFILES_ACTIVE=local
```

Valores específicos de ambiente devem ser externalizados.

Não faça commit de segredos ou credenciais.

## Variáveis de Ambiente

As seguintes variáveis representam o contrato de configuração inicial. Consulte o `.env.example` para os padrões e a lista completa.

### Banco de Dados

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

### E-mail

```dotenv
MAIL_HOST=localhost
MAIL_PORT=1025
MAIL_USERNAME=
MAIL_PASSWORD=
MAIL_FROM=no-reply@example.local
```

### Observabilidade

```dotenv
OBSERVABILITY_ENABLED=false
OTEL_EXPORTER_OTLP_ENDPOINT=http://localhost:4318
TRACING_SAMPLING=1.0
```

As configurações de observabilidade devem permitir a instrumentação local e a exportação externa de telemetria sem exigir alterações de código.

Segredos de produção devem ser fornecidos através do mecanismo de gerenciamento de segredos da plataforma de implantação.

## Desenvolvimento de E-mail

O Mailpit é usado para capturar e-mails de saída durante o desenvolvimento local.

SMTP:

```text
localhost:1025
```

Interface web:

```text
http://localhost:8025
```

Os e-mails enviados pela aplicação são capturados localmente e não são entregues a destinatários reais.

O envio de e-mail transacional externo pode ser configurado através de um provedor compatível com SMTP, como Brevo ou Resend.

## Observabilidade

A pilha de observabilidade local é opcional.

Quando habilitada, o Grafana fornece uma interface unificada para:

- Métricas da aplicação.
- Métricas da JVM.
- Métricas de requisições HTTP.
- Logs da aplicação.
- Traces distribuídos.
- Saúde do serviço.

A aplicação deve suportar a exportação de telemetria para um provedor externo de observabilidade em produção.

Contêineres de observabilidade locais não devem ser obrigatórios em produção.

## Estrutura do Projeto

Organização inicial do projeto:

```text
pipe-api/
├── AGENTS.md
├── README.md
├── README.br.md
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

A estrutura pode evoluir à medida que módulos de negócios reais forem introduzidos.

## Comandos de Desenvolvimento

| Comando | Descrição |
|---|---|
| `./gradlew bootRun` | Executa a aplicação |
| `./gradlew test` | Executa testes automatizados |
| `./gradlew clean` | Limpa saídas de build |
| `./gradlew build` | Constrói e testa |
| `./gradlew bootJar` | Gera JAR executável |
| `docker build -t pipe-api:0.0.1-SNAPSHOT .` | Constrói a imagem Docker |
| `docker compose up -d` | Inicia infraestrutura base |
| `docker compose ps` | Verifica contêineres |
| `docker compose logs -f` | Acompanha logs dos contêineres |
| `docker compose down` | Para infraestrutura |

## Decisões de Arquitetura

O projeto segue estas decisões iniciais:

- Spring MVC em vez de WebFlux.
- PostgreSQL como fonte primária da verdade.
- Redis como infraestrutura auxiliar.
- Flyway para versionamento do esquema do banco de dados.
- Docker Compose para infraestrutura local.
- Pilha opcional de observabilidade Grafana LGTM.
- Configuração baseada em variáveis de ambiente.
- Envio de e-mail transacional independente de provedor.
- Testes unitários e de integração automatizados.

Alterações arquiteturais devem ser documentadas quando afetarem materialmente o projeto.

## Licença

Licença ainda não definida.
