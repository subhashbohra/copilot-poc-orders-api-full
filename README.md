# Copilot POC — orders-api

This repository is a minimal Spring Boot WebFlux service used to demonstrate
how **GitHub Copilot Code Review** reacts to **custom instructions** and an
**architecture impact map**.

## How to use this repo in the POC

1. Enable **Copilot Code Review** for this repository in GitHub.
2. Open `.github/copilot-instructions.md` to see the rules Copilot should follow.
3. Review `architecture/impact-map.yaml` to understand how orders-api impacts
   inventory-api and billing-api.
4. Create a feature branch and make a change that intentionally:
   - Modifies fields in `OrderDto` (rename `sku` or change `totalAmount` type), and
   - Does **not** update `api/openapi.yaml` or the impact map.
5. Open a Pull Request with a non-compliant title (no JIRA key).
6. Let Copilot Code Review run and inspect the comments:
   - It should reference coverage, architecture, and PR format rules.
   - It may warn about potential breaking changes and list impacted services
     based on `architecture/impact-map.yaml`.

## Running locally (optional)

- Build: `./gradlew clean build`
- Test: `./gradlew test`
- Jacoco report: `./gradlew jacocoTestReport`

You can import this project into any IDE with Gradle support.