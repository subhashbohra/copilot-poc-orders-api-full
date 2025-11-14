# Copilot Instructions — orders-api (POC)

## Stack and build
- Use Java 21 and Spring Boot 3.3 WebFlux.
- Use Gradle with the task: `./gradlew clean build jacocoTestReport`.
- Maintain at least 80% line coverage (Jacoco).

## Architecture and coding
- Follow hexagonal architecture; keep business logic out of controllers.
- Prefer immutable DTOs (records) for API contracts.
- Use reactive types (Mono/Flux) in controllers.

## Security and observability
- Do not use wildcard CORS (no `@CrossOrigin("*")`).
- Validate input parameters where needed.
- Use structured JSON logging and avoid logging secrets.

## PR and process
- PR titles must start with a JIRA key (e.g., JIRA-1234).
- PR descriptions should include: Impact, Risk, Rollback plan, and Test Evidence.
- Assume CodeQL, Veracode, JFrog, and Sonar run as gates; do not suppress findings without justification.

## Architecture awareness for PR Review
- When reviewing changes to OrderDto, controllers, or OpenAPI files, consult:
  - `architecture/impact-map.yaml`
  - `api/openapi.yaml`
- If DTO fields, event payloads, or HTTP contracts change:
  - Identify impacted downstream services from `architecture/impact-map.yaml`
    (e.g., inventory-api, billing-api).
  - Flag potential breaking changes and request:
    - a version bump or compatibility adapter,
    - updates to event schemas and OpenAPI specs,
    - follow-up PRs in dependent services,
    - new or updated contract tests.