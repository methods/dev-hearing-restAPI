# ADR 0001: Evaluation of Project Foundation (Template vs. Greenfield)
This ADR follows 'The ADR GitHub Organization' (https://github.com/architecture-decision-record/architecture-decision-record) ADR standards which recommends the docs/adr folder
structure.

## Status
Evaluating / Spike in Progress

## Context
The goal of this project is to build an API-based regression test suite for the MI Assembly Area. It serves two primary purposes:
1. A developer tool for database validation.
2. An introduction to the HMCTS Spring Boot ecosystem.

The official [HMCTS Java Template](https://github.com/hmcts/spring-boot-template) is designed for production-grade microservices. It includes significant "boilerplate" infrastructure that, while necessary for production citizen-facing services, introduces massive overhead for a local developer tool.

We are currently evaluating two approaches to find the optimal balance between build speed, architectural simplicity, organizational alignment, and a clear developer experience for anyone using the tool.

### Option A: Downgrading the HMCTS Template (This project)
To make the HMCTS template viable for a local tool, we systematically stripped out infrastructure designed for cloud deployment and CI/CD.
**Removed Components:**
- **Deployment:** `Dockerfile`, `docker-compose.yml`, `bin/run-in-docker.sh` (Docker is unnecessary for a local tool).
- **CI/CD:** `Jenkinsfile_template`, `Jenkinsfile_nightly`, `.github/workflows/`.
- **Infrastructure (Terraform):** The entire `Infrastructure/` directory (state, tfvars, main, output).
- **Kubernetes/Helm:** The `charts/rpe-spring-boot-template/` directory and all `values.yaml` configurations.
- **Security & Quality:** `config/owasp/suppressions.xml`, OWASP dependency checker, SonarQube, and JaCoCo coverage limits.
- **Telemetry:** Application Insights configuration in `application.yaml` and `applicationinsights.json`.
- **Automation:** Renovate bot (`.github/renovate.json`) and Stale bot.

### Option B: Building a Greenfield Project (https://github.com/methods/dataViewStore-restApi)
Starting a fresh Spring Boot project using Spring Initializr.
**Key Considerations:**
- **Framework:** Utilizing the modern Spring Boot 4.x ecosystem with explicit modular test dependencies.
- **Conformity Check:** Because this is strictly a local developer tool, we challenge the assumption that it *must* conform to HMCTS cloud standards (e.g., custom HMCTS logging, Jenkins, or Azure Nexus).
- **Included Features:** Standard Spring Web, Spring Data JPA, H2/PostgreSQL drivers, and OpenAPI/Swagger for testing.

## Decision
**Deferred.** We have decided to run a time-boxed investigation (a "Spike") to build out a basic endpoint in both the "Downgraded Template" and the "Greenfield Project." We will compare both side-by-side before making a final decision.

## Evaluation Criteria (Rationale for Final Decision)
Our final choice will be based on the following criteria:
1. **Build Performance:** The time it takes to run `./gradlew build`. The Greenfield approach theoretically reduces this to under 10 seconds by bypassing hidden HMCTS plugins.
2. **Maintenance Effort:** Evaluating whether it is more arduous to maintain a heavily-pruned template (which might break if HMCTS plugins update) versus a standalone Greenfield project.
3. **Code Clarity :** How easy is it for other developers to make sense and get up and running. Does the downgraded template confuse a new user more, compared to a clean Greenfield 30-line `build.gradle`?

## Consequences & Risks
- **If we choose Option A (Template):** We maintain the "look and feel" of an HMCTS project, but risk leaving behind hidden configurations that slow down local development.
- **If we choose Option B (Greenfield):** We gain maximum build speed and clarity, but deviate from the standard HMCTS repository structure. If the business ever decides this tool needs to be deployed to an HMCTS cloud environment, significant CI/CD and Terraform work would have to be retrofitted.


