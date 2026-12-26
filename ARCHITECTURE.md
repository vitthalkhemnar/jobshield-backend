# Backend architecture

The backend uses package-by-layer organization under `dev.jobshield`.

| Package | Responsibility |
| --- | --- |
| `api.controller` | HTTP endpoints and request handling |
| `api.dto` | JSON request and response contracts |
| `api.exception` | Safe HTTP error responses for invalid requests |
| `service` | Analysis orchestration and text normalization |
| `domain` | Risk levels and detection rule definitions |
| `rules` | Ordered catalog of deterministic recruitment signals |
| `config` | Spring MVC and CORS configuration |
| `filter` | Request body size enforcement |

Requests pass through the size filter, controller validation, analysis service and rule catalog. The service returns a response DTO. Message text is processed in memory and is not stored.

The API remains `POST /api/analyze`. Risk thresholds and JSON fields remain compatible with the frontend.

## Tests

Run `mvn clean test` from the backend folder. Service tests cover normalization, scoring and benign mentions. MVC tests cover the API contract, validation and body limits.

## Persistence

There is currently no persistence layer. A repository and database configuration can be introduced if consent-based reporting is implemented.
