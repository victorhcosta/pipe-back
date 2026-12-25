# Pipe - Production Dockerfile
#
# Multi-stage build:
#   1. builder: resolves dependencies and builds the executable JAR with the
#      Gradle Wrapper (Java 21 JDK).
#   2. runtime: slim JRE image containing only the JAR and a non-root user.
#
# Build:
#   docker build -t pipe-api:0.0.1-SNAPSHOT .
#
# Run (with local infrastructure on the host):
#   docker run --rm --name pipe-api \
#     --network host \
#     -e SPRING_PROFILES_ACTIVE=local \
#     -e DB_URL=jdbc:postgresql://localhost:5432/pipe \
#     -e DB_USER=pipe -e DB_PASSWORD=change-me \
#     -e OBSERVABILITY_ENABLED=false \
#     pipe-api:0.0.1-SNAPSHOT
#
# All configuration is externalized through environment variables. No
# credentials are baked into the image.

# ---- Build stage ----
FROM eclipse-temurin:21-jdk AS builder
WORKDIR /build

COPY gradlew gradlew.bat ./
COPY gradle gradle
COPY build.gradle.kts settings.gradle.kts ./

# Resolve runtime dependencies in their own layer so it is reused when only
# source code changes.
RUN ./gradlew --no-daemon dependencies --configuration runtimeClasspath

COPY src src
RUN ./gradlew --no-daemon bootJar && mv build/libs/*.jar app.jar

# ---- Runtime stage ----
FROM eclipse-temurin:21-jre-alpine

# Non-root user for the application process.
RUN addgroup --system --gid 1000 pipe \
    && adduser --system --uid 1000 --ingroup pipe pipe

WORKDIR /app
COPY --from=builder /build/app.jar /app/app.jar

USER pipe

EXPOSE 8080

# JVM settings tuned for containers. Override via -e JAVA_OPTS=... at run time.
ENV JAVA_OPTS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0 -Djava.net.preferIPv4Stack=true"

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
