# JobShield Backend

Spring Boot API for advisory recruitment-message analysis. The service evaluates deterministic warning signals in memory and does not store messages.

## Run locally

Install Java 17 or newer and Maven 3.8 or newer, then run

```sh
mvn spring-boot:run
```

The API listens on port 8080. The default allowed frontend origin is http://localhost:5173. Configure `jobshield.frontend-origin` to change it.

## Analyze a message

Send a POST to `/api/analyze` with JSON such as

```json
{"text":"Pay a registration fee today to confirm your job."}
```

The response contains `riskLevel`, `score`, `warnings` and `safetyTips`. Messages must be nonblank and at most 5,000 characters. Request bodies are limited to 32 KiB.

## Tests and architecture

```sh
mvn clean test
```

See [ARCHITECTURE.md](ARCHITECTURE.md) for package responsibilities. A low score does not guarantee an offer is genuine.
